package enhance.kac.edu.trplan.basic.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 초기교육훈련 상세 dto
 * @author  hyosung
 * @version $Id: EduTrplanBasicDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduTrplanBasicDetailDTO extends BaseDTO
{
    /**회사NO */
    private String compNo                   ="";
    /** 교육훈련계획Id*/
    private String eduUsrPlanId             ="";
    /** 교육훈련과정ID*/
    private String eduCrsLstId              ="";
    /** 교육훈련명*/
    private String description              ="";
    /** 사원ID*/
    private String empId                    ="";
    /** 사원명*/
    private String empName                  ="";
    /** 부서Id*/
    private String deptId                   ="";
    /** 부서명*/
    private String deptDesc                 ="";
    /** 교육훈련과정종류ID*/
    private String eduCrsLstType            ="";
    /** 교육훈련과정종류명*/
    private String eduCrsLstTypeDesc        ="";
    /** 교육훈련계획상태id*/
    private String eduPlanStatus            ="";
    /** 교육훈련계획상태*/
    private String eduPlanStatusDesc        ="";
    /** 수료여부*/
    private String eduCompCheck             ="";
    /** 비고*/
    private String remark                   ="";
    /** 입교일자*/
    private String eduEnterDate             ="";
    /** 수료일자*/
    private String eduCompDate              ="";
    
    
    //==============HISTORY영역===================
    /** 교육훈련이력ID*/
    private String eduUsrHistId             ="";
    /** 년도*/
    private String years                    ="";
    /** 차수*/
    private String seqNo                    ="";
    /** 교육훈련이력 상태*/
    private String eduUsrHistStatus         ="";
    //===========================================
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
    public String getEduCrsLstId()
    {
        return eduCrsLstId;
    }
    public void setEduCrsLstId(String eduCrsLstId)
    {
        this.eduCrsLstId = eduCrsLstId;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
    public String getEmpName()
    {
        return empName;
    }
    public void setEmpName(String empName)
    {
        this.empName = empName;
    }
    public String getDeptId()
    {
        return deptId;
    }
    public void setDeptId(String deptId)
    {
        this.deptId = deptId;
    }
    public String getDeptDesc()
    {
        return deptDesc;
    }
    public void setDeptDesc(String deptDesc)
    {
        this.deptDesc = deptDesc;
    }
    public String getEduCrsLstType()
    {
        return eduCrsLstType;
    }
    public void setEduCrsLstType(String eduCrsLstType)
    {
        this.eduCrsLstType = eduCrsLstType;
    }
    public String getEduCrsLstTypeDesc()
    {
        return eduCrsLstTypeDesc;
    }
    public void setEduCrsLstTypeDesc(String eduCrsLstTypeDesc)
    {
        this.eduCrsLstTypeDesc = eduCrsLstTypeDesc;
    }
    public String getEduPlanStatus()
    {
        return eduPlanStatus;
    }
    public void setEduPlanStatus(String eduPlanStatus)
    {
        this.eduPlanStatus = eduPlanStatus;
    }
    public String getEduPlanStatusDesc()
    {
        return eduPlanStatusDesc;
    }
    public void setEduPlanStatusDesc(String eduPlanStatusDesc)
    {
        this.eduPlanStatusDesc = eduPlanStatusDesc;
    }
    public String getEduCompCheck()
    {
        return eduCompCheck;
    }
    public void setEduCompCheck(String eduCompCheck)
    {
        this.eduCompCheck = eduCompCheck;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getEduEnterDate()
    {
        return eduEnterDate;
    }
    public void setEduEnterDate(String eduEnterDate)
    {
        this.eduEnterDate = CommonUtil.convertDate(eduEnterDate);
    }
    public String getEduCompDate()
    {
        return eduCompDate;
    }
    public void setEduCompDate(String eduCompDate)
    {
        this.eduCompDate = CommonUtil.convertDate(eduCompDate);
    }
    public String getEduUsrHistId()
    {
        return eduUsrHistId;
    }
    public void setEduUsrHistId(String eduUsrHistId)
    {
        this.eduUsrHistId = eduUsrHistId;
    }
    
    public String getYears()
    {
        return years;
    }
    public void setYears(String years)
    {
        this.years = years;
    }
    public String getSeqNo()
    {
        return seqNo;
    }
    public void setSeqNo(String seqNo)
    {
        this.seqNo = seqNo;
    }
    public String getEduUsrHistStatus()
    {
        return eduUsrHistStatus;
    }
    public void setEduUsrHistStatus(String eduUsrHistStatus)
    {
        this.eduUsrHistStatus = eduUsrHistStatus;
    }
    
}

