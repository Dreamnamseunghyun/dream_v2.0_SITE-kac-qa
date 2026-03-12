package enhance.kac.edu.yearplan.form;

import common.struts.BaseForm;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetListDTO;

/**
 * 교육훈련계획 리스트 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduYearPlanTargetListForm"
 */
public class EduYearPlanTargetListForm extends BaseForm
{    
    //===============================================================
    /** 교육훈련계획 공통 */
    private EduYearPlanCommonDTO eduYearPlanCommonDTO = new EduYearPlanCommonDTO();
    /** 교육훈련계획 리스트 */
    private EduYearPlanTargetListDTO eduYearPlanTargetListDTO = new EduYearPlanTargetListDTO();
    
    public EduYearPlanCommonDTO getEduYearPlanCommonDTO() 
	{
		return eduYearPlanCommonDTO;
	}

	public void setEduYearPlanCommonDTO(EduYearPlanCommonDTO eduYearPlanCommonDTO) 
	{
		this.eduYearPlanCommonDTO = eduYearPlanCommonDTO;
	}

	public EduYearPlanTargetListDTO getEduYearPlanTargetListDTO() {
		return eduYearPlanTargetListDTO;
	}

	public void setEduYearPlanTargetListDTO(EduYearPlanTargetListDTO eduYearPlanTargetListDTO) {
		this.eduYearPlanTargetListDTO = eduYearPlanTargetListDTO;
	}
	
}
