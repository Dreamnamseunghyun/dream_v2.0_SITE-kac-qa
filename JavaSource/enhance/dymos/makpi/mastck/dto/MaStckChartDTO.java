package enhance.dymos.makpi.mastck.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 재고지표 DTO
 * @author  kim21017
 * @version $Id: MaStckChartDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaStckChartDTO extends BaseDTO
{
	/** 필터-공장아이디 */
	private String filterPlantDesc 		= "";
	/** 필터-공장명 */
	private String filterPlantId 		= "";
	/** 필터-일자 */
	private String filterWrkDate 		= "";
	/** 필터-창고 */
	private String filterWcodeId 		= "";
	/** 필터-창고명 */
	private String filterWcodeDesc 		= "";
	
	public String getFilterWcodeId() {
		return filterWcodeId;
	}
	public void setFilterWcodeId(String filterWcodeId) {
		this.filterWcodeId = filterWcodeId;
	}
	public String getFilterWcodeDesc() {
		return filterWcodeDesc;
	}
	public void setFilterWcodeDesc(String filterWcodeDesc) {
		this.filterWcodeDesc = filterWcodeDesc;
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
