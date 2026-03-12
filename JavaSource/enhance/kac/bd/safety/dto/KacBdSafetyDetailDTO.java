package enhance.kac.bd.safety.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 안전컨설팅 상세 dto
 * @author  hyosung
 * @version $Id: KacBdDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class KacBdSafetyDetailDTO extends BaseDTO
{
	/**회사NO */
    private String compNo                     ="";
    /**안전컨설팅id*/
    private String safeConsltId               ="";
    /**안전컨설팅No*/
    private String safeConsltNo               ="";
   /** 제목*/
    private String description                ="";
    /** 시작일*/
    private String startDate                  ="";
    /** 시작시*/
    private String startTime                  ="";
    /** 종료일*/
    private String endDate                    ="";
    /** 종료시*/
    private String endTime                    ="";
    /** 주요내용*/
    private String cause                      ="";
    /** 결론(권고사항)*/
    private String result                     ="";
    /** 생상자Id*/
    private String creBy                      ="";
    /** 생상자명*/
    private String creDesc                    ="";
    /** 부서Id*/
    private String deptId                     ="";
    /** 부서명*/
    private String deptName                   ="";
    /** */
    private String remark                     ="";
    
    
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getSafeConsltId()
    {
        return safeConsltId;
    }
    public void setSafeConsltId(String safeConsltId)
    {
        this.safeConsltId = safeConsltId;
    }
    
    
    public String getSafeConsltNo()
    {
        return safeConsltNo;
    }
    public void setSafeConsltNo(String safeConsltNo)
    {
        this.safeConsltNo = safeConsltNo;
    }
   
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getStartDate()
    {
        return startDate;
    }
    public void setStartDate(String startDate)
    {
        this.startDate = CommonUtil.convertDate(startDate);
    }
    public String getStartTime()
    {
        return startTime;
    }
    public void setStartTime(String startTime)
    {
        this.startTime = CommonUtil.convertTime(startTime);
    }
    public String getEndDate()
    {
        return endDate;
    }
    public void setEndDate(String endDate)
    {
        this.endDate = CommonUtil.convertDate(endDate);
    }
    public String getEndTime()
    {
        return endTime;
    }
    public void setEndTime(String endTime)
    {
        this.endTime = CommonUtil.convertTime(endTime);
    }
    public String getCause()
    {
        return cause;
    }
    public void setCause(String cause)
    {
        this.cause = cause;
    }
    public String getResult()
    {
        return result;
    }
    public void setResult(String result)
    {
        this.result = result;
    }
    public String getCreBy()
    {
        return creBy;
    }
    public void setCreBy(String creBy)
    {
        this.creBy = creBy;
    }
    public String getCreDesc()
    {
        return creDesc;
    }
    public void setCreDesc(String creDesc)
    {
        this.creDesc = creDesc;
    }
    public String getDeptId()
    {
        return deptId;
    }
    public void setDeptId(String deptId)
    {
        this.deptId = deptId;
    }
    public String getDeptName()
    {
        return deptName;
    }
    public void setDeptName(String deptName)
    {
        this.deptName = deptName;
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
