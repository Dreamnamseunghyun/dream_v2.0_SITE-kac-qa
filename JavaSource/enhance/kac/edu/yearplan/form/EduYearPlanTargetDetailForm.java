package enhance.kac.edu.yearplan.form;

import common.struts.BaseForm;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetListDTO;

/**
 * 교육훈련계획 리스트- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduYearPlanTargetDetailForm"
 */
public class EduYearPlanTargetDetailForm extends BaseForm
{
    //========================================================================
    /** 교육훈련계획 공통 */ 
    private EduYearPlanCommonDTO eduYearPlanCommonDTO = new EduYearPlanCommonDTO();
    //========================================================================
    /** 교육훈련계획리슽 목록 */
    private EduYearPlanTargetListDTO eduYearPlanTargetListDTO = new EduYearPlanTargetListDTO();
    /** 교육훈련계획리슽 상세 */
    private EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO = new EduYearPlanTargetDetailDTO();

	public EduYearPlanCommonDTO getEduYearPlanCommonDTO() 
	{
		return eduYearPlanCommonDTO;
	}

	public void setEduYearPlanCommonDTO(EduYearPlanCommonDTO eduYearPlanCommonDTO) 
	{
		this.eduYearPlanCommonDTO = eduYearPlanCommonDTO;
	}

	public EduYearPlanTargetDetailDTO getEduYearPlanTargetDetailDTO() 
	{
		return eduYearPlanTargetDetailDTO;
	}

	public void setEduYearPlanTargetDetailDTO(EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO) 
	{
		this.eduYearPlanTargetDetailDTO = eduYearPlanTargetDetailDTO;
	}

	public EduYearPlanTargetListDTO getEduYearPlanTargetListDTO() {
		return eduYearPlanTargetListDTO;
	}

	public void setEduYearPlanTargetListDTO(EduYearPlanTargetListDTO eduYearPlanTargetListDTO) {
		this.eduYearPlanTargetListDTO = eduYearPlanTargetListDTO;
	}
}
