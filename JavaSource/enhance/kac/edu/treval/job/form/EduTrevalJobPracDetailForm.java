package enhance.kac.edu.treval.job.form;

import common.struts.BaseForm;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracDetailDTO;

/**
 * 직무교육훈련실기- 상세 Form
 * @author  hyosung
 * @version $Id: EduTrevalJobPracDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrevalJobPracDetailForm"
 */
public class EduTrevalJobPracDetailForm extends BaseForm
{
    /** 공통*/
    private EduTrevalJobCommonDTO eduTrevalJobCommonDTO=new EduTrevalJobCommonDTO();
    /** 직무교육훈련실기*/
    private EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO=new EduTrevalJobPracCommonDTO();
    /** 직무교육훈련실기 상세DTO*/
    private EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO=new EduTrevalJobPracDetailDTO();
   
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
    public EduTrevalJobPracDetailDTO getEduTrevalJobPracDetailDTO()
    {
        return eduTrevalJobPracDetailDTO;
    }
    public void setEduTrevalJobPracDetailDTO(EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO)
    {
        this.eduTrevalJobPracDetailDTO = eduTrevalJobPracDetailDTO;
    }
}
