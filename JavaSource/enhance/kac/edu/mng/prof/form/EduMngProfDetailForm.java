package enhance.kac.edu.mng.prof.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.prof.dto.EduMngProfCommonDTO;
import enhance.kac.edu.mng.prof.dto.EduMngProfDetailDTO;

/**
 * 교수목록- 상세 Form
 * @author  hyosung
 * @version $Id: EduMngProfDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduMngProfDetailForm"
 */
public class EduMngProfDetailForm extends BaseForm
{
    /** 교수목록*/
    private EduMngProfCommonDTO eduMngProfCommonDTO=new EduMngProfCommonDTO();
    /** 교수목록 상세DTO*/
    private EduMngProfDetailDTO eduMngProfDetailDTO=new EduMngProfDetailDTO();
    public EduMngProfCommonDTO getEduMngProfCommonDTO()
    {
        return eduMngProfCommonDTO;
    }
    public void setEduMngProfCommonDTO(EduMngProfCommonDTO eduMngProfCommonDTO)
    {
        this.eduMngProfCommonDTO = eduMngProfCommonDTO;
    }
    public EduMngProfDetailDTO getEduMngProfDetailDTO()
    {
        return eduMngProfDetailDTO;
    }
    public void setEduMngProfDetailDTO(EduMngProfDetailDTO eduMngProfDetailDTO)
    {
        this.eduMngProfDetailDTO = eduMngProfDetailDTO;
    }
    
   
}
