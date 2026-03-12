package dream.asset.loc.run.form;

import common.struts.BaseForm;
import dream.asset.loc.run.dto.MaLineRunPlanCommonDTO;
import dream.asset.loc.run.dto.MaLineRunPlanDetailDTO;

/**
 * 라인가동계획- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maLineRunPlanDetailForm"
 */
public class MaLineRunPlanDetailForm extends BaseForm
{
    //========================================================================
    /** 라인가동계획 공통 */ 
    private MaLineRunPlanCommonDTO maLineRunPlanCommonDTO = new MaLineRunPlanCommonDTO();
    //========================================================================
    /** 라인가동계획 상세 */
    private MaLineRunPlanDetailDTO maLineRunPlanDetailDTO = new MaLineRunPlanDetailDTO();
    
	public MaLineRunPlanCommonDTO getMaLineRunPlanCommonDTO() 
	{
		return maLineRunPlanCommonDTO;
	}

	public void setMaLineRunPlanCommonDTO(MaLineRunPlanCommonDTO maLineRunPlanCommonDTO) 
	{
		this.maLineRunPlanCommonDTO = maLineRunPlanCommonDTO;
	}

	public MaLineRunPlanDetailDTO getMaLineRunPlanDetailDTO() 
	{
		return maLineRunPlanDetailDTO;
	}

	public void setMaLineRunPlanDetailDTO(MaLineRunPlanDetailDTO maLineRunPlanDetailDTO) 
	{
		this.maLineRunPlanDetailDTO = maLineRunPlanDetailDTO;
	}

}
