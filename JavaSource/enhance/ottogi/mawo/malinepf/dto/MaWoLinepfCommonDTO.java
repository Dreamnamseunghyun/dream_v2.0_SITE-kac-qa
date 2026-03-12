package enhance.ottogi.mawo.malinepf.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 라인가동내역 공통 DTO
 * @author  kim21017
 * @version $Id: MaWoLinepfCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaWoLinepfCommonDTO extends BaseDTO
{
	/** 일별라인가동내역KEY */
	private String poplnrunlistId = "";
	/**  */
	private String poplnbmlistId = "";
	/** 공장 */
	private String plant = "";
	/** 일자 */
	private String workDate	= "";
	/** 과  */
	private String deptNo	= "";
	/** 라인 */
	private String popLine	= "";
	

	
	/** 일자 from */
	private String workDateFrom = "";
	/** 일자 to */
	private String workDateTo = "";
	/** 과 */
	private String popDeptNo = "";
	/**  */
	private String popDeptDesc	= "";
	/** 공장 */
	private String popPlant = "";
	/**  */
	private String popPlantDesc	 = "";
	
	
	
	public String getPlant() {
		return plant;
	}
	public void setPlant(String plant) {
		this.plant = plant;
	}
	public String getWorkDate() {
		return workDate;
	}
	public void setWorkDate(String workDate) {
		this.workDate = workDate;
	}
	public String getDeptNo() {
		return deptNo;
	}
	public void setDeptNo(String deptNo) {
		this.deptNo = deptNo;
	}
	public String getPopLine() {
		return popLine;
	}
	public void setPopLine(String popLine) {
		this.popLine = popLine;
	}
	public String getWorkDateFrom() {
		return workDateFrom;
	}
	public void setWorkDateFrom(String workDateFrom) {
		this.workDateFrom = workDateFrom;
	}
	public String getWorkDateTo() {
		return workDateTo;
	}
	public void setWorkDateTo(String workDateTo) {
		this.workDateTo = workDateTo;
	}
	public String getPopDeptNo() {
		return popDeptNo;
	}
	public void setPopDeptNo(String popDeptNo) {
		this.popDeptNo = popDeptNo;
	}
	public String getPopDeptDesc() {
		return popDeptDesc;
	}
	public void setPopDeptDesc(String popDeptDesc) {
		this.popDeptDesc = popDeptDesc;
	}
	public String getPopPlant() {
		return popPlant;
	}
	public void setPopPlant(String popPlant) {
		this.popPlant = popPlant;
	}
	public String getPopPlantDesc() {
		return popPlantDesc;
	}
	public void setPopPlantDesc(String popPlantDesc) {
		this.popPlantDesc = popPlantDesc;
	}
	public String getPoplnrunlistId() {
		return poplnrunlistId;
	}
	public void setPoplnrunlistId(String poplnrunlistId) {
		this.poplnrunlistId = poplnrunlistId;
	}
	public String getPoplnbmlistId() {
		return poplnbmlistId;
	}
	public void setPoplnbmlistId(String poplnbmlistId) {
		this.poplnbmlistId = poplnbmlistId;
	}
}
