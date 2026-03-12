package enhance.kac.edu.user.form;

import common.struts.BaseForm;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanDetailDTO;

/**
 * 개인별훈련계획 상세 Form
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts.form name="eduUserPlanDetailForm"
 */
public class EduUserPlanDetailForm extends BaseForm
{
    private EduUserPlanCommonDTO eduUserPlanCommonDTO = new EduUserPlanCommonDTO();
    private EduUserPlanDetailDTO eduUserPlanDetailDTO = new EduUserPlanDetailDTO();
    
    public EduUserPlanCommonDTO getEduUserPlanCommonDTO()
    {
        return eduUserPlanCommonDTO;
    }
    public void setEduUserPlanCommonDTO(EduUserPlanCommonDTO eduUserPlanCommonDTO)
    {
        this.eduUserPlanCommonDTO = eduUserPlanCommonDTO;
    }
    public EduUserPlanDetailDTO getEduUserPlanDetailDTO()
    {
        return eduUserPlanDetailDTO;
    }
    public void setEduUserPlanDetailDTO(EduUserPlanDetailDTO eduUserPlanDetailDTO)
    {
        this.eduUserPlanDetailDTO = eduUserPlanDetailDTO;
    }
}
