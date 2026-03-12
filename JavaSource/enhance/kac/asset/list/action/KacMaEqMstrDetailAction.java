package enhance.kac.asset.list.action;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrDetailDTO;
import dream.asset.list.service.MaEqMstrDetailService;
import enhance.kac.asset.list.form.KacMaEqMstrDetailForm;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.jasperreports.engine.JRException;

/**
 * 설비타입 공통 - 상세 action
 * 
 * @author hyosung
 * @version $Id: KacMaEqFreqDetailAction.java,v 1.2 2015/12/02 01:21:30 hyosung Exp $
 * @since 1.0
 * @struts:action path="/maEqFreqDetail" name="kacMaEqMstrDetailForm"
 *                input="/enhance/kac/asset/list/maEqFreqDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqBlockDetail" name="kacMaEqMstrDetailForm"
 *                input="/enhance/kac/asset/list/maEqBlockDetail.jsp" scope="request"
 *                validate="false"               
 */
public class KacMaEqMstrDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_DETAIL_INIT 	    = 1001;
    /** 저장 */
    public static final int EQ_MSTR_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int EQ_MSTR_DETAIL_UPDATE 		= 1003;
    /** Slide Image 조회 */
    public static final int EQ_MSTR_DETAIL_PHOTO        = 1004;
    /** 완료 */
    public static final int EQ_MSTR_DETAIL_COMPLETE     = 1005;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        KacMaEqMstrDetailForm kacMaEqMstrDetailForm = (KacMaEqMstrDetailForm) form;
        
        switch (kacMaEqMstrDetailForm.getStrutsAction())
        {
            case KacMaEqMstrDetailAction.EQ_MSTR_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, kacMaEqMstrDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case KacMaEqMstrDetailAction.EQ_MSTR_DETAIL_UPDATE:
            	updateDetail(kacMaEqMstrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case KacMaEqMstrDetailAction.EQ_MSTR_DETAIL_PHOTO:
                findSlideImage(kacMaEqMstrDetailForm, request, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacMaEqMstrDetailAction.EQ_MSTR_DETAIL_COMPLETE:
            	completeDetail(kacMaEqMstrDetailForm, request,response);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case KacMaEqMstrDetailAction.BASE_ACTION_REPORT:
            	findReport(request, kacMaEqMstrDetailForm);
                returnActionForward = mapping.findForward("pdfViewer");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findSlideImage(KacMaEqMstrDetailForm kacMaEqMstrDetailForm, HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        // Service 객체 생성
        MaEqMstrDetailService maEqMstrDetailService = (MaEqMstrDetailService)getBean("maEqMstrDetailService");

        // 조회된 상세 부분
        List list = maEqMstrDetailService.findSlideImage(kacMaEqMstrDetailForm.getMaEqMstrCommonDTO(), getUser(request).getCompNo());

        Gson gson = new Gson();
        
        String jsonString = gson.toJson(list);

        response.getWriter().print(jsonString);
    }
    
    private void completeDetail(KacMaEqMstrDetailForm kacMaEqMstrDetailForm, HttpServletRequest request, HttpServletResponse response) throws IOException
    {
    	// Service 객체 생성
    	MaEqMstrDetailService maEqMstrDetailService = (MaEqMstrDetailService)getBean("maEqMstrDetailService", request);
    	MaEqMstrDetailDTO maEqMstrDetailDTO = kacMaEqMstrDetailForm.getMaEqMstrDetailDTO();
    	MaEqMstrCommonDTO maEqMstrCommonDTO = kacMaEqMstrDetailForm.getMaEqMstrCommonDTO();
        maEqMstrDetailService.completeDetail(maEqMstrCommonDTO, maEqMstrDetailDTO, getUser(request));
        setAjaxStatus(request);
    }

    /**
     * 설비마스터 상세 조회
     * @author hyosung
     * @version $Id: MaEqMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 hyosung Exp $
     * @since   1.0
     * 
     * @param request
     * @param kacMaEqMstrDetailForm
     */
    private void findDetail(HttpServletRequest request, KacMaEqMstrDetailForm kacMaEqMstrDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaEqMstrDetailService maEqMstrDetailService = (MaEqMstrDetailService)getBean("maEqMstrDetailService",request);

    	// 조회된 상세 부분
        KacMaEqMstrDetailForm resultForm = (KacMaEqMstrDetailForm) maEqMstrDetailService.findDetail(kacMaEqMstrDetailForm, getUser(request));

        request.setAttribute("slideFileList", resultForm.getMaEqMstrDetailDTO().getSlideFileList());
        
        // 조회된 상세  셋팅한다.
        kacMaEqMstrDetailForm = resultForm;
    	
    	
    }
    
    /**
     * detail update
     * @author  hyosung
     * @version $Id: MaEqMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 hyosung Exp $
     * @since   1.0
     * 
     * @param kacMaEqMstrDetailForm
     * @param request
     */
    private void updateDetail(KacMaEqMstrDetailForm kacMaEqMstrDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqMstrDetailService maEqMstrDetailService = (MaEqMstrDetailService)getBean("maEqMstrDetailService",request);

    	//update
    	maEqMstrDetailService.updateDetail(kacMaEqMstrDetailForm, getUser(request));
        
        setAjaxStatus(request);
    }

    /**
     * Report 를 조회한다.
     * @param request
     * @param eqMstrListForm
     * @throws DRException 
     * @throws JRException 
     * @throws IOException 
     */
    private void findReport(HttpServletRequest request, KacMaEqMstrDetailForm kacMaEqMstrDetailForm) throws JRException, DRException, IOException
    {
    	MaEqMstrDetailService maEqMstrDetailService = (MaEqMstrDetailService) getBean("maEqMstrDetailService",request);
    	MaEqMstrDetailDTO maEqMstrDetailDTO = kacMaEqMstrDetailForm.getMaEqMstrDetailDTO();
        maEqMstrDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrDetailDTO.setUserLang(getUser(request).getLangId());
        maEqMstrDetailDTO.setCompNo(getUser(request).getCompNo());
        
        List reportList = maEqMstrDetailService.getReportView(maEqMstrDetailDTO,getUser(request));
        
//      dynamicJasperReport namicJasperReport = new dynamicJasperReport();
//      viewReport("maEqMstrDetail",reportList);
      
        Map map = (Map)reportList.get(0);
	    Gson gson = new Gson();
	    String strJson = gson.toJson(map);
	    String destFileName = viewReport("maEqMstrDetail",strJson);

        // 조회한 List 를 form에 셋팅한다.
        request.setAttribute(REPORT_NAME_ATTRIBUTE, destFileName);
//        request.setAttribute(REPORT_MAP_ATTRIBUTE, reportList);
    }
}