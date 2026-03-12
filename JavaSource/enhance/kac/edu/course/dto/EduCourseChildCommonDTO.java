package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;

/**
 * 입교가능 목록 dto
 * @author  hyosung
 * @version $Id: EduCourseCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduCourseChildCommonDTO extends BaseDTO
{
	/** 회사번호 */
    private String compNo                  ="";
    /** 교육과정ID*/
    private String eduCrsLstId             ="";
    /** 입교가능 ID*/
    private String eduCrsMapId             ="";
    /** Child ID*/
    private String cEduCrsLstId            ="";
    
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
    public String getEduCrsMapId()
    {
        return eduCrsMapId;
    }
    public void setEduCrsMapId(String eduCrsMapId)
    {
        this.eduCrsMapId = eduCrsMapId;
    }
    public String getcEduCrsLstId()
    {
        return cEduCrsLstId;
    }
    public void setcEduCrsLstId(String cEduCrsLstId)
    {
        this.cEduCrsLstId = cEduCrsLstId;
    }
    
}