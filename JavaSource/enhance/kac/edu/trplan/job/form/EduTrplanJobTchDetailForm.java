package enhance.kac.edu.trplan.job.form;

import common.struts.BaseForm;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchListDTO;

/**
 * 직무교육훈련 교관 
 * @author  kim21017
 * @version $Id: EduTrplanJobTchDetailForm.java,v 1.0 2015/12/04 09:09:54 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrplanJobTchDetailForm"
 */
public class EduTrplanJobTchDetailForm extends BaseForm
{    
    private EduTrplanJobCommonDTO eduTrplanJobCommonDTO = new EduTrplanJobCommonDTO();
    private EduTrplanJobTchListDTO eduTrplanJobTchListDTO = new EduTrplanJobTchListDTO();
    private EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO = new EduTrplanJobTchDetailDTO();
    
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
    public EduTrplanJobTchDetailDTO getEduTrplanJobTchDetailDTO()
    {
        return eduTrplanJobTchDetailDTO;
    }
    public void setEduTrplanJobTchDetailDTO(
            EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO)
    {
        this.eduTrplanJobTchDetailDTO = eduTrplanJobTchDetailDTO;
    }
}
