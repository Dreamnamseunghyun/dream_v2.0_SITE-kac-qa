package enhance.kac.dashboard.pm.monthly.calendar.service.spring;

import java.io.IOException;

import common.bean.User;
import enhance.kac.dashboard.pm.monthly.calendar.dao.DbPmMonthlyCalendarDAO;
import enhance.kac.dashboard.pm.monthly.calendar.dto.DbPmMonthlyCalendarDTO;
import enhance.kac.dashboard.pm.monthly.calendar.service.DbPmMonthlyCalendarService;


/**
 * 대시보드 - 검사 일정
 * @author js.lee
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="dbPmMonthlyCalendarServiceTarget"
 * @spring.txbn id="dbPmMonthlyCalendarService"
 * @spring.property name="dbPmMonthlyCalendarDAO" ref="dbPmMonthlyCalendarDAO"
 */
public class DbPmMonthlyCalendarServiceImpl implements DbPmMonthlyCalendarService
{
    private DbPmMonthlyCalendarDAO dbPmMonthlyCalendarDAO = null;

    public DbPmMonthlyCalendarDAO getDbPmMonthlyCalendarDAO() {
		return dbPmMonthlyCalendarDAO;
	}

	public void setDbPmMonthlyCalendarDAO(DbPmMonthlyCalendarDAO dbPmMonthlyCalendarDAO) {
		this.dbPmMonthlyCalendarDAO = dbPmMonthlyCalendarDAO;
	}
	
	@Override
	public String[][] findSchedule(DbPmMonthlyCalendarDTO dbPmMonthlyCalendarDTO, User user) throws IOException
	{
		String type = dbPmMonthlyCalendarDTO.getSearchType();
		
		switch (type) {
		case "MNG":
			return dbPmMonthlyCalendarDAO.findWorkMngSchedule(dbPmMonthlyCalendarDTO, user);
		case "FINS":
			return dbPmMonthlyCalendarDAO.findFInsSchedule(dbPmMonthlyCalendarDTO, user);
		case "RADIO":
			return dbPmMonthlyCalendarDAO.findRadioInsSchedule(dbPmMonthlyCalendarDTO, user);
		default:
			return dbPmMonthlyCalendarDAO.findWorkMngSchedule(dbPmMonthlyCalendarDTO, user);
		}
		
	}

}