package enhance.kac.work.rpt.rinseditrpt.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 * 
 */
public class KacRptRinsEditRptDTO extends BaseDTO
{
	/* Key Id */
    private String zinsupdrptId          = "";
	
	private String filterReqFromDate     = "";
	private String filterReqToDate       = "";
	private String filterEmpName         = "";
	private String filterEmpId           = "";
	private String filterDeptDesc        = "";
	private String filterDeptId          = "";
	private String filterApprStatusDesc  = "";
	private String filterApprStatus      = "";
    private String filterApprNo          = "";
	
	
	private String title                 = "";
	private String contents              = "";
	private String empName               = "";
	private String empId                 = "";
	private String deptDesc              = "";
	private String deptId                = "";
	private String apprStatusDesc        = "";
	private String apprStatus            = "";
	private String apprByName            = "";
	private String apprById              = "";
	private String reqDate               = "";
	private String apprDate              = "";

	private String pmKind				 = "";

	public String getPmKind() {
		return pmKind;
	}

	public void setPmKind(String pmKind) {
		this.pmKind = pmKind;
	}

	public String getZinsupdrptId() {
		return zinsupdrptId;
	}
	public void setZinsupdrptId(String zinsupdrptId) {
		this.zinsupdrptId = zinsupdrptId;
	}
	public String getFilterReqFromDate() {
		return filterReqFromDate;
	}
	public void setFilterReqFromDate(String filterReqFromDate) {
		this.filterReqFromDate = filterReqFromDate;
	}
	public String getFilterReqToDate() {
		return filterReqToDate;
	}
	public void setFilterReqToDate(String filterReqToDate) {
		this.filterReqToDate = filterReqToDate;
	}
	public String getFilterEmpName() {
		return filterEmpName;
	}
	public void setFilterEmpName(String filterEmpName) {
		this.filterEmpName = filterEmpName;
	}
	public String getFilterEmpId() {
		return filterEmpId;
	}
	public void setFilterEmpId(String filterEmpId) {
		this.filterEmpId = filterEmpId;
	}
	public String getFilterDeptDesc() {
		return filterDeptDesc;
	}
	public void setFilterDeptDesc(String filterDeptDesc) {
		this.filterDeptDesc = filterDeptDesc;
	}
	public String getFilterDeptId() {
		return filterDeptId;
	}
	public void setFilterDeptId(String filterDeptId) {
		this.filterDeptId = filterDeptId;
	}
	public String getFilterApprStatusDesc() {
		return filterApprStatusDesc;
	}
	public void setFilterApprStatusDesc(String filterApprStatusDesc) {
		this.filterApprStatusDesc = filterApprStatusDesc;
	}
	public String getFilterApprStatus() {
		return filterApprStatus;
	}
	public void setFilterApprStatus(String filterApprStatus) {
		this.filterApprStatus = filterApprStatus;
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
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getDeptDesc() {
		return deptDesc;
	}
	public void setDeptDesc(String deptDesc) {
		this.deptDesc = deptDesc;
	}
	public String getDeptId() {
		return deptId;
	}
	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	public String getApprStatusDesc() {
		return apprStatusDesc;
	}
	public void setApprStatusDesc(String apprStatusDesc) {
		this.apprStatusDesc = apprStatusDesc;
	}
	public String getApprStatus() {
		return apprStatus;
	}
	public void setApprStatus(String apprStatus) {
		this.apprStatus = apprStatus;
	}
	public String getApprByName() {
		return apprByName;
	}
	public void setApprByName(String apprByName) {
		this.apprByName = apprByName;
	}
	public String getApprById() {
		return apprById;
	}
	public void setApprById(String apprById) {
		this.apprById = apprById;
	}
	public String getReqDate() {
		return reqDate;
	}
	public void setReqDate(String reqDate) {
		this.reqDate = reqDate;
	}
	public String getApprDate() {
		return apprDate;
	}
	public void setApprDate(String apprDate) {
		this.apprDate = apprDate;
	}

    public String getFilterApprNo() {

        return filterApprNo;
    }

    public void setFilterApprNo(String filterApprNo) {

        this.filterApprNo = filterApprNo;
    }
}
