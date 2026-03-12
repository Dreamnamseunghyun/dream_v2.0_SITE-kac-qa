package enhance.kac.dashboard.pm.func.ins.chart.form;

import common.struts.BaseForm;
import enhance.kac.dashboard.pm.func.ins.chart.dto.DbPmFuncInsChartDTO;

/**
 * 대시보드 - 성능확인점검현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="dbPmFuncInsChartForm"
 */
public class DbPmFuncInsChartForm extends BaseForm
{    
    //===============================================================
	/** 성능확인점검현황 */
    private DbPmFuncInsChartDTO dbPmFuncInsChartDTO = new DbPmFuncInsChartDTO();

    public DbPmFuncInsChartDTO getDbPmFuncInsChartDTO()
    {
        return dbPmFuncInsChartDTO;
    }

    public void setDbPmFuncInsChartDTO(
            DbPmFuncInsChartDTO dbPmFuncInsChartDTO)
    {
        this.dbPmFuncInsChartDTO = dbPmFuncInsChartDTO;
    }
}
