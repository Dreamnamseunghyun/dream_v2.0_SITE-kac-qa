package enhance.kac.edu.user.form;

import common.struts.BaseForm;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanContCommonDTO;

/**
 * 개인별훈련교과목 목록 Form
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * 
 * @struts.form name="eduUserPlanContListForm"
 */
public class EduUserPlanContListForm extends BaseForm
{    
    /** 개인별훈련계획 CommonDTO*/
    private EduUserPlanCommonDTO eduUserPlanCommonDTO = new EduUserPlanCommonDTO();
    /** 개인별훈련교과목 CommonDTO */
    private EduUserPlanContCommonDTO eduUserPlanContCommonDTO = new EduUserPlanContCommonDTO();
   
    public EduUserPlanContCommonDTO getEduUserPlanContCommonDTO()
    {
        return eduUserPlanContCommonDTO;
    }
    public void setEduUserPlanContCommonDTO(EduUserPlanContCommonDTO eduUserPlanContCommonDTO)
    {
        this.eduUserPlanContCommonDTO = eduUserPlanContCommonDTO;
    }
    public EduUserPlanCommonDTO getEduUserPlanCommonDTO()
    {
        return eduUserPlanCommonDTO;
    }
    public void setEduUserPlanCommonDTO(EduUserPlanCommonDTO eduUserPlanCommonDTO)
    {
        this.eduUserPlanCommonDTO = eduUserPlanCommonDTO;
    }
}
