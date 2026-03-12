package enhance.kac.edu.mng.course.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.course.dto.EduMngCourseCommonDTO;

/**
 * 교과목관리 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduMngCourseListForm"
 */
public class EduMngCourseListForm extends BaseForm
{    
    private EduMngCourseCommonDTO eduMngCourseCommonDTO = new EduMngCourseCommonDTO();

    public EduMngCourseCommonDTO getEduMngCourseCommonDTO() 
	{
		return eduMngCourseCommonDTO;
	}

	public void setEduMngCourseCommonDTO(EduMngCourseCommonDTO eduMngCourseCommonDTO) 
	{
		this.eduMngCourseCommonDTO = eduMngCourseCommonDTO;
	}
}
