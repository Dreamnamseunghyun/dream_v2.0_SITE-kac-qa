package dream.work.mng.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.dto.WorkMngPerListDTO;
import dream.work.mng.form.WorkMngPerListForm;
import dream.work.mng.service.WorkMngPerListService;

/**
 * 성능검사 목록
 * @author  kim21017
 * @version $Id: WorkMngPerListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workMngPerList" name="workMngPerListForm"
 *                input="/dream/work/mng/workMngPerList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngPerList" path="/dream/work/mng/workMngPerList.jsp"
 *                        redirect="false"
 */
public class WorkMngPerListAction extends AuthAction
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
        WorkMngPerListForm workMngPerListForm = (WorkMngPerListForm) form;
        
        switch (workMngPerListForm.getStrutsAction())
        {
            case WorkMngPerListAction.FIELD_LIST_FIND:
                findList(request,response, workMngPerListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMngPerListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, workMngPerListForm.getListId(), workMngPerListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMngPerListAction.FIELD_LIST_DELETE:
            	deleteSpecList(request,workMngPerListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMngPerListAction.BASE_GRID_EXPORT:
                findList(request,response, workMngPerListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("workMngPerList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: WorkMngPerListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMngPerListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, WorkMngPerListForm workMngPerListForm) throws Exception
    {
        WorkMngPerListService workMngPerListService = (WorkMngPerListService) getBean("workMngPerListService");
        WorkMngFieldDetailDTO workMngFieldDetailDTO = workMngPerListForm.getWorkMngFieldDetailDTO();
        WorkMngPerListDTO workMngPerListDTO = workMngPerListForm.getWorkMngPerListDTO();
        workMngFieldDetailDTO.setCompNo(getUser(request).getCompNo());
        workMngPerListDTO.setCompNo(getUser(request).getCompNo());
        
        List resultList = workMngPerListService.findList(workMngFieldDetailDTO, workMngPerListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, workMngPerListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: WorkMngPerListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMngPerListForm
     * @throws Exception
     */
    private void deleteSpecList(HttpServletRequest request, WorkMngPerListForm workMngPerListForm) throws Exception
    {
    	WorkMngPerListService workMngPerListService = (WorkMngPerListService) getBean("workMngPerListService");
        
    	String[] deleteRows = workMngPerListForm.getDeleteRows();
    
    	workMngPerListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}