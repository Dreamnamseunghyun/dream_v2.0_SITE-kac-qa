package enhance.kac.fins.action;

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
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;
import enhance.kac.fins.form.WorkFinsEquipListForm;
import enhance.kac.fins.service.WorkFinsEquipListService;

/**
 * 비행검사 item  목록
 * @author  kim21017
 * @version $Id: WorkFinsEquipListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workFinsEquipList" name="workFinsEquipListForm"
 *                input="/enhance/kac/fins/workFinsEquipList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workFinsEquipList" path="/enhance/kac/fins/workFinsEquipList.jsp"
 *                        redirect="false"
 */
public class WorkFinsEquipListAction extends AuthAction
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
        WorkFinsEquipListForm workFinsEquipListForm = (WorkFinsEquipListForm) form;
        
        switch (workFinsEquipListForm.getStrutsAction())
        {
            case WorkFinsListAction.BASE_SET_HEADER:
                super.setHeader(request, response, workFinsEquipListForm.getListId(), workFinsEquipListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkFinsEquipListAction.BUY_ITEM_LIST_FIND:
                findItemList(request, response, workFinsEquipListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkFinsEquipListAction.BUY_ITEM_LIST_DELETE:
            	deleteItemList(request,workFinsEquipListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkFinsEquipListAction.BASE_GRID_EXPORT:
            	findItemList(request,response, workFinsEquipListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case WorkFinsEquipListAction.BUY_ITEM_LIST_INPUT:
            	inputList(request,workFinsEquipListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("workFinsEquipList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: WorkFinsEquipListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workFinsEquipListForm
     * @throws Exception
     */
    private void findItemList(HttpServletRequest request, HttpServletResponse response, WorkFinsEquipListForm workFinsEquipListForm) throws Exception
    {
        WorkFinsEquipListService workFinsEquipListService = (WorkFinsEquipListService) getBean("workFinsEquipListService");
        WorkFinsCommonDTO workFinsCommonDTO = workFinsEquipListForm.getWorkFinsCommonDTO();
        workFinsCommonDTO.setCompNo(getUser(request).getCompNo());
        WorkFinsEquipListDTO workFinsEquipListDTO = workFinsEquipListForm.getWorkFinsEquipListDTO();
        List resultList = workFinsEquipListService.findItemList(workFinsCommonDTO, workFinsEquipListDTO,getUser(request));
        
        super.makeJsonResult(resultList, request, response, workFinsEquipListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: WorkFinsEquipListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workFinsEquipListForm
     * @throws Exception
     */
    private void deleteItemList(HttpServletRequest request, WorkFinsEquipListForm workFinsEquipListForm) throws Exception
    {
    	WorkFinsEquipListService workFinsEquipListService = (WorkFinsEquipListService) getBean("workFinsEquipListService");
        
    	workFinsEquipListService.deleteItemList(workFinsEquipListForm.getDeleteRows(), workFinsEquipListForm.getDeleteRowsExt());
    	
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
    private void inputList(HttpServletRequest request, WorkFinsEquipListForm workFinsEquipListForm) throws Exception
    {
    	WorkFinsEquipListService workFinsEquipListService = (WorkFinsEquipListService) getBean("workFinsEquipListService");
    	
        WorkFinsCommonDTO workFinsCommonDTO = workFinsEquipListForm.getWorkFinsCommonDTO();
        workFinsCommonDTO.setCompNo(getUser(request).getCompNo());
        WorkFinsEquipListDTO workFinsEquipListDTO = workFinsEquipListForm.getWorkFinsEquipListDTO();
        
        workFinsEquipListService.inputList(workFinsCommonDTO, workFinsEquipListDTO);
        
    	setAjaxStatus(request);
    }
}