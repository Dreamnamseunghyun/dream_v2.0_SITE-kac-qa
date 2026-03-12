package enhance.kac.edu.mng.course.dto;

import common.bean.BaseDTO;

/**
 * 교과목관리 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class EduMngCourseDetailDTO extends BaseDTO
{
	/** 교과목 ID */
	private String courseListId    = "";
	/** 교과목명 */
	private String courseListDesc  = "";
	/** 교과목시간 */
	private String courseTime      = "";
	/** 사용여부 */
	private String isUse           = "";
	/** 비고 */
	private String remark          = "";
	/** 정렬 */
	private String ordNo           = "";
	/** 자격증 */
	private String eduCertNo       = "";
	private String eduCertDesc     = "";
	private String eduCertId       = "";
	private String certEqDesc      = "";
	
	private String courseComment   = "";
	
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
    public String getCourseTime()
    {
        return courseTime;
    }
    public void setCourseTime(String courseTime)
    {
        this.courseTime = courseTime;
    }
    public String getIsUse()
    {
        return isUse;
    }
    public void setIsUse(String isUse)
    {
        this.isUse = isUse;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getOrdNo()
    {
        return ordNo;
    }
    public void setOrdNo(String ordNo)
    {
        this.ordNo = ordNo;
    }
    public String getEduCertNo()
    {
        return eduCertNo;
    }
    public void setEduCertNo(String eduCertNo)
    {
        this.eduCertNo = eduCertNo;
    }
    public String getEduCertDesc()
    {
        return eduCertDesc;
    }
    public void setEduCertDesc(String eduCertDesc)
    {
        this.eduCertDesc = eduCertDesc;
    }
    public String getEduCertId()
    {
        return eduCertId;
    }
    public void setEduCertId(String eduCertId)
    {
        this.eduCertId = eduCertId;
    }
    public String getCertEqDesc()
    {
        return certEqDesc;
    }
    public void setCertEqDesc(String certEqDesc)
    {
        this.certEqDesc = certEqDesc;
    }
    public String getCourseComment()
    {
        return courseComment;
    }
    public void setCourseComment(String courseComment)
    {
        this.courseComment = courseComment;
    }
}
