package enhance.dymos.mamt.magoal.form;

import common.struts.BaseForm;
import enhance.dymos.mamt.magoal.dto.MaMtGoalCommonDTO;

/**
 * 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maMtGoalListForm"
 */
public class MaMtGoalListForm extends BaseForm
{    
    /** 공통 */
    private MaMtGoalCommonDTO maMtGoalCommonDTO = new MaMtGoalCommonDTO();;

	public MaMtGoalCommonDTO getMaMtGoalCommonDTO() 
	{
		return maMtGoalCommonDTO;
	}

	public void setMaMtGoalCommonDTO(MaMtGoalCommonDTO maMtGoalCommonDTO) 
	{
		this.maMtGoalCommonDTO = maMtGoalCommonDTO;
	}

}
