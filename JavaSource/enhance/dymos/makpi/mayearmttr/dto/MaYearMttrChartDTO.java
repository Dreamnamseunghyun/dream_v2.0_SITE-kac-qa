package enhance.dymos.makpi.mayearmttr.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 연간Mttr,Mtbf지표 DTO
 * @author  kim21017
 * @version $Id: MaYearMttrChartDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaYearMttrChartDTO extends BaseDTO
{
	/** 필터-공장아이디 */
	private String filterPlantDesc 		= "";
	/** 필터-공장명 */
	private String filterPlantId 		= "";
	/** 필터-일자 */
	private String filterWrkDate 		= "";
	/** mttr - 클릭한 eqLocId*/
	private String mttrEqLocId	 		= "";
	/** mtbf - 클릭한 eqLocId */
	private String mtbfEqLocId 			= "";
	
	public String getMttrEqLocId() {
		return mttrEqLocId;
	}
	public void setMttrEqLocId(String mttrEqLocId) {
		this.mttrEqLocId = mttrEqLocId;
	}
	public String getMtbfEqLocId() {
		return mtbfEqLocId;
	}
	public void setMtbfEqLocId(String mtbfEqLocId) {
		this.mtbfEqLocId = mtbfEqLocId;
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
