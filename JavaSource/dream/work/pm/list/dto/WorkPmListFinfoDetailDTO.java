package dream.work.pm.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 기술성능기록부 항목 상세 DTO
 * @author  jung7126
 * @version $Id: WorkPmListFinfoDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class WorkPmListFinfoDetailDTO extends BaseDTO
{
	/** 항목 종류 */
	private String finsType = "";
	
	private String finsTypeDesc	= "";
	/** 최대값 계산수식 */
	private String maxArithType = "";
	
	private String maxArithTypeDesc = "";
	/** 최소값 계산수식 */
	private String minArithType = "";
	
	private String minArithTypeDesc = "";
	/** 최대값 계산값 */
	private String maxArith = "";
	/** 최소값 계산값 */
	private String minArith = "";
	/** 최대계산치(수식적용값) */
	private String maxArithVal = "";
	/** 최소계산치(수식적용값) */
	private String minArithVal = "";
	/** 성능점검항목 여부 */
	private String isFuncins = "";
	/** 설비정지 여부 */
	private String isStopeq = "";
	/** 강제항목 여부 */
	private String isForce = "";
	/** 사용량 주기 */
	private String usage = "";
	/** 시간 주기종류 (D, W, M, Y) */
	private String periodType = "";
	
	private String periodTypeDesc	= "";
	/** 시간 주기 */
	private String cycle = "";
	/** Schedule Type */
	private String scheduleType = "";
	
	private String scheduleTypeDesc	= "";
	/** 점검Mstr ID */
	private String pmId = "";
	/** 점검항목 NO */
	private String pmPointNo = "";
	/** 점검항목 ID */
	private String pmPointId = "";
	/** 기성기표준항목 ID */
	private String steqpointId = "";
	/** 회사코드 */
	private String compNo = "";
	
	
	public String getFinsTypeDesc() {
		return finsTypeDesc;
	}
	public void setFinsTypeDesc(String finsTypeDesc) {
		this.finsTypeDesc = finsTypeDesc;
	}
	public String getFinsType() {
		return finsType;
	}
	public void setFinsType(String finsType) {
		this.finsType = finsType;
	}
	public String getMaxArithType() {
		return maxArithType;
	}
	public void setMaxArithType(String maxArithType) {
		this.maxArithType = maxArithType;
	}
	public String getMaxArithTypeDesc() {
		return maxArithTypeDesc;
	}
	public void setMaxArithTypeDesc(String maxArithTypeDesc) {
		this.maxArithTypeDesc = maxArithTypeDesc;
	}
	public String getMinArithType() {
		return minArithType;
	}
	public void setMinArithType(String minArithType) {
		this.minArithType = minArithType;
	}
	public String getMinArithTypeDesc() {
		return minArithTypeDesc;
	}
	public void setMinArithTypeDesc(String minArithTypeDesc) {
		this.minArithTypeDesc = minArithTypeDesc;
	}
	public String getMaxArith() {
		return maxArith;
	}
	public void setMaxArith(String maxArith) {
		this.maxArith = CommonUtil.convertMoney(maxArith);
	}
	public String getMinArith() {
		return minArith;
	}
	public void setMinArith(String minArith) {
		this.minArith = CommonUtil.convertMoney(minArith);
	}
	public String getIsFuncins() {
		return isFuncins;
	}
	public void setIsFuncins(String isFuncins) {
		this.isFuncins = isFuncins;
	}
	public String getIsStopeq() {
		return isStopeq;
	}
	public void setIsStopeq(String isStopeq) {
		this.isStopeq = isStopeq;
	}
	public String getIsForce() {
		return isForce;
	}
	public void setIsForce(String isForce) {
		this.isForce = isForce;
	}
	public String getUsage() {
		return usage;
	}
	public void setUsage(String usage) {
		this.usage =  CommonUtil.convertMoney(usage);
	}
	public String getPeriodType() {
		return periodType;
	}
	public void setPeriodType(String periodType) {
		this.periodType = periodType;
	}
	public String getPeriodTypeDesc() {
		return periodTypeDesc;
	}
	public void setPeriodTypeDesc(String periodTypeDesc) {
		this.periodTypeDesc = periodTypeDesc;
	}
	public String getCycle() {
		return cycle;
	}
	public void setCycle(String cycle) {
		this.cycle = CommonUtil.convertMoney(cycle);
	}
	public String getScheduleType() {
		return scheduleType;
	}
	public void setScheduleType(String scheduleType) {
		this.scheduleType = scheduleType;
	}
	public String getScheduleTypeDesc() {
		return scheduleTypeDesc;
	}
	public void setScheduleTypeDesc(String scheduleTypeDesc) {
		this.scheduleTypeDesc = scheduleTypeDesc;
	}
	public String getPmId() {
		return pmId;
	}
	public void setPmId(String pmId) {
		this.pmId = pmId;
	}
	public String getPmPointNo() {
		return pmPointNo;
	}
	public void setPmPointNo(String pmPointNo) {
		this.pmPointNo = pmPointNo;
	}
	public String getPmPointId() {
		return pmPointId;
	}
	public void setPmPointId(String pmPointId) {
		this.pmPointId = pmPointId;
	}
	public String getSteqpointId() {
		return steqpointId;
	}
	public void setSteqpointId(String steqpointId) {
		this.steqpointId = steqpointId;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}

	public String getMaxArithVal() {
		return maxArithVal;
	}

	public void setMaxArithVal(String maxArithVal) {
		this.maxArithVal = maxArithVal;
	}

	public String getMinArithVal() {
		return minArithVal;
	}

	public void setMinArithVal(String minArithVal) {
		this.minArithVal = minArithVal;
	}
}