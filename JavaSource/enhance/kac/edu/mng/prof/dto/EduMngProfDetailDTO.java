package enhance.kac.edu.mng.prof.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

public class EduMngProfDetailDTO extends BaseDTO
{
    /** 교수ID*/
    private String eduProfId                ="";
    /** 성명ID*/
    private String empId                    ="";
    /** 성명*/
    private String empName                  ="";
    /** 교육부서ID*/
    private String eduDeptId                =""; 
    /** 교육부서명*/
    private String eduDeptDesc              ="";
    /** 부서*/
    private String deptId                   ="";
    /** 부서명*/
    private String deptDesc                 ="";
    /** 직렬*/
    private String occAffil                 ="";
    /** 직군*/
    private String occGroup                 ="";
    /** 직급*/
    private String position                 ="";
    /** 등록일*/
    private String insertDate               ="";
    /** 임용일자*/
    private String recruitDate              ="";
    /** 담당업무*/
    private String respWork                 ="";
    /** 비고*/
    private String remark                   ="";
    /** 담당교수여부 */
    private String isCharge                 ="";
    /** 담당교수여부 */
    private String isChargeDesc             ="";
    /** 교육분야 */
    private String eduField                 ="";
    /** 교육분야명 */
    private String eduFieldDesc             ="";
    
    public String getEduProfId()
    {
        return eduProfId;
    }
    public void setEduProfId(String eduProfId)
    {
        this.eduProfId = eduProfId;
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
    public String getEduDeptId()
    {
        return eduDeptId;
    }
    public void setEduDeptId(String eduDeptId)
    {
        this.eduDeptId = eduDeptId;
    }
    public String getEduDeptDesc()
    {
        return eduDeptDesc;
    }
    public void setEduDeptDesc(String eduDeptDesc)
    {
        this.eduDeptDesc = eduDeptDesc;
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
    public String getOccAffil()
    {
        return occAffil;
    }
    public void setOccAffil(String occAffil)
    {
        this.occAffil = occAffil;
    }
    public String getOccGroup()
    {
        return occGroup;
    }
    public void setOccGroup(String occGroup)
    {
        this.occGroup = occGroup;
    }
    public String getPosition()
    {
        return position;
    }
    public void setPosition(String position)
    {
        this.position = position;
    }
    public String getInsertDate()
    {
        return insertDate;
    }
    public void setInsertDate(String insertDate)
    {
        this.insertDate = CommonUtil.convertDate(insertDate);
    }
    public String getRecruitDate()
    {
        return recruitDate;
    }
    public void setRecruitDate(String recruitDate)
    {
        this.recruitDate = CommonUtil.convertDate(recruitDate);
    }
    public String getRespWork()
    {
        return respWork;
    }
    public void setRespWork(String respWork)
    {
        this.respWork = respWork;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getIsCharge()
    {
        return isCharge;
    }
    public void setIsCharge(String isCharge)
    {
        this.isCharge = isCharge;
    }
    public String getIsChargeDesc()
    {
        return isChargeDesc;
    }
    public void setIsChargeDesc(String isChargeDesc)
    {
        this.isChargeDesc = isChargeDesc;
    }
    public String getEduField()
    {
        return eduField;
    }
    public void setEduField(String eduField)
    {
        this.eduField = eduField;
    }
    public String getEduFieldDesc()
    {
        return eduFieldDesc;
    }
    public void setEduFieldDesc(String eduFieldDesc)
    {
        this.eduFieldDesc = eduFieldDesc;
    }
}
