package enhance.dymos.mareport.mamtlreport.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 몬테레이 레포트 DTO
 * @author  kim21017
 * @version $Id: MaMtlReportCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaMtlReportCommonDTO extends BaseDTO
{
	private String filterYear       = "";
	private String filterPlantId    = "";
	private String filterPlantDesc  = "";
	
	public String getFilterPlantId() {
		return filterPlantId;
	}

	public void setFilterPlantId(String filterPlantId) {
		this.filterPlantId = filterPlantId;
	}

	public String getFilterPlantDesc() {
		return filterPlantDesc;
	}

	public void setFilterPlantDesc(String filterPlantDesc) {
		this.filterPlantDesc = filterPlantDesc;
	}

	public String getFilterYear() {
		return filterYear;
	}

	public void setFilterYear(String filterYear) {
		this.filterYear = CommonUtil.convertDate(filterYear);
	}
}
