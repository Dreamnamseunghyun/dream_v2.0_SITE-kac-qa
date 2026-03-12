package enhance.kac.edu.mng.cert.dto;

import common.bean.BaseDTO;

/**
 * 자격증관리 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class EduMngCertCommonDTO extends BaseDTO
{
	/** 사원 ID */
	private String filterEmpId		   	= "";
	/** 성명 */
	private String filterEmpName		= "";
	/** 부서 ID */
	private String filterDeptId		   	= "";
	/** 부서명 */
	private String filterDeptDesc		= "";
	/** 자격증 */
	private String filterEduCertId		= "";
	/** 자격증 */
	private String filterEduCertDesc	= "";
	/** 취득일자 Start */
	private String filterIssueStartDate = "";
	/** 취득일자 End */
	private String filterIssueEndDate   = "";
	/** 유효일자 Start */
	private String filterExpStartDate   = "";
	/** 유효일자 End */
	private String filterExpEndDate     = "";
	/** 자격증관리 Id */
	private String eduUsrCertId         = "";
	
	/** 자격증상태 ID */
	private String filterEduUsrCertStatusDesc  = "";
	/** 자격증상태 */
	private String filterEduUsrCertStatus      = "";
	
	/** notice 링크 */
	private String filterMainNotice = "";
	
    public String getFilterMainNotice() {
		return filterMainNotice;
	}
	public void setFilterMainNotice(String filterMainNotice) {
		this.filterMainNotice = filterMainNotice;
	}
	public String getFilterEmpId()
    {
        return filterEmpId;
    }
    public void setFilterEmpId(String filterEmpId)
    {
        this.filterEmpId = filterEmpId;
    }
    public String getFilterEmpName()
    {
        return filterEmpName;
    }
    public void setFilterEmpName(String filterEmpName)
    {
        this.filterEmpName = filterEmpName;
    }
    public String getFilterDeptId()
    {
        return filterDeptId;
    }
    public void setFilterDeptId(String filterDeptId)
    {
        this.filterDeptId = filterDeptId;
    }
    public String getFilterDeptDesc()
    {
        return filterDeptDesc;
    }
    public void setFilterDeptDesc(String filterDeptDesc)
    {
        this.filterDeptDesc = filterDeptDesc;
    }
    public String getFilterEduCertId()
    {
        return filterEduCertId;
    }
    public void setFilterEduCertId(String filterEduCertId)
    {
        this.filterEduCertId = filterEduCertId;
    }
    public String getFilterEduCertDesc()
    {
        return filterEduCertDesc;
    }
    public void setFilterEduCertDesc(String filterEduCertDesc)
    {
        this.filterEduCertDesc = filterEduCertDesc;
    }
    public String getFilterIssueStartDate()
    {
        return filterIssueStartDate;
    }
    public void setFilterIssueStartDate(String filterIssueStartDate)
    {
        this.filterIssueStartDate = filterIssueStartDate;
    }
    public String getFilterIssueEndDate()
    {
        return filterIssueEndDate;
    }
    public void setFilterIssueEndDate(String filterIssueEndDate)
    {
        this.filterIssueEndDate = filterIssueEndDate;
    }
    public String getFilterExpStartDate()
    {
        return filterExpStartDate;
    }
    public void setFilterExpStartDate(String filterExpStartDate)
    {
        this.filterExpStartDate = filterExpStartDate;
    }
    public String getFilterExpEndDate()
    {
        return filterExpEndDate;
    }
    public void setFilterExpEndDate(String filterExpEndDate)
    {
        this.filterExpEndDate = filterExpEndDate;
    }
    public String getEduUsrCertId()
    {
        return eduUsrCertId;
    }
    public void setEduUsrCertId(String eduUsrCertId)
    {
        this.eduUsrCertId = eduUsrCertId;
    }
    public String getFilterEduUsrCertStatus()
    {
        return filterEduUsrCertStatus;
    }
    public void setFilterEduUsrCertStatus(String filterEduUsrCertStatus)
    {
        this.filterEduUsrCertStatus = filterEduUsrCertStatus;
    }
    public String getFilterEduUsrCertStatusDesc()
    {
        return filterEduUsrCertStatusDesc;
    }
    public void setFilterEduUsrCertStatusDesc(String filterEduUsrCertStatusDesc)
    {
        this.filterEduUsrCertStatusDesc = filterEduUsrCertStatusDesc;
    }
}
