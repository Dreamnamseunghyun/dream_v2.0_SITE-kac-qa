package enhance.kac.dashboard.pm.func.ins.chart.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.dashboard.pm.func.ins.chart.dao.DbPmFuncInsChartDAO;
import enhance.kac.dashboard.pm.func.ins.chart.dto.DbPmFuncInsChartDTO;
import enhance.kac.dashboard.pm.func.ins.chart.service.DbPmFuncInsChartService;


/**
 * 대시보드 - 성능확인점검현황
 * @author js.lee
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="dbPmFuncInsChartServiceTarget"
 * @spring.txbn id="dbPmFuncInsChartService"
 * @spring.property name="dbPmFuncInsChartDAO" ref="dbPmFuncInsChartDAO"
 */
public class DbPmFuncInsChartServiceImpl implements DbPmFuncInsChartService
{
    private DbPmFuncInsChartDAO dbPmFuncInsChartDAO = null;

    public DbPmFuncInsChartDAO getDbPmFuncInsChartDAO() {
		return dbPmFuncInsChartDAO;
	}

	public void setDbPmFuncInsChartDAO(DbPmFuncInsChartDAO dbPmFuncInsChartDAO) {
		this.dbPmFuncInsChartDAO = dbPmFuncInsChartDAO;
	}
	

	@Override
	public String[][] findGraphList(DbPmFuncInsChartDTO dbPmFuncInsChartDTO, User user)
	{
		return dbPmFuncInsChartDAO.findGraphList(dbPmFuncInsChartDTO,user);
	}

	@Override
	public List findPmPieList(DbPmFuncInsChartDTO dbPmFuncInsChartDTO, User user)
	{
		return dbPmFuncInsChartDAO.findPmPieList(dbPmFuncInsChartDTO,user);
	}
}