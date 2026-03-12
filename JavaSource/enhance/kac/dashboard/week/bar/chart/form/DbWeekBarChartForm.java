package enhance.kac.dashboard.week.bar.chart.form;

import common.struts.BaseForm;
import enhance.kac.dashboard.week.bar.chart.dto.DbWeekBarChartDTO;

/**
 * 대시보드 - 금주작업현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="dbWeekBarChartForm"
 */
public class DbWeekBarChartForm extends BaseForm
{    
    //===============================================================
	/** 항행안전시설관리 */
    private DbWeekBarChartDTO dbWeekBarChartDTO = new DbWeekBarChartDTO();

    public DbWeekBarChartDTO getDbWeekBarChartDTO()
    {
        return dbWeekBarChartDTO;
    }

    public void setDbWeekBarChartDTO(
            DbWeekBarChartDTO dbWeekBarChartDTO)
    {
        this.dbWeekBarChartDTO = dbWeekBarChartDTO;
    }
}
