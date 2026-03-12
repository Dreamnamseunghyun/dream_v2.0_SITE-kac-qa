package enhance.dymos.mamt.magoal.form;

import common.struts.BaseForm;
import enhance.dymos.mamt.magoal.dto.MaMtGoalCommonDTO;
import enhance.dymos.mamt.magoal.dto.MaMtGoalDetailDTO;

/**
 * 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maMtGoalDetailForm"
 */
public class MaMtGoalDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private MaMtGoalCommonDTO maMtGoalCommonDTO = new MaMtGoalCommonDTO();
    //========================================================================
    /** 상세 */
    private MaMtGoalDetailDTO maMtGoalDetailDTO = new MaMtGoalDetailDTO();


    public MaMtGoalCommonDTO getMaMtGoalCommonDTO() {
		return maMtGoalCommonDTO;
	}

	public void setMaMtGoalCommonDTO(MaMtGoalCommonDTO maMtGoalCommonDTO) 
	{
		this.maMtGoalCommonDTO = maMtGoalCommonDTO;
	}

	public MaMtGoalDetailDTO getMaMtGoalDetailDTO() {
		return maMtGoalDetailDTO;
	}

	public void setMaMtGoalDetailDTO(MaMtGoalDetailDTO maMtGoalDetailDTO) 
	{
		this.maMtGoalDetailDTO = maMtGoalDetailDTO;
	}
}
