package dream.work.pmi.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 점검작업 - 상세 DTO
 * @author  kim21017
 * @version $Id: WorkPmiDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class WorkPmiDetailDTO extends BaseDTO
{
	/** 점검작업Id */
	private String pminslistId 		= "";
	/** 상태Id */
	private String pmschedStatusId 	= "";
	/** 상태명 */
	private String pmschedStatusDesc	= "";
	/** 설비id */
	private String equipId 			= "";
	/** 설비명 */
	private String equipDesc 		= "";
	/** 위치id */
	private String eqLocId          = "";
	/** 위치 */
	private String eqLocDesc 		= "";
	/** 작업명 */
	private String pmiDesc 			= "";
	/** 작업종류Id */
	private String woTypeId 		= "";
	/** 작업종류명 */
	private String woTypeDesc 		= "";
	/** 담당부서Id */
	private String deptId 			= "";
	/** 담당부서명 */
	private String deptDesc 		= "";
	/** 작업형태Id */
	private String pmTypeId 		= "";
	/** 작업형태명 */
	private String pmTypeDesc 		= "";
	/** 담당자Id */
	private String empId 			= "";
	/** 담당자명 */
	private String empDesc 			= "";
	/** 작업일자 시작일 */
	private String startDate 		= "";
	/** 작업시간 시작시간 */
	private String endDate 			= "";
	/** 작업일자 종료일 */
	private String startTime 		= "";
	/** 작업시간 종료시간 */
	private String endTime 			= "";
	/** 작업시간(분) */
	private String workTime 		= "";
	/** 작업일자 */
	private String wkorDate         = "";
	/** 교대조ID */
	private String shiftTypeId      = "";
	/** 교대조ID명 */
	private String shiftTypeDesc    = "";
	/** 작업그룹Id */
	private String wkCtrId			= "";
	/** 작업그룹명 */
	private String wkCtrDesc		= "";
	/** 비고 */
	private String remark			= "";
	
	private String pmInscchedId     = "";
	
	private String pmId     		= "";
	/** 작업분류*/
	private String workKind        ="";
	/** 작업분류명*/
    private String workKindDesc       ="";
    /** bdlstId*/
    private String bdlstId            ="";
    /** Model*/
    private String model              ="";
    /** 제한합격여부*/
    private String isLimitPass        ="";
    /** 제한합격여부*/
    private String pmPointRsltStatus       ="";
    /** 제한합격여부*/
    private String pmPointRsltStatusDesc   ="";

    /* 목록 조회시 작업결과 컬럼 */ 
    private String listPmPointRsltStatus = "";
    
    /** 담당자 사번*/
    private String empEmpNo   	 ="";
    /** 담당자 부서명*/
    private String empDeptDesc   ="";
    /** 담당자 현장명*/
    private String empEqlocDesc  ="";
    
    /** 변경사유 */
    private String changeReason  ="";

    /** 결재관련 정보 */
    private String apprDate       ="";
    private String apprBy         ="";
    private String reviewDate     ="";
    private String reviewBy       ="";
    
    public String getListPmPointRsltStatus()
    {
        return listPmPointRsltStatus;
    }
    public void setListPmPointRsltStatus(String listPmPointRsltStatus)
    {
        this.listPmPointRsltStatus = listPmPointRsltStatus;
    }
    public String getApprDate()
    {
        return apprDate;
    }
    public void setApprDate(String apprDate)
    {
        this.apprDate = apprDate;
    }
    public String getApprBy()
    {
        return apprBy;
    }
    public void setApprBy(String apprBy)
    {
        this.apprBy = apprBy;
    }
    public String getReviewDate()
    {
        return reviewDate;
    }
    public void setReviewDate(String reviewDate)
    {
        this.reviewDate = reviewDate;
    }
    public String getReviewBy()
    {
        return reviewBy;
    }
    public void setReviewBy(String reviewBy)
    {
        this.reviewBy = reviewBy;
    }
    public String getChangeReason() {
		return changeReason;
	}
	public void setChangeReason(String changeReason) {
		this.changeReason = changeReason;
	}
	public String getEmpEmpNo() {
		return empEmpNo;
	}
	public void setEmpEmpNo(String empEmpNo) {
		this.empEmpNo = empEmpNo;
	}
	public String getEmpDeptDesc() {
		return empDeptDesc;
	}
	public void setEmpDeptDesc(String empDeptDesc) {
		this.empDeptDesc = empDeptDesc;
	}
	public String getEmpEqlocDesc() {
		return empEqlocDesc;
	}
	public void setEmpEqlocDesc(String empEqlocDesc) {
		this.empEqlocDesc = empEqlocDesc;
	}
	public String getPmPointRsltStatus() {
		return pmPointRsltStatus;
	}
	public void setPmPointRsltStatus(String pmPointRsltStatus) {
		this.pmPointRsltStatus = pmPointRsltStatus;
	}
	public String getPmPointRsltStatusDesc() {
		return pmPointRsltStatusDesc;
	}
	public void setPmPointRsltStatusDesc(String pmPointRsltStatusDesc) {
		this.pmPointRsltStatusDesc = pmPointRsltStatusDesc;
	}
	public String getIsLimitPass() {
		return isLimitPass;
	}
	public void setIsLimitPass(String isLimitPass) {
		this.isLimitPass = isLimitPass;
	}
	public String getPmId() {
		return pmId;
	}
	public void setPmId(String pmId) {
		this.pmId = pmId;
	}
	public String getPmInscchedId() {
		return pmInscchedId;
	}
	public void setPmInscchedId(String pmInscchedId) {
		this.pmInscchedId = pmInscchedId;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getPminslistId() {
		return pminslistId;
	}
	public void setPminslistId(String pminslistId) {
		this.pminslistId = pminslistId;
		super.setAuditKey(pminslistId);
	}
	public String getPmschedStatusId() {
		return pmschedStatusId;
	}
	public void setPmschedStatusId(String pmschedStatusId) {
		this.pmschedStatusId = pmschedStatusId;
	}
	public String getPmschedStatusDesc() {
		return pmschedStatusDesc;
	}
	public void setPmschedStatusDesc(String pmschedStatusDesc) {
		this.pmschedStatusDesc = pmschedStatusDesc;
	}
	public String getPmiDesc() {
		return pmiDesc;
	}
	public void setPmiDesc(String pmiDesc) {
		this.pmiDesc = pmiDesc;
	}
	public String getWkCtrId() {
		return wkCtrId;
	}
	public void setWkCtrId(String wkCtrId) {
		this.wkCtrId = wkCtrId;
	}
	public String getWkCtrDesc() {
		return wkCtrDesc;
	}
	public void setWkCtrDesc(String wkCtrDesc) {
		this.wkCtrDesc = wkCtrDesc;
	}
	public String getEqLocId() {
		return eqLocId;
	}
	public void setEqLocId(String eqLocId) {
		this.eqLocId = eqLocId;
	}
	public String getWkorDate() {
		return wkorDate;
	}
	public void setWkorDate(String wkorDate) {
		this.wkorDate = CommonUtil.convertDate(wkorDate);
	}
	public String getShiftTypeId() {
		return shiftTypeId;
	}
	public void setShiftTypeId(String shiftTypeId) {
		this.shiftTypeId = shiftTypeId;
	}
	public String getShiftTypeDesc() {
		return shiftTypeDesc;
	}
	public void setShiftTypeDesc(String shiftTypeDesc) {
		this.shiftTypeDesc = shiftTypeDesc;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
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
	public String getWoTypeId() {
		return woTypeId;
	}
	public void setWoTypeId(String woTypeId) {
		this.woTypeId = woTypeId;
	}
	public String getWoTypeDesc() {
		return woTypeDesc;
	}
	public void setWoTypeDesc(String woTypeDesc) {
		this.woTypeDesc = woTypeDesc;
	}
	public String getDeptId() {
		return deptId;
	}
	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	public String getDeptDesc() {
		return deptDesc;
	}
	public void setDeptDesc(String deptDesc) {
		this.deptDesc = deptDesc;
	}
	public String getPmTypeId() {
		return pmTypeId;
	}
	public void setPmTypeId(String pmTypeId) {
		this.pmTypeId = pmTypeId;
	}
	public String getPmTypeDesc() {
		return pmTypeDesc;
	}
	public void setPmTypeDesc(String pmTypeDesc) {
		this.pmTypeDesc = pmTypeDesc;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getEmpDesc() {
		return empDesc;
	}
	public void setEmpDesc(String empDesc) {
		this.empDesc = empDesc;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = CommonUtil.convertDate(startDate);
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = CommonUtil.convertDate(endDate);
	}
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = CommonUtil.convertTime(startTime);
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = CommonUtil.convertTime(endTime);
	}
	public String getWorkTime() {
		return workTime;
	}
	public void setWorkTime(String workTime) {
		this.workTime = CommonUtil.convertMoney(workTime);
	}
    public String getWorkKind()
    {
        return workKind;
    }
    public void setWorkKind(String workKind)
    {
        this.workKind = workKind;
    }
    public String getWorkKindDesc()
    {
        return workKindDesc;
    }
    public void setWorkKindDesc(String workKindDesc)
    {
        this.workKindDesc = workKindDesc;
    }
    public String getBdlstId()
    {
        return bdlstId;
    }
    public void setBdlstId(String bdlstId)
    {
        this.bdlstId = bdlstId;
    }
    public String getModel()
    {
        return model;
    }
    public void setModel(String model)
    {
        this.model = model;
    }
}
