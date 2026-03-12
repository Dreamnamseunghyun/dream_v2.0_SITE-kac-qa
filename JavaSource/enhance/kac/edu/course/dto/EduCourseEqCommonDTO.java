package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련 설비 공통 dto
 * @author  hyosung
 * @version $Id: EduCourseEqCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduCourseEqCommonDTO extends BaseDTO
{
	/** 회사번호 */
    private String compNo                  ="";
    /** 교육과정ID*/
    private String eduCrsLstId             ="";
    /** 설비 ID*/
    private String eduCrsEqId             ="";
   /** 설비종류Id*/
    private String eqCtgId                 ="";
    /** 자격증명ID*/
    private String eduCrsCertId            ="";
            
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
    public String getEduCrsEqId()
    {
        return eduCrsEqId;
    }
    public void setEduCrsEqId(String eduCrsEqId)
    {
        this.eduCrsEqId = eduCrsEqId;
    }
    public String getEqCtgId()
    {
        return eqCtgId;
    }
    public void setEqCtgId(String eqCtgId)
    {
        this.eqCtgId = eqCtgId;
    }
    public String getEduCrsCertId()
    {
        return eduCrsCertId;
    }
    public void setEduCrsCertId(String eduCrsCertId)
    {
        this.eduCrsCertId = eduCrsCertId;
    }
    
    
}