package enhance.kac.dashboard.parent.form;

import common.struts.BaseForm;
import enhance.kac.dashboard.parent.dto.DashboardDTO;
/**
 * 대시보드 부모창 Form
 * @author kim21017
 * @version $Id: DashboardForm.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 * @struts.form name="dashboardForm"
 * */

public class DashboardForm extends BaseForm{
	
	private DashboardDTO dashboardDTO = new DashboardDTO();
	
	public DashboardDTO getDashboardDTO() {
		return dashboardDTO;
	}

	public void setDashboardDTO(DashboardDTO dashboardDTO) {
		this.dashboardDTO = dashboardDTO;
	}
	
}
