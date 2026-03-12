package enhance.kac.edu.user.form;

import common.struts.BaseForm;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;

/**
 * 개인별훈련계획 목록 Form
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * 
 * @struts.form name="eduUserPlanListForm"
 */
public class EduUserPlanListForm extends BaseForm
{    
    /** 개인별훈련계획 CommonDTO */
    private EduUserPlanCommonDTO eduUserPlanCommonDTO = new EduUserPlanCommonDTO();
   
    public EduUserPlanCommonDTO getEduUserPlanCommonDTO()
    {
        return eduUserPlanCommonDTO;
    }
    public void setEduUserPlanCommonDTO(EduUserPlanCommonDTO eduUserPlanCommonDTO)
    {
        this.eduUserPlanCommonDTO = eduUserPlanCommonDTO;
    }
}
