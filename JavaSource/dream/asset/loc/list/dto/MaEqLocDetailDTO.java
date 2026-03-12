package dream.asset.loc.list.dto;

import common.bean.BaseDTO;

/**
 * 설비위치 - 상세
 * @author  kim21017
 * @version $Id: MaEqLocDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class MaEqLocDetailDTO extends BaseDTO
{
	/** 위치분류ID */
	private String eqLocId 			= "";
	/** 위치코드 */
	private String eqLocNo 			= "";
	/** 위치명 */
	private String eqLocDesc 		= "";
	/** 상위위치분류ID */
	private String peqLocId 		= "";
	/** 상위위치분류명 */
	private String peqLocDesc 		= "";
	/** 위치분류구분 */
	private String levelType		= "";
	/** 위치분류구분명 */
	private String levelTypeDesc 	= "";
	/** 레벨 */
	private String level 			= "";
	/** 순서 */
	private String ordNo 			= "";
	/** 가동시간을 관리하는 위치여부 */
	private String isOperation 			= "";
	/** KPI지표를 집계하는 위치여부 */
	private String isKpi 			= "";
	/** 사용여부 */
	private String isUse 			= "";
	/** 공장코드 */
	private String plant 			= "";
	/** 공장명 */
	private String plantDesc		= "";
	/** CP ID */
	private String ctCtrId 			= "";
	/** CP명 */
	private String ctCtrDesc		= "";
	/** Mes Line ID */
	private String mesLineId		= "";
	/** Mes Line 명 */
	private String mesLineDesc		= "";
	/** 비고 */
	private String remark			= "";
	/** 1교대(주간조) */
	private String dayRunTime		= "";
	/** 2교대(야간조) */
	private String nightRunTime		= "";
	/** 3교대(새벽조) */
	private String extraRunTime		= "";
	/** 3교대(새벽조) */
	private String airportCode		= "";
	/** 3교대(새벽조) */
	private String airportCodeDesc	= "";
	
	public String getAirportCode() {
		return airportCode;
	}
	public void setAirportCode(String airportCode) {
		this.airportCode = airportCode;
	}
	public String getAirportCodeDesc() {
		return airportCodeDesc;
	}
	public void setAirportCodeDesc(String airportCodeDesc) {
		this.airportCodeDesc = airportCodeDesc;
	}
	public String getMesLineId() {
		return mesLineId;
	}
	public void setMesLineId(String mesLineId) {
		this.mesLineId = mesLineId;
	}
	public String getMesLineDesc() {
		return mesLineDesc;
	}
	public void setMesLineDesc(String mesLineDesc) {
		this.mesLineDesc = mesLineDesc;
	}
	public String getCtCtrId() {
		return ctCtrId;
	}
	public void setCtCtrId(String ctCtrId) {
		this.ctCtrId = ctCtrId;
	}
	public String getCtCtrDesc() {
		return ctCtrDesc;
	}
	public void setCtCtrDesc(String ctCtrDesc) {
		this.ctCtrDesc = ctCtrDesc;
	}
	public String getPlant() {
		return plant;
	}
	public void setPlant(String plant) {
		this.plant = plant;
	}
	public String getPlantDesc() {
		return plantDesc;
	}
	public void setPlantDesc(String plantDesc) {
		this.plantDesc = plantDesc;
	}
	public String getLevel() {
		return level;
	}
	public void setLevel(String level) {
		this.level = level;
	}
	public String getEqLocId() {
		return eqLocId;
	}
	public void setEqLocId(String eqLocId) {
		this.eqLocId = eqLocId;
	}
	public String getEqLocNo() {
		return eqLocNo;
	}
	public void setEqLocNo(String eqLocNo) {
		this.eqLocNo = eqLocNo;
	}
	public String getEqLocDesc() {
		return eqLocDesc;
	}
	public void setEqLocDesc(String eqLocDesc) {
		this.eqLocDesc = eqLocDesc;
	}
	public String getPeqLocId() {
		return peqLocId;
	}
	public void setPeqLocId(String peqLocId) {
		this.peqLocId = peqLocId;
	}
	public String getPeqLocDesc() {
		return peqLocDesc;
	}
	public void setPeqLocDesc(String peqLocDesc) {
		this.peqLocDesc = peqLocDesc;
	}
	public String getLevelType() {
		return levelType;
	}
	public void setLevelType(String levelType) {
		this.levelType = levelType;
	}
	public String getLevelTypeDesc() {
		return levelTypeDesc;
	}
	public void setLevelTypeDesc(String levelTypeDesc) {
		this.levelTypeDesc = levelTypeDesc;
	}
	public String getOrdNo() {
		return ordNo;
	}
	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}
	public String getIsUse() {
		return isUse;
	}
	public void setIsUse(String isUse) {
		this.isUse = isUse;
	}
	public String getIsOperation() {
		return isOperation;
	}
	public void setIsOperation(String isOperation) {
		this.isOperation = isOperation;
	}
	public String getIsKpi() {
		return isKpi;
	}
	public void setIsKpi(String isKpi) {
		this.isKpi = isKpi;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getDayRunTime() {
		return dayRunTime;
	}
	public void setDayRunTime(String dayRunTime) {
		this.dayRunTime = dayRunTime;
	}
	public String getNightRunTime() {
		return nightRunTime;
	}
	public void setNightRunTime(String nightRunTime) {
		this.nightRunTime = nightRunTime;
	}
	public String getExtraRunTime() {
		return extraRunTime;
	}
	public void setExtraRunTime(String extraRunTime) {
		this.extraRunTime = extraRunTime;
	}
	
}
