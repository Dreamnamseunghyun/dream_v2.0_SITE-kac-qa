package enhance.ottogi.mawo.manst.form;

import common.struts.BaseForm;
import enhance.ottogi.mawo.manst.dto.MaNstGoalCommonDTO;
import enhance.ottogi.mawo.manst.dto.MaNstGoalDetailDTO;

/**
 * 무정지목표율- 상세 Form
 * @author  kim21017
 * @version $Id: MaNstGoalDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maNstGoalDetailForm"
 */
public class MaNstGoalDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private MaNstGoalCommonDTO maNstGoalCommonDTO = new MaNstGoalCommonDTO();
    //========================================================================
    /** 상세 */
    private MaNstGoalDetailDTO maNstGoalDetailDTO = new MaNstGoalDetailDTO();
    

	public MaNstGoalCommonDTO getMaNstGoalCommonDTO() {
		return maNstGoalCommonDTO;
	}

	public void setMaNstGoalCommonDTO(MaNstGoalCommonDTO maNstGoalCommonDTO) {
		this.maNstGoalCommonDTO = maNstGoalCommonDTO;
	}

	public MaNstGoalDetailDTO getMaNstGoalDetailDTO() {
		return maNstGoalDetailDTO;
	}

	public void setMaNstGoalDetailDTO(MaNstGoalDetailDTO maNstGoalDetailDTO) {
		this.maNstGoalDetailDTO = maNstGoalDetailDTO;
	}

}
