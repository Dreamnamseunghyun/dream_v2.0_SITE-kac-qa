package enhance.kac.fins.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 비행검사 - 상세 DTO
 * @author  kim21017
 * @version $Id: WorkFinsDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class WorkFinsDetailDTO extends BaseDTO
{
	/** 요청ID */
	private String finslstId 					= "";
	/** 요청ID */
	private String finsStatus 					= "";
	/** 요청ID */
	private String equipId 					= "";
	/** 요청ID */
	private String eqLocId 					= "";
	/** 요청ID */
	private String deptId 					= "";
	/** 요청ID */
	private String examBy 					= "";
	/** 요청ID */
	private String finsDesc 					= "";
	/** 요청ID */
	private String finsStatusDesc 					= "";
	/** 요청ID */
	private String equipDesc 					= "";
	/** 요청ID */
	private String eqLocDesc 					= "";
	/** 요청ID */
	private String finsType 					= "";
	/** 요청ID */
	private String deptDesc 					= "";
	/** 요청ID */
	private String mainPlanDate 					= "";
	/** 요청ID */
	private String minPlanDate 					= "";
	/** 요청ID */
	private String startDate 					= "";
	/** 요청ID */
	private String startTime 					= "";
	/** 요청ID */
	private String examByName 					= "";
	/** 요청ID */
	private String endDate 					= "";
	/** 요청ID */
	private String endTime 					= "";
	/** 요청ID */
	private String remark 					= "";
	   /** 요청ID */
    private String finsPassStatus                   = "";
    /** 요청ID */
    private String finsPassStatusDesc                   = "";
    /** 검사예정일 */
    private String insPlanDate			 = "";
    /** 검사예정일 수정일 */
    private String planUpdateDate		 = "";
    
	public String getPlanUpdateDate() {
		return planUpdateDate;
	}
	public void setPlanUpdateDate(String planUpdateDate) {
		this.planUpdateDate = planUpdateDate;
	}
	public String getInsPlanDate() {
		return insPlanDate;
	}
	public void setInsPlanDate(String insPlanDate) {
		this.insPlanDate = CommonUtil.convertDate(insPlanDate);
	}
	public String getFinsPassStatus()
    {
        return finsPassStatus;
    }
    public void setFinsPassStatus(String finsPassStatus)
    {
        this.finsPassStatus = finsPassStatus;
    }
    public String getFinsPassStatusDesc()
    {
        return finsPassStatusDesc;
    }
    public void setFinsPassStatusDesc(String finsPassStatusDesc)
    {
        this.finsPassStatusDesc = finsPassStatusDesc;
    }
    public String getFinslstId() {
		return finslstId;
	}
	public void setFinslstId(String finslstId) {
		this.finslstId = finslstId;
	}
	public String getFinsStatus() {
		return finsStatus;
	}
	public void setFinsStatus(String finsStatus) {
		this.finsStatus = finsStatus;
	}
	
	public String getDeptId() {
		return deptId;
	}
	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	public String getExamBy() {
		return examBy;
	}
	public void setExamBy(String examBy) {
		this.examBy = examBy;
	}
	public String getFinsDesc() {
		return finsDesc;
	}
	public void setFinsDesc(String finsDesc) {
		this.finsDesc = finsDesc;
	}
	public String getFinsStatusDesc() {
		return finsStatusDesc;
	}
	public void setFinsStatusDesc(String finsStatusDesc) {
		this.finsStatusDesc = finsStatusDesc;
	}
	
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getEqLocId() {
		return eqLocId;
	}
	public void setEqLocId(String eqLocId) {
		this.eqLocId = eqLocId;
	}
	public String getEquipDesc() {
		return equipDesc;
	}
	public void setEquipDesc(String equipDesc) {
		this.equipDesc = equipDesc;
	}
	public String getEqLocDesc() {
		return eqLocDesc;
	}
	public void setEqLocDesc(String eqLocDesc) {
		this.eqLocDesc = eqLocDesc;
	}
	public String getFinsType() {
		return finsType;
	}
	public void setFinsType(String finsType) {
		this.finsType = finsType;
	}
	public String getDeptDesc() {
		return deptDesc;
	}
	public void setDeptDesc(String deptDesc) {
		this.deptDesc = deptDesc;
	}
	public String getMainPlanDate() {
		return mainPlanDate;
	}
	public void setMainPlanDate(String mainPlanDate) {
		this.mainPlanDate = CommonUtil.convertDate(mainPlanDate);
	}
	public String getMinPlanDate() {
		return minPlanDate;
	}
	public void setMinPlanDate(String minPlanDate) {
		this.minPlanDate =  CommonUtil.convertDate(minPlanDate);
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = CommonUtil.convertDate(startDate);
	}
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = CommonUtil.convertTime(startTime) ;
	}
	public String getExamByName() {
		return examByName;
	}
	public void setExamByName(String examByName) {
		this.examByName = examByName;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = CommonUtil.convertDate(endDate);
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = CommonUtil.convertDate(endTime);
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	
}
