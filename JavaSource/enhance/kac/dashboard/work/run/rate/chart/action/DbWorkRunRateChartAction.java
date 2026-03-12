package enhance.kac.dashboard.work.run.rate.chart.action;


import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.dashboard.work.run.rate.chart.dto.DbWorkRunRateChartDTO;
import enhance.kac.dashboard.work.run.rate.chart.form.DbWorkRunRateChartForm;
import enhance.kac.dashboard.work.run.rate.chart.service.DbWorkRunRateChartService;


/**
 * 대시보드 - 항해안전시설 운용율
 * @author js.lee
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/dbWorkRunRateChart" name="dbWorkRunRateChartForm"
 *                input="/enhance/kac/dashboard/work/run/rate/chart/dbWorkRunRateChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="dbWorkRunRateChart" path="/enhance/kac/dashboard/work/run/rate/chart/dbWorkRunRateChart.jsp"
 *                        redirect="false"
 */
public class DbWorkRunRateChartAction extends AuthAction
{
	/** 막대차트 */
    public static final int BD_BAR_CHART 		= 1001;
    /** 선차트 */
    public static final int RATE_LINE_CHART 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        DbWorkRunRateChartForm dbWorkRunRateChartForm = (DbWorkRunRateChartForm) form;

        switch (dbWorkRunRateChartForm.getStrutsAction())
        {
        	case DbWorkRunRateChartAction.BD_BAR_CHART:
        		findBdBarChartList(request, response, dbWorkRunRateChartForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
        	case DbWorkRunRateChartAction.RATE_LINE_CHART:
        		findRateLineChartList(request, response, dbWorkRunRateChartForm);
        		returnActionForward = mapping.findForward("jsonPage");
        		break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findBdBarChartList(HttpServletRequest request, HttpServletResponse response, DbWorkRunRateChartForm dbWorkRunRateChartForm) throws Exception
    {
    	DbWorkRunRateChartService dbWorkRunRateChartService = (DbWorkRunRateChartService) getBean("dbWorkRunRateChartService", request); 
    	DbWorkRunRateChartDTO dbWorkRunRateChartDTO = dbWorkRunRateChartForm.getDbWorkRunRateChartDTO();
    	List resultList = dbWorkRunRateChartService.findBdBarChartList(dbWorkRunRateChartDTO, getUser(request));
    	super.makeJsonResult(resultList, request, response, dbWorkRunRateChartForm.getListId());
	}
    private void findRateLineChartList(HttpServletRequest request, HttpServletResponse response, DbWorkRunRateChartForm dbWorkRunRateChartForm) throws Exception
    {
    	DbWorkRunRateChartService dbWorkRunRateChartService = (DbWorkRunRateChartService) getBean("dbWorkRunRateChartService", request); 
    	DbWorkRunRateChartDTO dbWorkRunRateChartDTO = dbWorkRunRateChartForm.getDbWorkRunRateChartDTO();
    	List resultList = dbWorkRunRateChartService.findRateLineChartList(dbWorkRunRateChartDTO, getUser(request));
    	super.makeJsonResult(resultList, request, response, dbWorkRunRateChartForm.getListId());
    }
}
