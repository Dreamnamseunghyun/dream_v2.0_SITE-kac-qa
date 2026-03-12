package enhance.kac.edu.trplan.job.form;

import common.struts.BaseForm;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchListDTO;

/**
 * 직무교육훈련 교관
 * @author  kim21017
 * @version $Id: EduTrplanJobTchListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrplanJobTchListForm"
 */
public class EduTrplanJobTchListForm extends BaseForm
{    
    private EduTrplanJobCommonDTO eduTrplanJobCommonDTO = new EduTrplanJobCommonDTO();
    private EduTrplanJobTchListDTO eduTrplanJobTchListDTO = new EduTrplanJobTchListDTO();

    public EduTrplanJobCommonDTO getEduTrplanJobCommonDTO()
    {
        return eduTrplanJobCommonDTO;
    }

    public void setEduTrplanJobCommonDTO(
            EduTrplanJobCommonDTO eduTrplanJobCommonDTO)
    {
        this.eduTrplanJobCommonDTO = eduTrplanJobCommonDTO;
    }

    public EduTrplanJobTchListDTO getEduTrplanJobTchListDTO()
    {
        return eduTrplanJobTchListDTO;
    }

    public void setEduTrplanJobTchListDTO(
            EduTrplanJobTchListDTO eduTrplanJobTchListDTO)
    {
        this.eduTrplanJobTchListDTO = eduTrplanJobTchListDTO;
    }
}
