package enhance.kac.edu.mng.stopcert.dto;

import common.bean.BaseDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public class EduMngStopCertCommonDTO extends BaseDTO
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
	/** 표시개월수 */
	private String filterMonthCheck     = "";
	/** 표시개월수 */
	private String filterMonthCheckDesc = "";
	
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
    public String getFilterMonthCheck()
    {
        return filterMonthCheck;
    }
    public void setFilterMonthCheck(String filterMonthCheck)
    {
        this.filterMonthCheck = filterMonthCheck;
    }
    public String getFilterMonthCheckDesc()
    {
        return filterMonthCheckDesc;
    }
    public void setFilterMonthCheckDesc(String filterMonthCheckDesc)
    {
        this.filterMonthCheckDesc = filterMonthCheckDesc;
    }
}
