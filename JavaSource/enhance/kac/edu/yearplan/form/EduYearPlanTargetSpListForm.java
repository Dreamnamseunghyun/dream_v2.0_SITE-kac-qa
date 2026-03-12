package enhance.kac.edu.yearplan.form;

import common.struts.BaseForm;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetSpListDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduYearPlanTargetSpListForm"
 */
public class EduYearPlanTargetSpListForm extends BaseForm
{    
    private EduYearPlanCommonDTO eduYearPlanCommonDTO = new EduYearPlanCommonDTO();
    private EduYearPlanTargetSpListDTO eduYearPlanTargetSpListDTO = new EduYearPlanTargetSpListDTO();
    
    public EduYearPlanCommonDTO getEduYearPlanCommonDTO()
    {
        return eduYearPlanCommonDTO;
    }
    public void setEduYearPlanCommonDTO(EduYearPlanCommonDTO eduYearPlanCommonDTO)
    {
        this.eduYearPlanCommonDTO = eduYearPlanCommonDTO;
    }
    public EduYearPlanTargetSpListDTO getEduYearPlanTargetSpListDTO()
    {
        return eduYearPlanTargetSpListDTO;
    }
    public void setEduYearPlanTargetSpListDTO(
            EduYearPlanTargetSpListDTO eduYearPlanTargetSpListDTO)
    {
        this.eduYearPlanTargetSpListDTO = eduYearPlanTargetSpListDTO;
    }
}
