package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;

/**
 * 자격증 상세 dto
 * @author  hyosung
 * @version $Id: EduCourseCertiDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduCourseCertiDetailDTO extends BaseDTO
{
    /**회사NO */
    private String compNo                       ="";
   /** 교육과정ID*/
    private String eduCrsLstId                  ="";
   /** 자격증Id*/
    private String eduCrsCertId                 ="";
    /** 자격증명*/
    private String description                  ="";
    /** 비고*/
    private String remark                       ="";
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
    public String getEduCrsCertId()
    {
        return eduCrsCertId;
    }
    public void setEduCrsCertId(String eduCrsCertId)
    {
        this.eduCrsCertId = eduCrsCertId;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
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

