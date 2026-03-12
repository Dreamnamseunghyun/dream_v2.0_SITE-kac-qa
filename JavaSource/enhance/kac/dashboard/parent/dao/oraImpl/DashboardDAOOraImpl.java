package enhance.kac.dashboard.parent.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import enhance.kac.dashboard.parent.dao.DashboardDAO;

/**
 * 대시보드 부모창 DAO implements
 * @author kim21017
 * @version $Id: DashboardDAOOraImpl.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="dashboardDAOTarget"
 * @spring.txbn id="dashboardDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DashboardDAOOraImpl extends BaseJdbcDaoSupportOra implements DashboardDAO
{
	
}