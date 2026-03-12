package enhance.kac.edu.trplan.job.form;

import common.struts.BaseForm;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanListDTO;

/**
 * 직무교육훈련 교과목 
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedPlanListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrplanJobSchedPlanListForm"
 */
public class EduTrplanJobSchedPlanListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private EduTrplanJobCommonDTO eduTrplanJobCommonDTO = new EduTrplanJobCommonDTO();
    private EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO = new EduTrplanJobSchedListDTO();
    private EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO = new EduTrplanJobSchedPlanListDTO();
    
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
}
