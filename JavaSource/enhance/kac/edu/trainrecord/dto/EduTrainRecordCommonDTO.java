package enhance.kac.edu.trainrecord.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련기록부 목록 dto
 * 
 * @author hyosung
 * @version $Id: EduTrainRecordCommonDTO.java, hyosung Exp $
 * @since 1.0
 */
public class EduTrainRecordCommonDTO extends BaseDTO
{
    /** 사원 ID */
    private String filterEmpId      = "";
    /** 사원명 */
    private String filterEmpName    = "";
    /** 부서 ID */
    private String filterDeptId     = "";
    /** 부서명 */
    private String filterDeptDesc   = "";
    /** 사원 ID */
    private String empId            = "";
    /** 직위 */
    private String filterGrade      = "";
    /** 직급 */
    private String filterPosition   = "";
    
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
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
    public String getFilterGrade()
    {
        return filterGrade;
    }
    public void setFilterGrade(String filterGrade)
    {
        this.filterGrade = filterGrade;
    }
    public String getFilterPosition()
    {
        return filterPosition;
    }
    public void setFilterPosition(String filterPosition)
    {
        this.filterPosition = filterPosition;
    }
}
