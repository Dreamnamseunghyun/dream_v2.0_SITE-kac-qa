package enhance.kac.edu.mng.dept.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.dept.dto.EduMngDeptCommonDTO;
import enhance.kac.edu.mng.dept.dto.EduMngDeptDetailDTO;

/**
 * 조직교육관리- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduMngDeptDetailForm"
 */
public class EduMngDeptDetailForm extends BaseForm
{
    //========================================================================
    /** 조직교육관리 공통 */ 
    private EduMngDeptCommonDTO eduMngDeptCommonDTO = new EduMngDeptCommonDTO();
    //========================================================================
    /** 조직교육관리 상세 */
    private EduMngDeptDetailDTO eduMngDeptDetailDTO = new EduMngDeptDetailDTO();
    
    public EduMngDeptCommonDTO getEduMngDeptCommonDTO() {
		return eduMngDeptCommonDTO;
	}

	public void setEduMngDeptCommonDTO(EduMngDeptCommonDTO eduMngDeptCommonDTO) {
		this.eduMngDeptCommonDTO = eduMngDeptCommonDTO;
	}

	public EduMngDeptDetailDTO getEduMngDeptDetailDTO() {
		return eduMngDeptDetailDTO;
	}

	public void setEduMngDeptDetailDTO(EduMngDeptDetailDTO eduMngDeptDetailDTO) {
		this.eduMngDeptDetailDTO = eduMngDeptDetailDTO;
	}
}
