package enhance.kac.edu.user.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 개인별훈련계획 상세 DTO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public class EduUserPlanDetailDTO extends BaseDTO
{
    /** 사원 ID */
    private String empId              = "";
    /** 사원명 */
    private String empName            = "";
    /** 부서 ID */
    private String deptId             = "";
    /** 부서명 */
    private String deptDesc           = "";
    /** 교육과정 ID */
    private String eduCrslstId        = "";
    /** 교육과정명 */
    private String eduCrslstDesc      = "";
    /** 훈련계획시작일 */
    private String planStartDate      = "";
    /** 훈련계획시작일 */
    private String planEndDate        = "";
    /** 훈련실행시작일 */
    private String resultStartDate    = "";
    /** 훈련실행시작일 */
    private String resultEndDate      = "";
    /** 훈련진행상태 */
    private String eduStatus          = "";
    /** 훈련진행상태명 */
    private String eduStatusDesc      = "";
    /** 훈련계획명 */
    private String eduUserPlanDesc    = "";
    /** 훈련계획 ID */
    private String eduUserPlanId      = "";
    /** EHRD 교육훈련 ID */
    private String ehrdCrsCode        = "";
    /** EHRD 교육훈련명칭 */
    private String ehrdSqCurmNm       = "";
    /** EHRD 교육훈련 연도 */
    private String ehrdSqYear         = "";
    /** EHRD 교육훈련 SeqNo */
    private String ehrdSqNo           = "";
    /** EHRD 교육훈련 수강코드 */
    private String ehrdCrsApplyCode   = "";
    /** 교육과정 종류 */
    private String eduCrslstType      = "";
    /** 교육과정 종류 */
    private String eduCrslstTypeDesc  = "";
    
    public String getEhrdCrsApplyCode() {
		return ehrdCrsApplyCode;
	}
	public void setEhrdCrsApplyCode(String ehrdCrsApplyCode) {
		this.ehrdCrsApplyCode = ehrdCrsApplyCode;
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
    public String getPlanStartDate()
    {
        return planStartDate;
    }
    public void setPlanStartDate(String planStartDate)
    {
        this.planStartDate = CommonUtil.convertDate(planStartDate);
    }
    public String getPlanEndDate()
    {
        return planEndDate;
    }
    public void setPlanEndDate(String planEndDate)
    {
        this.planEndDate = CommonUtil.convertDate(planEndDate);
    }
    public String getResultStartDate()
    {
        return resultStartDate;
    }
    public void setResultStartDate(String resultStartDate)
    {
        this.resultStartDate = CommonUtil.convertDate(resultStartDate);
    }
    public String getResultEndDate()
    {
        return resultEndDate;
    }
    public void setResultEndDate(String resultEndDate)
    {
        this.resultEndDate = CommonUtil.convertDate(resultEndDate);
    }
    public String getEduStatus()
    {
        return eduStatus;
    }
    public void setEduStatus(String eduStatus)
    {
        this.eduStatus = eduStatus;
    }
    public String getEduStatusDesc()
    {
        return eduStatusDesc;
    }
    public void setEduStatusDesc(String eduStatusDesc)
    {
        this.eduStatusDesc = eduStatusDesc;
    }
    public String getEduUserPlanDesc()
    {
        return eduUserPlanDesc;
    }
    public void setEduUserPlanDesc(String eduUserPlanDesc)
    {
        this.eduUserPlanDesc = eduUserPlanDesc;
    }
    public String getEduUserPlanId()
    {
        return eduUserPlanId;
    }
    public void setEduUserPlanId(String eduUserPlanId)
    {
        this.eduUserPlanId = eduUserPlanId;
    }
    public String getEhrdCrsCode()
    {
        return ehrdCrsCode;
    }
    public void setEhrdCrsCode(String ehrdCrsCode)
    {
        this.ehrdCrsCode = ehrdCrsCode;
    }
    public String getEhrdSqCurmNm()
    {
        return ehrdSqCurmNm;
    }
    public void setEhrdSqCurmNm(String ehrdSqCurmNm)
    {
        this.ehrdSqCurmNm = ehrdSqCurmNm;
    }
    public String getEhrdSqYear()
    {
        return ehrdSqYear;
    }
    public void setEhrdSqYear(String ehrdSqYear)
    {
        this.ehrdSqYear = ehrdSqYear;
    }
    public String getEhrdSqNo()
    {
        return ehrdSqNo;
    }
    public void setEhrdSqNo(String ehrdSqNo)
    {
        this.ehrdSqNo = ehrdSqNo;
    }
    public String getEduCrslstType()
    {
        return eduCrslstType;
    }
    public void setEduCrslstType(String eduCrslstType)
    {
        this.eduCrslstType = eduCrslstType;
    }
    public String getEduCrslstTypeDesc()
    {
        return eduCrslstTypeDesc;
    }
    public void setEduCrslstTypeDesc(String eduCrslstTypeDesc)
    {
        this.eduCrslstTypeDesc = eduCrslstTypeDesc;
    }
}
