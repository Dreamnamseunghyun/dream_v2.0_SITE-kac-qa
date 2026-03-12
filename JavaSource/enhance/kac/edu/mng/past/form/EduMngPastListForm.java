package enhance.kac.edu.mng.past.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.past.dto.EduMngPastCommonDTO;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts.form name="eduMngPastListForm"
 */
public class EduMngPastListForm extends BaseForm
{    
    private EduMngPastCommonDTO eduMngPastCommonDTO=new EduMngPastCommonDTO();
   
    public EduMngPastCommonDTO getEduMngPastCommonDTO()
    {
        return eduMngPastCommonDTO;
    }
    public void setEduMngPastCommonDTO(EduMngPastCommonDTO eduMngPastCommonDTO)
    {
        this.eduMngPastCommonDTO = eduMngPastCommonDTO;
    }
}
