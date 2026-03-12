package enhance.kac.edu.mng.tch.dto;

import common.bean.BaseDTO;

/**
 * 교관관리 상세 dto
 * @author  hyosung
 * @version $Id: EduMngTchDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduMngTchDetailDTO extends BaseDTO
{
    /** 사원 ID */
    private String empId    = "";
    /** 사원명 */
    private String empName  = "";
    /** 부서 ID */
    private String deptId   = "";
    /** 부서명 */
    private String deptDesc = "";
    /** 사용여부 */
    private String isUse    = "";
    /** 교관 ID */
    private String eduTchId = "";
    /** 비고 */
    private String remark   = "";
    /** 직위 */
    private String grade    = "";
    /** 직급 */
    private String position = "";
    /** 직렬 */
    private String occAffil = "";
    /** 직군 */
    private String occGroup = "";
    /** 자격증 ID */
    private String eduCertId    = "";
    private String eduCertDesc  = "";
    private String eduCertNo    = "";
    /** 경력 */
    private String career   = "";
    /** 교육이수 */
    private String eduComp  = "";
    /** 자격증 */
    private String tchEduCert   = "";
    /** 교관종류 */
    private String tchType  = "";
    private String tchTypeDesc  = "";
    
    /** 교육시설구분 */
    private String eduEqTypeNo      = "";
    private String eduEqTypeDesc    = "";
    private String eduEqTypeId      = "";
    private String eduEqTypePrintDesc   = "";
    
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
    public String getIsUse()
    {
        return isUse;
    }
    public void setIsUse(String isUse)
    {
        this.isUse = isUse;
    }
    public String getEduTchId()
    {
        return eduTchId;
    }
    public void setEduTchId(String eduTchId)
    {
        this.eduTchId = eduTchId;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getGrade()
    {
        return grade;
    }
    public void setGrade(String grade)
    {
        this.grade = grade;
    }
    public String getPosition()
    {
        return position;
    }
    public void setPosition(String position)
    {
        this.position = position;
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
    public String getEduCertId()
    {
        return eduCertId;
    }
    public void setEduCertId(String eduCertId)
    {
        this.eduCertId = eduCertId;
    }
    public String getEduCertDesc()
    {
        return eduCertDesc;
    }
    public void setEduCertDesc(String eduCertDesc)
    {
        this.eduCertDesc = eduCertDesc;
    }
    public String getEduCertNo()
    {
        return eduCertNo;
    }
    public void setEduCertNo(String eduCertNo)
    {
        this.eduCertNo = eduCertNo;
    }
    public String getCareer()
    {
        return career;
    }
    public void setCareer(String career)
    {
        this.career = career;
    }
    public String getEduComp()
    {
        return eduComp;
    }
    public void setEduComp(String eduComp)
    {
        this.eduComp = eduComp;
    }
    public String getTchEduCert()
    {
        return tchEduCert;
    }
    public void setTchEduCert(String tchEduCert)
    {
        this.tchEduCert = tchEduCert;
    }
    public String getTchType()
    {
        return tchType;
    }
    public void setTchType(String tchType)
    {
        this.tchType = tchType;
    }
    public String getTchTypeDesc()
    {
        return tchTypeDesc;
    }
    public void setTchTypeDesc(String tchTypeDesc)
    {
        this.tchTypeDesc = tchTypeDesc;
    }
    public String getEduEqTypeNo()
    {
        return eduEqTypeNo;
    }
    public void setEduEqTypeNo(String eduEqTypeNo)
    {
        this.eduEqTypeNo = eduEqTypeNo;
    }
    public String getEduEqTypeDesc()
    {
        return eduEqTypeDesc;
    }
    public void setEduEqTypeDesc(String eduEqTypeDesc)
    {
        this.eduEqTypeDesc = eduEqTypeDesc;
    }
    public String getEduEqTypeId()
    {
        return eduEqTypeId;
    }
    public void setEduEqTypeId(String eduEqTypeId)
    {
        this.eduEqTypeId = eduEqTypeId;
    }
    public String getEduEqTypePrintDesc()
    {
        return eduEqTypePrintDesc;
    }
    public void setEduEqTypePrintDesc(String eduEqTypePrintDesc)
    {
        this.eduEqTypePrintDesc = eduEqTypePrintDesc;
    }
}
