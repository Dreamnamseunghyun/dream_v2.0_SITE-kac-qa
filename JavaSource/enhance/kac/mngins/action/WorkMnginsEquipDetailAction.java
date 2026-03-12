package enhance.kac.mngins.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.mngins.dto.WorkMnginsEquipDetailDTO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsEquipListDTO;
import enhance.kac.mngins.form.WorkMnginsEquipDetailForm;
import enhance.kac.mngins.service.WorkMnginsEquipDetailService;

/**
 * 관리검사 item 상세
 * @author  kim21017
 * @version $Id: WorkMnginsEquipDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workMnginsEquipDetail" name="workMnginsEquipDetailForm"
 *                input="/enhance/kac/mngins/workMnginsEquipDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMnginsEquipDetail" path="/enhance/kac/mngins/workMnginsEquipDetail.jsp"
 *                        redirect="false"
 */
public class WorkMnginsEquipDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int BUY_ITEM_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int BUY_ITEM_DETAIL_UPDATE 		= 1002;
    /** 입력 */
    public static final int BUY_ITEM_DETAIL_INPUT 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkMnginsEquipDetailForm workMnginsEquipDetailForm = (WorkMnginsEquipDetailForm) form;
        switch (workMnginsEquipDetailForm.getStrutsAction())
        {
            case WorkMnginsEquipDetailAction.BUY_ITEM_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, workMnginsEquipDetailForm);
                returnActionForward = mapping.findForward("workMnginsEquipDetail");
                break;
            case WorkMnginsEquipDetailAction.BUY_ITEM_DETAIL_UPDATE:
            	updateDetail(workMnginsEquipDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMnginsEquipDetailAction.BUY_ITEM_DETAIL_INPUT:
            	insertDetail(workMnginsEquipDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("workMnginsEquipDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 관리검사 item 조회
     * @author kim2107
     * @version $Id: WorkMnginsEquipDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMnginsEquipDetailForm
     */
    private void findDetail(HttpServletRequest request, WorkMnginsEquipDetailForm workMnginsEquipDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	WorkMnginsEquipDetailService workMnginsEquipDetailService = (WorkMnginsEquipDetailService)getBean("workMnginsEquipDetailService");
    	WorkMnginsCommonDTO workMnginsCommonDTO = workMnginsEquipDetailForm.getWorkMnginsCommonDTO();
    	WorkMnginsEquipListDTO workMnginsEquipListDTO = workMnginsEquipDetailForm.getWorkMnginsEquipListDTO();
    	workMnginsCommonDTO.setCompNo(getUser(request).getCompNo());
    	workMnginsCommonDTO.setUserLang(getUser(request).getLangId());
        // 조회된 상세 부분
        WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO = workMnginsEquipDetailService.findDetail(workMnginsEquipListDTO,workMnginsCommonDTO);
        
        // 조회된 상세  셋팅한다.
        workMnginsEquipDetailForm.setWorkMnginsEquipDetailDTO(workMnginsEquipDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: WorkMnginsEquipDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsEquipDetailForm
     * @param request
     */
    private void updateDetail(WorkMnginsEquipDetailForm workMnginsEquipDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMnginsEquipDetailService workMnginsEquipDetailService = (WorkMnginsEquipDetailService) getBean("workMnginsEquipDetailService");
        
        WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO = workMnginsEquipDetailForm.getWorkMnginsEquipDetailDTO();
        WorkMnginsCommonDTO workMnginsCommonDTO = workMnginsEquipDetailForm.getWorkMnginsCommonDTO();
    	workMnginsCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workMnginsEquipDetailService.updateDetail(workMnginsEquipDetailDTO,workMnginsCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: WorkMnginsEquipDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsEquipDetailForm
     * @param request
     */
    private void insertDetail(WorkMnginsEquipDetailForm workMnginsEquipDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMnginsEquipDetailService workMnginsEquipDetailService = (WorkMnginsEquipDetailService) getBean("workMnginsEquipDetailService");
        
        WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO = workMnginsEquipDetailForm.getWorkMnginsEquipDetailDTO();
        
        WorkMnginsCommonDTO workMnginsCommonDTO = workMnginsEquipDetailForm.getWorkMnginsCommonDTO();
    	workMnginsCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workMnginsEquipDetailService.insertDetail(workMnginsEquipDetailDTO, workMnginsCommonDTO);
        
        setAjaxStatus(request);
    }
}