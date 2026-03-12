package enhance.kac.fins.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsExListDTO;
import enhance.kac.fins.form.WorkFinsExListForm;
import enhance.kac.fins.service.WorkFinsExListService;

/**
 * 비행검사 item  목록
 * @author  kim21017
 * @version $Id: WorkFinsExListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workFinsExList" name="workFinsExListForm"
 *                input="/enhance/kac/fins/workFinsExList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workFinsExList" path="/enhance/kac/fins/workFinsExList.jsp"
 *                        redirect="false"
 */
public class WorkFinsExListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int BUY_ITEM_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int BUY_ITEM_LIST_DELETE 		= 1002;
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkFinsExListForm workFinsExListForm = (WorkFinsExListForm) form;
        
        switch (workFinsExListForm.getStrutsAction())
        {
            case WorkFinsListAction.BASE_SET_HEADER:
                super.setHeader(request, response, workFinsExListForm.getListId(), workFinsExListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkFinsExListAction.BUY_ITEM_LIST_FIND:
                findItemList(request, response, workFinsExListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkFinsExListAction.BUY_ITEM_LIST_DELETE:
            	deleteItemList(request,workFinsExListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkFinsExListAction.BASE_GRID_EXPORT:
            	findItemList(request,response, workFinsExListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("workFinsExList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: WorkFinsExListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workFinsExListForm
     * @throws Exception
     */
    private void findItemList(HttpServletRequest request, HttpServletResponse response, WorkFinsExListForm workFinsExListForm) throws Exception
    {
        WorkFinsExListService workFinsExListService = (WorkFinsExListService) getBean("workFinsExListService");
        WorkFinsCommonDTO workFinsCommonDTO = workFinsExListForm.getWorkFinsCommonDTO();
        workFinsCommonDTO.setCompNo(getUser(request).getCompNo());
        WorkFinsExListDTO workFinsExListDTO = workFinsExListForm.getWorkFinsExListDTO();
        List resultList = workFinsExListService.findItemList(workFinsCommonDTO, workFinsExListDTO,getUser(request));
        
        super.makeJsonResult(resultList, request, response, workFinsExListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: WorkFinsExListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workFinsExListForm
     * @throws Exception
     */
    private void deleteItemList(HttpServletRequest request, WorkFinsExListForm workFinsExListForm) throws Exception
    {
    	WorkFinsExListService workFinsExListService = (WorkFinsExListService) getBean("workFinsExListService");
        
    	workFinsExListService.deleteItemList(workFinsExListForm.getDeleteRows(), workFinsExListForm.getDeleteRowsExt());
    	
    	setAjaxStatus(request);
    }

}