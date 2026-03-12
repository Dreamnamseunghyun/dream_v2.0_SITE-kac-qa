package enhance.kac.edu.yearplan.form;

import common.struts.BaseForm;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsListDTO;

/**
 * 교육훈련계획 리스트 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduYearPlanCrsListForm"
 */
public class EduYearPlanCrsListForm extends BaseForm
{    
    //===============================================================
    /** 교육훈련계획 공통 */
    private EduYearPlanCommonDTO eduYearPlanCommonDTO = new EduYearPlanCommonDTO();
    /** 교육훈련계획 리스트 */
    private EduYearPlanCrsListDTO eduYearPlanCrsListDTO = new EduYearPlanCrsListDTO();
    
    public EduYearPlanCommonDTO getEduYearPlanCommonDTO() 
	{
		return eduYearPlanCommonDTO;
	}

	public void setEduYearPlanCommonDTO(EduYearPlanCommonDTO eduYearPlanCommonDTO) 
	{
		this.eduYearPlanCommonDTO = eduYearPlanCommonDTO;
	}

	public EduYearPlanCrsListDTO getEduYearPlanCrsListDTO() {
		return eduYearPlanCrsListDTO;
	}

	public void setEduYearPlanCrsListDTO(EduYearPlanCrsListDTO eduYearPlanCrsListDTO) {
		this.eduYearPlanCrsListDTO = eduYearPlanCrsListDTO;
	}
	
}
