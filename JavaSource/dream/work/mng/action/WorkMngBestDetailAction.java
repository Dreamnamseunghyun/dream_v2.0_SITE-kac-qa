package dream.work.mng.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.dto.WorkMngBestDetailDTO;
import dream.work.mng.dto.WorkMngBestListDTO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.form.WorkMngBestDetailForm;
import dream.work.mng.service.WorkMngBestDetailService;

/**
 * 수범사례
 * @author  kim21017
 * @version $Id: WorkMngBestDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workMngBestDetail" name="workMngBestDetailForm"
 *                input="/dream/work/mng/workMngBestDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngBestDetail" path="/dream/work/mng/workMngBestDetail.jsp"
 *                        redirect="false"
 */
public class WorkMngBestDetailAction extends AuthAction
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
        WorkMngBestDetailForm workMngBestDetailForm = (WorkMngBestDetailForm) form;
        switch (workMngBestDetailForm.getStrutsAction())
        {
            case WorkMngBestDetailAction.FIELD_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, workMngBestDetailForm);
                returnActionForward = mapping.findForward("workMngBestDetail");
                break;
            case WorkMngBestDetailAction.FIELD_DETAIL_UPDATE:
            	updateDetail(workMngBestDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMngBestDetailAction.FIELD_DETAIL_INPUT:
            	insertDetail(workMngBestDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("workMngBestDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: WorkMngBestDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMngBestDetailForm
     */
    private void findDetail(HttpServletRequest request, WorkMngBestDetailForm workMngBestDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	WorkMngBestDetailService workMngBestDetailService = (WorkMngBestDetailService)getBean("workMngBestDetailService");

    	//  공항Id 구함
    	WorkMngCommonDTO workMngCommonDTO = workMngBestDetailForm.getWorkMngCommonDTO();
        // 수범사례id 구함
    	WorkMngBestListDTO workMngBestListDTO = workMngBestDetailForm.getWorkMngBestListDTO();
        
        // 조회된 상세 부분
        WorkMngBestDetailDTO workMngBestDetailDTO = workMngBestDetailService.findDetail(workMngCommonDTO, workMngBestListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        workMngBestDetailForm.setWorkMngBestDetailDTO(workMngBestDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: WorkMngBestDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngBestDetailForm
     * @param request
     */
    private void updateDetail(WorkMngBestDetailForm workMngBestDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMngBestDetailService workMngBestDetailService = (WorkMngBestDetailService) getBean("workMngBestDetailService");
        
        WorkMngBestDetailDTO workMngBestDetailDTO = workMngBestDetailForm.getWorkMngBestDetailDTO();
        
        WorkMngCommonDTO workMngCommonDTO=workMngBestDetailForm.getWorkMngCommonDTO();
        workMngBestDetailDTO.setEnterBy(getUser(request).getUserId());
        workMngCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workMngBestDetailService.updateDetail(workMngBestDetailDTO,workMngCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: WorkMngBestDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngBestDetailForm
     * @param request
     */
    private void insertDetail(WorkMngBestDetailForm workMngBestDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMngBestDetailService workMngBestDetailService = (WorkMngBestDetailService) getBean("workMngBestDetailService");
        
        WorkMngBestDetailDTO workMngBestDetailDTO = workMngBestDetailForm.getWorkMngBestDetailDTO();
        
        WorkMngCommonDTO workMngCommonDTO=workMngBestDetailForm.getWorkMngCommonDTO();
        workMngBestDetailDTO.setEnterBy(getUser(request).getUserId());
        workMngCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workMngBestDetailService.insertDetail(workMngBestDetailDTO, workMngCommonDTO);
        
        setAjaxStatus(request);
    }
}