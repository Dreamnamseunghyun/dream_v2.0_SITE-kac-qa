package enhance.kac.rcm.pmtask.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * RCM 예방업무적용 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class RcmPmtaskPointDetailDTO extends BaseDTO
{
	/** 예방업무적용Id */
	private String rcmpmtaskPointId		= "";
	/** 점검항목Id */
	private String stwrkPointId			= "";
	/** 점검항목No */		
	private String stwrkPointNo         = "";
	/** 표준작업No */
	private String stwrkNo				= "";
	/** 표준작업명 */
	private String stwrkDesc			= "";
	/** 점검부위ID */
	private String eqAsmbId             = "";
	/** 점검부위명 */
	private String eqAsmbDesc 			= "";
	/** 점검항목 */
	private String checkPoint 			= "";
	/** 점검방법 */
	private String checkMethod 			= "";
	/** 적정기준 */
	private String fitBasis 			= "";
	/** 수치판정구분명 */
	private String checkTypeDesc        = "";
	/** 수치판정구분 */
	private String checkType            = "";
	/** 비고 */
	private String remark 				= "";
	/** 단위 */
	private String uom                  = "";
	/** 사용여부 */
	private String isActive             = "";
	/** 최소값 */
	private String checkMin             = "";
	/** 최대값 */
	private String checkMax             = "";
	/** 기준값 */
	private String checkBasisVal        = "";
	/** 주기 */
	private String cycle            	= "";
	/** 주기구분명 */
	private String periodTypeDesc       = "";
	/** 주기구분ID */
	private String periodType           = "";
	/** 사용량 */
	private String usage            	= "";
	/** 필수검사항목여부 */
	private String isForce            	= "";
	/** 사용량/시간 구분명 */
	private String scheduleTypeDesc     = "";
	/** 사용량/시간 구분ID */
	private String scheduleType         = "";
	/** 운영중지항목여부 */
	private String isStopEq            	= "";
	/** 성능확인점검여부 */
	private String isFuncins            = "";
	/** 비행검사항목 */
	private String finsType 	        = "";
	/** 비행검사항목 */	
	private String finsTypeDesc         = "";
	
	public String getFinsType() {
		return finsType;
	}
	public void setFinsType(String finsType) {
		this.finsType = finsType;
	}
	public String getFinsTypeDesc() {
		return finsTypeDesc;
	}
	public void setFinsTypeDesc(String finsTypeDesc) {
		this.finsTypeDesc = finsTypeDesc;
	}
	public String getStwrkDesc() {
		return stwrkDesc;
	}
	public void setStwrkDesc(String stwrkDesc) {
		this.stwrkDesc = stwrkDesc;
	}
	public String getRcmpmtaskPointId() {
		return rcmpmtaskPointId;
	}
	public void setRcmpmtaskPointId(String rcmpmtaskPointId) {
		this.rcmpmtaskPointId = rcmpmtaskPointId;
	}
	public String getStwrkPointId() {
		return stwrkPointId;
	}
	public void setStwrkPointId(String stwrkPointId) {
		this.stwrkPointId = stwrkPointId;
	}
	public String getStwrkPointNo() {
		return stwrkPointNo;
	}
	public void setStwrkPointNo(String stwrkPointNo) {
		this.stwrkPointNo = stwrkPointNo;
	}
	public String getStwrkNo() {
		return stwrkNo;
	}
	public void setStwrkNo(String stwrkNo) {
		this.stwrkNo = stwrkNo;
	}
	public String getEqAsmbId() {
		return eqAsmbId;
	}
	public void setEqAsmbId(String eqAsmbId) {
		this.eqAsmbId = eqAsmbId;
	}
	public String getEqAsmbDesc() {
		return eqAsmbDesc;
	}
	public void setEqAsmbDesc(String eqAsmbDesc) {
		this.eqAsmbDesc = eqAsmbDesc;
	}
	public String getCheckPoint() {
		return checkPoint;
	}
	public void setCheckPoint(String checkPoint) {
		this.checkPoint = checkPoint;
	}
	public String getCheckMethod() {
		return checkMethod;
	}
	public void setCheckMethod(String checkMethod) {
		this.checkMethod = checkMethod;
	}
	public String getFitBasis() {
		return fitBasis;
	}
	public void setFitBasis(String fitBasis) {
		this.fitBasis = fitBasis;
	}
	public String getCheckTypeDesc() {
		return checkTypeDesc;
	}
	public void setCheckTypeDesc(String checkTypeDesc) {
		this.checkTypeDesc = checkTypeDesc;
	}
	public String getCheckType() {
		return checkType;
	}
	public void setCheckType(String checkType) {
		this.checkType = checkType;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getIsActive() {
		return isActive;
	}
	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}
	public String getCheckMin() {
		return checkMin;
	}
	public void setCheckMin(String checkMin) {
		this.checkMin = checkMin;
	}
	public String getCheckMax() {
		return checkMax;
	}
	public void setCheckMax(String checkMax) {
		this.checkMax = checkMax;
	}
	public String getCheckBasisVal() {
		return checkBasisVal;
	}
	public void setCheckBasisVal(String checkBasisVal) {
		this.checkBasisVal = checkBasisVal;
	}
	public String getCycle() {
		return cycle;
	}
	public void setCycle(String cycle) {
		this.cycle = cycle;
	}
	public String getPeriodTypeDesc() {
		return periodTypeDesc;
	}
	public void setPeriodTypeDesc(String periodTypeDesc) {
		this.periodTypeDesc = periodTypeDesc;
	}
	public String getPeriodType() {
		return periodType;
	}
	public void setPeriodType(String periodType) {
		this.periodType = periodType;
	}
	public String getUsage() {
		return usage;
	}
	public void setUsage(String usage) {
		this.usage = usage;
	}
	public String getIsForce() {
		return isForce;
	}
	public void setIsForce(String isForce) {
		this.isForce = isForce;
	}
	public String getScheduleTypeDesc() {
		return scheduleTypeDesc;
	}
	public void setScheduleTypeDesc(String scheduleTypeDesc) {
		this.scheduleTypeDesc = scheduleTypeDesc;
	}
	public String getScheduleType() {
		return scheduleType;
	}
	public void setScheduleType(String scheduleType) {
		this.scheduleType = scheduleType;
	}
	public String getIsStopEq() {
		return isStopEq;
	}
	public void setIsStopEq(String isStopEq) {
		this.isStopEq = isStopEq;
	}
	public String getIsFuncins() {
		return isFuncins;
	}
	public void setIsFuncins(String isFuncins) {
		this.isFuncins = isFuncins;
	}
	
}
