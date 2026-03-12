package enhance.kac.dashboard.pm.monthly.calendar.action;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.dashboard.pm.monthly.calendar.dto.DbPmMonthlyCalendarDTO;
import enhance.kac.dashboard.pm.monthly.calendar.form.DbPmMonthlyCalendarForm;
import enhance.kac.dashboard.pm.monthly.calendar.service.DbPmMonthlyCalendarService;


/**
 * 대시보드 - 검사 일정
 * @author js.lee
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/dbPmMonthlyCalendar" name="dbPmMonthlyCalendarForm"
 *                input="/enhance/kac/dashboard/pm/monthly/calendar/dbPmMonthlyCalendar.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="dbPmMonthlyCalendar" path="/enhance/kac/dashboard/pm/monthly/calendar/dbPmMonthlyCalendar.jsp"
 *                        redirect="false"
 */
public class DbPmMonthlyCalendarAction extends AuthAction
{
	 /** 조회 */
    public static final int MONTH_SCHED_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        DbPmMonthlyCalendarForm dbPmMonthlyCalendarForm = (DbPmMonthlyCalendarForm) form;

        switch (dbPmMonthlyCalendarForm.getStrutsAction())
        {
        	case DbPmMonthlyCalendarAction.MONTH_SCHED_FIND:
        		findSchedule(request, response, dbPmMonthlyCalendarForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findSchedule(HttpServletRequest request, HttpServletResponse response, DbPmMonthlyCalendarForm dbPmMonthlyCalendarForm) throws Exception
    {
    	DbPmMonthlyCalendarService dbPmMonthlyCalendarService = (DbPmMonthlyCalendarService) getBean("dbPmMonthlyCalendarService", request);

    	DbPmMonthlyCalendarDTO dbPmMonthlyCalendarDTO = dbPmMonthlyCalendarForm.getDbPmMonthlyCalendarDTO();
        //리스트를 조회한다.
        String[][] resultList = dbPmMonthlyCalendarService.findSchedule(dbPmMonthlyCalendarDTO, getUser(request));

        setAjaxData(request, resultList);
	}
}
