package intf.enhance.dymos.pda.mapmschedlist.form;

import common.struts.BaseForm;
import intf.enhance.dymos.pda.mapmschedlist.dto.IfPmSchedCommonDTO;
import intf.enhance.dymos.pda.mapmschedlist.dto.IfPmSchedPointDTO;

/**
 * 월간예방일정 - 목록 form
 * @author  kim21017
 * @version $Id: IfPmSchedListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="ifPmSchedListForm"
 */
public class IfPmSchedListForm extends BaseForm
{    
    //===============================================================
    /** 월간예방일정 공통 */
    private IfPmSchedCommonDTO ifPmSchedCommonDTO = new IfPmSchedCommonDTO();

    /** 예방점검결과 */
    private IfPmSchedPointDTO ifPmSchedPointDTO = new IfPmSchedPointDTO();

    
	public IfPmSchedCommonDTO getIfPmSchedCommonDTO() {
		return ifPmSchedCommonDTO;
	}

	public void setIfPmSchedCommonDTO(IfPmSchedCommonDTO ifPmSchedCommonDTO) {
		this.ifPmSchedCommonDTO = ifPmSchedCommonDTO;
	}

    public IfPmSchedPointDTO getIfPmSchedPointDTO()
    {
        return ifPmSchedPointDTO;
    }

    public void setIfPmSchedPointDTO(IfPmSchedPointDTO ifPmSchedPointDTO)
    {
        this.ifPmSchedPointDTO = ifPmSchedPointDTO;
    }
}
