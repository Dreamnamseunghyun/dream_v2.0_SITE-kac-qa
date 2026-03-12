package common.struts;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.google.gson.Gson;

import common.bean.MwareConfig;
import common.bean.User;
import common.config.service.ConfigService;
import common.jasper.JasperFactory;
import common.util.CommonUtil;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JsonDataSource;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 * 최상위 Action
 * @author  javaworker
 * @version $Id: BaseAction.java,v 1.2 2015/01/09 00:16:42 pochul2423 Exp $
 * @since   1.0
 *
 */
public abstract class BaseAction
        extends Action
{
    /**
     * Logger for this class
     */
    private static final Logger         logger                  = Logger.getLogger(BaseAction.class);
    public static WebApplicationContext ctx                     = null;
    
    public static final int             DEFAULT_ACTION          = 0;
    // 공통 grid xml 페이지로 객체를 전달 하기 위한 Attribute
    public static final String          SAVE_XML_ATTRIBUTE      = "resultString";
    public static final String          FIND_XML_ATTRIBUTE      = "resultList";
    public static final String          TOTAL_COUNT_ATTRIBUTE   = "totalCount";

    public static final String          REPORT_MAP_ATTRIBUTE    = "REPORT_MAP";
    public static final String          REPORT_NAME_ATTRIBUTE   = "REPORT_NAME";
    // default strutsAction
    public static final int BASE_DEFAULT_INIT = 9999;
    
    // default strutsAction
    public static final int BASE_QUICK_DETAIL = 9191;
    
    // default strutsAction
    public static final int BASE_QUICK_LIST = 9090;
    
    // Excel Export
    public static final int BASE_GRID_EXPORT = 9909;
    
    // Header Set
    public static final int BASE_SET_HEADER = 9010;
    
    // default search 
    public static final int BASE_QUICK_SEARCH = 9020;
    
    // default strutsAction
    public static final int BASE_ACTION_REPORT = 9500;
    
    /** 
     * 사용자 User 객체를 저장해둘 Hashtable 선언 
     */
    private static Hashtable loginUsers = new Hashtable();
    
    /** config loading */
    private boolean configIsLoading = false;

    /**
     * Spring Service Bean 리턴
     * @author  javaworker
     * @version $Id: BaseAction.java,v 1.2 2015/01/09 00:16:42 pochul2423 Exp $
     * @since   1.0
     * 
     * @param name
     * @return
     */
    public Object getBean(String name)
    {
//        if (ctx == null)
//        {
//            ctx = WebApplicationContextUtils.getRequiredWebApplicationContext(super.servlet.getServletContext());
//        }
//        logger.debug("get spring service[" + name + "]");
        return BaseAction.ctx.getBean(name);
    }
    
    /**
     * Decorator Pattern 적용
     * @param name
     * @param request
     * @return
     */
    public Object getBean(String name, HttpServletRequest request)
    {
    	return getBean(setDecoBeanId(name, request));
    }

    /**
     * 현재 로그인 유저 리턴
     * @author  javaworker
     * @version $Id: BaseAction.java,v 1.2 2015/01/09 00:16:42 pochul2423 Exp $
     * @since   1.0
     * 
     * @param request
     * @return
     */
    protected User getUser(HttpServletRequest request)
    {
        HttpSession session = request.getSession();
        
        ConfigService configService = (ConfigService) BaseAction.ctx.getBean("configService");
        
        User user = (User) session.getAttribute(request.getSession().getId());
        if(user == null)
        {
        	//String language = configService.findLanguage();
            String language = "en"; //기본 랭귀지 설정 ?!!!?!!?!?!?
        	Locale locale = new Locale(language);
        	user = new User();
        	user.setLangId(language);
            user.setLocale(locale);
        }
        return user;
    }

    /**
     * struts validation시 사용
     * @author  javaworker
     * @version $Id: BaseAction.java,v 1.2 2015/01/09 00:16:42 pochul2423 Exp $
     * @since   1.0
     * 
     * @param request
     * @return
     */
    protected ActionErrors validateToken(HttpServletRequest request)
    {
        ActionErrors errors = new ActionErrors();
        if (logger.isDebugEnabled())
        {
            logger.debug("token is : " + isTokenValid(request));
        }

        resetToken(request);
        if (!errors.isEmpty())
        {
            //saveErrors(request, errors);
            saveToken(request);
        }
        return errors;
    }

    /**
     * staruts action 수행 전 호출
     * @author pksup
     * @version $Id: BaseAction.java,v 1.2 2015/01/09 00:16:42 pochul2423 Exp $
     * @since 1.0
     * @param form
     * @param request
     */
    protected Map beforeExecute(ActionForm form, HttpServletRequest request)
            throws Exception
    {
//        System.out.println("<==================================>");
//        System.out.println("[BaseAction System Log : parameter!]");
        Enumeration params = request.getParameterNames();
        
        Map auditMap = new HashMap();
        StringBuffer  encValues = null;
        
        while (params.hasMoreElements()) 
        {
            String name = (String)params.nextElement();
            String []values = request.getParameterValues(name);
            
            if (values==null)
            {
                String value = request.getParameter(name);
                System.out.println(name + "=" + value);
                encValues = new StringBuffer();
                encValues.append(value);
            }
            else
            {
            	encValues = new StringBuffer();
                for (int i=0; i<values.length; i++)
                {
                    System.out.println(name + "[" + i + "]=" + values[i]);
                    
                    encValues.append(i==0? values[i]:"^|^"+ values[i]);
                }
                
                //3900바이트로 문자열 자르기
                byte[] bytes = encValues.toString().getBytes("utf-8");
                if(bytes.length > 3900){
                    byte[] temp = new byte[3900];
                    for(int i = 0; i < 3900; i++){
                        temp[i] = bytes[i];
                    }
                    bytes = temp;
                }
                
                auditMap.put(name, new String(bytes, "utf-8"));
            }
        }
        System.out.println("<==================================>");
        
        //============================================================
        // parameter로 pageMessage가 전송되었다면 Attribute로 셋팅한다.
        String pageMessage = request.getParameter("pageMessage");
        setPageMessage(request, pageMessage);
        //============================================================
        
        // Config Setting
        if (!configIsLoading)
        {
         // Web Context Path
            MwareConfig.setServerName(request.getServerName());
            // Web Context Path
            MwareConfig.setServerPort(request.getServerPort());

            // Web Context Path
            MwareConfig.setContextPath(request.getContextPath());
        }
        
        //===================================
        // 한번 설정 하였다면 다시 호출되자 않게 한다.
        configIsLoading = true;
        //===================================
        
        return auditMap;
    }
    
    /**
     * staruts action 수행 후 호출
     * @author  javaworker
     * @version $Id: BaseAction.java,v 1.2 2015/01/09 00:16:42 pochul2423 Exp $
     * @since   1.0
     *
     */
    protected void afterExecute()
    {}

    /**
     * @param mapping
     * @param form -
     *            ActionForm
     * @param request -
     *            HttpServletRequest
     * @param response -
     *            HttpServletResponse
     * @return ActionForward - forward
     * @throws Exception
     */
    protected abstract ActionForward run(ActionMapping mapping,
            ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception;

    public static Hashtable getLoginUsers()
    {
        return loginUsers;
    }

    public static void setLoginUsers(Hashtable loginUsers)
    {
        BaseAction.loginUsers = loginUsers;
    }
    
    /**
     * 수행후 PAGE 에 보여줄 Message 셋팅
     * @author  javaworker
     * @version $Id: BaseAction.java,v 1.2 2015/01/09 00:16:42 pochul2423 Exp $
     * @since   1.0
     * 
     * @param request
     * @param value
     */
    protected void setPageMessage(HttpServletRequest request, String pageMessage)
    {
        if (pageMessage == null || "".equals(pageMessage)) return;
        request.setAttribute("PAGE_MESSAGE", pageMessage);
    }
    
    
    /**
     * Jasper Report Common Call Method
     * @throws JRException 
     * @throws DRException 
     * @throws IOException 
     */
    public String viewReport(String jasperReportName, List resultList) throws JRException, DRException, IOException
    {
    	String baseUrl = getServlet().getServletContext().getRealPath("\\")+"common\\jasper\\";
    	JasperCompileManager.compileReportToFile(baseUrl+jasperReportName+".jrxml",baseUrl+jasperReportName+".jasper");
        
    	Map resultMap = new HashMap();
    	resultMap.put("reportData", resultList);
    	resultMap.put("reportName", baseUrl.replaceAll("\\\\", "/")+jasperReportName+".jasper");
    	
    	Gson gson = new Gson();
    	String jsonStr = gson.toJson(resultMap);
    	String destReportUrl = baseUrl + jasperReportName+".pdf";

 		InputStream iostream = new ByteArrayInputStream(jsonStr.getBytes(StandardCharsets.UTF_8));
 		JsonDataSource dataSource = new JsonDataSource(iostream);
 		
 		String jsaperReportUrl = baseUrl + "template\\masterReport.jrxml";
 		JasperDesign jasperDesign = JRXmlLoader.load(jsaperReportUrl);
        JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
        
        Map parameters = new HashMap();
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
//        JasperViewer.viewReport(jasperPrint, false);
        
//        JasperExportManager.exportReportToHtmlFile(jasperPrint,destReportUrl);
        JasperExportManager.exportReportToPdfFile(jasperPrint,destReportUrl);
        
        return jasperReportName+".pdf";

    }
    
    public String viewReport(String jasperReportName, String jsonStr, Map parameters) throws JRException, DRException, IOException
    {
    	return makeSingleReport(jasperReportName, jsonStr, parameters);
    }
    
    public String viewReport(String jasperReportName, String jsonStr) throws JRException, DRException, IOException
    {
    	Map parameters = new HashMap();
    	return makeSingleReport(jasperReportName, jsonStr, parameters);
    }
    
    public String makeSingleReport(String jasperReportName, String jsonStr, Map parameters) throws JRException, IOException
    {
    	String baseUrl = getServlet().getServletContext().getRealPath("\\")+"common\\jasper\\";
 		InputStream iostream = new ByteArrayInputStream(jsonStr.getBytes(StandardCharsets.UTF_8));
 		JsonDataSource dataSource = new JsonDataSource(iostream);
 		
 		String jsaperReportUrl = baseUrl + jasperReportName+".jrxml";
 		String destReportUrl = baseUrl + jasperReportName+".pdf";

 		JasperDesign jasperDesign = JRXmlLoader.load(jsaperReportUrl);
        JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
        
        JasperExportManager.exportReportToPdfFile(jasperPrint,destReportUrl);
        
        return jasperReportName+".pdf";
//        JasperViewer.viewReport(jasperPrint, false);

    }
    
    public String getImgPath(String image)
    {
    	String baseUrl = getServlet().getServletContext().getRealPath("\\")+"common/jasper/images/"+image;
    	return baseUrl.replaceAll("\\\\", "/");
    }

    public String setDecoBeanId(String initBeanId,HttpServletRequest request)
    {
    	List<Map> decoList = MwareConfig.getDecoMapList();
    	String compNo = getUser(request).getCompNo();
    	
    	for(Map decoMap : decoList)
    	{
    		if(initBeanId.equals(decoMap.get("BEAN_NO")) && compNo.equals(decoMap.get("COMP_NO")))
    		{
    			initBeanId = "null".equals(String.valueOf(decoMap.get("PACKAGE_NO")))?initBeanId:String.valueOf(decoMap.get("PACKAGE_NO"))+initBeanId;
    			break;
    		}
    	}
    	
    	logger.debug("Decorator Pattern Applied:"+initBeanId);
    	return initBeanId;
    }
}
