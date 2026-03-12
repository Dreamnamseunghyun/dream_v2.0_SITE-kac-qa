package dream.part.pur.req.form;

import common.struts.BaseForm;
import dream.part.pur.req.dto.MaPtReqCommonDTO;

/**
 * 부품수리 - 목록 form
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="maPtPurReqListForm"
 */
public class MaPtPurReqListForm extends BaseForm
{    
    //===============================================================
    /** 부품수리 공통 */
    private MaPtReqCommonDTO maPtReqCommonDTO = new MaPtReqCommonDTO();
    
	public MaPtReqCommonDTO getMaPtReqCommonDTO() {
		return maPtReqCommonDTO;
	}

	public void setMaPtReqCommonDTO(MaPtReqCommonDTO maPtReqCommonDTO) {
		this.maPtReqCommonDTO = maPtReqCommonDTO;
	}
}
