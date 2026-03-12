package enhance.dymos.makpi.mamonlocdn.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 월간보전지표 DTO
 * @author  kim21017
 * @version $Id: MaMonLocDnChartDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaMonLocDnChartDTO extends BaseDTO
{
	/** 필터-공장아이디 */
	private String filterPlantDesc 		= "";
	/** 필터-공장명 */
	private String filterPlantId 		= "";
	/** 필터-일자 */
	private String filterWrkDate 		= "";
	/** 공장코드 */
	private String compNo				= "";
	/** 년월 */
	private String yyyymm				= "";
	/** 공장 */
	private String plant				= "";
	/** 지수 */
	private String kpiMpoint	 		= "";
	
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getYyyymm() {
		return yyyymm;
	}
	public void setYyyymm(String yyyymm) {
		this.yyyymm = yyyymm;
	}
	public String getPlant() {
		return plant;
	}
	public void setPlant(String plant) {
		this.plant = plant;
	}
	public String getKpiMpoint() {
		return kpiMpoint;
	}
	public void setKpiMpoint(String kpiMpoint) {
		this.kpiMpoint = kpiMpoint;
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
