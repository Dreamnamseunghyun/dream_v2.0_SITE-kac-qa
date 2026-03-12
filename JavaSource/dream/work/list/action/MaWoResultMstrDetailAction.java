package dream.work.list.action;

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
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultMstrDetailDTO;
import dream.work.list.dto.MaWoResultPmCalDTO;
import dream.work.list.form.MaWoResultMstrDetailForm;
import dream.work.list.service.MaWoResultMstrDetailService;
import enhance.ottogi.mawo.woresult.dto.MaWoResultFailDetailDTO;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.jasperreports.engine.JRException;

/**
 * 작업결과 - 상세 action
 * 
 * @author kim2107
 * @version $Id: MaWoResultMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maWoResultMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/maWoResultMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultMonthMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/month/maWoResultMonthMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmInsMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/pmi/maWoResultPmInsMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmRprMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/pmw/maWoResultPmRprMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmRplMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/pmw/maWoResultPmRplMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmCalEtcMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/pmc/maWoResultPmCalEtcMstrDetail.jsp" scope="request"
 *                validate="false"                
 * @struts:action path="/maWoResultPmClnMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/pmw/maWoResultPmClnMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmOilMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/pmw/maWoResultPmOilMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultBmRprMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/bm/maWoResultBmRprMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultBmRplMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/bm/maWoResultBmRplMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultBmOilMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/bm/maWoResultBmOilMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultCmRprMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/cm/maWoResultCmRprMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultCmRplMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/cm/maWoResultCmRplMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultTrEleMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/maWoResultTrEleMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmGmMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/pmw/maWoResultPmGmMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultBmBaseMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/bm/maWoResultBmBaseMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmGnlMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/pmc/maWoResultPmGnlMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmSclMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/pmc/maWoResultPmSclMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmPrsMstrDetail" name="maWoResultMstrDetailForm"
 *                input="/dream/work/list/pmc/maWoResultPmPrsMstrDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoResultMstrDetail" path=/dream/work/list/maWoResultMstrDetail.jsp"
 *                        redirect="false"
 */
public class MaWoResultMstrDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WO_RESULT_DETAIL_INIT 			= 1001;
    /** 저장 */
    public static final int WO_RESULT_DETAIL_INPUT 			= 1002;
    /** 수정 */
    public static final int WO_RESULT_DETAIL_UPDATE 		= 1003;
    /** 완료 */
    public static final int WO_RESULT_DETAIL_COMPLETE 		= 1004;
    /** 점검데이터 생성 */
    public static final int CREATE_POINT_DATA				= 1005;
    /** 점검항목 검사 */
    public static final int WO_RESULT_DETAIL_CHECKPOINT		= 1006;
    /** 교정작업(일반) report */
    public static final int WO_RESULT_PM_GNL_DETAIL_REPORT = 1007;
    /** 교정작업(압력계) report */
    public static final int WO_RESULT_PM_PRS_DETAIL_REPORT = 1008;
    /** 교정작업(저울) report */
    public static final int WO_RESULT_PM_SCL_DETAIL_REPORT = 1009;
    
    public static final int WO_RESULT_SERIAL_COUNT 		   = 1010;
    /** 상태변화 */
    public static final int WO_RESULT_STATUS_UPDATE		   = 1011;
    /** 재활용자재 사용수량=count체크 */
    public static final int WO_REC_CHECK_COUNT 			   = 1012;
    /** 완료취소 */
    public static final int WO_RESULT_DETAIL_CANCEL    	  	= 1013;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoResultMstrDetailForm maWoResultMstrDetailForm = (MaWoResultMstrDetailForm) form;
        String strutsAction = request.getParameter("strutsAction");
        if(strutsAction!="") maWoResultMstrDetailForm.setStrutsAction(Integer.parseInt(strutsAction));
        
        switch (maWoResultMstrDetailForm.getStrutsAction())
        {
            case MaWoResultMstrDetailAction.WO_RESULT_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maWoResultMstrDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case MaWoResultMstrDetailAction.WO_RESULT_SERIAL_COUNT:
                findSerialCount(request, maWoResultMstrDetailForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoResultMstrDetailAction.WO_RESULT_DETAIL_INPUT:
            	insertDetail(maWoResultMstrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoResultMstrDetailAction.WO_RESULT_DETAIL_UPDATE:
            	updateDetail(maWoResultMstrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoResultMstrDetailAction.WO_RESULT_DETAIL_COMPLETE:
            	completeDetail(maWoResultMstrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoResultMstrDetailAction.WO_RESULT_DETAIL_CANCEL:
                cancelComplete(maWoResultMstrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaWoResultMstrDetailAction.CREATE_POINT_DATA:
            	createPoint(maWoResultMstrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoResultMstrDetailAction.WO_RESULT_DETAIL_CHECKPOINT:
            	checkPoint(maWoResultMstrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoResultMstrDetailAction.BASE_ACTION_REPORT:
            	findReport(request, maWoResultMstrDetailForm);
                returnActionForward = mapping.findForward("pdfViewer");
                break;
            case MaWoResultMstrDetailAction.WO_RESULT_PM_GNL_DETAIL_REPORT:
                findPmGnlReport(request, maWoResultMstrDetailForm);
                returnActionForward = mapping.findForward("pdfViewer");
                break;
            case MaWoResultMstrDetailAction.WO_RESULT_PM_PRS_DETAIL_REPORT:
                findPmPrsReport(request, maWoResultMstrDetailForm);
                returnActionForward = mapping.findForward("pdfViewer");
                break;
            case MaWoResultMstrDetailAction.WO_RESULT_PM_SCL_DETAIL_REPORT:
                findPmSclReport(request, maWoResultMstrDetailForm);
                returnActionForward = mapping.findForward("pdfViewer");
                break;
            case MaWoResultMstrDetailAction.WO_RESULT_STATUS_UPDATE:
            	updateStatus(maWoResultMstrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoResultMstrDetailAction.WO_REC_CHECK_COUNT:
            	recCount(maWoResultMstrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void recCount(MaWoResultMstrDetailForm maWoResultMstrDetailForm, HttpServletRequest request) {
    	MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService) getBean("maWoResultMstrDetailService");
        
        MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
        maWoResultMstrDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoResultMstrDetailDTO.setCompNo(getUser(request).getCompNo());
        int recCount=maWoResultMstrDetailService.recCount(maWoResultMstrDetailDTO);
        
        setAjaxDesc(request, recCount);
	}
    
    private void updateStatus(MaWoResultMstrDetailForm maWoResultMstrDetailForm, HttpServletRequest request) {
    	MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService) getBean("maWoResultMstrDetailService");
        
        MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
        maWoResultMstrDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoResultMstrDetailDTO.setCompNo(getUser(request).getCompNo());

        maWoResultMstrDetailService.updateStatus(maWoResultMstrDetailDTO);
        
        setAjaxStatus(request);
	}

	private void findSerialCount(HttpServletRequest request, MaWoResultMstrDetailForm maWoResultMstrDetailForm,HttpServletResponse response) throws IOException 
    {
    	MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService)getBean("maWoResultMstrDetailService");

    	MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
    	maWoResultMstrDetailDTO.setCompNo(getUser(request).getCompNo());
    	maWoResultMstrDetailDTO.setUserLang(getUser(request).getLangId());
        // 조회된 상세 부분
        int resultStatus = maWoResultMstrDetailService.findSerialCount(maWoResultMstrDetailDTO);

        response.getWriter().print(resultStatus+"");
	}

	/**
     * 작업결과 상세 조회
     * @author kim2107
     * @version $Id: MaWoResultMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoResultMstrDetailForm
     */
    private void findDetail(HttpServletRequest request, MaWoResultMstrDetailForm maWoResultMstrDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService)getBean("maWoResultMstrDetailService");

    	MaWoResultMstrCommonDTO maWoResultMstrCommonDTO = maWoResultMstrDetailForm.getMaWoResultMstrCommonDTO();
    	maWoResultMstrCommonDTO.setCompNo(getUser(request).getCompNo());
    	maWoResultMstrCommonDTO.setUserLang(getUser(request).getLangId());
        // 조회된 상세 부분
        MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailService.findDetail(maWoResultMstrCommonDTO);
        if("BM".equals(maWoResultMstrCommonDTO.getSelectedWoType())&&maWoResultMstrCommonDTO.getSelectedWoType()!=null){
        	// 조회된 상세 부분
        	MaWoResultFailDetailDTO maWoResultFailDetailDTO = maWoResultMstrDetailService.findFailDetail(maWoResultMstrCommonDTO);
        	maWoResultMstrDetailForm.setMaWoResultFailDetailDTO(maWoResultFailDetailDTO);
        } else if("PMC".equals(maWoResultMstrCommonDTO.getSelectedWoType())&&maWoResultMstrCommonDTO.getSelectedWoType()!=null){
        	// 조회된 상세 부분
        	MaWoResultPmCalDTO maWoResultPmCalDTO = maWoResultMstrDetailService.findCalDetail(maWoResultMstrCommonDTO);
        	maWoResultMstrDetailForm.setMaWoResultPmCalDTO(maWoResultPmCalDTO);
        }
        // 조회된 상세  셋팅한다.
        maWoResultMstrDetailForm.setMaWoResultMstrDetailDTO(maWoResultMstrDetailDTO);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaWoResultMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailForm
     * @param request
     */
    private void insertDetail(MaWoResultMstrDetailForm maWoResultMstrDetailForm, HttpServletRequest request) throws Exception
    {
        MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService) getBean("maWoResultMstrDetailService");
        
        MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
        MaWoResultFailDetailDTO maWoResultFailDetailDTO = maWoResultMstrDetailForm.getMaWoResultFailDetailDTO();
        MaWoResultPmCalDTO maWoResultPmCalDTO = maWoResultMstrDetailForm.getMaWoResultPmCalDTO();
        MaWoResultMstrCommonDTO maWoResultMstrCommonDTO = maWoResultMstrDetailForm.getMaWoResultMstrCommonDTO();
    	maWoResultMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maWoResultMstrDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoResultMstrDetailDTO.setCompNo(getUser(request).getCompNo());
        if("BM".equals(maWoResultMstrCommonDTO.getSelectedWoType())&&maWoResultMstrCommonDTO.getSelectedWoType()!=null){
        	maWoResultMstrDetailService.updateFailDetail(maWoResultMstrCommonDTO, maWoResultFailDetailDTO);
        } else if("PMC".equals(maWoResultMstrCommonDTO.getSelectedWoType())&&maWoResultMstrCommonDTO.getSelectedWoType()!=null){
        	maWoResultMstrDetailService.updateCalDetail(maWoResultMstrCommonDTO, maWoResultPmCalDTO);
        }
        
        maWoResultMstrDetailService.insertDetail(maWoResultMstrDetailDTO, maWoResultMstrCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaWoResultMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailForm
     * @param request
     */
    private void updateDetail(MaWoResultMstrDetailForm maWoResultMstrDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService) getBean("maWoResultMstrDetailService");
        
        MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
        MaWoResultFailDetailDTO maWoResultFailDetailDTO = maWoResultMstrDetailForm.getMaWoResultFailDetailDTO();
        MaWoResultPmCalDTO maWoResultPmCalDTO = maWoResultMstrDetailForm.getMaWoResultPmCalDTO();
        MaWoResultMstrCommonDTO maWoResultMstrCommonDTO = maWoResultMstrDetailForm.getMaWoResultMstrCommonDTO();
    	maWoResultMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maWoResultMstrDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoResultMstrDetailDTO.setCompNo(getUser(request).getCompNo());
        if("BM".equals(maWoResultMstrCommonDTO.getSelectedWoType())&&maWoResultMstrCommonDTO.getSelectedWoType()!=null){
        	maWoResultMstrDetailService.updateFailDetail(maWoResultMstrCommonDTO, maWoResultFailDetailDTO);
        } else if("PMC".equals(maWoResultMstrCommonDTO.getSelectedWoType())&&maWoResultMstrCommonDTO.getSelectedWoType()!=null){
        	maWoResultMstrDetailService.updateCalDetail(maWoResultMstrCommonDTO, maWoResultPmCalDTO);
        }
        
        maWoResultMstrDetailService.updateDetail(maWoResultMstrDetailDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * detail complete
     * @author  kim21017
     * @version $Id: MaWoResultMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailForm
     * @param request
     */
    private void completeDetail(MaWoResultMstrDetailForm maWoResultMstrDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService) getBean("maWoResultMstrDetailService");
        
        MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
        MaWoResultPmCalDTO maWoResultPmCalDTO = maWoResultMstrDetailForm.getMaWoResultPmCalDTO();
        
        maWoResultMstrDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoResultMstrDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maWoResultMstrDetailService.completeDetail(maWoResultMstrDetailDTO, maWoResultPmCalDTO);
        
        setAjaxStatus(request);
    }
    private void checkPoint(MaWoResultMstrDetailForm maWoResultMstrDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService) getBean("maWoResultMstrDetailService");
    	
    	MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
    	
    	String isValid = maWoResultMstrDetailService.checkPoint(maWoResultMstrDetailDTO,getUser(request));
    	
    	setAjaxDesc(request, isValid);
    }
    /**
     * create point data
     * @author  kim21017
     * @version $Id: MaWoResultMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailForm
     * @param request
     */
    private void createPoint(MaWoResultMstrDetailForm maWoResultMstrDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService) getBean("maWoResultMstrDetailService");
        
        MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
        
        maWoResultMstrDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoResultMstrDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maWoResultMstrDetailService.createPoint(maWoResultMstrDetailDTO);
        
        setAjaxStatus(request);
    }

    /**
     * Report 를 조회한다.
     * @param request
     * @param maWoResultMstrDetailForm
     * @param response 
     * @throws DRException 
     * @throws JRException 
     * @throws IOException 
     */
    private void findReport(HttpServletRequest request, MaWoResultMstrDetailForm maWoResultMstrDetailForm) throws JRException, DRException, IOException
    {
    	MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService) getBean("maWoResultMstrDetailService");
    	MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
        maWoResultMstrDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoResultMstrDetailDTO.setCompNo(getUser(request).getCompNo());
        maWoResultMstrDetailDTO.setUserLang(getUser(request).getLangId());
        
        List reportList = maWoResultMstrDetailService.getReportView(maWoResultMstrDetailDTO);
        
        Map map = (Map)reportList.get(0);
        Gson gson = new Gson();
        String strJson = gson.toJson(map);
        String destFileName = viewReport("maWoResultMstrList",strJson);

        // 조회한 List 를 form에 셋팅한다.
        request.setAttribute(REPORT_NAME_ATTRIBUTE, destFileName);
//        request.setAttribute(REPORT_MAP_ATTRIBUTE, reportList);
    }
    
    /**
     * 교정 Report 를 조회한다.
     * @param request
     * @param maWoResultMstrDetailForm
     * @param response 
     * @throws DRException 
     * @throws JRException 
     * @throws IOException 
     */
    private void findPmGnlReport(HttpServletRequest request, MaWoResultMstrDetailForm maWoResultMstrDetailForm) throws JRException, DRException, IOException
    {
        MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService) getBean("maWoResultMstrDetailService");
        MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
        maWoResultMstrDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoResultMstrDetailDTO.setCompNo(getUser(request).getCompNo());
        maWoResultMstrDetailDTO.setUserLang(getUser(request).getLangId());
        
        List reportList = maWoResultMstrDetailService.getPmGnlReportView(maWoResultMstrDetailDTO);
        
        Map map = (Map)reportList.get(0);
        Gson gson = new Gson();
        String strJson = gson.toJson(map);
        String destFileName = viewReport("maWoResultPmGnlMstrDetail",strJson);

        // 조회한 List 를 form에 셋팅한다.
        request.setAttribute(REPORT_NAME_ATTRIBUTE, destFileName);
//        request.setAttribute(REPORT_MAP_ATTRIBUTE, reportList);
    }
    
    /**
     * 교정 Report(압력계) 를 조회한다.
     * @param request
     * @param maWoResultMstrDetailForm
     * @param response 
     * @throws DRException 
     * @throws JRException 
     * @throws IOException 
     */
    private void findPmPrsReport(HttpServletRequest request, MaWoResultMstrDetailForm maWoResultMstrDetailForm) throws JRException, DRException, IOException
    {
        MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService) getBean("maWoResultMstrDetailService");
        MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
        maWoResultMstrDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoResultMstrDetailDTO.setCompNo(getUser(request).getCompNo());
        maWoResultMstrDetailDTO.setUserLang(getUser(request).getLangId());
        
        List reportList = maWoResultMstrDetailService.getPmPrsReportView(maWoResultMstrDetailDTO);
        
        Map map = (Map)reportList.get(0);
        Gson gson = new Gson();
        String strJson = gson.toJson(map);
        String destFileName = viewReport("maWoResultPmGnlMstrDetail",strJson);

        // 조회한 List 를 form에 셋팅한다.
        request.setAttribute(REPORT_NAME_ATTRIBUTE, destFileName);
//        request.setAttribute(REPORT_MAP_ATTRIBUTE, reportList);
    }
    
    /**
     * 교정 Report(저울) 를 조회한다.
     * @param request
     * @param maWoResultMstrDetailForm
     * @param response 
     * @throws DRException 
     * @throws JRException 
     * @throws IOException 
     */
    private void findPmSclReport(HttpServletRequest request, MaWoResultMstrDetailForm maWoResultMstrDetailForm) throws JRException, DRException, IOException
    {
        MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService) getBean("maWoResultMstrDetailService");
        MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
        maWoResultMstrDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoResultMstrDetailDTO.setCompNo(getUser(request).getCompNo());
        maWoResultMstrDetailDTO.setUserLang(getUser(request).getLangId());
        
        List reportList = maWoResultMstrDetailService.getPmSclReportView(maWoResultMstrDetailDTO);
        
        Map map = (Map)reportList.get(0);
        Gson gson = new Gson();
        String strJson = gson.toJson(map);
        String destFileName = viewReport("maWoResultPmSclMstrDetail",strJson);

        // 조회한 List 를 form에 셋팅한다.
        request.setAttribute(REPORT_NAME_ATTRIBUTE, destFileName);
//        request.setAttribute(REPORT_MAP_ATTRIBUTE, reportList);
    }
    
    private void cancelComplete(MaWoResultMstrDetailForm maWoResultMstrDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoResultMstrDetailService maWoResultMstrDetailService = (MaWoResultMstrDetailService) getBean("maWoResultMstrDetailService");
        
    	MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailForm.getMaWoResultMstrDetailDTO();
        
    	maWoResultMstrDetailDTO.setEnterBy(getUser(request).getUserId());
    	maWoResultMstrDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maWoResultMstrDetailService.cancelCompleteDetail(maWoResultMstrDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}