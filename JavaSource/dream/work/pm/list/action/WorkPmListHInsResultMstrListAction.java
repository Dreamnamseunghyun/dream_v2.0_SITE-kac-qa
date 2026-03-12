package dream.work.pm.list.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrCommonDTO;
import dream.work.pm.list.form.WorkPmListHInsResultMstrListForm;
import dream.work.pm.list.service.WorkPmListHInsResultMstrListService;

/**
 * WorkPmListHInsResultMstr Page - List Action
 * 
 * @author youngjoo38
 * @version $Id: WorkPmListHInsResultMstrListAction.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts:action path="/workPmListHInsResultMstrList" name="workPmListHInsResultMstrListForm"
 *                input="/dream/work/pm/list/ins/workPmListHInsResultMstrList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workPmListHInsResultMstrList" path="/dream/work/pm/list/ins/workPmListHInsResultMstrList.jsp"
 *                        redirect="false"
 * @struts.action-forward name="workPmHInsSelect" path="/dream/work/pm/list/ins/workPmHInsSelect.jsp"
 *                        redirect="false"
 */
public class WorkPmListHInsResultMstrListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND       = 1001;
    /** 삭제 */
    public static final int LIST_DELETE     = 1002;
    /** 시간점검 생성시 선택 Popup */
    public static final int PM_HINS_POPUP_SELECT  = 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmListHInsResultMstrListForm workPmListHInsResultMstrListForm = (WorkPmListHInsResultMstrListForm) form;
        
        switch (workPmListHInsResultMstrListForm.getStrutsAction())
        {
            case WorkPmListHInsResultMstrListAction.BASE_SET_HEADER:
                setHeader(request, response, workPmListHInsResultMstrListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkPmListHInsResultMstrListAction.LIST_FIND:
                findList(request, response, workPmListHInsResultMstrListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case WorkPmListHInsResultMstrListAction.LIST_DELETE:
                deleteList(request, workPmListHInsResultMstrListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case WorkPmListHInsResultMstrListAction.PM_HINS_POPUP_SELECT:
                returnActionForward = mapping.findForward("workPmHInsSelect");
                break;
            /*case WorkPmListHInsResultMstrListAction.BASE_GRID_EXPORT:
                findList(request, response, workPmListHInsResultMstrListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;*/
            default:
                returnActionForward = mapping.findForward("workPmListHInsResultMstrList");
                break;
        }
        return returnActionForward;    
}
    private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkPmListHInsResultMstrListForm workPmListHInsResultMstrListForm) throws IOException
    {
        super.setHeader(request, response, workPmListHInsResultMstrListForm.getListId(), workPmListHInsResultMstrListForm.getCurrentPageId()); 
    }
   
    /**
     * FIND LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param workPmListHInsResultMstrListForm
     */
    
    private void findList(HttpServletRequest request, HttpServletResponse response, WorkPmListHInsResultMstrListForm workPmListHInsResultMstrListForm, boolean excelExport) throws Exception
    {
        WorkPmListHInsResultMstrListService workPmListHInsResultMstrListService = (WorkPmListHInsResultMstrListService) getBean("workPmListHInsResultMstrListService");
        WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO = workPmListHInsResultMstrListForm.getWorkPmListHInsResultMstrCommonDTO();

        //Paging
        workPmListHInsResultMstrCommonDTO.setIsLoadMaxCount("Y".equals(workPmListHInsResultMstrListForm.getIsLoadMaxCount())?true:false);
        workPmListHInsResultMstrCommonDTO.setFirstRow(workPmListHInsResultMstrListForm.getFirstRow());
        workPmListHInsResultMstrCommonDTO.setOrderBy(workPmListHInsResultMstrListForm.getOrderBy());
        workPmListHInsResultMstrCommonDTO.setDirection(workPmListHInsResultMstrListForm.getDirection());
        
        User user = getUser(request);
        List resultList = workPmListHInsResultMstrListService.findList(workPmListHInsResultMstrCommonDTO, user);
        
        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(workPmListHInsResultMstrListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workPmListHInsResultMstrListService.findTotalCount(workPmListHInsResultMstrCommonDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,workPmListHInsResultMstrListForm.getListId(),workPmListHInsResultMstrListForm.getCurrentPageId(), workPmListHInsResultMstrListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    /**
     * DELETE LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param workPmListHInsResultMstrListForm
     */
    private void deleteList(HttpServletRequest request, WorkPmListHInsResultMstrListForm workPmListHInsResultMstrListForm) throws Exception
    {
        WorkPmListHInsResultMstrListService workPmListHInsResultMstrListService = (WorkPmListHInsResultMstrListService) getBean("workPmListHInsResultMstrListService");
        String[] deleteRows = workPmListHInsResultMstrListForm.getDeleteRows();
        
        User user = getUser(request);
        workPmListHInsResultMstrListService.deleteList(deleteRows, user);
        setAjaxStatus(request);
    }
    
    
}