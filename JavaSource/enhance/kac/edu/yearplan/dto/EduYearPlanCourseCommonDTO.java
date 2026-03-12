package enhance.kac.edu.yearplan.dto;

import common.bean.BaseDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class EduYearPlanCourseCommonDTO extends BaseDTO
{
    /** 교육훈련계획Id */
    private String eduId                = "";
	/** 교과목관리 Id */
	private String eduCourseListId      = "";
	
    public String getEduId()
    {
        return eduId;
    }
    public void setEduId(String eduId)
    {
        this.eduId = eduId;
    }
    public String getEduCourseListId()
    {
        return eduCourseListId;
    }
    public void setEduCourseListId(String eduCourseListId)
    {
        this.eduCourseListId = eduCourseListId;
    }
}
