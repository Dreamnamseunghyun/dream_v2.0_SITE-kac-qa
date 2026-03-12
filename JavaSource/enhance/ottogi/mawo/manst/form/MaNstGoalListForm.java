package enhance.ottogi.mawo.manst.form;

import common.struts.BaseForm;
import enhance.ottogi.mawo.manst.dto.MaNstGoalCommonDTO;

/**
 * 무정지목표율 - 목록
 * @author  kim21017
 * @version $Id: MaNstGoalListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maNstGoalListForm"
 */
public class MaNstGoalListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MaNstGoalCommonDTO maNstGoalCommonDTO = new MaNstGoalCommonDTO();

	public MaNstGoalCommonDTO getMaNstGoalCommonDTO() {
		return maNstGoalCommonDTO;
	}

	public void setMaNstGoalCommonDTO(MaNstGoalCommonDTO maNstGoalCommonDTO) {
		this.maNstGoalCommonDTO = maNstGoalCommonDTO;
	}

}
