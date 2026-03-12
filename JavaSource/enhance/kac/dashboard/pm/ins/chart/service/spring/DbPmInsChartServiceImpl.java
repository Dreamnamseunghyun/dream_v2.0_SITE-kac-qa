package enhance.kac.dashboard.pm.ins.chart.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.dashboard.pm.ins.chart.dao.DbPmInsChartDAO;
import enhance.kac.dashboard.pm.ins.chart.dto.DbPmInsChartDTO;
import enhance.kac.dashboard.pm.ins.chart.service.DbPmInsChartService;


/**
 * 대시보드 - 성능점검현황
 * @author js.lee
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="dbPmInsChartServiceTarget"
 * @spring.txbn id="dbPmInsChartService"
 * @spring.property name="dbPmInsChartDAO" ref="dbPmInsChartDAO"
 */
public class DbPmInsChartServiceImpl implements DbPmInsChartService
{
    private DbPmInsChartDAO dbPmInsChartDAO = null;

    public DbPmInsChartDAO getDbPmInsChartDAO() {
		return dbPmInsChartDAO;
	}

	public void setDbPmInsChartDAO(DbPmInsChartDAO dbPmInsChartDAO) {
		this.dbPmInsChartDAO = dbPmInsChartDAO;
	}
	
	@Override
	public String[][] findGraphList(DbPmInsChartDTO dbPmInsChartDTO, User user)
	{
		return dbPmInsChartDAO.findGraphList(dbPmInsChartDTO,user);
	}

	@Override
	public List findWoPieList(DbPmInsChartDTO dbPmInsChartDTO, User user)
	{
		return dbPmInsChartDAO.findWoPieList(dbPmInsChartDTO,user);
	}

}