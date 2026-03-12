package enhance.kac.edu.treval.job.form;

import common.struts.BaseForm;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;

/**
 * 직무교육훈련실기- 목록 form
 * @author  hyosung
 * @version $Id: EduTrevalJobListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrevalJobListForm"
 */
public class EduTrevalJobListForm extends BaseForm
{    
    /** 직무교육훈련실기*/
    private EduTrevalJobCommonDTO eduTrevalJobCommonDTO=new EduTrevalJobCommonDTO();
   
    public EduTrevalJobCommonDTO getEduTrevalJobCommonDTO()
    {
        return eduTrevalJobCommonDTO;
    }
    public void setEduTrevalJobCommonDTO(EduTrevalJobCommonDTO eduTrevalJobCommonDTO)
    {
        this.eduTrevalJobCommonDTO = eduTrevalJobCommonDTO;
    }
}
