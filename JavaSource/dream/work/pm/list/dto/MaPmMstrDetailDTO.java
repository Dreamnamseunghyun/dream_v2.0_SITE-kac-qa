package dream.work.pm.list.dto;

import org.apache.fop.fo.properties.CommonTextDecoration;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 상세 DTO
 * @author  jung7126
 * @version $Id: MaPmMstrDetailDTO.java,v 1.0 2015/12/02 08:44:16 jung7126 Exp $
 * @since   1.0
 *
 */
public class MaPmMstrDetailDTO extends BaseDTO
{
    /** 비고 */
    private String remark = "";
    /** 시행여부 */
    private String isActive = "";
    
    private String initWrkDate = ""; //사용자가 입력한 일자
    private String lastSchDate = ""; //마지막 일정생성 일자-주말보정전, 스베튤 시작은 이 날짜로 시작해야 함.
    private String nextSchDate = ""; //마지막 일정생성 일자-주말보정값..
    
    public String getNextSchDate() {
		return nextSchDate;
	}
	public void setNextSchDate(String nextSchDate) {
		this.nextSchDate = nextSchDate;
	}
	/** 몇일전/몇시간전 자동생성 */
    private String woResBef = "";
    /** 사용량 */
    private String usage = "";
    /** 주기-년,월,주, 일 */
    private String periodType = "";
    
    private String periodTypeDesc   = "";
    /** 주기-기간 */
    private String cycle = "";
    /** 주기-기간 */
    private String cycleDesc = "";
    /** 사용량/시간 구분(T:시간, U:사용량) */
    private String scheduleType = "";
    
    private String scheduleTypeDesc = "";
    /** 작업형태 */
    private String pmType = "";
    
    private String pmTypeDesc   = "";
    /** 부서 */
    private String deptId = "";
    
    private String deptDesc = "";
    /** 설비코드 */
    private String equipId = "";
    
    private String equipDesc    = "";
    /** PM 명 */
    private String description = "";
    /** PM 번호 */
    private String pmNo = "";
    /** PM ID */
    private String pmId = "";
    /** 회사코드 */
    private String compNo = "";
    
    /** 작업유형  */
    private String pmCateg  = "";
    /** 작업유형명 */
    private String pmCategDesc  = "";
    /** 사원ID */
    private String empId        = "";
    /** 사원명 */
    private String empName      = "";
    /** 작업종류 */
    private String woType       = "";
    /** 작업종류명 */
    private String woTypeDesc   = "";
    /** 위치ID */
	private String eqLocId 				= "";
	/** 위치명 */
	private String eqLocDesc 			= "";
	/** 위치명 */
	private String eqLocType 			= "";
	/** 작업그룹Id */
	private String wkCtrId	 			= "";
	/** 작업그룹명 */
	private String wkCtrDesc 			= "";
	/** 근무달력ID */
	private String wrkcalListId			= "";
	/** 근무달력명 */
	private String wrkcalListDesc		= "";
	/** 교육명 */
	private String trainDesc           = "";
	/** 교육Id */
    private String courseListId         = "";
	/** Revision Id */
	private String revisionhistId		= "";
	/** Revision 상태ID */
	private String revisionStatusId		= "";
	/** Revision 상태명 */
	private String revisionStatusDesc	= "";
	/** 최신 Version 여부 */
	private String isLastVersion		= "";
	/** 1일 작업 횟수 */
	private String workNumber         = "";
	/** 작업분류  */
	private String workKind				 = "";
	/** 작업분류명  */
	private String workKindDesc			 = "";
	
	/** 작업기한  */
    private String periodDate          	="";
    /** 운영중지*/
    private String isStopEq             ="";
    /** 요일ID */
    private String dow             		="";
    /** 요일명 */
    private String dowDesc             	="";
    /** 주-요일*/
    private String weekNd				="";
    /** 점검기준시간 From */
    private String startTime			= "";
    /** 점검기준시간 To */
    private String endTime				= "";
    /** 평상점검여부 */
    private String ordinaryInsp			= "";
    /** 점검순서 */
    private String stepNum				= "";
    
	public String getCycleDesc() {
		return cycleDesc;
	}
	public void setCycleDesc(String cycleDesc) {
		this.cycleDesc = cycleDesc;
	}
	public String getStepNum() {
		return stepNum;
	}
	public void setStepNum(String stepNum) {
		this.stepNum = stepNum;
	}
	public String getOrdinaryInsp() {
		return ordinaryInsp;
	}
	public void setOrdinaryInsp(String ordinaryInsp) {
		this.ordinaryInsp = ordinaryInsp;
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
	public String getDow() {
		return dow;
	}
	public void setDow(String dow) {
		this.dow = dow;
	}
	public String getDowDesc() {
		return dowDesc;
	}
	public void setDowDesc(String dowDesc) {
		this.dowDesc = dowDesc;
	}
	public String getPeriodDate()
    {
        return periodDate;
    }
    public void setPeriodDate(String periodDate)
    {
        this.periodDate = CommonUtil.convertDate(periodDate);
    }
    public String getWorkKindDesc() {
		return workKindDesc;
	}
	public void setWorkKindDesc(String workKindDesc) {
		this.workKindDesc = workKindDesc;
	}
	public String getWorkKind() {
		return workKind;
	}
	public void setWorkKind(String workKind) {
		this.workKind = workKind;
	}
	public String getWorkNumber()
    {
        return workNumber;
    }
    public void setWorkNumber(String workNumber)
    {
        this.workNumber = workNumber;
    }
    public String getTrainDesc()
    {
        return trainDesc;
    }
    public void setTrainDesc(String trainDesc)
    {
        this.trainDesc = trainDesc;
    }
    public String getCourseListId()
    {
        return courseListId;
    }
    public void setCourseListId(String courseListId)
    {
        this.courseListId = courseListId;
    }
    public String getRevisionStatusId() {
		return revisionStatusId;
	}
	public void setRevisionStatusId(String revisionStatusId) {
		this.revisionStatusId = revisionStatusId;
	}
	public String getRevisionStatusDesc() {
		return revisionStatusDesc;
	}
	public void setRevisionStatusDesc(String revisionStatusDesc) {
		this.revisionStatusDesc = revisionStatusDesc;
	}
	public String getRevisionhistId() {
		return revisionhistId;
	}
	public void setRevisionhistId(String revisionhistId) {
		this.revisionhistId = revisionhistId;
	}
	public String getIsLastVersion() {
		return isLastVersion;
	}
	public void setIsLastVersion(String isLastVersion) {
		this.isLastVersion = isLastVersion;
	}
	public String getWrkcalListId() {
		return wrkcalListId;
	}
	public void setWrkcalListId(String wrkcalListId) {
		this.wrkcalListId = wrkcalListId;
	}
	public String getWrkcalListDesc() {
		return wrkcalListDesc;
	}
	public void setWrkcalListDesc(String wrkcalListDesc) {
		this.wrkcalListDesc = wrkcalListDesc;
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
	public String getWoType()
    {
        return woType;
    }
    public void setWoType(String woType)
    {
        this.woType = woType;
    }
    public String getWoTypeDesc()
    {
        return woTypeDesc;
    }
    public void setWoTypeDesc(String woTypeDesc)
    {
        this.woTypeDesc = woTypeDesc;
    }
    public String getPmCateg()
    {
        return pmCateg;
    }
    public void setPmCateg(String pmCateg)
    {
        this.pmCateg = pmCateg;
    }
    public String getPmCategDesc()
    {
        return pmCategDesc;
    }
    public void setPmCategDesc(String pmCategDesc)
    {
        this.pmCategDesc = pmCategDesc;
    }
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
    public String getEmpName()
    {
        return empName;
    }
    public void setEmpName(String empName)
    {
        this.empName = empName;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getIsActive()
    {
        return isActive;
    }
    public void setIsActive(String isActive)
    {
        this.isActive = isActive;
    }
    public String getLastSchDate()
    {
        return lastSchDate;
    }
    public void setLastSchDate(String lastSchDate)
    {
        this.lastSchDate = CommonUtil.convertDate(lastSchDate);
    }
    public String getInitWrkDate()
    {
        return initWrkDate;
    }
    public void setInitWrkDate(String initWrkDate)
    {
        this.initWrkDate =  CommonUtil.convertDate(initWrkDate);
    }
    public String getWoResBef()
    {
        return woResBef;
    }
    public void setWoResBef(String woResBef)
    {
        this.woResBef = woResBef;
    }
    public String getUsage()
    {
        return usage;
    }
    public void setUsage(String usage)
    {
        this.usage = CommonUtil.convertMoney(usage);
    }
    public String getPeriodType()
    {
        return periodType;
    }
    public void setPeriodType(String periodType)
    {
        this.periodType = periodType;
    }
    public String getPeriodTypeDesc()
    {
        return periodTypeDesc;
    }
    public void setPeriodTypeDesc(String periodTypeDesc)
    {
        this.periodTypeDesc = periodTypeDesc;
    }
    public String getCycle()
    {
        return cycle;
    }
    public void setCycle(String cycle)
    {
        this.cycle = CommonUtil.convertMoney(cycle);
    }
    public String getScheduleType()
    {
        return scheduleType;
    }
    public void setScheduleType(String scheduleType)
    {
        this.scheduleType = scheduleType;
    }
    public String getScheduleTypeDesc()
    {
        return scheduleTypeDesc;
    }
    public void setScheduleTypeDesc(String scheduleTypeDesc)
    {
        this.scheduleTypeDesc = scheduleTypeDesc;
    }
    public String getPmType()
    {
        return pmType;
    }
    public void setPmType(String pmType)
    {
        this.pmType = pmType;
    }
    public String getPmTypeDesc()
    {
        return pmTypeDesc;
    }
    public void setPmTypeDesc(String pmTypeDesc)
    {
        this.pmTypeDesc = pmTypeDesc;
    }
    public String getDeptId()
    {
        return deptId;
    }
    public void setDeptId(String deptId)
    {
        this.deptId = deptId;
    }
    public String getDeptDesc()
    {
        return deptDesc;
    }
    public void setDeptDesc(String deptDesc)
    {
        this.deptDesc = deptDesc;
    }
    public String getEquipId()
    {
        return equipId;
    }
    public void setEquipId(String equipId)
    {
        this.equipId = equipId;
    }
    public String getEquipDesc()
    {
        return equipDesc;
    }
    public void setEquipDesc(String equipDesc)
    {
        this.equipDesc = equipDesc;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getPmNo()
    {
        return pmNo;
    }
    public void setPmNo(String pmNo)
    {
        this.pmNo = pmNo;
    }
    public String getPmId()
    {
        return pmId;
    }
    public void setPmId(String pmId)
    {
        this.pmId = pmId;
    }
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
	public String getEqLocId() {
		return eqLocId;
	}
	public void setEqLocId(String eqLocId) {
		this.eqLocId = eqLocId;
	}
	public String getEqLocDesc() {
		return eqLocDesc;
	}
	public void setEqLocDesc(String eqLocDesc) {
		this.eqLocDesc = eqLocDesc;
	}
	public String getEqLocType() {
		return eqLocType;
	}
	public void setEqLocType(String eqLocType) {
		this.eqLocType = eqLocType;
	}
    public String getIsStopEq()
    {
        return isStopEq;
    }
    public void setIsStopEq(String isStopEq)
    {
        this.isStopEq = isStopEq;
    }
	public String getWeekNd() {
		return weekNd;
	}
	public void setWeekNd(String weekNd) {
		this.weekNd = weekNd;
	}

}
