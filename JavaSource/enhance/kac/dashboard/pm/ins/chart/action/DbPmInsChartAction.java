package enhance.kac.dashboard.pm.ins.chart.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.dashboard.pm.ins.chart.dto.DbPmInsChartDTO;
import enhance.kac.dashboard.pm.ins.chart.form.DbPmInsChartForm;
import enhance.kac.dashboard.pm.ins.chart.service.DbPmInsChartService;


/**
 * 대시보드 - 성능점검현황
 * @author js.lee
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/dbPmInsChart" name="dbPmInsChartForm"
 *                input="/enhance/kac/dashboard/pm/ins/chart/dbPmInsChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="dbPmInsChart" path="/enhance/kac/dashboard/pm/ins/chart/dbPmInsChart.jsp"
 *                        redirect="false"
 */
public class DbPmInsChartAction extends AuthAction
{
	/** 조회 */
    public static final int GRAPH_FIND	 		= 1001;
    /** 작업 pie 조회 */
    public static final int WO_PIE_FIND 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        DbPmInsChartForm dbPmInsChartForm = (DbPmInsChartForm) form;

        switch (dbPmInsChartForm.getStrutsAction())
        {
        	case DbPmInsChartAction.GRAPH_FIND:
        		findGraphList(request,response,dbPmInsChartForm);
        		returnActionForward = mapping.findForward("ajaxXmlVal");
        		break;
        	case DbPmInsChartAction.WO_PIE_FIND:
        		findWoPieList(request,response,dbPmInsChartForm);
        		returnActionForward = mapping.findForward("jsonPage");
        		break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findGraphList(HttpServletRequest request, HttpServletResponse response, DbPmInsChartForm dbPmInsChartForm)throws IOException
    {
    	DbPmInsChartService dbPmInsChartService = (DbPmInsChartService) getBean("dbPmInsChartService", request);
    	DbPmInsChartDTO dbPmInsChartDTO = dbPmInsChartForm.getDbPmInsChartDTO();
    	String[][] resultList = dbPmInsChartService.findGraphList(dbPmInsChartDTO,getUser(request));
    	
    	setAjaxData(request, resultList);
    }
    
    private void findWoPieList(HttpServletRequest request, HttpServletResponse response, DbPmInsChartForm dbPmInsChartForm)throws IOException
    {
    	DbPmInsChartService dbPmInsChartService = (DbPmInsChartService) getBean("dbPmInsChartService", request);
    	DbPmInsChartDTO dbPmInsChartDTO = dbPmInsChartForm.getDbPmInsChartDTO();
    	List resultList = dbPmInsChartService.findWoPieList(dbPmInsChartDTO,getUser(request));
    	
    	super.makeJsonResult(resultList, request, response, dbPmInsChartForm.getListId());
    }
}
