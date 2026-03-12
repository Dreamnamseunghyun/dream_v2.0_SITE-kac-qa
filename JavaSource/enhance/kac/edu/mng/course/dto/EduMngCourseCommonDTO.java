package enhance.kac.edu.mng.course.dto;

import common.bean.BaseDTO;

/**
 * 교과목관리 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class EduMngCourseCommonDTO extends BaseDTO
{
	/** 교과목명 */
	private String filterCourseListDesc    = "";
	/** 자격증명 */
	private String filterEduCertDesc       = "";
	private String filterEduCertId         = "";
	/** 교과목관리 Id */
	private String courseListId            = "";
	
    public String getFilterCourseListDesc()
    {
        return filterCourseListDesc;
    }
    public void setFilterCourseListDesc(String filterCourseListDesc)
    {
        this.filterCourseListDesc = filterCourseListDesc;
    }
    public String getCourseListId()
    {
        return courseListId;
    }
    public void setCourseListId(String courseListId)
    {
        this.courseListId = courseListId;
    }
    public String getFilterEduCertDesc()
    {
        return filterEduCertDesc;
    }
    public void setFilterEduCertDesc(String filterEduCertDesc)
    {
        this.filterEduCertDesc = filterEduCertDesc;
    }
    public String getFilterEduCertId()
    {
        return filterEduCertId;
    }
    public void setFilterEduCertId(String filterEduCertId)
    {
        this.filterEduCertId = filterEduCertId;
    }
}
