package enhance.kac.edu.trplan.job.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 직무교육훈련 교과목 상세 DTO
 * @author  jung7126
 * @version $Id: EduTrplanJobSchedPlanDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class EduTrplanJobSchedPlanDetailDTO extends BaseDTO
{
    /** 직무교육훈련 교과목 상세 ID */
    private String eduSpecialDetailId   = "";
    /** 직무교육훈련 교과목 ID */
    private String eduSpecialListId     = "";
    /** 직무교육훈련 ID */
    private String eduSpecialId         = "";
    /** 직무교육훈련 교과목 상세 시작일자 */
    private String detailStartDate      = "";
    /** 직무교육훈련 교과목 상세 시작시간 */
    private String detailStartTime      = "";
    /** 직무교육훈련 교과목 상세 종료일자 */
    private String detailEndDate        = "";
    /** 직무교육훈련 교과목 상세 종료시간 */
    private String detailEndTime        = "";
    /** 직무교육훈련 교과목 상세 교육시간 */
    private String detailEduTime        = "";
    /** 직무교육훈련 교과목 상세 교육내용 */
    private String detailContents       = "";
    /** 직무교육훈련 교과목 상세 비고 */
    private String remark               = "";
    /** 직무교육훈련 교과목 상세 교관 ID */
    private String eduTchId             = "";
    /** 직무교육훈련 교과목 상세 교관명 */
    private String eduTchDesc           = "";
    
    public String getEduSpecialDetailId()
    {
        return eduSpecialDetailId;
    }
    public void setEduSpecialDetailId(String eduSpecialDetailId)
    {
        this.eduSpecialDetailId = eduSpecialDetailId;
    }
    public String getEduSpecialListId()
    {
        return eduSpecialListId;
    }
    public void setEduSpecialListId(String eduSpecialListId)
    {
        this.eduSpecialListId = eduSpecialListId;
    }
    public String getEduSpecialId()
    {
        return eduSpecialId;
    }
    public void setEduSpecialId(String eduSpecialId)
    {
        this.eduSpecialId = eduSpecialId;
    }
    public String getDetailStartDate()
    {
        return detailStartDate;
    }
    public void setDetailStartDate(String detailStartDate)
    {
        this.detailStartDate = CommonUtil.convertDate(detailStartDate);
    }
    public String getDetailStartTime()
    {
        return detailStartTime;
    }
    public void setDetailStartTime(String detailStartTime)
    {
        this.detailStartTime = CommonUtil.convertTime(detailStartTime);
    }
    public String getDetailEndDate()
    {
        return detailEndDate;
    }
    public void setDetailEndDate(String detailEndDate)
    {
        this.detailEndDate = CommonUtil.convertDate(detailEndDate);
    }
    public String getDetailEndTime()
    {
        return detailEndTime;
    }
    public void setDetailEndTime(String detailEndTime)
    {
        this.detailEndTime = CommonUtil.convertTime(detailEndTime);
    }
    public String getDetailEduTime()
    {
        return detailEduTime;
    }
    public void setDetailEduTime(String detailEduTime)
    {
        this.detailEduTime = detailEduTime;
    }
    public String getDetailContents()
    {
        return detailContents;
    }
    public void setDetailContents(String detailContents)
    {
        this.detailContents = detailContents;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getEduTchId()
    {
        return eduTchId;
    }
    public void setEduTchId(String eduTchId)
    {
        this.eduTchId = eduTchId;
    }
    public String getEduTchDesc()
    {
        return eduTchDesc;
    }
    public void setEduTchDesc(String eduTchDesc)
    {
        this.eduTchDesc = eduTchDesc;
    }
}
