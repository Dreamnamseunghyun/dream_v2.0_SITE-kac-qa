package dream.note.dayrpt.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 *  상세 DTO
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 *
 */
public class MaWoDayRptDetailDTO extends BaseDTO
{
	/** ID */
	private String wrkDayRptId      = "";
	/** 작성자ID */
    private String empId            = "";
    /** 작성자명 */
    private String empDesc          = "";
    /** 부서ID */
    private String deptId           = "";
    /** 부서명 */
    private String deptDesc         = "";
    /** 일자 */
    private String workDate         = "";
    /** 제목 */
    private String title            = "";
    /** 내용 */
    private String contents         = "";
    /** 시간 */
    private String workTime         = "";
    /** 계획일자 */
    private String planDate         = "";
    /** 계획시간 */
    private String planTime         = "";
    /** 계획내용 */
    private String planContents     = "";
    /** 시작일자 */
    private String startDate        = "";
    /** 종료일자 */
    private String endDate	        = "";
    /** 상태 */
    private String wrkDayRptStatus	= "";
    /** 상태명 */
    private String wrkDayRptStatusDesc	= "";
    
    private String wrkdayrptType		= "";
    
    private String wrkdayrptTypeDesc	= "";
    /** 작성일자 */
    private String wrkDate				= "";
    /** 시설위치ID */
    private String eqLocId           	= "";
    /** 시설위치명 */
    private String eqLocDesc         	= "";
    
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
	public String getWrkDate() {
		return wrkDate;
	}
	public void setWrkDate(String wrkDate) {
		this.wrkDate = CommonUtil.convertDate(wrkDate);
	}
	public String getWrkdayrptType() {
		return wrkdayrptType;
	}
	public void setWrkdayrptType(String wrkdayrptType) {
		this.wrkdayrptType = wrkdayrptType;
	}
	public String getWrkdayrptTypeDesc() {
		return wrkdayrptTypeDesc;
	}
	public void setWrkdayrptTypeDesc(String wrkdayrptTypeDesc) {
		this.wrkdayrptTypeDesc = wrkdayrptTypeDesc;
	}
	public String getWrkDayRptStatus() {
		return wrkDayRptStatus;
	}
	public void setWrkDayRptStatus(String wrkDayRptStatus) {
		this.wrkDayRptStatus = wrkDayRptStatus;
	}
	public String getWrkDayRptStatusDesc() {
		return wrkDayRptStatusDesc;
	}
	public void setWrkDayRptStatusDesc(String wrkDayRptStatusDesc) {
		this.wrkDayRptStatusDesc = wrkDayRptStatusDesc;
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
	public String getPlanDate() {
		return planDate;
	}
	public void setPlanDate(String planDate) {
		this.planDate = CommonUtil.convertDate(planDate);
	}
	public String getPlanTime() {
		return planTime;
	}
	public void setPlanTime(String planTime) {
		this.planTime = planTime;
	}
	public String getPlanContents() {
		return planContents;
	}
	public void setPlanContents(String planContents) {
		this.planContents = planContents;
	}
	public String getWorkTime() {
		return workTime;
	}
	public void setWorkTime(String workTime) {
		this.workTime = workTime;
	}
	public String getWrkDayRptId() {
		return wrkDayRptId;
	}
	public void setWrkDayRptId(String wrkDayRptId) {
		this.wrkDayRptId = wrkDayRptId;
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
	public String getWorkDate() {
		return workDate;
	}
	public void setWorkDate(String workDate) {
		this.workDate = CommonUtil.convertDate(workDate);
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getContents() {
		return contents;
	}
	public void setContents(String contents) {
		this.contents = contents;
	}
    
}
