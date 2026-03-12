package enhance.kac.dashboard.work.run.rate.chart.service;

import java.util.List;

import common.bean.User;
import enhance.kac.dashboard.work.run.rate.chart.dto.DbWorkRunRateChartDTO;


/**
 * 대시보드 - 항해안전시설 운용율
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 */
public interface DbWorkRunRateChartService
{     
	public List findBdBarChartList(DbWorkRunRateChartDTO dbWorkRunRateChartDTO, User user);
	public List findRateLineChartList(DbWorkRunRateChartDTO dbWorkRunRateChartDTO, User user);
}
