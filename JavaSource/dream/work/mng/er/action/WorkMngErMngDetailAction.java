package dream.work.mng.er.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.dto.WorkMngErDetailDTO;
import dream.work.mng.er.dto.WorkMngErMngCommonDTO;
import dream.work.mng.er.form.WorkMngErMngDetailForm;
import dream.work.mng.er.service.WorkMngErMngDetailService;

/**
 * 지적사항
 * @author  kim21017
 * @version $Id: WorkMngErMngDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workMngErMngDetail" name="workMngErMngDetailForm"
 *                input="/dream/work/mng/er/workMngErMngDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngErMngDetail" path="/dream/work/mng/er/workMngErMngDetail.jsp"
 *                        redirect="false"
 */
public class WorkMngErMngDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int FIELD_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int FIELD_DETAIL_UPDATE 	= 1002;
 
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkMngErMngDetailForm workMngErMngDetailForm = (WorkMngErMngDetailForm) form;
        switch (workMngErMngDetailForm.getStrutsAction())
        {
            case WorkMngErMngDetailAction.FIELD_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, workMngErMngDetailForm);
                returnActionForward = mapping.findForward("workMngErMngDetail");
                break;
            case WorkMngErMngDetailAction.FIELD_DETAIL_UPDATE:
            	updateDetail(workMngErMngDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("workMngErMngDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: WorkMngErMngDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMngErMngDetailForm
     */
    private void findDetail(HttpServletRequest request, WorkMngErMngDetailForm workMngErMngDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	WorkMngErMngDetailService workMngErMngDetailService = (WorkMngErMngDetailService)getBean("workMngErMngDetailService");
    	//  공항Id 구함
    	WorkMngErMngCommonDTO workMngErMngCommonDTO = workMngErMngDetailForm.getWorkMngErMngCommonDTO();
        // 조회된 상세 부분
        WorkMngErDetailDTO workMngErDetailDTO = workMngErMngDetailService.findDetail(workMngErMngCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        workMngErMngDetailForm.setWorkMngErDetailDTO(workMngErDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: WorkMngErMngDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngErMngDetailForm
     * @param request
     */
    private void updateDetail(WorkMngErMngDetailForm workMngErMngDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMngErMngDetailService workMngErMngDetailService = (WorkMngErMngDetailService) getBean("workMngErMngDetailService");
        
    	WorkMngErDetailDTO workMngErDetailDTO = workMngErMngDetailForm.getWorkMngErDetailDTO();
        workMngErDetailDTO.setCompNo(getUser(request).getCompNo());
        workMngErMngDetailService.updateDetail(workMngErDetailDTO);
        setAjaxStatus(request);
    }
}