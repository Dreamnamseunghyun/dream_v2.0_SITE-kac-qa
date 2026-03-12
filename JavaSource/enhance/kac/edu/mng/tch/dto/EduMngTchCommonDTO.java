package enhance.kac.edu.mng.tch.dto;

import common.bean.BaseDTO;

/**
 * 교관관리 목록 dto
 * 
 * @author hyosung
 * @version $Id: EduMngTchCommonDTO.java, hyosung Exp $
 * @since 1.0
 */
public class EduMngTchCommonDTO extends BaseDTO
{
    /** 사원 ID */
    private String filterEmpId      = "";
    /** 사원명 */
    private String filterEmpName    = "";
    /** 부서 ID */
    private String filterDeptId     = "";
    /** 부서명 */
    private String filterDeptDesc   = "";
    /** 사용여부 */
    private String filterIsUse      = "";
    /** 자격증 */
    private String filterEduCertId  = "";
    private String filterEduCertDesc    = "";
    /** 사원 ID */
    private String empId            = "";
    /** 교관 ID */
    private String eduTchId         = "";
    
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
    public String getFilterIsUse()
    {
        return filterIsUse;
    }
    public void setFilterIsUse(String filterIsUse)
    {
        this.filterIsUse = filterIsUse;
    }
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
    public String getEduTchId()
    {
        return eduTchId;
    }
    public void setEduTchId(String eduTchId)
    {
        this.eduTchId = eduTchId;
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
}
