package enhance.kac.edu.treval.job.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 직무교육훈련실기 상세 dto
 * @author  hyosung
 * @version $Id: EduTrevalJobDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduTrevalJobDetailDTO extends BaseDTO
{
    /** 성명 */
    private String empId                        = "";
    private String empName                      = "";
    /** 소속 */
    private String deptDesc                     = "";
    /** 초기교육훈련 */
    private String eduFirstDesc                 = "";
    /** 초기교육훈련기간 */
    private String eduFirstStartDate            = "";
    private String eduFirstEndDate              = "";
    /** 초기교육훈련점수 */
    private String eduFirstResultScore          = "";
    /** 초기교육훈련결과 */
    private String eduFirstStatus               = "";
    private String eduFirstStatusDesc           = "";
    /** 초기교육훈련평가관 */
    private String eduFirstChargeId             = "";
    private String eduFirstChargeDesc           = "";
    /** 직무교육훈련 */
    private String eduSpecialId                 = "";
    private String eduSpecialDesc               = "";
    /** 직무교육훈련기간 */
    private String eduSpecialStartDate          = "";
    private String eduSpecialEndDate            = "";
    /** 직무교육훈련실기 */
    private String eduPracticalId               = "";
    private String eduPracticalDesc             = "";
    /** 직무교육훈련필답형 */
    private String noteExamStatus               = "";
    private String noteExamStatusDesc           = "";
    /** 직무교육훈련필답형 평가자 */
    private String noteExamById                 = "";
    private String noteExamByName               = "";
    /** 직무교육훈련작업형 */
    private String workExamStatus               = "";
    private String workExamStatusDesc           = "";
    /** 직무교육훈련작업형 평가자 */
    private String workExamById                 = "";
    private String workExamByName               = "";
    /** 직무교육훈련실기 자격증발급여부 */
    private String eduPracticalCertIssue        = "";
    private String eduPracticalCertIssueDesc    = "";
    /** 직무교육훈련실기기간 */
    private String eduPracticalStartDate        = "";
    private String eduPracticalEndDate          = "";
    /** 직무교육훈련실기교수 */
    private String eduProfId                    = "";
    private String eduProfName                  = "";
    /** 직무교육훈련실기확인일 */
    private String eduPracticalCompDate         = "";
    /** 직무교육실기 판정관 */
    private String raterId                      = "";
    private String raterName                    = "";
    /** 재시험여부 */
    private String isReExam                     = "";
    /** 비고 */
    private String remark                       = "";
    /** 개인별교육훈련계획(초기) ID */
    private String eduUserPlanId                = "";
    /** 개인별교육훈련계획(직무) ID */
    private String eduUserPlanSpId              = "";
    
    /** 필기시험 직접입력 */
    /** 필기시험 배점기준 */
    private String firstExamScore               = "";
    /** 필기시험 평가결과 */
    private String firstExamResult              = "";
    private String firstExamResultDesc          = "";
    /** 필기시험 평가자 */
    private String firstExamById                = "";
    private String firstExamByName              = "";
    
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
    public String getDeptDesc()
    {
        return deptDesc;
    }
    public void setDeptDesc(String deptDesc)
    {
        this.deptDesc = deptDesc;
    }
    public String getEduFirstDesc()
    {
        return eduFirstDesc;
    }
    public void setEduFirstDesc(String eduFirstDesc)
    {
        this.eduFirstDesc = eduFirstDesc;
    }
    public String getEduFirstStartDate()
    {
        return eduFirstStartDate;
    }
    public void setEduFirstStartDate(String eduFirstStartDate)
    {
        this.eduFirstStartDate = CommonUtil.convertDate(eduFirstStartDate);
    }
    public String getEduFirstEndDate()
    {
        return eduFirstEndDate;
    }
    public void setEduFirstEndDate(String eduFirstEndDate)
    {
        this.eduFirstEndDate = CommonUtil.convertDate(eduFirstEndDate);
    }
    public String getEduFirstResultScore()
    {
        return eduFirstResultScore;
    }
    public void setEduFirstResultScore(String eduFirstResultScore)
    {
        this.eduFirstResultScore = eduFirstResultScore;
    }
    public String getEduFirstStatus()
    {
        return eduFirstStatus;
    }
    public void setEduFirstStatus(String eduFirstStatus)
    {
        this.eduFirstStatus = eduFirstStatus;
    }
    public String getEduFirstStatusDesc()
    {
        return eduFirstStatusDesc;
    }
    public void setEduFirstStatusDesc(String eduFirstStatusDesc)
    {
        this.eduFirstStatusDesc = eduFirstStatusDesc;
    }
    public String getEduFirstChargeId()
    {
        return eduFirstChargeId;
    }
    public void setEduFirstChargeId(String eduFirstChargeId)
    {
        this.eduFirstChargeId = eduFirstChargeId;
    }
    public String getEduFirstChargeDesc()
    {
        return eduFirstChargeDesc;
    }
    public void setEduFirstChargeDesc(String eduFirstChargeDesc)
    {
        this.eduFirstChargeDesc = eduFirstChargeDesc;
    }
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
    public String getEduSpecialStartDate()
    {
        return eduSpecialStartDate;
    }
    public void setEduSpecialStartDate(String eduSpecialStartDate)
    {
        this.eduSpecialStartDate = CommonUtil.convertDate(eduSpecialStartDate);
    }
    public String getEduSpecialEndDate()
    {
        return eduSpecialEndDate;
    }
    public void setEduSpecialEndDate(String eduSpecialEndDate)
    {
        this.eduSpecialEndDate = CommonUtil.convertDate(eduSpecialEndDate);
    }
    public String getEduPracticalId()
    {
        return eduPracticalId;
    }
    public void setEduPracticalId(String eduPracticalId)
    {
        this.eduPracticalId = eduPracticalId;
    }
    public String getEduPracticalDesc()
    {
        return eduPracticalDesc;
    }
    public void setEduPracticalDesc(String eduPracticalDesc)
    {
        this.eduPracticalDesc = eduPracticalDesc;
    }
    public String getNoteExamStatus()
    {
        return noteExamStatus;
    }
    public void setNoteExamStatus(String noteExamStatus)
    {
        this.noteExamStatus = noteExamStatus;
    }
    public String getNoteExamStatusDesc()
    {
        return noteExamStatusDesc;
    }
    public void setNoteExamStatusDesc(String noteExamStatusDesc)
    {
        this.noteExamStatusDesc = noteExamStatusDesc;
    }
    public String getNoteExamById()
    {
        return noteExamById;
    }
    public void setNoteExamById(String noteExamById)
    {
        this.noteExamById = noteExamById;
    }
    public String getNoteExamByName()
    {
        return noteExamByName;
    }
    public void setNoteExamByName(String noteExamByName)
    {
        this.noteExamByName = noteExamByName;
    }
    public String getWorkExamStatus()
    {
        return workExamStatus;
    }
    public void setWorkExamStatus(String workExamStatus)
    {
        this.workExamStatus = workExamStatus;
    }
    public String getWorkExamStatusDesc()
    {
        return workExamStatusDesc;
    }
    public void setWorkExamStatusDesc(String workExamStatusDesc)
    {
        this.workExamStatusDesc = workExamStatusDesc;
    }
    public String getWorkExamById()
    {
        return workExamById;
    }
    public void setWorkExamById(String workExamById)
    {
        this.workExamById = workExamById;
    }
    public String getWorkExamByName()
    {
        return workExamByName;
    }
    public void setWorkExamByName(String workExamByName)
    {
        this.workExamByName = workExamByName;
    }
    public String getEduPracticalCertIssue()
    {
        return eduPracticalCertIssue;
    }
    public void setEduPracticalCertIssue(String eduPracticalCertIssue)
    {
        this.eduPracticalCertIssue = eduPracticalCertIssue;
    }
    public String getEduPracticalCertIssueDesc()
    {
        return eduPracticalCertIssueDesc;
    }
    public void setEduPracticalCertIssueDesc(String eduPracticalCertIssueDesc)
    {
        this.eduPracticalCertIssueDesc = eduPracticalCertIssueDesc;
    }
    public String getEduPracticalStartDate()
    {
        return eduPracticalStartDate;
    }
    public void setEduPracticalStartDate(String eduPracticalStartDate)
    {
        this.eduPracticalStartDate = CommonUtil.convertDate(eduPracticalStartDate);
    }
    public String getEduPracticalEndDate()
    {
        return eduPracticalEndDate;
    }
    public void setEduPracticalEndDate(String eduPracticalEndDate)
    {
        this.eduPracticalEndDate = CommonUtil.convertDate(eduPracticalEndDate);
    }
    public String getEduProfId()
    {
        return eduProfId;
    }
    public void setEduProfId(String eduProfId)
    {
        this.eduProfId = eduProfId;
    }
    public String getEduProfName()
    {
        return eduProfName;
    }
    public void setEduProfName(String eduProfName)
    {
        this.eduProfName = eduProfName;
    }
    public String getEduPracticalCompDate()
    {
        return eduPracticalCompDate;
    }
    public void setEduPracticalCompDate(String eduPracticalCompDate)
    {
        this.eduPracticalCompDate = CommonUtil.convertDate(eduPracticalCompDate);
    }
    public String getRaterId()
    {
        return raterId;
    }
    public void setRaterId(String raterId)
    {
        this.raterId = raterId;
    }
    public String getRaterName()
    {
        return raterName;
    }
    public void setRaterName(String raterName)
    {
        this.raterName = raterName;
    }
    public String getIsReExam()
    {
        return isReExam;
    }
    public void setIsReExam(String isReExam)
    {
        this.isReExam = isReExam;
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
    public String getEduUserPlanSpId()
    {
        return eduUserPlanSpId;
    }
    public void setEduUserPlanSpId(String eduUserPlanSpId)
    {
        this.eduUserPlanSpId = eduUserPlanSpId;
    }
    public String getFirstExamScore()
    {
        return firstExamScore;
    }
    public void setFirstExamScore(String firstExamScore)
    {
        this.firstExamScore = firstExamScore;
    }
    public String getFirstExamResult()
    {
        return firstExamResult;
    }
    public void setFirstExamResult(String firstExamResult)
    {
        this.firstExamResult = firstExamResult;
    }
    public String getFirstExamResultDesc()
    {
        return firstExamResultDesc;
    }
    public void setFirstExamResultDesc(String firstExamResultDesc)
    {
        this.firstExamResultDesc = firstExamResultDesc;
    }
    public String getFirstExamById()
    {
        return firstExamById;
    }
    public void setFirstExamById(String firstExamById)
    {
        this.firstExamById = firstExamById;
    }
    public String getFirstExamByName()
    {
        return firstExamByName;
    }
    public void setFirstExamByName(String firstExamByName)
    {
        this.firstExamByName = firstExamByName;
    }
}
