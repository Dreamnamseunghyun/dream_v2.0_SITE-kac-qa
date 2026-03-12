package dream.work.mng.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.dto.WorkMngFieldListDTO;
import dream.work.mng.form.WorkMngFieldDetailForm;
import dream.work.mng.service.WorkMngFieldDetailService;

/**
 * 현장
 * @author  kim21017
 * @version $Id: WorkMngFieldDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workMngFieldDetail" name="workMngFieldDetailForm"
 *                input="/dream/work/mng/workMngFieldDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngFieldDetail" path="/dream/work/mng/workMngFieldDetail.jsp"
 *                        redirect="false"
 */
public class WorkMngFieldDetailAction extends AuthAction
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
        WorkMngFieldDetailForm workMngFieldDetailForm = (WorkMngFieldDetailForm) form;
        switch (workMngFieldDetailForm.getStrutsAction())
        {
            case WorkMngFieldDetailAction.FIELD_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, workMngFieldDetailForm);
                returnActionForward = mapping.findForward("workMngFieldDetail");
                break;
            case WorkMngFieldDetailAction.FIELD_DETAIL_UPDATE:
            	updateDetail(workMngFieldDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMngFieldDetailAction.FIELD_DETAIL_INPUT:
            	insertDetail(workMngFieldDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("workMngFieldDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: WorkMngFieldDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMngFieldDetailForm
     */
    private void findDetail(HttpServletRequest request, WorkMngFieldDetailForm workMngFieldDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	WorkMngFieldDetailService workMngFieldDetailService = (WorkMngFieldDetailService)getBean("workMngFieldDetailService");
    	//공통ID
    	WorkMngCommonDTO workMngCommonDTO = workMngFieldDetailForm.getWorkMngCommonDTO();
        //현장Id
    	WorkMngFieldListDTO workMngFieldListDTO = workMngFieldDetailForm.getWorkMngFieldListDTO();
        // 조회된 상세 부분
        WorkMngFieldDetailDTO workMngFieldDetailDTO = workMngFieldDetailService.findDetail(workMngCommonDTO, workMngFieldListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        workMngFieldDetailForm.setWorkMngFieldDetailDTO(workMngFieldDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: WorkMngFieldDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngFieldDetailForm
     * @param request
     */
    private void updateDetail(WorkMngFieldDetailForm workMngFieldDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMngFieldDetailService workMngFieldDetailService = (WorkMngFieldDetailService) getBean("workMngFieldDetailService");
        
        WorkMngFieldDetailDTO workMngFieldDetailDTO = workMngFieldDetailForm.getWorkMngFieldDetailDTO();
        
        WorkMngCommonDTO workMngCommonDTO=workMngFieldDetailForm.getWorkMngCommonDTO();
        workMngFieldDetailDTO.setEnterBy(getUser(request).getUserId());
        workMngCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workMngFieldDetailService.updateDetail(workMngFieldDetailDTO,workMngCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: WorkMngFieldDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngFieldDetailForm
     * @param request
     */
    private void insertDetail(WorkMngFieldDetailForm workMngFieldDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMngFieldDetailService workMngFieldDetailService = (WorkMngFieldDetailService) getBean("workMngFieldDetailService");
        
        WorkMngFieldDetailDTO workMngFieldDetailDTO = workMngFieldDetailForm.getWorkMngFieldDetailDTO();
        
        WorkMngCommonDTO workMngCommonDTO=workMngFieldDetailForm.getWorkMngCommonDTO();
        workMngFieldDetailDTO.setEnterBy(getUser(request).getUserId());
        workMngCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workMngFieldDetailService.insertDetail(workMngFieldDetailDTO, workMngCommonDTO);
        
        setAjaxStatus(request);
    }
}