package enhance.kac.work.report.hq.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 근무보고(본사)
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 * 
 */
public class KacWorkReportHqDTO extends BaseDTO
{
    /** KEY ID */
    private String wrkRptHqId	        = "";
    
    /** Filter - 일자 */
    private String filterFromWorkDate   = "";
    private String filterToWorkDate     = "";
    
    /** Filter - 근무형태 */
    private String filterWorkType       = "";
    private String filterWorkTypeDesc   = "";
    
    /** 일자 */
    private String workDate             = "";
    
    /** 근무형태 */
    private String workType             = "";
    private String workTypeDesc         = "";
    
    /** 본사담당자 */
    private String empId                = "";
    private String empName              = "";
    
    /** 공지사항 */
    private String remark               = "";
    
    private String notRptHqId			= "";

    
	public String getNotRptHqId() {
		return notRptHqId;
	}

	public void setNotRptHqId(String notRptHqId) {
		this.notRptHqId = notRptHqId;
	}

	public String getWrkRptHqId() {
		return wrkRptHqId;
	}

	public void setWrkRptHqId(String wrkRptHqId) {
		this.wrkRptHqId = wrkRptHqId;
	}

	public String getFilterFromWorkDate() {
		return filterFromWorkDate;
	}

	public void setFilterFromWorkDate(String filterFromWorkDate) {
		this.filterFromWorkDate = CommonUtil.convertDate(filterFromWorkDate);
	}

	public String getFilterToWorkDate() {
		return filterToWorkDate;
	}

	public void setFilterToWorkDate(String filterToWorkDate) {
		this.filterToWorkDate = CommonUtil.convertDate(filterToWorkDate);
	}

	public String getFilterWorkType() {
		return filterWorkType;
	}

	public void setFilterWorkType(String filterWorkType) {
		this.filterWorkType = filterWorkType;
	}

	public String getFilterWorkTypeDesc() {
		return filterWorkTypeDesc;
	}

	public void setFilterWorkTypeDesc(String filterWorkTypeDesc) {
		this.filterWorkTypeDesc = filterWorkTypeDesc;
	}

	public String getWorkDate() {
		return workDate;
	}

	public void setWorkDate(String workDate) {
		this.workDate = CommonUtil.convertDate(workDate);
	}

	public String getWorkType() {
		return workType;
	}

	public void setWorkType(String workType) {
		this.workType = workType;
	}

	public String getWorkTypeDesc() {
		return workTypeDesc;
	}

	public void setWorkTypeDesc(String workTypeDesc) {
		this.workTypeDesc = workTypeDesc;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

}
