package enhance.kac.dashboard.parent.dto;

import common.bean.BaseDTO;
/**
 * 대시보드  DTO
 * @author kim21017
 * @version $Id: DashboardCommonDTO.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 *
 */
public class DashboardDTO extends BaseDTO
{
	/** Filter 시작일  */
	private String filterStartDate			= "";
	/** Filter  종료일 */
	private String filterEndDate			= "";
	
	public String getFilterStartDate() {
		return filterStartDate;
	}
	public void setFilterStartDate(String filterStartDate) {
		this.filterStartDate = filterStartDate;
	}
	public String getFilterEndDate() {
		return filterEndDate;
	}
	public void setFilterEndDate(String filterEndDate) {
		this.filterEndDate = filterEndDate;
	}
	
}
