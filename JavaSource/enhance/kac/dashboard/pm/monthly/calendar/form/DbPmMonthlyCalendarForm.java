package enhance.kac.dashboard.pm.monthly.calendar.form;

import common.struts.BaseForm;
import enhance.kac.dashboard.pm.monthly.calendar.dto.DbPmMonthlyCalendarDTO;

/**
 * 대시보드 - 검사 일정
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="dbPmMonthlyCalendarForm"
 */
public class DbPmMonthlyCalendarForm extends BaseForm
{    
    //===============================================================
	/** 검사 일정 */
    private DbPmMonthlyCalendarDTO dbPmMonthlyCalendarDTO = new DbPmMonthlyCalendarDTO();

    public DbPmMonthlyCalendarDTO getDbPmMonthlyCalendarDTO()
    {
        return dbPmMonthlyCalendarDTO;
    }

    public void setDbPmMonthlyCalendarDTO(
            DbPmMonthlyCalendarDTO dbPmMonthlyCalendarDTO)
    {
        this.dbPmMonthlyCalendarDTO = dbPmMonthlyCalendarDTO;
    }
}
