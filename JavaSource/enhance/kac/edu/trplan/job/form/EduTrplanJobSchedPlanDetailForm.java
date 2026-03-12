package enhance.kac.edu.trplan.job.form;

import common.struts.BaseForm;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanListDTO;

/**
 * 직무교육훈련 교과목 
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedPlanDetailForm.java,v 1.0 2015/12/04 09:09:54 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrplanJobSchedPlanDetailForm"
 */
public class EduTrplanJobSchedPlanDetailForm extends BaseForm
{    
    private EduTrplanJobCommonDTO eduTrplanJobCommonDTO = new EduTrplanJobCommonDTO();
    private EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO = new EduTrplanJobSchedListDTO();
    private EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO = new EduTrplanJobSchedPlanListDTO();
    private EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO = new EduTrplanJobSchedPlanDetailDTO();
    
    public EduTrplanJobCommonDTO getEduTrplanJobCommonDTO()
    {
        return eduTrplanJobCommonDTO;
    }
    public void setEduTrplanJobCommonDTO(
            EduTrplanJobCommonDTO eduTrplanJobCommonDTO)
    {
        this.eduTrplanJobCommonDTO = eduTrplanJobCommonDTO;
    }
    public EduTrplanJobSchedListDTO getEduTrplanJobSchedListDTO()
    {
        return eduTrplanJobSchedListDTO;
    }
    public void setEduTrplanJobSchedListDTO(
            EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO)
    {
        this.eduTrplanJobSchedListDTO = eduTrplanJobSchedListDTO;
    }
    public EduTrplanJobSchedPlanListDTO getEduTrplanJobSchedPlanListDTO()
    {
        return eduTrplanJobSchedPlanListDTO;
    }
    public void setEduTrplanJobSchedPlanListDTO(
            EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO)
    {
        this.eduTrplanJobSchedPlanListDTO = eduTrplanJobSchedPlanListDTO;
    }
    public EduTrplanJobSchedPlanDetailDTO getEduTrplanJobSchedPlanDetailDTO()
    {
        return eduTrplanJobSchedPlanDetailDTO;
    }
    public void setEduTrplanJobSchedPlanDetailDTO(
            EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO)
    {
        this.eduTrplanJobSchedPlanDetailDTO = eduTrplanJobSchedPlanDetailDTO;
    }
}
