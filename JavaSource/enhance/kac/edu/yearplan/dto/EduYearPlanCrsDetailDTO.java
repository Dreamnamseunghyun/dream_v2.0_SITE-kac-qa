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
public class EduYearPlanCrsDetailDTO extends BaseDTO
{
	/** 점검Id */
	private String eduCrsId				= "";
    /** 점검Id */
    private String crsId                = "";
    /** 점검Id */
    private String eduCrsType           = "";

    /** 점검Id */
    private String crsDesc              = "";

    /** 점검Id */
    private String eduCrsTypeDesc       = "";

    /** 점검Id */
    private String startDate            = "";

    /** 점검Id */
    private String endDate              = "";

    /** 점검Id */
    private String duration             = "";

    /** 점검Id */
    private String remark               = "";
    
    private String eduId             = "";
    
    

    public String getEduId()
    {
        return eduId;
    }

    public void setEduId(String eduId)
    {
        this.eduId = eduId;
    }

    public String getEduCrsId()
    {
        return eduCrsId;
    }

    public void setEduCrsId(String eduCrsId)
    {
        this.eduCrsId = eduCrsId;
    }

    public String getCrsId()
    {
        return crsId;
    }

    public void setCrsId(String crsId)
    {
        this.crsId = crsId;
    }

    public String getEduCrsType()
    {
        return eduCrsType;
    }

    public void setEduCrsType(String eduCrsType)
    {
        this.eduCrsType = eduCrsType;
    }

    public String getCrsDesc()
    {
        return crsDesc;
    }

    public void setCrsDesc(String crsDesc)
    {
        this.crsDesc = crsDesc;
    }

    public String getEduCrsTypeDesc()
    {
        return eduCrsTypeDesc;
    }

    public void setEduCrsTypeDesc(String eduCrsTypeDesc)
    {
        this.eduCrsTypeDesc = eduCrsTypeDesc;
    }

    public String getStartDate()
    {
        return startDate;
    }

    public void setStartDate(String startDate)
    {
        this.startDate = CommonUtil.convertDate(startDate) ;
    }

    public String getEndDate()
    {
        return endDate;
    }

    public void setEndDate(String endDate)
    {
        this.endDate = CommonUtil.convertDate(endDate);
    }

    public String getDuration()
    {
        return duration;
    }

    public void setDuration(String duration)
    {
        this.duration = duration;
    }

    public String getRemark()
    {
        return remark;
    }

    public void setRemark(String remark)
    {
        this.remark = remark;
    }
}
