package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련 교범 공통 dto
 * @author  hyosung
 * @version $Id: EduCourseManualCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduCourseManualCommonDTO extends BaseDTO
{
	/** 회사번호 */
    private String compNo                  ="";
    /** 교육과정ID*/
    private String eduCrsLstId             ="";
    /** 훈련별메뉴얼Id*/
    private String eduManualId             ="";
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
    
    
}