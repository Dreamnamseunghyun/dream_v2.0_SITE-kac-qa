package intf.enhance.dymos.pda.maissemg.form;

import common.struts.BaseForm;
import intf.enhance.dymos.pda.maissemg.dto.IfPtIssEmgCommonDTO;

/**
 * 작업결과 - 목록 form
 * @author  kim21017
 * @version $Id: IfPtIssEmgListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="ifPtIssEmgListForm"
 */
public class IfPtIssEmgListForm extends BaseForm
{
    //===============================================================
    /** 작업결과 공통 */
    private IfPtIssEmgCommonDTO ifPtIssEmgCommonDTO = new IfPtIssEmgCommonDTO();

	public IfPtIssEmgCommonDTO getIfPtIssEmgCommonDTO() {
		return ifPtIssEmgCommonDTO;
	}

	public void setIfPtIssEmgCommonDTO(IfPtIssEmgCommonDTO ifPtIssEmgCommonDTO) {
		this.ifPtIssEmgCommonDTO = ifPtIssEmgCommonDTO;
	}
}
