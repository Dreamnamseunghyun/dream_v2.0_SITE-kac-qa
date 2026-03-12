package enhance.kac.mngins.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.rcm.system.action.RcmSysEqListAction;
import dream.rcm.system.dto.RcmSysCommonDTO;
import dream.rcm.system.dto.RcmSysEqListDTO;
import dream.rcm.system.form.RcmSysEqListForm;
import dream.rcm.system.service.RcmSysEqListService;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsEquipListDTO;
import enhance.kac.mngins.form.WorkMnginsEquipListForm;
import enhance.kac.mngins.service.WorkMnginsEquipListService;

/**
 * 관리검사 item  목록
 * @author  kim21017
 * @version $Id: WorkMnginsEquipListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workMnginsEquipList" name="workMnginsEquipListForm"
 *                input="/enhance/kac/mngins/workMnginsEquipList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMnginsEquipList" path="/enhance/kac/mngins/workMnginsEquipList.jsp"
 *                        redirect="false"
 */
public class WorkMnginsEquipListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int BUY_ITEM_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int BUY_ITEM_LIST_DELETE 		= 1002;
    /** 입력 */
    public static final int BUY_ITEM_LIST_INPUT 		= 1003;
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkMnginsEquipListForm workMnginsEquipListForm = (WorkMnginsEquipListForm) form;
        
        switch (workMnginsEquipListForm.getStrutsAction())
        {
            case WorkMnginsListAction.BASE_SET_HEADER:
                super.setHeader(request, response, workMnginsEquipListForm.getListId(), workMnginsEquipListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMnginsEquipListAction.BUY_ITEM_LIST_FIND:
                findItemList(request, response, workMnginsEquipListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMnginsEquipListAction.BUY_ITEM_LIST_DELETE:
            	deleteItemList(request,workMnginsEquipListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMnginsEquipListAction.BASE_GRID_EXPORT:
            	findItemList(request,response, workMnginsEquipListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case WorkMnginsEquipListAction.BUY_ITEM_LIST_INPUT:
            	inputList(request,workMnginsEquipListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("workMnginsEquipList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: WorkMnginsEquipListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMnginsEquipListForm
     * @throws Exception
     */
    private void findItemList(HttpServletRequest request, HttpServletResponse response, WorkMnginsEquipListForm workMnginsEquipListForm) throws Exception
    {
        WorkMnginsEquipListService workMnginsEquipListService = (WorkMnginsEquipListService) getBean("workMnginsEquipListService");
        WorkMnginsCommonDTO workMnginsCommonDTO = workMnginsEquipListForm.getWorkMnginsCommonDTO();
        workMnginsCommonDTO.setCompNo(getUser(request).getCompNo());
        WorkMnginsEquipListDTO workMnginsEquipListDTO = workMnginsEquipListForm.getWorkMnginsEquipListDTO();
        List resultList = workMnginsEquipListService.findItemList(workMnginsCommonDTO, workMnginsEquipListDTO,getUser(request));
        
        super.makeJsonResult(resultList, request, response, workMnginsEquipListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: WorkMnginsEquipListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMnginsEquipListForm
     * @throws Exception
     */
    private void deleteItemList(HttpServletRequest request, WorkMnginsEquipListForm workMnginsEquipListForm) throws Exception
    {
    	WorkMnginsEquipListService workMnginsEquipListService = (WorkMnginsEquipListService) getBean("workMnginsEquipListService");
        
    	workMnginsEquipListService.deleteItemList(workMnginsEquipListForm.getDeleteRows(), workMnginsEquipListForm.getDeleteRowsExt());
    	
    	setAjaxStatus(request);
    }
    
    /**
     * input
     * @author  kim2107
     * @version $Id: RcmSysEqListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param rcmSysEqListForm
     * @throws Exception
     */
    private void inputList(HttpServletRequest request, WorkMnginsEquipListForm workMnginsEquipListForm) throws Exception
    {
    	WorkMnginsEquipListService workMnginsEquipListService = (WorkMnginsEquipListService) getBean("workMnginsEquipListService");
    	
        WorkMnginsCommonDTO workMnginsCommonDTO = workMnginsEquipListForm.getWorkMnginsCommonDTO();
        workMnginsCommonDTO.setCompNo(getUser(request).getCompNo());
        WorkMnginsEquipListDTO workMnginsEquipListDTO = workMnginsEquipListForm.getWorkMnginsEquipListDTO();
        
        workMnginsEquipListService.inputList(workMnginsCommonDTO, workMnginsEquipListDTO);
        
    	setAjaxStatus(request);
    }
}