package enhance.kac.dashboard.pm.ins.chart.form;

import common.struts.BaseForm;
import enhance.kac.dashboard.pm.ins.chart.dto.DbPmInsChartDTO;

/**
 * 대시보드 - 성능점검현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="dbPmInsChartForm"
 */
public class DbPmInsChartForm extends BaseForm
{    
    //===============================================================
	/** 항행안전시설관리 */
    private DbPmInsChartDTO dbPmInsChartDTO = new DbPmInsChartDTO();

    public DbPmInsChartDTO getDbPmInsChartDTO()
    {
        return dbPmInsChartDTO;
    }

    public void setDbPmInsChartDTO(
            DbPmInsChartDTO dbPmInsChartDTO)
    {
        this.dbPmInsChartDTO = dbPmInsChartDTO;
    }
}
