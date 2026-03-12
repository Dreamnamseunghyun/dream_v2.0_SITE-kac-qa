package enhance.kac.dashboard.work.run.rate.chart.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.dashboard.work.run.rate.chart.dao.DbWorkRunRateChartDAO;
import enhance.kac.dashboard.work.run.rate.chart.dto.DbWorkRunRateChartDTO;
import enhance.kac.dashboard.work.run.rate.chart.service.DbWorkRunRateChartService;


/**
 * 대시보드 - 항해안전시설 운용율
 * @author js.lee
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="dbWorkRunRateChartServiceTarget"
 * @spring.txbn id="dbWorkRunRateChartService"
 * @spring.property name="dbWorkRunRateChartDAO" ref="dbWorkRunRateChartDAO"
 */
public class DbWorkRunRateChartServiceImpl implements DbWorkRunRateChartService
{
    private DbWorkRunRateChartDAO dbWorkRunRateChartDAO = null;

    public DbWorkRunRateChartDAO getDbWorkRunRateChartDAO() {
		return dbWorkRunRateChartDAO;
	}

	public void setDbWorkRunRateChartDAO(DbWorkRunRateChartDAO dbWorkRunRateChartDAO) {
		this.dbWorkRunRateChartDAO = dbWorkRunRateChartDAO;
	}

	@Override
	public List findBdBarChartList(DbWorkRunRateChartDTO dbWorkRunRateChartDTO, User user) {
		return dbWorkRunRateChartDAO.findBdBarChartList(dbWorkRunRateChartDTO, user);
	}

	@Override
	public List findRateLineChartList(DbWorkRunRateChartDTO dbWorkRunRateChartDTO, User user) {
		return dbWorkRunRateChartDAO.findRateLineChartList(dbWorkRunRateChartDTO, user);
	}

}