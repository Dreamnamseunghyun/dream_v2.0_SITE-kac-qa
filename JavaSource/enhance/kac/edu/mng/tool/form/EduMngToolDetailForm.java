package enhance.kac.edu.mng.tool.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.tool.dto.EduMngToolCommonDTO;
import enhance.kac.edu.mng.tool.dto.EduMngToolDetailDTO;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts.form name="eduMngToolDetailForm"
 */
public class EduMngToolDetailForm extends BaseForm
{
    private EduMngToolCommonDTO eduMngToolCommonDTO=new EduMngToolCommonDTO();
    private EduMngToolDetailDTO eduMngToolDetailDTO=new EduMngToolDetailDTO();
    
    public EduMngToolCommonDTO getEduMngToolCommonDTO()
    {
        return eduMngToolCommonDTO;
    }
    public void setEduMngToolCommonDTO(EduMngToolCommonDTO eduMngToolCommonDTO)
    {
        this.eduMngToolCommonDTO = eduMngToolCommonDTO;
    }
    public EduMngToolDetailDTO getEduMngToolDetailDTO()
    {
        return eduMngToolDetailDTO;
    }
    public void setEduMngToolDetailDTO(EduMngToolDetailDTO eduMngToolDetailDTO)
    {
        this.eduMngToolDetailDTO = eduMngToolDetailDTO;
    }
}
