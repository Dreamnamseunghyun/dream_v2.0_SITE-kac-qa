package enhance.kac.edu.work.form;

import common.struts.BaseForm;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDetailDTO;

/**
 * 개인별근무표 상세 Form
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts.form name="eduUserWorkDetailForm"
 */
public class EduUserWorkDetailForm extends BaseForm
{
    private EduUserWorkCommonDTO eduUserWorkCommonDTO = new EduUserWorkCommonDTO();
    private EduUserWorkDetailDTO eduUserWorkDetailDTO = new EduUserWorkDetailDTO();
    
    public EduUserWorkCommonDTO getEduUserWorkCommonDTO()
    {
        return eduUserWorkCommonDTO;
    }
    public void setEduUserWorkCommonDTO(EduUserWorkCommonDTO eduUserWorkCommonDTO)
    {
        this.eduUserWorkCommonDTO = eduUserWorkCommonDTO;
    }
    public EduUserWorkDetailDTO getEduUserWorkDetailDTO()
    {
        return eduUserWorkDetailDTO;
    }
    public void setEduUserWorkDetailDTO(EduUserWorkDetailDTO eduUserWorkDetailDTO)
    {
        this.eduUserWorkDetailDTO = eduUserWorkDetailDTO;
    }
}
