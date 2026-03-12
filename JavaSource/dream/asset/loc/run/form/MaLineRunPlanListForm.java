package dream.asset.loc.run.form;

import common.struts.BaseForm;
import dream.asset.loc.run.dto.MaLineRunPlanCommonDTO;

/**
 * 라인가동계획 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maLineRunPlanListForm"
 */
public class MaLineRunPlanListForm extends BaseForm
{    
    //===============================================================
    /** 라인가동계획 공통 */
    private MaLineRunPlanCommonDTO maLineRunPlanCommonDTO = new MaLineRunPlanCommonDTO();;

	public MaLineRunPlanCommonDTO getMaLineRunPlanCommonDTO() 
	{
		return maLineRunPlanCommonDTO;
	}

	public void setMaLineRunPlanCommonDTO(MaLineRunPlanCommonDTO maLineRunPlanCommonDTO) 
	{
		this.maLineRunPlanCommonDTO = maLineRunPlanCommonDTO;
	}
}
