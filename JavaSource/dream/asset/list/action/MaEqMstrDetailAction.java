package dream.asset.list.action;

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
import dream.ass.asset.dto.AssAssetDetailDTO;
import dream.ass.asset.service.AssAssetDetailService;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrDetailDTO;
import dream.asset.list.form.MaEqMstrDetailForm;
import dream.asset.list.service.MaEqMstrDetailService;
import dream.main.board.service.BoardPopupDetailService;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.jasperreports.engine.JRException;

/**
 * 설비마스터 - 상세 action
 * 
 * @author kim2107
 * @version $Id: MaEqMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maEqMachMstrDetail" name="maEqMstrDetailForm"
 *                input="/dream/asset/list/maEqMachMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqMoldMstrDetail" name="maEqMstrDetailForm"
 *                input="/dr eam/asset/list/maEqMoldMstrDetail.jsp" scope="request"
 *                validate="false"               
 * @struts:action path="/maEqToolMstrDetail" name="maEqMstrDetailForm"
 *                input="/dream/asset/list/maEqToolMstrDetail.jsp" scope="request"
 *                validate="false"               
 * @struts:action path="/maEqBuildingMstrDetail" name="maEqMstrDetailForm"
 *                input="/dream/asset/list/maEqBuildingMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqVehicleMstrDetail" name="maEqMstrDetailForm"
 *                input="/dream/asset/list/maEqVehicleMstrDetail.jsp" scope="request"
 *                validate="false"  
 * @struts:action path="/maEqUtilityMstrDetail" name="maEqMstrDetailForm"
 *                input="/dream/asset/list/maEqUtilityMstrDetail.jsp" scope="request"
 *                validate="false"  
 * @struts:action path="/maEqPartMstrDetail" name="maEqMstrDetailForm"
 *                input="/dream/asset/list/maEqPartMstrDetail.jsp" scope="request"
 *                validate="false"                                            
 * @struts:action path="/maEqMstrDetail" name="maEqMstrDetailForm"
 *                input="/dream/asset/list/maEqMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqAsMstrDetail" name="maEqMstrDetailForm"
 *                input="/dream/asset/list/maEqAsMstrDetail.jsp" scope="request"
 *                validate="false"                                              
 * @struts:action path="/maEqItMstrDetail" name="maEqMstrDetailForm"
 *                input="/dream/asset/list/maEqItMstrDetail.jsp" scope="request"
 *                validate="false"                  
 * @struts.action-forward name="maEqMstrDetail" path="/dream/asset/list/maEqMstrDetail.jsp"
 *                        redirect="false"
 */
public class MaEqMstrDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_DETAIL_INIT 	    = 1001;
    /** 저장 */
    public static final int EQ_MSTR_DETAIL_INPUT 		= 5000;
    /** 수정 */
    public static final int EQ_MSTR_DETAIL_UPDATE 		= 6000;
    /** Slide Image 조회 */
    public static final int EQ_MSTR_DETAIL_PHOTO        = 8004;
    /** 완료 */
    public static final int EQ_MSTR_DETAIL_COMPLETE     = 6001;
    /** TAB 상태변화 시, Detail페이지 리로드 */
    public static final int EQ_MSTR_TOT_PRICE_UPDATE    = 1006;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqMstrDetailForm maEqMstrDetailForm = (MaEqMstrDetailForm) form;
        
//        super.updateAudit(maEqMstrDetailForm.getMaEqMstrDetailDTO().getAuditKey()==""?maEqMstrDetailForm.getMaEqMstrCommonDTO().getAuditKey():maEqMstrDetailForm.getMaEqMstrDetailDTO().getAuditKey(), (Map)request.getAttribute("auditMap"), getUser(request));
        
        switch (maEqMstrDetailForm.getStrutsAction())
        {
            case MaEqMstrDetailAction.EQ_MSTR_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maEqMstrDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case MaEqMstrDetailAction.EQ_MSTR_DETAIL_INPUT:
            	insertDetail(maEqMstrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqMstrDetailAction.EQ_MSTR_DETAIL_UPDATE:
            	updateDetail(maEqMstrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqMstrDetailAction.EQ_MSTR_DETAIL_PHOTO:
                findSlideImage(maEqMstrDetailForm, request, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqMstrDetailAction.EQ_MSTR_DETAIL_COMPLETE:
            	completeDetail(maEqMstrDetailForm, request,response);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqMstrDetailAction.EQ_MSTR_TOT_PRICE_UPDATE:
            	reloadDetail(request, maEqMstrDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaEqMstrDetailAction.BASE_ACTION_REPORT:
            	findReport(request, maEqMstrDetailForm);
                returnActionForward = mapping.findForward("pdfViewer");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findSlideImage(MaEqMstrDetailForm maEqMstrDetailForm, HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        // Service 객체 생성
        MaEqMstrDetailService maEqMstrDetailService = (MaEqMstrDetailService)getBean("maEqMstrDetailService");

        // 조회된 상세 부분
        List list = maEqMstrDetailService.findSlideImage(maEqMstrDetailForm.getMaEqMstrCommonDTO(), getUser(request).getCompNo());

        Gson gson = new Gson();
        
        String jsonString = gson.toJson(list);

        response.getWriter().print(jsonString);
    }
    
    private void completeDetail(MaEqMstrDetailForm maEqMstrDetailForm, HttpServletRequest request, HttpServletResponse response) throws IOException
    {
    	// Service 객체 생성
    	MaEqMstrDetailService maEqMstrDetailService = (MaEqMstrDetailService)getBean("maEqMstrDetailService");
    	MaEqMstrDetailDTO maEqMstrDetailDTO = maEqMstrDetailForm.getMaEqMstrDetailDTO();
    	MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrDetailForm.getMaEqMstrCommonDTO();
        maEqMstrDetailService.completeDetail(maEqMstrCommonDTO, maEqMstrDetailDTO, getUser(request));
        setAjaxStatus(request);
    }

    /**
     * 설비마스터 상세 조회
     * @author kim2107
     * @version $Id: MaEqMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMstrDetailForm
     */
    private void findDetail(HttpServletRequest request, MaEqMstrDetailForm maEqMstrDetailForm)throws Exception 
    {   
    	// Service 객체 생성
    	MaEqMstrDetailService maEqMstrDetailService = (MaEqMstrDetailService)getBean("maEqMstrDetailService");

        // 조회된 상세 부분
    	MaEqMstrDetailForm resultForm = maEqMstrDetailService.findDetail(maEqMstrDetailForm, getUser(request));

        request.setAttribute("slideFileList", resultForm.getMaEqMstrDetailDTO().getSlideFileList());
        // 조회된 상세  셋팅한다.
        
        maEqMstrDetailForm = resultForm;
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaEqMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailForm
     * @param request
     */
    private void insertDetail(MaEqMstrDetailForm maEqMstrDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqMstrDetailService maEqMstrDetailService = (MaEqMstrDetailService) getBean("maEqMstrDetailService");
        
        maEqMstrDetailService.insertDetail(maEqMstrDetailForm,getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaEqMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailForm
     * @param request
     */
    private void updateDetail(MaEqMstrDetailForm maEqMstrDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqMstrDetailService maEqMstrDetailService = (MaEqMstrDetailService) getBean("maEqMstrDetailService");
        
        maEqMstrDetailService.updateDetail(maEqMstrDetailForm,getUser(request));
        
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
    private void findReport(HttpServletRequest request, MaEqMstrDetailForm maEqMstrDetailForm) throws JRException, DRException, IOException
    {
    	MaEqMstrDetailService maEqMstrDetailService = (MaEqMstrDetailService) getBean("maEqMstrDetailService");
    	MaEqMstrDetailDTO maEqMstrDetailDTO = maEqMstrDetailForm.getMaEqMstrDetailDTO();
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
    
    
    /**
     * reload
     */
    private void reloadDetail(HttpServletRequest request, MaEqMstrDetailForm maEqMstrDetailForm) throws Exception
    {
    	MaEqMstrDetailService maEqMstrDetailService = (MaEqMstrDetailService) getBean("maEqMstrDetailService");
    	MaEqMstrDetailDTO maEqMstrDetailDTO = maEqMstrDetailForm.getMaEqMstrDetailDTO();
    	MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrDetailForm.getMaEqMstrCommonDTO();
    	
    	String totPriceView = maEqMstrDetailService.reloadDetail(maEqMstrCommonDTO, getUser(request));

    	setAjaxDesc(request, totPriceView);
        
    }
}