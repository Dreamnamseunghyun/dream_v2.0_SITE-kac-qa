package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련과정 - 입교가능 상세 dto
 * @author  hyosung
 * @version $Id: EduCourseDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduCourseChildDetailDTO extends BaseDTO
{
    /**회사NO */
    private String compNo                       ="";
    /** 입교가능 ID*/
    private String eduCrsMapId                  ="";
    /** 교육과정ID*/
    private String eduCrsLstId                  ="";
    /** 입교가능 교육훈련과정*/
    private String cEduCrsLstId                 ="";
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
    private String eduCrsTypeDesc                ="";
    /** 비고*/
    private String remark                        ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getEduCrsMapId()
    {
        return eduCrsMapId;
    }
    public void setEduCrsMapId(String eduCrsMapId)
    {
        this.eduCrsMapId = eduCrsMapId;
    }
    public String getEduCrsLstId()
    {
        return eduCrsLstId;
    }
    public void setEduCrsLstId(String eduCrsLstId)
    {
        this.eduCrsLstId = eduCrsLstId;
    }
    public String getcEduCrsLstId()
    {
        return cEduCrsLstId;
    }
    public void setcEduCrsLstId(String cEduCrsLstId)
    {
        this.cEduCrsLstId = cEduCrsLstId;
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
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }


}

