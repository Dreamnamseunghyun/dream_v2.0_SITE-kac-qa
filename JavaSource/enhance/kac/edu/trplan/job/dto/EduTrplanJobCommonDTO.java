package enhance.kac.edu.trplan.job.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 직무교육훈련 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class EduTrplanJobCommonDTO extends BaseDTO
{
	/** 사원 ID */
	private String filterEmpId             = "";
	/** 사원명 */
	private String filterEmpName 		   = "";
	/** 부서 ID */
	private String filterDeptId            = "";
	/** 부서명 */
	private String filterDeptDesc		   = "";
	/** 교육과정 ID */
	private String filterEduCrslstId       = "";
	/** 교육과정명 */
	private String filterEduCrslstDesc     = "";
	/** 일정상태ID */
	private String filterSpecialStatus     = "";
	/** 일정상태명 */
	private String filterSpecialStatusDesc = "";
	/** 교육시작일자기간 Start */
	private String filterEduStartDate      = "";
	/** 교육시작일자기간 End */
	private String filterEduEndDate        = "";
	/** 교육수료일자 Start */
	private String filterCompStartDate     = "";
	/** 교육수료일자 End */
	private String filterCompEndDate       = "";
	/** 직무교육훈련 ID */
	private String eduSpecialId            = "";
	/** 직무교육 상태 */
	private String specialStatus           = "";
	/** 자격증 */
	private String eduCertId               = "";
    /** Notice에서 조회 변수 */
    private String filterMainNotice         = "";
	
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
    public String getFilterEduCrslstId()
    {
        return filterEduCrslstId;
    }
    public void setFilterEduCrslstId(String filterEduCrslstId)
    {
        this.filterEduCrslstId = filterEduCrslstId;
    }
    public String getFilterEduCrslstDesc()
    {
        return filterEduCrslstDesc;
    }
    public void setFilterEduCrslstDesc(String filterEduCrslstDesc)
    {
        this.filterEduCrslstDesc = filterEduCrslstDesc;
    }
    public String getFilterSpecialStatus()
    {
        return filterSpecialStatus;
    }
    public void setFilterSpecialStatus(String filterSpecialStatus)
    {
        this.filterSpecialStatus = filterSpecialStatus;
    }
    public String getFilterSpecialStatusDesc()
    {
        return filterSpecialStatusDesc;
    }
    public void setFilterSpecialStatusDesc(String filterSpecialStatusDesc)
    {
        this.filterSpecialStatusDesc = filterSpecialStatusDesc;
    }
    public String getFilterEduStartDate()
    {
        return filterEduStartDate;
    }
    public void setFilterEduStartDate(String filterEduStartDate)
    {
        this.filterEduStartDate = CommonUtil.convertDate(filterEduStartDate);
    }
    public String getFilterEduEndDate()
    {
        return filterEduEndDate;
    }
    public void setFilterEduEndDate(String filterEduEndDate)
    {
        this.filterEduEndDate = CommonUtil.convertDate(filterEduEndDate);
    }
    public String getFilterCompStartDate()
    {
        return filterCompStartDate;
    }
    public void setFilterCompStartDate(String filterCompStartDate)
    {
        this.filterCompStartDate = CommonUtil.convertDate(filterCompStartDate);
    }
    public String getFilterCompEndDate()
    {
        return filterCompEndDate;
    }
    public void setFilterCompEndDate(String filterCompEndDate)
    {
        this.filterCompEndDate = CommonUtil.convertDate(filterCompEndDate);
    }
    public String getEduSpecialId()
    {
        return eduSpecialId;
    }
    public void setEduSpecialId(String eduSpecialId)
    {
        this.eduSpecialId = eduSpecialId;
    }
    public String getSpecialStatus()
    {
        return specialStatus;
    }
    public void setSpecialStatus(String specialStatus)
    {
        this.specialStatus = specialStatus;
    }
    public String getEduCertId()
    {
        return eduCertId;
    }
    public void setEduCertId(String eduCertId)
    {
        this.eduCertId = eduCertId;
    }
    public String getFilterMainNotice()
    {
        return filterMainNotice;
    }
    public void setFilterMainNotice(String filterMainNotice)
    {
        this.filterMainNotice = filterMainNotice;
    }
}
