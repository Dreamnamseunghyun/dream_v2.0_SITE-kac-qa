package dream.work.cal.pmrinsyear.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.cal.pmrinsyear.dto.WorkCalPmRInsYearCommonDTO;
import dream.work.cal.pmrinsyear.form.WorkCalPmRInsYearListForm;
import dream.work.cal.pmrinsyear.service.WorkCalPmRInsYearListService;

import com.fins.org.json.JSONObject;

/**
 * 연간작업일정 - 목록 action
 * @author  kim21017
 * @version $Id: WorkCalPmRInsListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workCalPmRInsYearList" name="workCalPmRInsYearListForm"
 *                input="/dream/work/cal/pmrinsyear/workCalPmRInsYearList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workCalPmFInsYearList" name="workCalPmRInsYearListForm"
 *                input="/dream/work/cal/pmfinsyear/workCalPmFInsYearList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workCalPmFuncInsYearList" name="workCalPmRInsYearListForm"
 *                input="/dream/work/cal/pmfuncinsyear/workCalPmFuncInsYearList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workCalPmRadioInsYearList" name="workCalPmRInsYearListForm"
 *                input="/dream/work/cal/pmradioinsyear/workCalPmRadioInsYearList.jsp" scope="request"
 *                validate="false"
 */
public class WorkCalPmRInsYearListAction extends AuthAction
{
    /** 조회 */
    public static final int YEAR_SCHED_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int YEAR_SCHED_LIST_DELETE 		= 1002;
    /** 월별 스케쥴 갯수 조회 */
    public static final int YEAR_SCHED_FIND				= 1003;
    /** 스케쥴조정 */
    public static final int YEAR_SCHED_CHANGE           = 1004;
    /** 삭제 */
    public static final int YEAR_SCHED_LIST_CONFIRM		= 1005;

    /** 비행점검 조회 */
    public static final int YEAR_SCHED_FLYINS_LIST_FIND = 2001;
    /** 무선국 조회 */
    public static final int YEAR_SCHED_RADIOINS_LIST_FIND = 2002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkCalPmRInsYearListForm workCalPmRInsYearListForm = (WorkCalPmRInsYearListForm) form;

        switch (workCalPmRInsYearListForm.getStrutsAction())
        {
            case WorkCalPmRInsYearListAction.YEAR_SCHED_LIST_FIND:
            	findSchedMonthlyList(request, workCalPmRInsYearListForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkCalPmRInsYearListAction.YEAR_SCHED_FLYINS_LIST_FIND:
            	findSchedMonthlyFlyinsList(request, workCalPmRInsYearListForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkCalPmRInsYearListAction.YEAR_SCHED_RADIOINS_LIST_FIND:
            	findSchedMonthlyRadioinsList(request, workCalPmRInsYearListForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkCalPmRInsYearListAction.BASE_SET_HEADER:
                setHeader(request, response, workCalPmRInsYearListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkCalPmRInsYearListAction.YEAR_SCHED_LIST_DELETE:
            	deleteSched(request, workCalPmRInsYearListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case WorkCalPmRInsYearListAction.YEAR_SCHED_FIND:
            	findTotalCountByMonthly(request,workCalPmRInsYearListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkCalPmRInsYearListAction.BASE_GRID_EXPORT:
            	findSchedMonthlyList(request, workCalPmRInsYearListForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case WorkCalPmRInsYearListAction.YEAR_SCHED_CHANGE:
                changeSchedule(request, workCalPmRInsYearListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkCalPmRInsYearListAction.YEAR_SCHED_LIST_CONFIRM:
            	confirmSched(request, workCalPmRInsYearListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void changeSchedule(HttpServletRequest request, WorkCalPmRInsYearListForm workCalPmRInsYearListForm,  HttpServletResponse response) throws IOException
    {
        WorkCalPmRInsYearListService workCalPmRInsYearListService = (WorkCalPmRInsYearListService) getBean("workCalPmRInsYearListService");

        List gridList = setGridMap(request);

        workCalPmRInsYearListService.updateSchedule(gridList, getUser(request));

        JSONObject jsonObj = new JSONObject();
        jsonObj.put("status", "ok");
        response.getWriter().print(jsonObj.toString());
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkCalPmRInsYearListForm workCalPmRInsYearListForm) throws IOException
    {
        super.setHeader(request, response, workCalPmRInsYearListForm.getListId(),workCalPmRInsYearListForm.getCurrentPageId());
    }

    /**
     * grid find
     * @author  kim2107
     * @version $Id: WorkCalPmRInsListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     *
     * @param request
     * @param workCalPmRInsYearListForm
     * @param response
     * @throws Exception
     */
    private void findSchedMonthlyList(HttpServletRequest request, WorkCalPmRInsYearListForm workCalPmRInsYearListForm, HttpServletResponse response, boolean excelExport) throws IOException
    {
    	WorkCalPmRInsYearListService workCalPmRInsYearListService = (WorkCalPmRInsYearListService) getBean("workCalPmRInsYearListService");

    	WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO = workCalPmRInsYearListForm.getWorkCalPmRInsYearCommonDTO();
    	workCalPmRInsYearCommonDTO.setIsLoadMaxCount("Y".equals(workCalPmRInsYearListForm.getIsLoadMaxCount())?true:false);
        workCalPmRInsYearCommonDTO.setFirstRow(workCalPmRInsYearListForm.getFirstRow());
        workCalPmRInsYearCommonDTO.setOrderBy(workCalPmRInsYearListForm.getOrderBy());
        workCalPmRInsYearCommonDTO.setDirection(workCalPmRInsYearListForm.getDirection());

        //월별 리스트를 조회한다.
        List resultList = workCalPmRInsYearListService.findSchedMonthlyList(workCalPmRInsYearCommonDTO,getUser(request));

//        super.makeJsonResult(resultList, request, response, workCalPmRInsYearListForm.getListId());

        String totalCount = "";
        if(Integer.parseInt(workCalPmRInsYearListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workCalPmRInsYearListService.findTotalCount(workCalPmRInsYearCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,workCalPmRInsYearListForm.getListId(),workCalPmRInsYearListForm.getCurrentPageId(), workCalPmRInsYearListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}
    private void findSchedMonthlyFlyinsList(HttpServletRequest request, WorkCalPmRInsYearListForm workCalPmRInsYearListForm, HttpServletResponse response, boolean excelExport) throws IOException
    {
    	WorkCalPmRInsYearListService workCalPmRInsYearListService = (WorkCalPmRInsYearListService) getBean("workCalPmRInsYearListService");

    	WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO = workCalPmRInsYearListForm.getWorkCalPmRInsYearCommonDTO();
    	workCalPmRInsYearCommonDTO.setIsLoadMaxCount("Y".equals(workCalPmRInsYearListForm.getIsLoadMaxCount())?true:false);
        workCalPmRInsYearCommonDTO.setFirstRow(workCalPmRInsYearListForm.getFirstRow());
        workCalPmRInsYearCommonDTO.setOrderBy(workCalPmRInsYearListForm.getOrderBy());
        workCalPmRInsYearCommonDTO.setDirection(workCalPmRInsYearListForm.getDirection());

        //월별 리스트를 조회한다.
        List resultList = workCalPmRInsYearListService.findSchedMonthlyFlyinsList(workCalPmRInsYearCommonDTO,getUser(request));

        String totalCount = "";
        if(Integer.parseInt(workCalPmRInsYearListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workCalPmRInsYearListService.findTotalCount(workCalPmRInsYearCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,workCalPmRInsYearListForm.getListId(),workCalPmRInsYearListForm.getCurrentPageId(), workCalPmRInsYearListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}
    private void findSchedMonthlyRadioinsList(HttpServletRequest request, WorkCalPmRInsYearListForm workCalPmRInsYearListForm, HttpServletResponse response, boolean excelExport) throws IOException
    {
    	WorkCalPmRInsYearListService workCalPmRInsYearListService = (WorkCalPmRInsYearListService) getBean("workCalPmRInsYearListService");

    	WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO = workCalPmRInsYearListForm.getWorkCalPmRInsYearCommonDTO();
    	workCalPmRInsYearCommonDTO.setIsLoadMaxCount("Y".equals(workCalPmRInsYearListForm.getIsLoadMaxCount())?true:false);
        workCalPmRInsYearCommonDTO.setFirstRow(workCalPmRInsYearListForm.getFirstRow());
        workCalPmRInsYearCommonDTO.setOrderBy(workCalPmRInsYearListForm.getOrderBy());
        workCalPmRInsYearCommonDTO.setDirection(workCalPmRInsYearListForm.getDirection());

        //월별 리스트를 조회한다.
        List resultList = workCalPmRInsYearListService.findSchedMonthlyRadioinsList(workCalPmRInsYearCommonDTO,getUser(request));

        String totalCount = "";
        if(Integer.parseInt(workCalPmRInsYearListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workCalPmRInsYearListService.findTotalCount(workCalPmRInsYearCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,workCalPmRInsYearListForm.getListId(),workCalPmRInsYearListForm.getCurrentPageId(), workCalPmRInsYearListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}
    

    /**
     * schedule find
     * @author  kim2107
     * @version $Id: WorkCalPmRInsListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     *
     * @param request
     * @param workCalPmRInsYearListForm
     * @param response
     * @throws Exception
     */
    private void findTotalCountByMonthly(HttpServletRequest request, WorkCalPmRInsYearListForm workCalPmRInsYearListForm, HttpServletResponse response) throws IOException
    {
    	WorkCalPmRInsYearListService workCalPmRInsYearListService = (WorkCalPmRInsYearListService) getBean("workCalPmRInsYearListService");

    	WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO = workCalPmRInsYearListForm.getWorkCalPmRInsYearCommonDTO();
    	workCalPmRInsYearCommonDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        /*String[][] resultList = workCalPmRInsYearListService.findTotalCountByMonthly(workCalPmRInsYearCommonDTO,getUser(request));

        setAjaxData(request, resultList);*/

    	List resultList = workCalPmRInsYearListService.findTotalCountByMonthly(workCalPmRInsYearCommonDTO,getUser(request));

    	super.makeJsonResult(resultList, request, response, resultList.size()+"");
	}

    /**
     * delete
     * @author  kim21017
     * @version $Id: WorkCalPmRInsListAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     *
     * @param request
     * @param workCalPmRInsYearListForm
     */
    private void deleteSched(HttpServletRequest request, WorkCalPmRInsYearListForm workCalPmRInsYearListForm) throws Exception
    {
    	WorkCalPmRInsYearListService workCalPmRInsYearListService = (WorkCalPmRInsYearListService) getBean("workCalPmRInsYearListService");

    	String[] deleteRows = workCalPmRInsYearListForm.getDeleteRows();

    	workCalPmRInsYearListService.deleteSched(deleteRows, getUser(request));

        setAjaxStatus(request);
    }
    
    /**
     * confirm
     * @author  kim21017
     * @version $Id: WorkCalPmRInsListAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     *
     * @param request
     * @param workCalPmRInsYearListForm
     */
    private void confirmSched(HttpServletRequest request, WorkCalPmRInsYearListForm workCalPmRInsYearListForm) throws Exception
    {
    	WorkCalPmRInsYearListService workCalPmRInsYearListService = (WorkCalPmRInsYearListService) getBean("workCalPmRInsYearListService");
    	
    	WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO = workCalPmRInsYearListForm.getWorkCalPmRInsYearCommonDTO();
    	List resultList = workCalPmRInsYearListService.findYearlyList(workCalPmRInsYearCommonDTO, getUser(request));
    	
    	String[] confirmRows = workCalPmRInsYearListForm.getSelectRows();

    	workCalPmRInsYearListService.confirmSched(resultList, getUser(request));

        setAjaxStatus(request);
    }
}
