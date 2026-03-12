package enhance.kac.dashboard.week.bar.chart.service;

import java.util.List;

import common.bean.User;
import enhance.kac.dashboard.week.bar.chart.dto.DbWeekBarChartDTO;


/**
 * 대시보드 - 금주작업현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 */
public interface DbWeekBarChartService
{     
	public List findBdBarList(DbWeekBarChartDTO dbWeekBarChartDTO, User user);
	public List findPmBarList(DbWeekBarChartDTO dbWeekBarChartDTO, User user);
}
