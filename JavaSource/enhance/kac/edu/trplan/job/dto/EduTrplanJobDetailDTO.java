package enhance.kac.edu.trplan.job.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 직무교육훈련 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class EduTrplanJobDetailDTO extends BaseDTO
{
    /** 직무교육훈련 ID */
    private String eduSpecialId            = "";
	/** 직무교육훈련명  */
	private String eduSpecialDesc          = "";
	/** 사원 ID */
	private String empId                   = "";
	/** 사원명 */
	private String empName                 = "";
	/** 부서 ID */
	private String deptId                  = "";
	/** 부서명 */
	private String deptDesc                = "";
	/** 교육과정 ID */
	private String eduCrslstId             = "";
	/** 교육과정명 */
	private String eduCrslstDesc           = "";
	/** 훈련상태 */
	private String specialStatus           = "";
	/** 훈련상태명 */
	private String specialStatusDesc       = "";
	/** 교육시작일 */
	private String eduStartDate            = "";
	/** 교육종료일 */
	private String eduEndDate              = "";
	/** 수료일 */
	private String compDate                = "";
	/** 자격증 ID */
	private String eduCertId               = "";
	/** 자격증명 */
	private String eduCertDesc             = "";
	/** 비고 */
	private String remark 		           = "";
	/** 개인별훈련계획 - 초기교육 */
	private String eduUserPlanId           = "";
	private String eduUserPlanDesc         = "";
	/** 실기평가요청여부 */
	private String isPracReq               = "";
	/** 개인별 훈련계획의 직무교육 */
	private String eduUserPlanSpDesc       = "";
	private String eduUserPlanSpId         = "";
	
    public String getEduSpecialId()
    {
        return eduSpecialId;
    }
    public void setEduSpecialId(String eduSpecialId)
    {
        this.eduSpecialId = eduSpecialId;
    }
    public String getEduSpecialDesc()
    {
        return eduSpecialDesc;
    }
    public void setEduSpecialDesc(String eduSpecialDesc)
    {
        this.eduSpecialDesc = eduSpecialDesc;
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
    public String getEduCrslstId()
    {
        return eduCrslstId;
    }
    public void setEduCrslstId(String eduCrslstId)
    {
        this.eduCrslstId = eduCrslstId;
    }
    public String getEduCrslstDesc()
    {
        return eduCrslstDesc;
    }
    public void setEduCrslstDesc(String eduCrslstDesc)
    {
        this.eduCrslstDesc = eduCrslstDesc;
    }
    public String getSpecialStatus()
    {
        return specialStatus;
    }
    public void setSpecialStatus(String specialStatus)
    {
        this.specialStatus = specialStatus;
    }
    public String getSpecialStatusDesc()
    {
        return specialStatusDesc;
    }
    public void setSpecialStatusDesc(String specialStatusDesc)
    {
        this.specialStatusDesc = specialStatusDesc;
    }
    public String getEduStartDate()
    {
        return eduStartDate;
    }
    public void setEduStartDate(String eduStartDate)
    {
        this.eduStartDate = CommonUtil.convertDate(eduStartDate);
    }
    public String getEduEndDate()
    {
        return eduEndDate;
    }
    public void setEduEndDate(String eduEndDate)
    {
        this.eduEndDate = CommonUtil.convertDate(eduEndDate);
    }
    public String getCompDate()
    {
        return compDate;
    }
    public void setCompDate(String compDate)
    {
        this.compDate = CommonUtil.convertDate(compDate);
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
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getEduUserPlanId()
    {
        return eduUserPlanId;
    }
    public void setEduUserPlanId(String eduUserPlanId)
    {
        this.eduUserPlanId = eduUserPlanId;
    }
    public String getEduUserPlanDesc()
    {
        return eduUserPlanDesc;
    }
    public void setEduUserPlanDesc(String eduUserPlanDesc)
    {
        this.eduUserPlanDesc = eduUserPlanDesc;
    }
    public String getIsPracReq()
    {
        return isPracReq;
    }
    public void setIsPracReq(String isPracReq)
    {
        this.isPracReq = isPracReq;
    }
    public String getEduUserPlanSpDesc()
    {
        return eduUserPlanSpDesc;
    }
    public void setEduUserPlanSpDesc(String eduUserPlanSpDesc)
    {
        this.eduUserPlanSpDesc = eduUserPlanSpDesc;
    }
    public String getEduUserPlanSpId()
    {
        return eduUserPlanSpId;
    }
    public void setEduUserPlanSpId(String eduUserPlanSpId)
    {
        this.eduUserPlanSpId = eduUserPlanSpId;
    }
}
