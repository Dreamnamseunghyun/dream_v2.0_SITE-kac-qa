package enhance.kac.edu.mng.dept.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.dept.dto.EduMngDeptCommonDTO;

/**
 * 교육조직관리 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduMngDeptListForm"
 */
public class EduMngDeptListForm extends BaseForm
{    
    //교육조관리 공통 DTO
    private EduMngDeptCommonDTO eduMngDeptCommonDTO =new EduMngDeptCommonDTO();

    public EduMngDeptCommonDTO getEduMngDeptCommonDTO()
    {
        return eduMngDeptCommonDTO;
    }

    public void setEduMngDeptCommonDTO(EduMngDeptCommonDTO eduMngDeptCommonDTO)
    {
        this.eduMngDeptCommonDTO = eduMngDeptCommonDTO;
    }

}
