package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;

/**
 * LOV교육과정  dto
 * @author  hyosung
 * @version $Id: LovEduCourseListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovEduCourseListDTO extends BaseDTO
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
   


}

