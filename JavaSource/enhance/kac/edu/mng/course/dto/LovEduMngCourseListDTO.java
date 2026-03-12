package enhance.kac.edu.mng.course.dto;

import common.bean.BaseDTO;

/**
 * LOV교과목관리  dto
 * @author  hyosung
 * @version $Id: LovEduMngCourseListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovEduMngCourseListDTO extends BaseDTO
{
    /** 교과목 ID */
    private String courseListId     = "";
    /** 교과목명*/
    private String courseListDesc   = "";
    
    public String getCourseListId()
    {
        return courseListId;
    }
    public void setCourseListId(String courseListId)
    {
        this.courseListId = courseListId;
    }
    public String getCourseListDesc()
    {
        return courseListDesc;
    }
    public void setCourseListDesc(String courseListDesc)
    {
        this.courseListDesc = courseListDesc;
    }
}
