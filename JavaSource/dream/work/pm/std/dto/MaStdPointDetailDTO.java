package dream.work.pm.std.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 표준항목 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class MaStdPointDetailDTO extends BaseDTO
{
	/** 점검Id */
	private String stWrkPointId				= "";
	/** 점검순서 */
	private String stepNum 					= "";
	/** 점검부위 */
	private String eqAsmbDesc 				= "";
	/** 점검부위 */
	private String eqAsmbId                 = "";
	/** 점검항목 */
	private String checkPoint 				= "";
	/** 점검방법 */
	private String checkMethod 				= "";
	/** 적정기준 */
	private String fitBasis 				= "";
	/** 수치판정구분명 */
	private String checkTypeDesc            = "";
	/** 수치판정구분 */
	private String checkType                = "";
	/** 비고 */
	private String remark 				= "";
	/** 단위 */
	private String uom                  = "";
	/** 사용여부 */
	private String isActive             = "";
	/** PM ID */
	private String pmId                 = "";
	
	private String checkMin             = "";
	
	private String checkMax             = "";
	
	private String checkBasisVal        = "";

	private String stdCheckPointNo      = "";
	
	private String cycle            	= "";
	
	private String periodTypeDesc       = "";
	
	private String periodType           = "";
	
	private String usage            	= "";
	
	private String isForce            	= "";
	
	private String scheduleTypeDesc     = "";
	
	private String scheduleType         = "";
	
	private String stdCheckPointId      = "";
	
	private String isStopEq            	= "";
	
	private String isFins            	= "";
	
	private String isFuncins            = "";
	
    private String minArithType         = "";
    
    private String maxArithType         = "";
	
    private String minArithTypeDesc     = "";
    
    private String maxArithTypeDesc     = "";
    
    private String minArith            	= "";
    
    private String maxArith            	= "";
    /** 비행검사 종류 */
    private String finsType 			= "";
    /** 비행검사종류명 */
    private String finsTypeDesc			= "";
    /** 점검그룹번호 */
    private String stwrkGroupNo			= "";
    
	public String getStwrkGroupNo() {
		return stwrkGroupNo;
	}

	public void setStwrkGroupNo(String stwrkGroupNo) {
		this.stwrkGroupNo = stwrkGroupNo;
	}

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

	public String getMinArithType()
    {
        return minArithType;
    }

    public void setMinArithType(String minArithType)
    {
        this.minArithType = minArithType;
    }

    public String getMaxArithType()
    {
        return maxArithType;
    }

    public void setMaxArithType(String maxArithType)
    {
        this.maxArithType = maxArithType;
    }

    public String getMinArithTypeDesc()
    {
        return minArithTypeDesc;
    }

    public void setMinArithTypeDesc(String minArithTypeDesc)
    {
        this.minArithTypeDesc = minArithTypeDesc;
    }

    public String getMaxArithTypeDesc()
    {
        return maxArithTypeDesc;
    }

    public void setMaxArithTypeDesc(String maxArithTypeDesc)
    {
        this.maxArithTypeDesc = maxArithTypeDesc;
    }

    public String getMinArith()
    {
        return minArith;
    }

    public void setMinArith(String minArith)
    {
        this.minArith = minArith;
    }

    public String getMaxArith()
    {
        return maxArith;
    }

    public void setMaxArith(String maxArith)
    {
        this.maxArith = maxArith;
    }

    public String getIsFuncins() {
		return isFuncins;
	}

	public void setIsFuncins(String isFuncins) {
		this.isFuncins = isFuncins;
	}

	public String getIsStopEq() {
		return isStopEq;
	}

	public void setIsStopEq(String isStopEq) {
		this.isStopEq = isStopEq;
	}

	public String getIsFins() {
		return isFins;
	}

	public void setIsFins(String isFins) {
		this.isFins = isFins;
	}

	public String getStdCheckPointId() {
		return stdCheckPointId;
	}

	public void setStdCheckPointId(String stdCheckPointId) {
		this.stdCheckPointId = stdCheckPointId;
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

	public String getStdCheckPointNo() {
		return stdCheckPointNo;
	}

	public void setStdCheckPointNo(String stdCheckPointNo) {
		this.stdCheckPointNo = stdCheckPointNo;
	}

	public String getStWrkPointId() {
		return stWrkPointId;
	}

	public void setStWrkPointId(String stWrkPointId) {
		this.stWrkPointId = stWrkPointId;
	}

	public String getStepNum() {
		return stepNum;
	}

	public void setStepNum(String stepNum) {
		this.stepNum = CommonUtil.convertMoney(stepNum);
	}

	public String getEqAsmbDesc() {
		return eqAsmbDesc;
	}

	public void setEqAsmbDesc(String eqAsmbDesc) {
		this.eqAsmbDesc = eqAsmbDesc;
	}

	public String getEqAsmbId() {
		return eqAsmbId;
	}

	public void setEqAsmbId(String eqAsmbId) {
		this.eqAsmbId = eqAsmbId;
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

	public String getPmId() {
		return pmId;
	}

	public void setPmId(String pmId) {
		this.pmId = pmId;
	}

	public String getCheckMin() {
		return checkMin;
	}

	public void setCheckMin(String checkMin) {
		this.checkMin = CommonUtil.convertMoney(checkMin);
	}

	public String getCheckMax() {
		return checkMax;
	}

	public void setCheckMax(String checkMax) {
		this.checkMax = CommonUtil.convertMoney(checkMax);
	}

	public String getCheckBasisVal() {
		return checkBasisVal;
	}

	public void setCheckBasisVal(String checkBasisVal) {
		this.checkBasisVal = CommonUtil.convertMoney(checkBasisVal);
	}
	
}
