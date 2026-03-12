package enhance.kac.edu.yearplan.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 교육훈련계획 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class EduYearPlanHdrDetailDTO extends BaseDTO
{
	/** 교육Id */
	private String eduId						= "";
	
	private String eduNo                       = "";
	/** 년도*/
	private String year						= "";
	/** 상태*/
    private String statusDesc                     = "";
    /** 상태*/
    private String status                     = "";
    /** 제목*/
    private String title                     = "";
	/** 비고 */
	private String remark						= "";

	/** 개정이력 id */
	private String revisionhistId 		= "";
	/** 개정 상태 */
	private String revisionStatusId 	= "";
	/** 마지막 버전 여부 */
	private String isLastVersion 		= "";
	
	
    public String getEduNo()
    {
        return eduNo;
    }
    public void setEduNo(String eduNo)
    {
        this.eduNo = eduNo;
    }
    public String getEduId()
    {
        return eduId;
    }
    public void setEduId(String eduId)
    {
        this.eduId = eduId;
    }
    public String getYear()
    {
        return year;
    }
    public void setYear(String year)
    {
        this.year = year;
    }
    public String getStatusDesc()
    {
        return statusDesc;
    }
    public void setStatusDesc(String statusDesc)
    {
        this.statusDesc = statusDesc;
    }
    public String getStatus()
    {
        return status;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }
    public String getTitle()
    {
        return title;
    }
    public void setTitle(String title)
    {
        this.title = title;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getRevisionhistId()
    {
        return revisionhistId;
    }
    public void setRevisionhistId(String revisionhistId)
    {
        this.revisionhistId = revisionhistId;
    }
    public String getRevisionStatusId()
    {
        return revisionStatusId;
    }
    public void setRevisionStatusId(String revisionStatusId)
    {
        this.revisionStatusId = revisionStatusId;
    }
    public String getIsLastVersion()
    {
        return isLastVersion;
    }
    public void setIsLastVersion(String isLastVersion)
    {
        this.isLastVersion = isLastVersion;
    }

	
}
