package dream.part.rep.form;

import common.struts.BaseForm;
import dream.part.rep.dto.MaPtRepCommonDTO;

/**
 * 부품수리 - 목록 form
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="maPtRepListForm"
 */
public class MaPtRepListForm extends BaseForm
{    
    //===============================================================
    /** 부품수리 공통 */
    private MaPtRepCommonDTO maPtRepCommonDTO = new MaPtRepCommonDTO();
    
	public MaPtRepCommonDTO getMaPtRepCommonDTO() {
		return maPtRepCommonDTO;
	}

	public void setMaPtRepCommonDTO(MaPtRepCommonDTO maPtRepCommonDTO) {
		this.maPtRepCommonDTO = maPtRepCommonDTO;
	}
}
