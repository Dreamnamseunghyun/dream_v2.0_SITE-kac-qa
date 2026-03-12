package enhance.kac.edu.treval.job.dto;

import common.bean.BaseDTO;

/**
 * 직무교육훈련실기 dto
 * @author  hyosung
 * @version $Id: EduTrevalJobCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduTrevalJobCommonDTO extends BaseDTO
{
    /** 성명 ID */
    private String filterEmpId                  = "";
    /** 성명 */
    private String filterEmpName                = "";
    /** 부서 ID */
    private String filterDeptId                 = "";
    /** 부서명 */
    private String filterDeptDesc               = "";
    /** 실기평가명 */
    private String filterEduPracticalDesc       = "";
    /** 직무교육훈련 ID */
    private String filterEduSpecialId           = "";
    /** 직무교육훈련명 */
    private String filterEduSpecialDesc         = "";
    /** 기간 */
    private String filterStartDate              = "";
    private String filterEndDate                = "";
    /** 교수 ID */
    private String filterProfId                 = "";
    /** 교수명 */
    private String filterProfName               = "";
    /** 실기 iD */
    private String eduPracticalId               = "";
    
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
    public String getFilterEduPracticalDesc()
    {
        return filterEduPracticalDesc;
    }
    public void setFilterEduPracticalDesc(String filterEduPracticalDesc)
    {
        this.filterEduPracticalDesc = filterEduPracticalDesc;
    }
    public String getFilterEduSpecialId()
    {
        return filterEduSpecialId;
    }
    public void setFilterEduSpecialId(String filterEduSpecialId)
    {
        this.filterEduSpecialId = filterEduSpecialId;
    }
    public String getFilterEduSpecialDesc()
    {
        return filterEduSpecialDesc;
    }
    public void setFilterEduSpecialDesc(String filterEduSpecialDesc)
    {
        this.filterEduSpecialDesc = filterEduSpecialDesc;
    }
    public String getFilterStartDate()
    {
        return filterStartDate;
    }
    public void setFilterStartDate(String filterStartDate)
    {
        this.filterStartDate = filterStartDate;
    }
    public String getFilterEndDate()
    {
        return filterEndDate;
    }
    public void setFilterEndDate(String filterEndDate)
    {
        this.filterEndDate = filterEndDate;
    }
    public String getFilterProfId()
    {
        return filterProfId;
    }
    public void setFilterProfId(String filterProfId)
    {
        this.filterProfId = filterProfId;
    }
    public String getFilterProfName()
    {
        return filterProfName;
    }
    public void setFilterProfName(String filterProfName)
    {
        this.filterProfName = filterProfName;
    }
    public String getEduPracticalId()
    {
        return eduPracticalId;
    }
    public void setEduPracticalId(String eduPracticalId)
    {
        this.eduPracticalId = eduPracticalId;
    }
}
