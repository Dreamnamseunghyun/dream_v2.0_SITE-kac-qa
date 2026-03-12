package enhance.kac.dashboard.pm.func.ins.chart.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.dashboard.pm.func.ins.chart.dto.DbPmFuncInsChartDTO;
import enhance.kac.dashboard.pm.func.ins.chart.form.DbPmFuncInsChartForm;
import enhance.kac.dashboard.pm.func.ins.chart.service.DbPmFuncInsChartService;


/**
 * 대시보드 - 성능확인점검현황
 * @author js.lee
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/dbPmFuncInsChart" name="dbPmFuncInsChartForm"
 *                input="/enhance/kac/dashboard/pm/func/ins/chart/dbPmFuncInsChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="dbPmFuncInsChart" path="/enhance/kac/dashboard/pm/func/ins/chart/dbPmFuncInsChart.jsp"
 *                        redirect="false"
 */
public class DbPmFuncInsChartAction extends AuthAction
{
    /** 표(작업,점검) 조회 */
    public static final int GRAPH_FIND 			= 1001;
    /** 점검 pie 조회 */
    public static final int PM_PIE_FIND 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        DbPmFuncInsChartForm dbPmFuncInsChartForm = (DbPmFuncInsChartForm) form;

        switch (dbPmFuncInsChartForm.getStrutsAction())
        {
	    	case DbPmFuncInsChartAction.GRAPH_FIND:
	    		findGraphList(request,response,dbPmFuncInsChartForm);
	    		returnActionForward = mapping.findForward("ajaxXmlVal");
	    		break;
	    	case DbPmFuncInsChartAction.PM_PIE_FIND:
	    		findPmPieList(request,response,dbPmFuncInsChartForm);
	    		returnActionForward = mapping.findForward("jsonPage");
	    		break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findGraphList(HttpServletRequest request, HttpServletResponse response, DbPmFuncInsChartForm dbPmFuncInsChartForm)throws IOException
    {
    	DbPmFuncInsChartService dbPmFuncInsChartService = (DbPmFuncInsChartService) getBean("dbPmFuncInsChartService", request);
    	DbPmFuncInsChartDTO dbPmFuncInsChartDTO = dbPmFuncInsChartForm.getDbPmFuncInsChartDTO();
    	String[][] resultList = dbPmFuncInsChartService.findGraphList(dbPmFuncInsChartDTO,getUser(request));
    	
    	setAjaxData(request, resultList);
    }
    
    private void findPmPieList(HttpServletRequest request, HttpServletResponse response, DbPmFuncInsChartForm dbPmFuncInsChartForm)throws IOException
    {
    	DbPmFuncInsChartService dbPmFuncInsChartService = (DbPmFuncInsChartService) getBean("dbPmFuncInsChartService", request);
    	DbPmFuncInsChartDTO dbPmFuncInsChartDTO = dbPmFuncInsChartForm.getDbPmFuncInsChartDTO();
    	List resultList = dbPmFuncInsChartService.findPmPieList(dbPmFuncInsChartDTO,getUser(request));
    	
    	super.makeJsonResult(resultList, request, response, dbPmFuncInsChartForm.getListId());
    }
}
