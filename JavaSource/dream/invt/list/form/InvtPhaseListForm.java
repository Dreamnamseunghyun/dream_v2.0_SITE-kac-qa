package dream.invt.list.form;

import common.struts.BaseForm;
import dream.invt.list.dto.InvtCommonDTO;



/**
 * 
 * @author  kim2107
 * @version $Id: InvtPhaseDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="invtPhaseListForm"
 */
public class InvtPhaseListForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private InvtCommonDTO invtCommonDTO = new InvtCommonDTO();
    
	public InvtCommonDTO getInvtCommonDTO() {
		return invtCommonDTO;
	}
	public void setInvtCommonDTO(InvtCommonDTO invtCommonDTO) {
		this.invtCommonDTO = invtCommonDTO;
	}
}
