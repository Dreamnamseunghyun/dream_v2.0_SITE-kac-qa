package intf.enhance.dymos.pda.madoclib.form;

import common.file.FileForm;
import common.struts.BaseForm;
import intf.enhance.dymos.pda.madoclib.dto.IfDocLibCommonDTO;

/**
 * 첨부문서 - 목록 form
 * @author  jung7126
 * @version $Id: IfDocLibListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="ifDocLibListForm"
 */
public class IfDocLibListForm extends FileForm
{    
    //===============================================================
    /** 공통 */
    private IfDocLibCommonDTO ifDocLibCommonDTO = new IfDocLibCommonDTO();

    
	public IfDocLibCommonDTO getIfDocLibCommonDTO() {
		return ifDocLibCommonDTO;
	}

	public void setIfDocLibCommonDTO(IfDocLibCommonDTO ifDocLibCommonDTO) {
		this.ifDocLibCommonDTO = ifDocLibCommonDTO;
	}

}
