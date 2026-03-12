package dream.work.mng.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngErDetailDTO;
import dream.work.mng.dto.WorkMngErListDTO;
import dream.work.mng.form.WorkMngErDetailForm;
import dream.work.mng.service.WorkMngErDetailService;

/**
 * 지적사항
 * @author  kim21017
 * @version $Id: WorkMngErDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workMngErDetail" name="workMngErDetailForm"
 *                input="/dream/work/mng/workMngErDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngErDetail" path="/dream/work/mng/workMngErDetail.jsp"
 *                        redirect="false"
 */
public class WorkMngErDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int FIELD_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int FIELD_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int FIELD_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkMngErDetailForm workMngErDetailForm = (WorkMngErDetailForm) form;
        switch (workMngErDetailForm.getStrutsAction())
        {
            case WorkMngErDetailAction.FIELD_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, workMngErDetailForm);
                returnActionForward = mapping.findForward("workMngErDetail");
                break;
            case WorkMngErDetailAction.FIELD_DETAIL_UPDATE:
            	updateDetail(workMngErDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMngErDetailAction.FIELD_DETAIL_INPUT:
            	insertDetail(workMngErDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("workMngErDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: WorkMngErDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMngErDetailForm
     */
    private void findDetail(HttpServletRequest request, WorkMngErDetailForm workMngErDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	WorkMngErDetailService workMngErDetailService = (WorkMngErDetailService)getBean("workMngErDetailService");

    	//  공항Id 구함
    	WorkMngCommonDTO workMngCommonDTO = workMngErDetailForm.getWorkMngCommonDTO();
        // 지적사항id 구함
    	WorkMngErListDTO workMngErListDTO = workMngErDetailForm.getWorkMngErListDTO();
        
        // 조회된 상세 부분
        WorkMngErDetailDTO workMngErDetailDTO = workMngErDetailService.findDetail(workMngCommonDTO, workMngErListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        workMngErDetailForm.setWorkMngErDetailDTO(workMngErDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: WorkMngErDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngErDetailForm
     * @param request
     */
    private void updateDetail(WorkMngErDetailForm workMngErDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMngErDetailService workMngErDetailService = (WorkMngErDetailService) getBean("workMngErDetailService");
        
        WorkMngErDetailDTO workMngErDetailDTO = workMngErDetailForm.getWorkMngErDetailDTO();
        
        WorkMngCommonDTO workMngCommonDTO=workMngErDetailForm.getWorkMngCommonDTO();
        workMngErDetailDTO.setEnterBy(getUser(request).getUserId());
        workMngCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workMngErDetailService.updateDetail(workMngErDetailDTO,workMngCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: WorkMngErDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngErDetailForm
     * @param request
     */
    private void insertDetail(WorkMngErDetailForm workMngErDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMngErDetailService workMngErDetailService = (WorkMngErDetailService) getBean("workMngErDetailService");
        
        WorkMngErDetailDTO workMngErDetailDTO = workMngErDetailForm.getWorkMngErDetailDTO();
        
        WorkMngCommonDTO workMngCommonDTO=workMngErDetailForm.getWorkMngCommonDTO();
        workMngErDetailDTO.setEnterBy(getUser(request).getUserId());
        workMngCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workMngErDetailService.insertDetail(workMngErDetailDTO, workMngCommonDTO);
        
        setAjaxStatus(request);
    }
}