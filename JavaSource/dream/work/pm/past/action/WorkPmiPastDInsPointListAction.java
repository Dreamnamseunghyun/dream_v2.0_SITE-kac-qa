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
import dream.work.pm.past.form.WorkPmiPastDInsPointListForm;
import dream.work.pm.past.service.WorkPmiPastDInsPointListService;

/**
 * WorkPmiPastDInsPoint Page - List Action
 * 
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsPointListAction.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts:action path="/workPmiPastDInsPointList" name="workPmiPastDInsPointListForm"
 *                input="/dream/work/pmi/past/workPmiPastDInsPointList.jsp" scope="request"
 *                validate="false"
 */
public class WorkPmiPastDInsPointListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND       = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmiPastDInsPointListForm workPmiPastDInsPointListForm = (WorkPmiPastDInsPointListForm) form;
        
        switch (workPmiPastDInsPointListForm.getStrutsAction())
        {
            case WorkPmiPastDInsPointListAction.BASE_SET_HEADER:
                setHeader(request, response, workPmiPastDInsPointListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkPmiPastDInsPointListAction.LIST_FIND:
                findList(request, response, workPmiPastDInsPointListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case WorkPmiPastDInsPointListAction.BASE_GRID_EXPORT:
                findList(request, response, workPmiPastDInsPointListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;    
}
    private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkPmiPastDInsPointListForm workPmiPastDInsPointListForm) throws IOException
    {
        super.setHeader(request, response, workPmiPastDInsPointListForm.getListId(), workPmiPastDInsPointListForm.getCurrentPageId()); 
    }
   
    private void findList(HttpServletRequest request, HttpServletResponse response, WorkPmiPastDInsPointListForm workPmiPastDInsPointListForm, boolean excelExport) throws Exception
    {
        WorkPmiPastDInsPointListService workPmiPastDInsPointListService = (WorkPmiPastDInsPointListService) getBean("workPmiPastDInsPointListService");
        WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO = workPmiPastDInsPointListForm.getWorkPmiPastDInsCommonDTO();
      
        //Paging
        workPmiPastDInsCommonDTO.setIsLoadMaxCount("Y".equals(workPmiPastDInsPointListForm.getIsLoadMaxCount())?true:false);
        workPmiPastDInsCommonDTO.setFirstRow(workPmiPastDInsPointListForm.getFirstRow());
        workPmiPastDInsCommonDTO.setOrderBy(workPmiPastDInsPointListForm.getOrderBy());
        workPmiPastDInsCommonDTO.setDirection(workPmiPastDInsPointListForm.getDirection());
        
        User user = getUser(request);
        List resultList = workPmiPastDInsPointListService.findList(workPmiPastDInsCommonDTO, user);
        
        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(workPmiPastDInsPointListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workPmiPastDInsPointListService.findTotalCount(workPmiPastDInsCommonDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,workPmiPastDInsPointListForm.getListId(),workPmiPastDInsPointListForm.getCurrentPageId(), workPmiPastDInsPointListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
}
