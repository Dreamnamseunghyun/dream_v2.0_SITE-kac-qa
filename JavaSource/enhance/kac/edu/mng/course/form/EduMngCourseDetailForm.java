package enhance.kac.edu.mng.course.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.edu.mng.course.dto.EduMngCourseCommonDTO;
import enhance.kac.edu.mng.course.dto.EduMngCourseDetailDTO;

/**
 * 교과목관리- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduMngCourseDetailForm"
 */
public class EduMngCourseDetailForm extends BaseForm
{
    private EduMngCourseCommonDTO eduMngCourseCommonDTO = new EduMngCourseCommonDTO();
    private EduMngCourseDetailDTO eduMngCourseDetailDTO = new EduMngCourseDetailDTO();
    
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}

	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}

	public EduMngCourseCommonDTO getEduMngCourseCommonDTO() 
	{
		return eduMngCourseCommonDTO;
	}

	public void setEduMngCourseCommonDTO(EduMngCourseCommonDTO eduMngCourseCommonDTO) 
	{
		this.eduMngCourseCommonDTO = eduMngCourseCommonDTO;
	}

	public EduMngCourseDetailDTO getEduMngCourseDetailDTO() 
	{
		return eduMngCourseDetailDTO;
	}

	public void setEduMngCourseDetailDTO(EduMngCourseDetailDTO eduMngCourseDetailDTO) 
	{
		this.eduMngCourseDetailDTO = eduMngCourseDetailDTO;
	}

}
