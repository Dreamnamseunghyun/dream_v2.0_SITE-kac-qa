package enhance.dymos.makpi.mabmmonth.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 예방점검경향분석 DTO
 * @author  kim21017
 * @version $Id: MaBmMonthChartDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaBmMonthChartDTO extends BaseDTO
{
	/** 필터-공장 */
	private String filterPlantId			= "";
	/** 필터-공장명 */
	private String filterPlantDesc			= "";
	/** 필터-년도 */
	private String filterWrkDate			= "";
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
	public String getFilterWrkDate() {
		return filterWrkDate;
	}
	public void setFilterWrkDate(String filterWrkDate) {
		this.filterWrkDate = CommonUtil.convertDate(filterWrkDate);
	}
	
	
}
