package enhance.kac.dashboard.pm.func.ins.chart.service;

import java.util.List;

import common.bean.User;
import enhance.kac.dashboard.pm.func.ins.chart.dto.DbPmFuncInsChartDTO;


/**
 * 대시보드 - 성능확인점검현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 */
public interface DbPmFuncInsChartService
{     
	public String[][] findGraphList(DbPmFuncInsChartDTO dbPmFuncInsChartDTO, User user);
	public List findPmPieList(DbPmFuncInsChartDTO dbPmFuncInsChartDTO, User user);
}
