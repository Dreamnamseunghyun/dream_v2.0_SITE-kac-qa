package enhance.kac.dashboard.parent.service.spring;

import enhance.kac.dashboard.parent.dao.DashboardDAO;
import enhance.kac.dashboard.parent.service.DashboardService;

/**
 * 대시보드 Service implements
 * @author kim21017
 * @version $Id: DashboardServiceImpl.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="dashboardServiceTarget"
 * @spring.txbn id="dashboardService"
 * @spring.property name="dashboardDAO" ref="dashboardDAO"
 */
public class DashboardServiceImpl implements DashboardService
{
	private DashboardDAO dashboardDAO = null;

	public DashboardDAO getDashboardDAO() {
		return dashboardDAO;
	}

	public void setDashboardDAO(DashboardDAO dashboardDAO) {
		this.dashboardDAO = dashboardDAO;
	}
}

