package enhance.kac.edu.treval.job.form;

import common.struts.BaseForm;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracCommonDTO;

/**
 * 직무교육훈련실기- 목록 form
 * @author  hyosung
 * @version $Id: EduTrevalJobPracListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrevalJobPracListForm"
 */
public class EduTrevalJobPracListForm extends BaseForm
{    
    /** 공통DTO*/
    private EduTrevalJobCommonDTO eduTrevalJobCommonDTO=new EduTrevalJobCommonDTO();
    /** 직무교육훈련실기*/
    private EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO=new EduTrevalJobPracCommonDTO();
   
    public EduTrevalJobCommonDTO getEduTrevalJobCommonDTO()
    {
        return eduTrevalJobCommonDTO;
    }
    public void setEduTrevalJobCommonDTO(
            EduTrevalJobCommonDTO eduTrevalJobCommonDTO)
    {
        this.eduTrevalJobCommonDTO = eduTrevalJobCommonDTO;
    }
    public EduTrevalJobPracCommonDTO getEduTrevalJobPracCommonDTO()
    {
        return eduTrevalJobPracCommonDTO;
    }
    public void setEduTrevalJobPracCommonDTO(EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO)
    {
        this.eduTrevalJobPracCommonDTO = eduTrevalJobPracCommonDTO;
    }
}
