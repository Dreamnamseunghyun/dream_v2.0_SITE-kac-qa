package enhance.kac.edu.mng.eqtype.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeCommonDTO;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts.form name="eduMngEqTypeListForm"
 */
public class EduMngEqTypeListForm extends BaseForm
{    
    private EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO=new EduMngEqTypeCommonDTO();
   
    public EduMngEqTypeCommonDTO getEduMngEqTypeCommonDTO()
    {
        return eduMngEqTypeCommonDTO;
    }
    public void setEduMngEqTypeCommonDTO(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO)
    {
        this.eduMngEqTypeCommonDTO = eduMngEqTypeCommonDTO;
    }
}
