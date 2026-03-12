package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;

/**
 * 교과목 목록 dto
 * @author  hyosung
 * @version $Id: EduCourseContCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduCourseContCommonDTO extends BaseDTO
{
	/** 회사번호 */
    private String compNo                  ="";
    /** 교육과정ID*/
    private String eduCrsLstId             ="";
    /** 교과목Id*/
    private String eduCrsContId             ="";
  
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
   
    
}