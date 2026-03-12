package enhance.kac.rcm.pmtask.form;

import common.struts.BaseForm;
import dream.rcm.pmtask.dto.RcmPmtaskCommonDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointListDTO;

/**
 * 표준항목 리스트 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="rcmPmtaskPointListForm"
 */
public class RcmPmtaskPointListForm extends BaseForm
{    
    //===============================================================
    /** 표준항목 공통 */
    private RcmPmtaskCommonDTO rcmPmtaskCommonDTO = new RcmPmtaskCommonDTO();
    /** 표준항목 리스트 */
    private RcmPmtaskPointListDTO rcmPmtaskPointListDTO = new RcmPmtaskPointListDTO();
    

	public RcmPmtaskCommonDTO getRcmPmtaskCommonDTO() {
		return rcmPmtaskCommonDTO;
	}

	public void setRcmPmtaskCommonDTO(RcmPmtaskCommonDTO rcmPmtaskCommonDTO) {
		this.rcmPmtaskCommonDTO = rcmPmtaskCommonDTO;
	}

	public RcmPmtaskPointListDTO getRcmPmtaskPointListDTO() {
		return rcmPmtaskPointListDTO;
	}

	public void setRcmPmtaskPointListDTO(RcmPmtaskPointListDTO rcmPmtaskPointListDTO) {
		this.rcmPmtaskPointListDTO = rcmPmtaskPointListDTO;
	}
	
}
