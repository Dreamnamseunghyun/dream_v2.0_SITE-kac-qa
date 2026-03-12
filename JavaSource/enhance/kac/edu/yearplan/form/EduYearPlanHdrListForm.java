package enhance.kac.edu.yearplan.form;

import common.struts.BaseForm;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;

/**
 * 교육훈련계획 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduYearPlanHdrListForm"
 */
public class EduYearPlanHdrListForm extends BaseForm
{    
    //===============================================================
    /** 교육훈련계획 공통 */
    private EduYearPlanCommonDTO eduYearPlanCommonDTO = new EduYearPlanCommonDTO();
    
    public EduYearPlanCommonDTO getEduYearPlanCommonDTO() 
	{
		return eduYearPlanCommonDTO;
	}

	public void setEduYearPlanCommonDTO(EduYearPlanCommonDTO eduYearPlanCommonDTO) 
	{
		this.eduYearPlanCommonDTO = eduYearPlanCommonDTO;
	}
}
