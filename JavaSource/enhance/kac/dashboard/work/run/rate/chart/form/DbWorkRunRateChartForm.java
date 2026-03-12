package enhance.kac.dashboard.work.run.rate.chart.form;

import common.struts.BaseForm;
import enhance.kac.dashboard.work.run.rate.chart.dto.DbWorkRunRateChartDTO;

/**
 * 대시보드 - 항해안전시설 운용율
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="dbWorkRunRateChartForm"
 */
public class DbWorkRunRateChartForm extends BaseForm
{    
    //===============================================================
	/** 항행안전시설관리 */
    private DbWorkRunRateChartDTO dbWorkRunRateChartDTO = new DbWorkRunRateChartDTO();

    public DbWorkRunRateChartDTO getDbWorkRunRateChartDTO()
    {
        return dbWorkRunRateChartDTO;
    }

    public void setDbWorkRunRateChartDTO(
            DbWorkRunRateChartDTO dbWorkRunRateChartDTO)
    {
        this.dbWorkRunRateChartDTO = dbWorkRunRateChartDTO;
    }
}
