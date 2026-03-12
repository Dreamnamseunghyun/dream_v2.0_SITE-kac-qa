package dream.part.iss.emg.form;

import common.struts.BaseForm;
import dream.part.iss.emg.dto.MaPtIssEmgCommonDTO;

/**
 * 긴급출고 - 목록 form
 * @author  ssong
 * @version $Id: MaPtIssEmgListForm.java,v 1.0 2015/12/01 09:13:09 ssong Exp $
 * @since   1.0
 *
 * @struts.form name="maPtIssEmgListForm"
 */
public class MaPtIssEmgListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MaPtIssEmgCommonDTO maPtIssEmgCommonDTO = new MaPtIssEmgCommonDTO();
    
	public MaPtIssEmgCommonDTO getMaPtIssEmgCommonDTO() {
		return maPtIssEmgCommonDTO;
	}

	public void setMaPtIssEmgCommonDTO(MaPtIssEmgCommonDTO maPtIssEmgCommonDTO) {
		this.maPtIssEmgCommonDTO = maPtIssEmgCommonDTO;
	}
}
