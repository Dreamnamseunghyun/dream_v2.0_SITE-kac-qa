package dream.work.pm.past.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.form.WorkPmiPastDInsListForm;
import dream.work.pm.past.service.WorkPmiPastDInsListService;

/**
 * WorkPmiPastDIns Page - List Action
 * 
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsListAction.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts:action path="/workPmiPastDInsList" name="workPmiPastDInsListForm"
 *                input="/dream/work/pmi/past/workPmiPastDInsList.jsp" scope="request"
 *                validate="false"
 */
public class WorkPmiPastDInsListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND       = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmiPastDInsListForm workPmiPastDInsListForm = (WorkPmiPastDInsListForm) form;
        
        switch (workPmiPastDInsListForm.getStrutsAction())
        {
            case WorkPmiPastDInsListAction.BASE_SET_HEADER:
                setHeader(request, response, workPmiPastDInsListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkPmiPastDInsListAction.LIST_FIND:
                findList(request, response, workPmiPastDInsListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case WorkPmiPastDInsListAction.BASE_GRID_EXPORT:
                findList(request, response, workPmiPastDInsListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;    
}
    private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkPmiPastDInsListForm workPmiPastDInsListForm) throws IOException
    {
        super.setHeader(request, response, workPmiPastDInsListForm.getListId(), workPmiPastDInsListForm.getCurrentPageId()); 
    }
   
    private void findList(HttpServletRequest request, HttpServletResponse response, WorkPmiPastDInsListForm workPmiPastDInsListForm, boolean excelExport) throws Exception
    {
        WorkPmiPastDInsListService workPmiPastDInsListService = (WorkPmiPastDInsListService) getBean("workPmiPastDInsListService");
        WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO = workPmiPastDInsListForm.getWorkPmiPastDInsCommonDTO();

        //Paging
        workPmiPastDInsCommonDTO.setIsLoadMaxCount("Y".equals(workPmiPastDInsListForm.getIsLoadMaxCount())?true:false);
        workPmiPastDInsCommonDTO.setFirstRow(workPmiPastDInsListForm.getFirstRow());
        workPmiPastDInsCommonDTO.setOrderBy(workPmiPastDInsListForm.getOrderBy());
        workPmiPastDInsCommonDTO.setDirection(workPmiPastDInsListForm.getDirection());
        
        User user = getUser(request);
        List resultList = workPmiPastDInsListService.findList(workPmiPastDInsCommonDTO, user);
        
        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(workPmiPastDInsListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workPmiPastDInsListService.findTotalCount(workPmiPastDInsCommonDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,workPmiPastDInsListForm.getListId(),workPmiPastDInsListForm.getCurrentPageId(), workPmiPastDInsListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
}
