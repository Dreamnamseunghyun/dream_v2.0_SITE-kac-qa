package enhance.kac.dashboard.week.bar.chart.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.dashboard.week.bar.chart.dao.DbWeekBarChartDAO;
import enhance.kac.dashboard.week.bar.chart.dto.DbWeekBarChartDTO;
import enhance.kac.dashboard.week.bar.chart.service.DbWeekBarChartService;


/**
 * 대시보드 - 금주작업현황
 * @author js.lee
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="dbWeekBarChartServiceTarget"
 * @spring.txbn id="dbWeekBarChartService"
 * @spring.property name="dbWeekBarChartDAO" ref="dbWeekBarChartDAO"
 */
public class DbWeekBarChartServiceImpl implements DbWeekBarChartService
{
    private DbWeekBarChartDAO dbWeekBarChartDAO = null;

    public DbWeekBarChartDAO getDbWeekBarChartDAO() {
		return dbWeekBarChartDAO;
	}

	public void setDbWeekBarChartDAO(DbWeekBarChartDAO dbWeekBarChartDAO) {
		this.dbWeekBarChartDAO = dbWeekBarChartDAO;
	}
	

	@Override
	public List findBdBarList(DbWeekBarChartDTO dbWeekBarChartDTO, User user)
	{
		return dbWeekBarChartDAO.findBdBarList(dbWeekBarChartDTO,user);
	}

	@Override
	public List findPmBarList(DbWeekBarChartDTO dbWeekBarChartDTO, User user)
	{
		return dbWeekBarChartDAO.findPmBarList(dbWeekBarChartDTO,user);
	}

}