package enhance.kac.dashboard.week.bar.chart.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.dashboard.week.bar.chart.dto.DbWeekBarChartDTO;
import enhance.kac.dashboard.week.bar.chart.form.DbWeekBarChartForm;
import enhance.kac.dashboard.week.bar.chart.service.DbWeekBarChartService;


/**
 * 대시보드 - 금주작업현황
 * @author js.lee
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/dbWeekBarChart" name="dbWeekBarChartForm"
 *                input="/enhance/kac/dashboard/week/bar/chart/dbWeekBarChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="dbWeekBarChart" path="/enhance/kac/dashboard/week/bar/chart/dbWeekBarChart.jsp"
 *                        redirect="false"
 */
public class DbWeekBarChartAction extends AuthAction
{
	/** 장애시간현황 */
    public static final int BD_BAR_FIND 		= 1001;
    /** 예방점검현황 */
    public static final int PM_BAR_FIND 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        DbWeekBarChartForm dbWeekBarChartForm = (DbWeekBarChartForm) form;

        switch (dbWeekBarChartForm.getStrutsAction())
        {
        	case DbWeekBarChartAction.BD_BAR_FIND:
        		findBdBarList(request, response, dbWeekBarChartForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
        	case DbWeekBarChartAction.PM_BAR_FIND:
        		findPmBarList(request, response, dbWeekBarChartForm);
        		returnActionForward = mapping.findForward("jsonPage");
        		break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findBdBarList(HttpServletRequest request, HttpServletResponse response, DbWeekBarChartForm dbWeekBarChartForm)throws IOException
    {
    	DbWeekBarChartService dbWeekBarChartService = (DbWeekBarChartService) getBean("dbWeekBarChartService", request);
    	DbWeekBarChartDTO dbWeekBarChartDTO = dbWeekBarChartForm.getDbWeekBarChartDTO();
    	List resultList = dbWeekBarChartService.findBdBarList(dbWeekBarChartDTO, getUser(request));
    	super.makeJsonResult(resultList, request, response, dbWeekBarChartForm.getListId());
    }
    
    private void findPmBarList(HttpServletRequest request, HttpServletResponse response, DbWeekBarChartForm dbWeekBarChartForm)throws IOException
    {
    	DbWeekBarChartService dbWeekBarChartService = (DbWeekBarChartService) getBean("dbWeekBarChartService", request);
    	DbWeekBarChartDTO dbWeekBarChartDTO = dbWeekBarChartForm.getDbWeekBarChartDTO();
    	List resultList = dbWeekBarChartService.findPmBarList(dbWeekBarChartDTO, getUser(request));
    	
    	super.makeJsonResult(resultList, request, response, dbWeekBarChartForm.getListId());
    }
}
