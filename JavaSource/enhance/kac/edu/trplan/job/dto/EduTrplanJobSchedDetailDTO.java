package enhance.kac.edu.trplan.job.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 직무교육훈련 교과목 상세 DTO
 * @author  jung7126
 * @version $Id: EduTrplanJobSchedDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class EduTrplanJobSchedDetailDTO extends BaseDTO
{
	/** 직무교육훈련 교과목 ID */
    private String eduSpecialListId     = "";
    /** 직무교육훈련 ID */
    private String eduSpecialId         = "";
    /** 교과목 ID */
    private String courseListId         = "";
    /** 교과목명 */
    private String courseListDesc       = "";
    /** 직무교육훈련 교과목 상태 ID */
    private String specialListStatus    = "";
    /** 직무교육훈련 교과목 상태명 */
    private String specialListStatusDesc= "";
    /** 직무교육훈련 교과목 교육시작일자 */
    private String listStartDate        = "";
    /** 직무교육훈련 교과목 교육종료일자 */
    private String listEndDate          = "";
    /** 교육내용 */
    private String eduContents          = "";
    /** 비고 */
    private String remark               = "";
    /** 교과목 총교육시간 */
    private String eduTotalTime         = "";
    /** 교육장소 */
    private String eduPlace             = "";
    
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
    public String getCourseListId()
    {
        return courseListId;
    }
    public void setCourseListId(String courseListId)
    {
        this.courseListId = courseListId;
    }
    public String getCourseListDesc()
    {
        return courseListDesc;
    }
    public void setCourseListDesc(String courseListDesc)
    {
        this.courseListDesc = courseListDesc;
    }
    public String getSpecialListStatus()
    {
        return specialListStatus;
    }
    public void setSpecialListStatus(String specialListStatus)
    {
        this.specialListStatus = specialListStatus;
    }
    public String getSpecialListStatusDesc()
    {
        return specialListStatusDesc;
    }
    public void setSpecialListStatusDesc(String specialListStatusDesc)
    {
        this.specialListStatusDesc = specialListStatusDesc;
    }
    public String getListStartDate()
    {
        return listStartDate;
    }
    public void setListStartDate(String listStartDate)
    {
        this.listStartDate = CommonUtil.convertDate(listStartDate);
    }
    public String getListEndDate()
    {
        return listEndDate;
    }
    public void setListEndDate(String listEndDate)
    {
        this.listEndDate = CommonUtil.convertDate(listEndDate);
    }
    public String getEduContents()
    {
        return eduContents;
    }
    public void setEduContents(String eduContents)
    {
        this.eduContents = eduContents;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getEduTotalTime()
    {
        return eduTotalTime;
    }
    public void setEduTotalTime(String eduTotalTime)
    {
        this.eduTotalTime = eduTotalTime;
    }
    public String getEduPlace()
    {
        return eduPlace;
    }
    public void setEduPlace(String eduPlace)
    {
        this.eduPlace = eduPlace;
    }
}