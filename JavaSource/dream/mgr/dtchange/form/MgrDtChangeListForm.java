package dream.mgr.dtchange.form;

import common.struts.BaseForm;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;

/**
 * Audit Trail
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="mgrDtChangeListForm"
 */
public class MgrDtChangeListForm extends BaseForm
{    
    //===============================================================
	/** Audit Trail Common */
    private MgrDtChangeCommonDTO mgrDtChangeCommonDTO = new MgrDtChangeCommonDTO();

	public MgrDtChangeCommonDTO getMgrDtChangeCommonDTO() {
		return mgrDtChangeCommonDTO;
	}
	public void setMgrDtChangeCommonDTO(MgrDtChangeCommonDTO mgrDtChangeCommonDTO) {
		this.mgrDtChangeCommonDTO = mgrDtChangeCommonDTO;
	}
}
