package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 교육훈련과정 교범 상세 dto
 * @author  hyosung
 * @version $Id: EduCourseManualDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduCourseManualDetailDTO extends BaseDTO
{
    /**회사No */
    private String compNo                       ="";
   /** 교육과정ID*/
    private String eduCrsLstId                  ="";
    /** 훈련별메뉴얼ID */
    private String eduManualId                   ="";
    /** 제목*/
    private String description                  ="";
    /** Manual status*/
    private String eduManualStatus              ="";
    /** 메뉴얼 상태명*/
    private String eduManualStatusDesc          ="";
    /** 변경사항*/
    private String changes                      ="";
    /** 비고*/
    private String remark                       ="";
    /** 작성자ID*/
    private String creBy                        ="";
    /** 작성자명*/
    private String creDesc                      ="";
    /** 작성일자*/
    private String creDate                      ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getEduCrsLstId()
    {
        return eduCrsLstId;
    }
    public void setEduCrsLstId(String eduCrsLstId)
    {
        this.eduCrsLstId = eduCrsLstId;
    }
  
    public String getEduManualId()
    {
        return eduManualId;
    }
    public void setEduManualId(String eduManualId)
    {
        this.eduManualId = eduManualId;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getEduManualStatus()
    {
        return eduManualStatus;
    }
    public void setEduManualStatus(String eduManualStatus)
    {
        this.eduManualStatus = eduManualStatus;
    }
    public String getEduManualStatusDesc()
    {
        return eduManualStatusDesc;
    }
    public void setEduManualStatusDesc(String eduManualStatusDesc)
    {
        this.eduManualStatusDesc = eduManualStatusDesc;
    }
    public String getChanges()
    {
        return changes;
    }
    public void setChanges(String changes)
    {
        this.changes = changes;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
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
    public String getCreDate()
    {
        return creDate;
    }
    public void setCreDate(String creDate)
    {
        this.creDate = CommonUtil.convertDate(creDate);
    }
    

}

