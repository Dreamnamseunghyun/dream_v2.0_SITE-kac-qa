package enhance.kac.edu.user.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 개인별훈련교과목 상세 DTO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public class EduUserPlanContDetailDTO extends BaseDTO
{
    /** 교과목명 */
    private String description          = "";
    /** 교육장소 */
    private String eduPlace             = "";
    /** 교관명 */
    private String instEmpName          = "";
    /** 교육내용 */
    private String eduContents          = "";
    /** 교육시작일 */
    private String eduStartDate         = "";
    /** 교육시작시간 */
    private String eduStartTime         = "";
    /** 교육종료일 */
    private String eduEndDate           = "";
    /** 교육종료시간 */
    private String eduEndTime           = "";
    /** 총점 */
    private String totalScore           = "";
    /** 합격점수 */
    private String passScore            = "";
    /** 획득점수 */
    private String userScore            = "";
    /** 평가결과명 */
    private String evalResultDesc       = "";
    /** 비고 */
    private String remark               = "";
    /** 교관 ID */
    private String instEmpId            = "";
    /** 평가결과 */
    private String evalResult           = "";
    /** 훈련계획 ID */
    private String eduUserPlanId        = "";
    /** 훈련교과목 ID */
    private String eduUserPlanContId    = "";
    
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getEduPlace()
    {
        return eduPlace;
    }
    public void setEduPlace(String eduPlace)
    {
        this.eduPlace = eduPlace;
    }
    public String getInstEmpName()
    {
        return instEmpName;
    }
    public void setInstEmpName(String instEmpName)
    {
        this.instEmpName = instEmpName;
    }
    public String getEduContents()
    {
        return eduContents;
    }
    public void setEduContents(String eduContents)
    {
        this.eduContents = eduContents;
    }
    public String getEduStartDate()
    {
        return eduStartDate;
    }
    public void setEduStartDate(String eduStartDate)
    {
        this.eduStartDate = CommonUtil.convertDate(eduStartDate);
    }
    public String getEduStartTime()
    {
        return eduStartTime;
    }
    public void setEduStartTime(String eduStartTime)
    {
        this.eduStartTime = CommonUtil.convertTime(eduStartTime);
    }
    public String getEduEndDate()
    {
        return eduEndDate;
    }
    public void setEduEndDate(String eduEndDate)
    {
        this.eduEndDate = CommonUtil.convertDate(eduEndDate);
    }
    public String getEduEndTime()
    {
        return eduEndTime;
    }
    public void setEduEndTime(String eduEndTime)
    {
        this.eduEndTime = CommonUtil.convertTime(eduEndTime);
    }
    public String getTotalScore()
    {
        return totalScore;
    }
    public void setTotalScore(String totalScore)
    {
        this.totalScore = totalScore;
    }
    public String getPassScore()
    {
        return passScore;
    }
    public void setPassScore(String passScore)
    {
        this.passScore = passScore;
    }
    public String getUserScore()
    {
        return userScore;
    }
    public void setUserScore(String userScore)
    {
        this.userScore = userScore;
    }
    public String getEvalResultDesc()
    {
        return evalResultDesc;
    }
    public void setEvalResultDesc(String evalResultDesc)
    {
        this.evalResultDesc = evalResultDesc;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getInstEmpId()
    {
        return instEmpId;
    }
    public void setInstEmpId(String instEmpId)
    {
        this.instEmpId = instEmpId;
    }
    public String getEvalResult()
    {
        return evalResult;
    }
    public void setEvalResult(String evalResult)
    {
        this.evalResult = evalResult;
    }
    public String getEduUserPlanId()
    {
        return eduUserPlanId;
    }
    public void setEduUserPlanId(String eduUserPlanId)
    {
        this.eduUserPlanId = eduUserPlanId;
    }
    public String getEduUserPlanContId()
    {
        return eduUserPlanContId;
    }
    public void setEduUserPlanContId(String eduUserPlanContId)
    {
        this.eduUserPlanContId = eduUserPlanContId;
    }    
}
