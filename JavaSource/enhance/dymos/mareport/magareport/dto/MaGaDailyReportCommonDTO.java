package enhance.dymos.mareport.magareport.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 조지아 레포트 DTO
 * @author  kim21017
 * @version $Id: MaGaDailyReportCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaGaDailyReportCommonDTO extends BaseDTO
{
	private String filterDate       = "";
	private String filterTime       = "";
	
	public String getFilterDate() {
		return filterDate;
	}
	public void setFilterDate(String filterDate) {
		this.filterDate = CommonUtil.convertDate(filterDate);
	}
	public String getFilterTime() {
		return filterTime;
	}
	public void setFilterTime(String filterTime) {
		this.filterTime = CommonUtil.convertTime(filterTime);
	}
	
	
}
