package dream.work.mng.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngErListDTO;
import dream.work.mng.form.WorkMngErListForm;
import dream.work.mng.service.WorkMngErListService;

/**
 * 지적사항 목록
 * @author  kim21017
 * @version $Id: WorkMngErListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workMngErList" name="workMngErListForm"
 *                input="/dream/work/mng/workMngErList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngErList" path="/dream/work/mng/workMngErList.jsp"
 *                        redirect="false"
 */
public class WorkMngErListAction extends AuthAction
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
        WorkMngErListForm workMngErListForm = (WorkMngErListForm) form;
        
        switch (workMngErListForm.getStrutsAction())
        {
            case WorkMngErListAction.FIELD_LIST_FIND:
                findList(request,response, workMngErListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMngErListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, workMngErListForm.getListId(), workMngErListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMngErListAction.FIELD_LIST_DELETE:
            	deleteSpecList(request,workMngErListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMngErListAction.BASE_GRID_EXPORT:
                findList(request,response, workMngErListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("workMngErList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: WorkMngErListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMngErListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, WorkMngErListForm workMngErListForm) throws Exception
    {
        WorkMngErListService workMngErListService = (WorkMngErListService) getBean("workMngErListService");
        WorkMngCommonDTO workMngCommonDTO = workMngErListForm.getWorkMngCommonDTO();
        WorkMngErListDTO workMngErListDTO = workMngErListForm.getWorkMngErListDTO();
        workMngCommonDTO.setCompNo(getUser(request).getCompNo());
        workMngErListDTO.setCompNo(getUser(request).getCompNo());
        
        
        List resultList = workMngErListService.findList(workMngCommonDTO, workMngErListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, workMngErListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: WorkMngErListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMngErListForm
     * @throws Exception
     */
    private void deleteSpecList(HttpServletRequest request, WorkMngErListForm workMngErListForm) throws Exception
    {
    	WorkMngErListService workMngErListService = (WorkMngErListService) getBean("workMngErListService");
        
    	String[] deleteRows = workMngErListForm.getDeleteRows();
    
    	workMngErListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}