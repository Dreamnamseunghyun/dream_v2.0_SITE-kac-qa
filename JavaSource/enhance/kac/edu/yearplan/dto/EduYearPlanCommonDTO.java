package enhance.kac.edu.yearplan.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련계획 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class EduYearPlanCommonDTO extends BaseDTO
{
	/** 교육훈련계획Id */
	private String eduId				= "";
    /** 교육훈련계획Id */
    private String filterEduType                = "";
    /** 교육훈련계획Id */
    private String filterEduStatus                = "";
    
    /** 교육훈련계획Id */
    private String filterYyyy                = "";
    /** 교육훈련계획Id */
    private String filterEduTypeDesc                = "";
    /** 교육훈련계획Id */
    private String filterTitle                = "";
    /** 교육훈련계획Id */
    private String filterEduStatusDesc                = "";
    
	/** 필터- last여부*/
	private String isLastVersion     	= "";
	/** 필터- Revision 상태ID*/
	private String revisionStatus    	= "";
	/** 필터- Revision 상태명*/
	private String revisionStatusDesc   = "";
	/** 필터- Revision 번호*/
	private String revNo     			= "";
	
    /** Notice에서 조회 변수 */
    private String filterMainNotice         = "";

    public String getEduId()
    {
        return eduId;
    }
    public void setEduId(String eduId)
    {
        this.eduId = eduId;
    }
    public String getFilterEduType()
    {
        return filterEduType;
    }
    public void setFilterEduType(String filterEduType)
    {
        this.filterEduType = filterEduType;
    }
    public String getFilterEduStatus()
    {
        return filterEduStatus;
    }
    public void setFilterEduStatus(String filterEduStatus)
    {
        this.filterEduStatus = filterEduStatus;
    }
    public String getFilterYyyy()
    {
        return filterYyyy;
    }
    public void setFilterYyyy(String filterYyyy)
    {
        this.filterYyyy = filterYyyy;
    }
    public String getFilterEduTypeDesc()
    {
        return filterEduTypeDesc;
    }
    public void setFilterEduTypeDesc(String filterEduTypeDesc)
    {
        this.filterEduTypeDesc = filterEduTypeDesc;
    }
    public String getFilterTitle()
    {
        return filterTitle;
    }
    public void setFilterTitle(String filterTitle)
    {
        this.filterTitle = filterTitle;
    }
   
    public String getFilterEduStatusDesc()
    {
        return filterEduStatusDesc;
    }
    public void setFilterEduStatusDesc(String filterEduStatusDesc)
    {
        this.filterEduStatusDesc = filterEduStatusDesc;
    }
    public String getIsLastVersion()
    {
        return isLastVersion;
    }
    public void setIsLastVersion(String isLastVersion)
    {
        this.isLastVersion = isLastVersion;
    }
    public String getRevisionStatus()
    {
        return revisionStatus;
    }
    public void setRevisionStatus(String revisionStatus)
    {
        this.revisionStatus = revisionStatus;
    }
    public String getRevisionStatusDesc()
    {
        return revisionStatusDesc;
    }
    public void setRevisionStatusDesc(String revisionStatusDesc)
    {
        this.revisionStatusDesc = revisionStatusDesc;
    }
    public String getRevNo()
    {
        return revNo;
    }
    public void setRevNo(String revNo)
    {
        this.revNo = revNo;
    }
    public String getFilterMainNotice()
    {
        return filterMainNotice;
    }
    public void setFilterMainNotice(String filterMainNotice)
    {
        this.filterMainNotice = filterMainNotice;
    }
}
