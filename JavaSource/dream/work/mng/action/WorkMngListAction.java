package dream.work.mng.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.form.WorkMngListForm;
import dream.work.mng.service.WorkMngListService;

/**
 * WorkMng Page - List Action
 * 
 * @author hyosung
 * @version $Id: WorkMngListAction.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts:action path="/workMngList" name="workMngListForm"
 *                input="/dream/work/mng/workMngList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngList" path="/dream/work/mng/workMngList.jsp"
 *                        redirect="false"
 */

public class WorkMngListAction extends AuthAction
{
	//일반 페이지 적용시 AuthAction 으로 변경해야합니다.
    /** 조회 */
    public static final int LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int LIST_DELETE 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkMngListForm workMngListForm = (WorkMngListForm) form;
        
        switch (workMngListForm.getStrutsAction())
        {
            case WorkMngListAction.BASE_SET_HEADER:
                setHeader(request, response, workMngListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMngListAction.LIST_FIND:
                findList(request, response, workMngListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case WorkMngListAction.LIST_DELETE:
            	deleteList(request, workMngListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case WorkMngListAction.BASE_GRID_EXPORT:
            	findList(request, response, workMngListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("workMngList");
                break;
        }
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkMngListForm workMngListForm) throws IOException
    {
        super.setHeader(request, response, workMngListForm.getListId(), workMngListForm.getCurrentPageId()); 
    }
    
    /**
     * FIND LIST
     * @author  hyosung
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param workMngListForm
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, WorkMngListForm workMngListForm, boolean excelExport) throws Exception
    {
    	WorkMngListService workMngListService = (WorkMngListService) getBean("workMngListService");
    	WorkMngCommonDTO workMngCommonDTO = workMngListForm.getWorkMngCommonDTO();
    	workMngCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	//Paging
    	workMngCommonDTO.setIsLoadMaxCount("Y".equals(workMngListForm.getIsLoadMaxCount())?true:false);
    	workMngCommonDTO.setFirstRow(workMngListForm.getFirstRow());
    	workMngCommonDTO.setOrderBy(workMngListForm.getOrderBy());
    	workMngCommonDTO.setDirection(workMngListForm.getDirection());
    	
    	List resultList = workMngListService.findWorkMngList(workMngCommonDTO, getUser(request));
        //Paging
        String totalCount = "";
        if(Integer.parseInt(workMngListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workMngListService.findTotalCount(workMngCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,workMngListForm.getListId(),workMngListForm.getCurrentPageId(), workMngListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    /**
     * DELETE LIST
     * @author  hyosung
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param workMngListForm
     */
    private void deleteList(HttpServletRequest request, WorkMngListForm workMngListForm) throws Exception
    {
    	WorkMngListService workMngListService = (WorkMngListService) getBean("workMngListService");
        String[] deleteRows = workMngListForm.getDeleteRows();
        
    	workMngListService.deleteWorkMngList(deleteRows, getUser(request));
        setAjaxStatus(request);
    }
    
}
