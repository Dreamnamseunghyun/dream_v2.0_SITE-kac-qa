package enhance.kac.dashboard.pm.monthly.calendar.dao;

import common.bean.User;
import enhance.kac.dashboard.pm.monthly.calendar.dto.DbPmMonthlyCalendarDTO;


/**
 * 대시보드 - 검사 일정
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 */
public interface DbPmMonthlyCalendarDAO
{
	// 관리검사
	public String[][] findWorkMngSchedule(DbPmMonthlyCalendarDTO dbPmMonthlyCalendarDTO, User user);
    // 비행검사
	public String[][] findFInsSchedule(DbPmMonthlyCalendarDTO dbPmMonthlyCalendarDTO, User user);
    // 무선국검사
	public String[][] findRadioInsSchedule(DbPmMonthlyCalendarDTO dbPmMonthlyCalendarDTO, User user);
}