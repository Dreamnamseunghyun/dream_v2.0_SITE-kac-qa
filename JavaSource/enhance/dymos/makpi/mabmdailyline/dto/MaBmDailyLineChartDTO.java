package enhance.dymos.makpi.mabmdailyline.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 일별 BD 지표 (라인별) DTO
 * @author  kim21017
 * @version $Id: MaBmDailyLineChartDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaBmDailyLineChartDTO extends BaseDTO
{
	/** 필터-공장아이디 */
	private String filterPlantDesc 		= "";
	/** 필터-공장명 */
	private String filterPlantId 		= "";
	/** 필터-일자 */
	private String filterYyyymm 		= "";
	/** 클릭한 위치 id */
	private String eqLocId				= "";
	
	public String getEqLocId() {
		return eqLocId;
	}
	public void setEqLocId(String eqLocId) {
		this.eqLocId = eqLocId;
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
	public String getFilterYyyymm() {
		return filterYyyymm;
	}
	public void setFilterYyyymm(String filterYyyymm) {
		this.filterYyyymm = CommonUtil.convertDate(filterYyyymm);
	}
	
}
