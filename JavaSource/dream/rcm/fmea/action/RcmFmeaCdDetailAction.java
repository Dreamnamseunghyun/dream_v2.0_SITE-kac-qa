package dream.rcm.fmea.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdDetailDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;
import dream.rcm.fmea.form.RcmFmeaCdDetailForm;
import dream.rcm.fmea.service.RcmFmeaCdDetailService;

/**
 * 상세
 * @author  kim21017
 * @version $Id: RcmFmeaCdDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/rcmFmeaCdDetail" name="rcmFmeaCdDetailForm"
 *                input="/dream/rcm/fmea/rcmFmeaCdDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/rcmPmtaskCdDetail" name="rcmFmeaCdDetailForm"
 *                input="/dream/rcm/pmtask/rcmPmtaskCdDetail.jsp" scope="request"
 *                validate="false"
 */
public class RcmFmeaCdDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int RCM_FMEA_CD_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int RCM_FMEA_CD_DETAIL_UPDATE 		= 1002;
    /** 입력 */
    public static final int RCM_FMEA_CD_DETAIL_INPUT 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        RcmFmeaCdDetailForm rcmFmeaCdDetailForm = (RcmFmeaCdDetailForm) form;
        switch (rcmFmeaCdDetailForm.getStrutsAction())
        {
            case RcmFmeaCdDetailAction.RCM_FMEA_CD_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, rcmFmeaCdDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case RcmFmeaCdDetailAction.RCM_FMEA_CD_DETAIL_UPDATE:
            	updateDetail(rcmFmeaCdDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case RcmFmeaCdDetailAction.RCM_FMEA_CD_DETAIL_INPUT:
            	insertDetail(rcmFmeaCdDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
	/**
     * 답변 - 상세 조회
     * @author kim2107
     * @version $Id: RcmFmeaCdDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param rcmFmeaCdDetailForm
     */
    private void findDetail(HttpServletRequest request, RcmFmeaCdDetailForm rcmFmeaCdDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	RcmFmeaCdDetailService rcmFmeaCdDetailService = (RcmFmeaCdDetailService)getBean("rcmFmeaCdDetailService");
    	RcmFmeaCommonDTO rcmFmeaCommonDTO = rcmFmeaCdDetailForm.getRcmFmeaCommonDTO();
    	RcmFmeaCdListDTO rcmFmeaCdListDTO = rcmFmeaCdDetailForm.getRcmFmeaCdListDTO();
    	rcmFmeaCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO = rcmFmeaCdDetailService.findDetail(rcmFmeaCdListDTO,rcmFmeaCommonDTO);
        
        // 조회된 상세  셋팅한다.
        rcmFmeaCdDetailForm.setRcmFmeaCdDetailDTO(rcmFmeaCdDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: RcmFmeaCdDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdDetailForm
     * @param request
     */
    private void updateDetail(RcmFmeaCdDetailForm rcmFmeaCdDetailForm, HttpServletRequest request) throws Exception
    {
    	RcmFmeaCdDetailService rcmFmeaCdDetailService = (RcmFmeaCdDetailService) getBean("rcmFmeaCdDetailService");
        
        RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO = rcmFmeaCdDetailForm.getRcmFmeaCdDetailDTO();
        RcmFmeaCommonDTO rcmFmeaCommonDTO = rcmFmeaCdDetailForm.getRcmFmeaCommonDTO();
    	rcmFmeaCommonDTO.setCompNo(getUser(request).getCompNo());
        
        rcmFmeaCdDetailService.updateDetail(rcmFmeaCdDetailDTO,rcmFmeaCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: RcmFmeaCdDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdDetailForm
     * @param request
     */
    private void insertDetail(RcmFmeaCdDetailForm rcmFmeaCdDetailForm, HttpServletRequest request) throws Exception
    {
    	RcmFmeaCdDetailService rcmFmeaCdDetailService = (RcmFmeaCdDetailService) getBean("rcmFmeaCdDetailService");
        
        RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO = rcmFmeaCdDetailForm.getRcmFmeaCdDetailDTO();
        
        RcmFmeaCommonDTO rcmFmeaCommonDTO = rcmFmeaCdDetailForm.getRcmFmeaCommonDTO();
    	rcmFmeaCommonDTO.setCompNo(getUser(request).getCompNo());
        
        rcmFmeaCdDetailService.insertDetail(rcmFmeaCdDetailDTO, rcmFmeaCommonDTO);
        
        setAjaxStatus(request);
    }
}