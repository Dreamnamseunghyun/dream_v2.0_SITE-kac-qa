package enhance.kac.edu.trplan.routine.dto;

import common.bean.BaseDTO;

/**
 * 정기교육훈련 dto
 * @author  hyosung
 * @version $Id: EduTrplanRoutineCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduTrplanRoutineCommonDTO extends BaseDTO
{
	/** 회사번호 */
    private String compNo                       ="";
    /** 정기교육훈련 id*/
    private String eduUsrPlanId                 ="";
    
    /** 성명Id*/
    private String filterEmpId                  ="";
    /** 성명*/
    private String filterEmpName                ="";
    /** 부서Id*/
    private String filterDeptId                 ="";
    /** 부서명*/
    private String filterDeptDesc               ="";
    /** 교육훈련과정Id*/
    private String filterEduCrsLstId            ="";
    /** 교육훈련과정명*/
    private String filterDescription            ="";
    /** 수료여부*/
    private String eduCompCheck                 ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getEduUsrPlanId()
    {
        return eduUsrPlanId;
    }
    public void setEduUsrPlanId(String eduUsrPlanId)
    {
        this.eduUsrPlanId = eduUsrPlanId;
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
    public String getFilterEduCrsLstId()
    {
        return filterEduCrsLstId;
    }
    public void setFilterEduCrsLstId(String filterEduCrsLstId)
    {
        this.filterEduCrsLstId = filterEduCrsLstId;
    }
  
    public String getFilterDescription()
    {
        return filterDescription;
    }
    public void setFilterDescription(String filterDescription)
    {
        this.filterDescription = filterDescription;
    }
    public String getEduCompCheck()
    {
        return eduCompCheck;
    }
    public void setEduCompCheck(String eduCompCheck)
    {
        this.eduCompCheck = eduCompCheck;
    }
    
}