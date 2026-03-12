package enhance.dymos.mamt.magoal.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class MaMtGoalDetailDTO extends BaseDTO
{
    /** 실적값 */
    private String avalue = "";
    /** 목표값 */
    private String pvalue = "";
    /** 보전목표항목 */
    private String mtpoint = "";
    /** 보전목표항목명 */
    private String mtpointDesc  = "";
    /** 공장구분 */
    private String plant = "";
    /** 공장구분명 */
    private String plantDesc    = "";
    /** 일별라인가동ID */
    private String mtpointId = "";
    
	/** 회사코드 */
	private String compNo 					= "";
	 /** 월별예산계획코드 */
    private String bgtPlanId				= "";
    /** 계정코드 */
    private String accountNo				= "";
    /** 계정명 */
    private String accountDesc				= "";
    /** 년 */
    private String yyyymm					= "";
    /** 계획금액 */
    private String planAmt					= "";
    /** 마지막 수정일자 */
    private String updDate					= "";
    /** 마지막 수정자 */
    private String updBy					= "";
    /** 배정금액 */
    private String assignAmt				= "";
    /** 비고 */
    private String remark					= "";
    /**  */
    private String updById					= "";
    
    
	public String getAvalue()
    {
        return avalue;
    }
    public void setAvalue(String avalue)
    {
        this.avalue = avalue;
    }
    public String getPvalue()
    {
        return pvalue;
    }
    public void setPvalue(String pvalue)
    {
        this.pvalue = CommonUtil.convertMoney(pvalue);
    }
    public String getMtpoint()
    {
        return mtpoint;
    }
    public void setMtpoint(String mtpoint)
    {
        this.mtpoint = mtpoint;
    }
    public String getMtpointDesc()
    {
        return mtpointDesc;
    }
    public void setMtpointDesc(String mtpointDesc)
    {
        this.mtpointDesc = mtpointDesc;
    }
    public String getPlant()
    {
        return plant;
    }
    public void setPlant(String plant)
    {
        this.plant = plant;
    }
    public String getPlantDesc()
    {
        return plantDesc;
    }
    public void setPlantDesc(String plantDesc)
    {
        this.plantDesc = plantDesc;
    }
    public String getMtpointId()
    {
        return mtpointId;
    }
    public void setMtpointId(String mtpointId)
    {
        this.mtpointId = mtpointId;
    }
    public String getUpdById() {
		return updById;
	}
	public void setUpdById(String updById) {
		this.updById = updById;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getAssignAmt() {
		return assignAmt;
	}
	public void setAssignAmt(String assignAmt) {
		this.assignAmt = CommonUtil.convertMoney(assignAmt);
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getBgtPlanId() {
		return bgtPlanId;
	}
	public void setBgtPlanId(String bgtPlanId) {
		this.bgtPlanId = bgtPlanId;
	}
	public String getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	public String getAccountDesc() {
		return accountDesc;
	}
	public void setAccountDesc(String accountDesc) {
		this.accountDesc = accountDesc;
	}
	public String getYyyymm() {
		return yyyymm;
	}
	public void setYyyymm(String yyyymm) {
		this.yyyymm = CommonUtil.convertDate(yyyymm);
	}
	public String getPlanAmt() {
		return planAmt;
	}
	public void setPlanAmt(String planAmt) {
		this.planAmt = CommonUtil.convertMoney(planAmt);
	}
	public String getUpdDate() {
		return updDate;
	}
	public void setUpdDate(String updDate) {
		this.updDate = CommonUtil.convertDate(updDate);
	}
	public String getUpdBy() {
		return updBy;
	}
	public void setUpdBy(String updBy) {
		this.updBy = updBy;
	}
    
}
