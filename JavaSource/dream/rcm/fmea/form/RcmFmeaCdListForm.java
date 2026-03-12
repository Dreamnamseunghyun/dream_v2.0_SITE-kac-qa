package dream.rcm.fmea.form;

import common.struts.BaseForm;
import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;

/**
 * 목록
 * @author  kim21017
 * @version $Id: RcmFmeaCdListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="rcmFmeaCdListForm"
 */
public class RcmFmeaCdListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private RcmFmeaCommonDTO rcmFmeaCommonDTO = new RcmFmeaCommonDTO();
    /** 답변  */
    private RcmFmeaCdListDTO rcmFmeaCdListDTO = new RcmFmeaCdListDTO();
    
	public RcmFmeaCommonDTO getRcmFmeaCommonDTO() {
		return rcmFmeaCommonDTO;
	}

	public void setRcmFmeaCommonDTO(RcmFmeaCommonDTO rcmFmeaCommonDTO) {
		this.rcmFmeaCommonDTO = rcmFmeaCommonDTO;
	}

	public RcmFmeaCdListDTO getRcmFmeaCdListDTO() {
		return rcmFmeaCdListDTO;
	}

	public void setRcmFmeaCdListDTO(RcmFmeaCdListDTO rcmFmeaCdListDTO) {
		this.rcmFmeaCdListDTO = rcmFmeaCdListDTO;
	}
}
