package enhance.dymos.makpi.maiv.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 투자지표 DTO
 * @author  kim21017
 * @version $Id: MaIvChartDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaIvChartDTO extends BaseDTO
{
	/** 필터-공장아이디 */
	private String filterPlantDesc 		= "";
	/** 필터-공장명 */
	private String filterPlantId 		= "";
	/** 필터-일자 */
	private String filterWrkDate 		= "";
	/** 클릭한 line id */
	private String clickedLineId 		= "";
	/** 클릭한 plant id */
	private String clickedPlantId 		= "";
	
	public String getClickedPlantId() {
		return clickedPlantId;
	}
	public void setClickedPlantId(String clickedPlantId) {
		this.clickedPlantId = clickedPlantId;
	}
	public String getClickedLineId() {
		return clickedLineId;
	}
	public void setClickedLineId(String clickedLineId) {
		this.clickedLineId = clickedLineId;
	}
	public String getFilterPlantDesc() {
		return filterPlantDesc;
	}
	public void setFilterPlantDesc(String filterPlantDesc) {
		this.filterPlantDesc = filterPlantDesc;
	}
	public String getFilterPlantId() {
		return filterPlantId;
	}
	public void setFilterPlantId(String filterPlantId) {
		this.filterPlantId = filterPlantId;
	}
	public String getFilterWrkDate() {
		return filterWrkDate;
	}
	public void setFilterWrkDate(String filterWrkDate) {
		this.filterWrkDate = CommonUtil.convertDate(filterWrkDate);
	}
}
