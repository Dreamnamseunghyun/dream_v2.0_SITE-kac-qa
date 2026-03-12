package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;
import oracle.sql.CLOB;

/**
 * 교육훈련과정 상세 dto
 * @author  hyosung
 * @version $Id: EduCourseDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduCourseDetailDTO extends BaseDTO
{
    /**회사NO */
    private String compNo                       ="";
    /** 교육과정ID*/
    private String eduCrsLstId                  ="";
    /** 교육과정No*/
    private String eduCrsLstNo                  ="";
    /** 교육과정명*/
    private String description                  ="";
    /** 교육구분*/
    private String trType                       ="";
    /** 교육구분명*/
    private String trTypeDesc                   ="";
    /** 교육기관*/
    private String trainAgency                  ="";
    /** 교육종류Id*/
    private String eduCrsLstType                ="";
    /** 교육종류명*/
    private String eduCrsTypeDesc              ="";
    /** 배정시간(시간)*/
    private String assignTime                    ="";
    /** 교과목명*/
    private String contents                      ="";
    /** 비고*/
    private String remark                        ="";
    /** 사용여부*/
    private String isUse                         ="";
    /** 목표*/
    private String goal                          ="";
    /** 교육방법*/
    private String eduMethod                     ="";
    /** 최션version여부*/
    private String isLastVersion                 ="";
    /** revision상태*/
    private String revisionStatus                ="";
    /** revision상태명*/
    private String revisionStatusDesc            ="";
    /** revision History Id*/
    private String revisionHistId                ="";
    /** revision History No*/
    private String revisionHistNo                ="";
    /** 자격증 ID*/
    private String eduCertId                    = "";
    /** 자격증명 */
    private String eduCertDesc                  = "";
    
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
    
    public String getEduCrsLstNo()
    {
        return eduCrsLstNo;
    }
    public void setEduCrsLstNo(String eduCrsLstNo)
    {
        this.eduCrsLstNo = eduCrsLstNo;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getTrType()
    {
        return trType;
    }
    public void setTrType(String trType)
    {
        this.trType = trType;
    }
    public String getTrTypeDesc()
    {
        return trTypeDesc;
    }
    public void setTrTypeDesc(String trTypeDesc)
    {
        this.trTypeDesc = trTypeDesc;
    }
    public String getTrainAgency()
    {
        return trainAgency;
    }
    public void setTrainAgency(String trainAgency)
    {
        this.trainAgency = trainAgency;
    }
    public String getEduCrsLstType()
    {
        return eduCrsLstType;
    }
    public void setEduCrsLstType(String eduCrsLstType)
    {
        this.eduCrsLstType = eduCrsLstType;
    }
   
    public String getEduCrsTypeDesc()
    {
        return eduCrsTypeDesc;
    }
    public void setEduCrsTypeDesc(String eduCrsTypeDesc)
    {
        this.eduCrsTypeDesc = eduCrsTypeDesc;
    }
    public String getAssignTime()
    {
        return assignTime;
    }
    public void setAssignTime(String assignTime)
    {
        this.assignTime = assignTime;
    }
    public String getContents()
    {
        return contents;
    }
    public void setContents(String contents)
    {
        this.contents = contents;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getIsUse()
    {
        return isUse;
    }
    public void setIsUse(String isUse)
    {
        this.isUse = isUse;
    }
    public String getGoal()
    {
        return goal;
    }
    public void setGoal(String goal)
    { 
        this.goal = goal;
    }
    public String getEduMethod()
    {
        return eduMethod;
    }
    public void setEduMethod(String eduMethod)
    {
        this.eduMethod = eduMethod;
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
    public String getRevisionHistId()
    {
        return revisionHistId;
    }
    public void setRevisionHistId(String revisionHistId)
    {
        this.revisionHistId = revisionHistId;
    }
    public String getRevisionHistNo()
    {
        return revisionHistNo;
    }
    public void setRevisionHistNo(String revisionHistNo)
    {
        this.revisionHistNo = revisionHistNo;
    }
    public String getEduCertId()
    {
        return eduCertId;
    }
    public void setEduCertId(String eduCertId)
    {
        this.eduCertId = eduCertId;
    }
    public String getEduCertDesc()
    {
        return eduCertDesc;
    }
    public void setEduCertDesc(String eduCertDesc)
    {
        this.eduCertDesc = eduCertDesc;
    }
}
