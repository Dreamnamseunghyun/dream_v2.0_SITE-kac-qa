package enhance.kac.edu.mng.past.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.past.dto.EduMngPastCommonDTO;
import enhance.kac.edu.mng.past.dto.EduMngPastDetailDTO;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts.form name="eduMngPastDetailForm"
 */
public class EduMngPastDetailForm extends BaseForm
{
    private EduMngPastCommonDTO eduMngPastCommonDTO=new EduMngPastCommonDTO();
    private EduMngPastDetailDTO eduMngPastDetailDTO=new EduMngPastDetailDTO();
    
    public EduMngPastCommonDTO getEduMngPastCommonDTO()
    {
        return eduMngPastCommonDTO;
    }
    public void setEduMngPastCommonDTO(EduMngPastCommonDTO eduMngPastCommonDTO)
    {
        this.eduMngPastCommonDTO = eduMngPastCommonDTO;
    }
    public EduMngPastDetailDTO getEduMngPastDetailDTO()
    {
        return eduMngPastDetailDTO;
    }
    public void setEduMngPastDetailDTO(EduMngPastDetailDTO eduMngPastDetailDTO)
    {
        this.eduMngPastDetailDTO = eduMngPastDetailDTO;
    }
}
