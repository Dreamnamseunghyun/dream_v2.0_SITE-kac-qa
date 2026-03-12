package enhance.kac.edu.mng.prof.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.prof.dto.EduMngProfCommonDTO;

/**
 * 교수목록- 목록 form
 * @author  hyosung
 * @version $Id: EduMngProfListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduMngProfListForm"
 */
public class EduMngProfListForm extends BaseForm
{    
    /** 교수목록*/
    private EduMngProfCommonDTO eduMngProfCommonDTO=new EduMngProfCommonDTO();
   
    public EduMngProfCommonDTO getEduMngProfCommonDTO()
    {
        return eduMngProfCommonDTO;
    }
    public void setEduMngProfCommonDTO(EduMngProfCommonDTO eduMngProfCommonDTO)
    {
        this.eduMngProfCommonDTO = eduMngProfCommonDTO;
    }

}
