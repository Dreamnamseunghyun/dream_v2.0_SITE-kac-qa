package dream.work.pm.past.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.pm.past.dto.WorkCalPmPastDInsMonthCommonDTO;
import dream.work.pm.past.form.WorkCalPmPastDInsMonthListForm;
import dream.work.pm.past.service.WorkCalPmPastDInsMonthListService;

/**
 * 월간예방일정 - 목록 action
 * @author  kim21017
 * @version $Id: WorkCalPmPastDInsMonthListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workCalPmPastDInsMonthList" name="workCalPmPastDInsMonthListForm"
 *                input="/dream/work/pmi/past/workCalPmPastDInsMonthList.jsp" scope="request"
 *                validate="false"
 */
public class WorkCalPmPastDInsMonthListAction extends AuthAction
{
    /** 조회 */
    public static final int MONTH_SCHED_LIST_FIND 			= 1001;
    /** 스케쥴조회 */
    public static final int MONTH_SCHED_FIND				= 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkCalPmPastDInsMonthListForm workCalPmPastDInsMonthListForm = (WorkCalPmPastDInsMonthListForm) form;

        switch (workCalPmPastDInsMonthListForm.getStrutsAction())
        {
            case WorkCalPmPastDInsMonthListAction.MONTH_SCHED_LIST_FIND:
                findSchedList(request, workCalPmPastDInsMonthListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkCalPmPastDInsMonthListAction.BASE_SET_HEADER:
                setHeader(request, response, workCalPmPastDInsMonthListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkCalPmPastDInsMonthListAction.MONTH_SCHED_FIND:
            	findSchedule(request,workCalPmPastDInsMonthListForm,response);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case WorkCalPmPastDInsMonthListAction.BASE_GRID_EXPORT:
            	findSchedList(request, workCalPmPastDInsMonthListForm, response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkCalPmPastDInsMonthListForm workCalPmPastDInsMonthListForm) throws IOException
    {
        super.setHeader(request, response, workCalPmPastDInsMonthListForm.getListId(),workCalPmPastDInsMonthListForm.getCurrentPageId());
    }

    private void findSchedList(HttpServletRequest request, WorkCalPmPastDInsMonthListForm workCalPmPastDInsMonthListForm, HttpServletResponse response, boolean excelExport) throws IOException
    {
    	WorkCalPmPastDInsMonthListService workCalPmPastDInsMonthListService = (WorkCalPmPastDInsMonthListService) getBean("workCalPmPastDInsMonthListService");

    	WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO = workCalPmPastDInsMonthListForm.getWorkCalPmPastDInsMonthCommonDTO();
    	workCalPmPastDInsMonthCommonDTO.setCompNo(getUser(request).getCompNo());

        workCalPmPastDInsMonthCommonDTO.setIsLoadMaxCount("Y".equals(workCalPmPastDInsMonthListForm.getIsLoadMaxCount())?true:false);
        workCalPmPastDInsMonthCommonDTO.setFirstRow(workCalPmPastDInsMonthListForm.getFirstRow());
        workCalPmPastDInsMonthCommonDTO.setOrderBy(workCalPmPastDInsMonthListForm.getOrderBy());
        workCalPmPastDInsMonthCommonDTO.setDirection(workCalPmPastDInsMonthListForm.getDirection());
        //리스트를 조회한다.
        List resultList = workCalPmPastDInsMonthListService.findSchedList(workCalPmPastDInsMonthCommonDTO,getUser(request));
        String totalCount = "";
        if(Integer.parseInt(workCalPmPastDInsMonthListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workCalPmPastDInsMonthListService.findTotalCount(workCalPmPastDInsMonthCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,workCalPmPastDInsMonthListForm.getListId(),workCalPmPastDInsMonthListForm.getCurrentPageId(), workCalPmPastDInsMonthListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}

    private void findSchedule(HttpServletRequest request, WorkCalPmPastDInsMonthListForm workCalPmPastDInsMonthListForm, HttpServletResponse response) throws IOException
    {
    	WorkCalPmPastDInsMonthListService workCalPmPastDInsMonthListService = (WorkCalPmPastDInsMonthListService) getBean("workCalPmPastDInsMonthListService");

    	WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO = workCalPmPastDInsMonthListForm.getWorkCalPmPastDInsMonthCommonDTO();
    	workCalPmPastDInsMonthCommonDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        String[][] resultList = workCalPmPastDInsMonthListService.findSchedule(workCalPmPastDInsMonthCommonDTO,getUser(request));

        setAjaxData(request, resultList);
	}
}
