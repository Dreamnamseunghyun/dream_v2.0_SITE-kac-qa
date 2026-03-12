package enhance.kac.rcm.pmtask.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointCommonDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointDetailDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointListDTO;
import enhance.kac.rcm.pmtask.form.RcmPmtaskPointDetailForm;
import enhance.kac.rcm.pmtask.service.RcmPmtaskPointDetailService;

/**
 * RCM 예방업무적용 - 상세 action
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/rcmPmtaskPointDetail" name="rcmPmtaskPointDetailForm"
 *                input="/enhance/kac/rcm/pmtask/rcmPmtaskPointDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="rcmPmtaskPointDetail" path="/enhance/kac/rcm/pmtask/rcmPmtaskPointDetail.jsp"
 *                        redirect="false"
 */
public class RcmPmtaskPointDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int RCM_PMTASK_POINT_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int RCM_PMTASK_POINT_DETAIL_UPDATE 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        RcmPmtaskPointDetailForm rcmPmtaskPointDetailForm = (RcmPmtaskPointDetailForm) form;
        
        switch (rcmPmtaskPointDetailForm.getStrutsAction())
        {
            case RcmPmtaskPointDetailAction.RCM_PMTASK_POINT_DETAIL_INIT:
                this.findDetail(request, rcmPmtaskPointDetailForm);
                returnActionForward = mapping.findForward("rcmPmtaskPointDetail");
                break;
            case RcmPmtaskPointDetailAction.RCM_PMTASK_POINT_DETAIL_UPDATE:
            	updateDetail(rcmPmtaskPointDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("rcmPmtaskPointDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 표준항목 리스트 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param rcmPmtaskPointDetailForm
     */
    private void findDetail(HttpServletRequest request, RcmPmtaskPointDetailForm rcmPmtaskPointDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	RcmPmtaskPointDetailService rcmPmtaskPointDetailService = (RcmPmtaskPointDetailService)getBean("rcmPmtaskPointDetailService");

        // 넘겨진 표준항목번호 구함
    	RcmPmtaskPointListDTO rcmPmtaskPointListDTO = rcmPmtaskPointDetailForm.getRcmPmtaskPointListDTO();
        
        // 조회된 상세 부분
        RcmPmtaskPointDetailDTO rcmPmtaskPointDetailDTO = rcmPmtaskPointDetailService.findDetail(rcmPmtaskPointListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        rcmPmtaskPointDetailForm.setRcmPmtaskPointDetailDTO(rcmPmtaskPointDetailDTO);
    }
    
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param rcmPmtaskPointDetailForm
     * @param request
     */
    private void updateDetail(RcmPmtaskPointDetailForm rcmPmtaskPointDetailForm, HttpServletRequest request) throws Exception
    {
    	RcmPmtaskPointDetailService rcmPmtaskPointDetailService = (RcmPmtaskPointDetailService) getBean("rcmPmtaskPointDetailService");
        
        RcmPmtaskPointDetailDTO rcmPmtaskPointDetailDTO = rcmPmtaskPointDetailForm.getRcmPmtaskPointDetailDTO();
    	RcmPmtaskPointCommonDTO rcmPmtaskPointCommonDTO = rcmPmtaskPointDetailForm.getRcmPmtaskPointCommonDTO();
        
        rcmPmtaskPointDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        rcmPmtaskPointDetailService.updateDetail(rcmPmtaskPointDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

}