package dream.work.pmi.func.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.pmi.func.dto.WorkPmiFuncUserCommonDTO;
import dream.work.pmi.func.form.WorkPmiFuncUserListForm;
import dream.work.pmi.func.service.WorkPmiFuncUserListService;

/**
 * WorkPmiFuncUser Page - List Action
 * 
 * @author hyosung
 * @version $Id: WorkPmiFuncUserListAction.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts:action path="/workPmiFuncUserList" name="workPmiFuncUserListForm"
 *                input="/dream/work/pmi/func/workPmiFuncUserList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workPmiFuncUserList" path="/dream/work/pmi/func/workPmiFuncUserList.jsp"
 *                        redirect="false"
 */

public class WorkPmiFuncUserListAction extends AuthAction
{
	//일반 페이지 적용시 AuthAction 으로 변경해야합니다.
    /** 조회 */
    public static final int LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int LIST_DELETE 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmiFuncUserListForm workPmiFuncUserListForm = (WorkPmiFuncUserListForm) form;
        
        switch (workPmiFuncUserListForm.getStrutsAction())
        {
            case WorkPmiFuncUserListAction.BASE_SET_HEADER:
                setHeader(request, response, workPmiFuncUserListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkPmiFuncUserListAction.LIST_FIND:
                findList(request, response, workPmiFuncUserListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case WorkPmiFuncUserListAction.LIST_DELETE:
            	deleteList(request, workPmiFuncUserListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case WorkPmiFuncUserListAction.BASE_GRID_EXPORT:
            	findList(request, response, workPmiFuncUserListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("workPmiFuncUserList");
                break;
        }
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkPmiFuncUserListForm workPmiFuncUserListForm) throws IOException
    {
        super.setHeader(request, response, workPmiFuncUserListForm.getListId(), workPmiFuncUserListForm.getCurrentPageId()); 
    }
    
    /**
     * FIND LIST
     * @author  hyosung
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param workPmiFuncUserListForm
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, WorkPmiFuncUserListForm workPmiFuncUserListForm, boolean excelExport) throws Exception
    {
    	WorkPmiFuncUserListService workPmiFuncUserListService = (WorkPmiFuncUserListService) getBean("workPmiFuncUserListService");
    	WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO = workPmiFuncUserListForm.getWorkPmiFuncUserCommonDTO();
    	workPmiFuncUserCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	//Paging
    	workPmiFuncUserCommonDTO.setIsLoadMaxCount("Y".equals(workPmiFuncUserListForm.getIsLoadMaxCount())?true:false);
    	workPmiFuncUserCommonDTO.setFirstRow(workPmiFuncUserListForm.getFirstRow());
    	workPmiFuncUserCommonDTO.setOrderBy(workPmiFuncUserListForm.getOrderBy());
    	workPmiFuncUserCommonDTO.setDirection(workPmiFuncUserListForm.getDirection());
    	
    	List resultList = workPmiFuncUserListService.findWorkPmiFuncUserList(workPmiFuncUserCommonDTO, getUser(request));
        //Paging
        String totalCount = "";
        if(Integer.parseInt(workPmiFuncUserListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workPmiFuncUserListService.findTotalCount(workPmiFuncUserCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,workPmiFuncUserListForm.getListId(),workPmiFuncUserListForm.getCurrentPageId(), workPmiFuncUserListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    /**
     * DELETE LIST
     * @author  hyosung
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param workPmiFuncUserListForm
     */
    private void deleteList(HttpServletRequest request, WorkPmiFuncUserListForm workPmiFuncUserListForm) throws Exception
    {
    	WorkPmiFuncUserListService workPmiFuncUserListService = (WorkPmiFuncUserListService) getBean("workPmiFuncUserListService");
        String[] deleteRows = workPmiFuncUserListForm.getDeleteRows();
        
    	workPmiFuncUserListService.deleteWorkPmiFuncUserList(deleteRows, getUser(request));
        setAjaxStatus(request);
    }
    
}
