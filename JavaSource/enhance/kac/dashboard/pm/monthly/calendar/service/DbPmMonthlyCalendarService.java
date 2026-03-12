package enhance.kac.dashboard.pm.monthly.calendar.service;

import java.io.IOException;

import common.bean.User;
import enhance.kac.dashboard.pm.monthly.calendar.dto.DbPmMonthlyCalendarDTO;


/**
 * 대시보드 - 검사 일정
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 */
public interface DbPmMonthlyCalendarService
{     
    public String[][] findSchedule(DbPmMonthlyCalendarDTO dbPmMonthlyCalendarDTO, User user) throws IOException;
}
