package enhance.kac.edu.mng.eqtype.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeCommonDTO;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeDetailDTO;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts.form name="eduMngEqTypeDetailForm"
 */
public class EduMngEqTypeDetailForm extends BaseForm
{
    private EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO=new EduMngEqTypeCommonDTO();
    private EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO=new EduMngEqTypeDetailDTO();
    
    public EduMngEqTypeCommonDTO getEduMngEqTypeCommonDTO()
    {
        return eduMngEqTypeCommonDTO;
    }
    public void setEduMngEqTypeCommonDTO(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO)
    {
        this.eduMngEqTypeCommonDTO = eduMngEqTypeCommonDTO;
    }
    public EduMngEqTypeDetailDTO getEduMngEqTypeDetailDTO()
    {
        return eduMngEqTypeDetailDTO;
    }
    public void setEduMngEqTypeDetailDTO(EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO)
    {
        this.eduMngEqTypeDetailDTO = eduMngEqTypeDetailDTO;
    }
}
