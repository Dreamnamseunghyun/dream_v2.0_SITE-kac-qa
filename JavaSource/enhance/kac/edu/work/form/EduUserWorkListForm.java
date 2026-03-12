package enhance.kac.edu.work.form;

import common.struts.BaseForm;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;

/**
 * 개인별근무표 목록 Form
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * 
 * @struts.form name="eduUserWorkListForm"
 */
public class EduUserWorkListForm extends BaseForm
{    
    /** 개인별근무표 CommonDTO */
    private EduUserWorkCommonDTO eduUserWorkCommonDTO = new EduUserWorkCommonDTO();
   
    public EduUserWorkCommonDTO getEduUserWorkCommonDTO()
    {
        return eduUserWorkCommonDTO;
    }
    public void setEduUserWorkCommonDTO(EduUserWorkCommonDTO eduUserWorkCommonDTO)
    {
        this.eduUserWorkCommonDTO = eduUserWorkCommonDTO;
    }
}
