package enhance.kac.edu.user.form;

import common.struts.BaseForm;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanContCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanContDetailDTO;

/**
 * 개인별훈련교과목 상세 Form
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts.form name="eduUserPlanContDetailForm"
 */
public class EduUserPlanContDetailForm extends BaseForm
{
    private EduUserPlanCommonDTO eduUserPlanCommonDTO = new EduUserPlanCommonDTO();
    private EduUserPlanContCommonDTO eduUserPlanContCommonDTO = new EduUserPlanContCommonDTO();
    private EduUserPlanContDetailDTO eduUserPlanContDetailDTO = new EduUserPlanContDetailDTO();
    
    public EduUserPlanCommonDTO getEduUserPlanCommonDTO()
    {
        return eduUserPlanCommonDTO;
    }
    public void setEduUserPlanCommonDTO(EduUserPlanCommonDTO eduUserPlanCommonDTO)
    {
        this.eduUserPlanCommonDTO = eduUserPlanCommonDTO;
    }
    public EduUserPlanContCommonDTO getEduUserPlanContCommonDTO()
    {
        return eduUserPlanContCommonDTO;
    }
    public void setEduUserPlanContCommonDTO(EduUserPlanContCommonDTO eduUserPlanContCommonDTO)
    {
        this.eduUserPlanContCommonDTO = eduUserPlanContCommonDTO;
    }
    public EduUserPlanContDetailDTO getEduUserPlanContDetailDTO()
    {
        return eduUserPlanContDetailDTO;
    }
    public void setEduUserPlanContDetailDTO(EduUserPlanContDetailDTO eduUserPlanContDetailDTO)
    {
        this.eduUserPlanContDetailDTO = eduUserPlanContDetailDTO;
    }
}
