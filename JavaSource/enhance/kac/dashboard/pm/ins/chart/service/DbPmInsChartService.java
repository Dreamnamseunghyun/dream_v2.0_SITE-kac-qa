package enhance.kac.dashboard.pm.ins.chart.service;

import java.util.List;

import common.bean.User;
import enhance.kac.dashboard.pm.ins.chart.dto.DbPmInsChartDTO;


/**
 * 대시보드 - 성능점검현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 */
public interface DbPmInsChartService
{     
	public String[][] findGraphList(DbPmInsChartDTO dbPmInsChartDTO, User user);
	public List findWoPieList(DbPmInsChartDTO dbPmInsChartDTO, User user);
}
