package dream.work.mng.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * WorkMng Page - Detail DTO
 * @author hyosung
 * @version $Id: WorkMngDetailDTO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public class WorkMngDetailDTO extends BaseDTO
{
	/** 회사No*/
    private String compNo                   ="";
    /** key값*/
    private String mnginslstId              ="";
    /** keyNo*/
    private String mnginslstNo              ="";
    /** 관리검사명*/
    private String description              ="";
    /** 상태id*/
    private String mnginslstStatus          ="";
    /** 상태명*/
    private String mnginslstStatusDesc      ="";
    /** 공항명Id*/
    private String aplocId                  ="";
    /** 공항명*/
    private String aplocDesc                ="";
    /**시작일자*/
    private String startDate                ="";
    /** 종료일자*/
    private String endDate                  ="";
    /** 비고*/
    private String remark                   ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getMnginslstId()
    {
        return mnginslstId;
    }
    public void setMnginslstId(String mnginslstId)
    {
        this.mnginslstId = mnginslstId;
    }
    public String getMnginslstNo()
    {
        return mnginslstNo;
    }
    public void setMnginslstNo(String mnginslstNo)
    {
        this.mnginslstNo = mnginslstNo;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getMnginslstStatus()
    {
        return mnginslstStatus;
    }
    public void setMnginslstStatus(String mnginslstStatus)
    {
        this.mnginslstStatus = mnginslstStatus;
    }
    public String getMnginslstStatusDesc()
    {
        return mnginslstStatusDesc;
    }
    public void setMnginslstStatusDesc(String mnginslstStatusDesc)
    {
        this.mnginslstStatusDesc = mnginslstStatusDesc;
    }
    public String getAplocId()
    {
        return aplocId;
    }
    public void setAplocId(String aplocId)
    {
        this.aplocId = aplocId;
    }
    public String getAplocDesc()
    {
        return aplocDesc;
    }
    public void setAplocDesc(String aplocDesc)
    {
        this.aplocDesc = aplocDesc;
    }
    public String getStartDate()
    {
        return startDate;
    }
    public void setStartDate(String startDate)
    {
        this.startDate = CommonUtil.convertDate(startDate);
    }
    public String getEndDate()
    {
        return endDate;
    }
    public void setEndDate(String endDate)
    {
        this.endDate = CommonUtil.convertDate(endDate);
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
