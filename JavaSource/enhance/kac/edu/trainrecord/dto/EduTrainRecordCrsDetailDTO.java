package enhance.kac.edu.trainrecord.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 교육훈련기록부 교육과정 상세 dto
 * @author  hyosung
 * @version $Id: EduTrainRecordCrsDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduTrainRecordCrsDetailDTO extends BaseDTO
{
    /** 교육과정 ID */
    private String eduCrslstId          = "";
    /** 교육과정명 */
    private String eduCrslstDesc        = "";
    /** 교육종류 */
    private String eduCrslstTypeDesc    = "";
    /** 교육기관 */
    private String eduInst              = "";
    /** 교육시작일 */
    private String resultStartDate      = "";
    /** 교육종료일 */
    private String resultEndDate        = "";
    /** 비고*/
    private String remark               = "";
    /** 개인별교육훈련 ID */
    private String eduUserPlanId        = "";
    /** 개인별교육훈련명 */
    private String eduUserPlanDesc      = "";
    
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
    public String getEduCrslstTypeDesc()
    {
        return eduCrslstTypeDesc;
    }
    public void setEduCrslstTypeDesc(String eduCrslstTypeDesc)
    {
        this.eduCrslstTypeDesc = eduCrslstTypeDesc;
    }
    public String getEduInst()
    {
        return eduInst;
    }
    public void setEduInst(String eduInst)
    {
        this.eduInst = eduInst;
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
}
