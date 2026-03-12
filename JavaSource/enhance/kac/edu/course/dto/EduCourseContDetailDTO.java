package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련과정 - 교과목 상세 dto
 * @author  hyosung
 * @version $Id: EduCourseContDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduCourseContDetailDTO extends BaseDTO
{
    /** 회사번호 */
    private String compNo                  ="";
    /** 교육과정ID*/
    private String eduCrsLstId             ="";
    /** 교과목Id*/
    private String eduCrsContId             ="";
    /** 순서*/
    private String stepNum                  ="";
    /** 교과목명*/
    private String description              ="";
    /** 배정시간*/
    private String assignTime               ="";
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
    public String getEduCrsLstId()
    {
        return eduCrsLstId;
    }
    public void setEduCrsLstId(String eduCrsLstId)
    {
        this.eduCrsLstId = eduCrsLstId;
    }
    public String getEduCrsContId()
    {
        return eduCrsContId;
    }
    public void setEduCrsContId(String eduCrsContId)
    {
        this.eduCrsContId = eduCrsContId;
    }
    public String getStepNum()
    {
        return stepNum;
    }
    public void setStepNum(String stepNum)
    {
        this.stepNum = stepNum;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getAssignTime()
    {
        return assignTime;
    }
    public void setAssignTime(String assignTime)
    {
        this.assignTime = assignTime;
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

