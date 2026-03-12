package dream.work.mng.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.dto.WorkMngBestListDTO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.form.WorkMngBestListForm;
import dream.work.mng.service.WorkMngBestListService;

/**
 * 수범사례 목록
 * @author  kim21017
 * @version $Id: WorkMngBestListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workMngBestList" name="workMngBestListForm"
 *                input="/dream/work/mng/workMngBestList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngBestList" path="/dream/work/mng/workMngBestList.jsp"
 *                        redirect="false"
 */
public class WorkMngBestListAction extends AuthAction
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
        WorkMngBestListForm workMngBestListForm = (WorkMngBestListForm) form;
        
        switch (workMngBestListForm.getStrutsAction())
        {
            case WorkMngBestListAction.FIELD_LIST_FIND:
                findList(request,response, workMngBestListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMngBestListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, workMngBestListForm.getListId(), workMngBestListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMngBestListAction.FIELD_LIST_DELETE:
            	deleteSpecList(request,workMngBestListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMngBestListAction.BASE_GRID_EXPORT:
                findList(request,response, workMngBestListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("workMngBestList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: WorkMngBestListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMngBestListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, WorkMngBestListForm workMngBestListForm) throws Exception
    {
        WorkMngBestListService workMngBestListService = (WorkMngBestListService) getBean("workMngBestListService");
        WorkMngCommonDTO workMngCommonDTO = workMngBestListForm.getWorkMngCommonDTO();
        WorkMngBestListDTO workMngBestListDTO = workMngBestListForm.getWorkMngBestListDTO();
        workMngCommonDTO.setCompNo(getUser(request).getCompNo());
        workMngBestListDTO.setCompNo(getUser(request).getCompNo());
        
        List resultList = workMngBestListService.findList(workMngCommonDTO, workMngBestListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, workMngBestListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: WorkMngBestListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMngBestListForm
     * @throws Exception
     */
    private void deleteSpecList(HttpServletRequest request, WorkMngBestListForm workMngBestListForm) throws Exception
    {
    	WorkMngBestListService workMngBestListService = (WorkMngBestListService) getBean("workMngBestListService");
        
    	String[] deleteRows = workMngBestListForm.getDeleteRows();
    
    	workMngBestListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}