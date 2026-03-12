package dream.work.mng.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngFieldListDTO;
import dream.work.mng.form.WorkMngFieldListForm;
import dream.work.mng.service.WorkMngFieldListService;

/**
 * 현장 목록
 * @author  kim21017
 * @version $Id: WorkMngFieldListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workMngFieldList" name="workMngFieldListForm"
 *                input="/dream/work/mng/workMngFieldList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngFieldList" path="/dream/work/mng/workMngFieldList.jsp"
 *                        redirect="false"
 */
public class WorkMngFieldListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int FIELD_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int FIELD_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkMngFieldListForm workMngFieldListForm = (WorkMngFieldListForm) form;
        
        switch (workMngFieldListForm.getStrutsAction())
        {
            case WorkMngFieldListAction.FIELD_LIST_FIND:
                findList(request,response, workMngFieldListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMngFieldListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, workMngFieldListForm.getListId(), workMngFieldListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMngFieldListAction.FIELD_LIST_DELETE:
            	deleteSpecList(request,workMngFieldListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMngFieldListAction.BASE_GRID_EXPORT:
                findList(request,response, workMngFieldListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("workMngFieldList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: WorkMngFieldListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMngFieldListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, WorkMngFieldListForm workMngFieldListForm) throws Exception
    {
        WorkMngFieldListService workMngFieldListService = (WorkMngFieldListService) getBean("workMngFieldListService");
        WorkMngCommonDTO workMngCommonDTO = workMngFieldListForm.getWorkMngCommonDTO();
        WorkMngFieldListDTO workMngFieldListDTO = workMngFieldListForm.getWorkMngFieldListDTO();
        
        List resultList = workMngFieldListService.findList(workMngCommonDTO, workMngFieldListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, workMngFieldListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: WorkMngFieldListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMngFieldListForm
     * @throws Exception
     */
    private void deleteSpecList(HttpServletRequest request, WorkMngFieldListForm workMngFieldListForm) throws Exception
    {
    	WorkMngFieldListService workMngFieldListService = (WorkMngFieldListService) getBean("workMngFieldListService");
        
    	String[] deleteRows = workMngFieldListForm.getDeleteRows();
    
    	workMngFieldListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}