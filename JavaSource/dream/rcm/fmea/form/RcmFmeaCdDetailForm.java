package dream.rcm.fmea.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdDetailDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;

/**
 * 
 * @author  kim2107
 * @version $Id: RcmFmeaCdDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="rcmFmeaCdDetailForm"
 */
public class RcmFmeaCdDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private RcmFmeaCommonDTO rcmFmeaCommonDTO = new RcmFmeaCommonDTO();
	/** 답변  DTO  */
    private RcmFmeaCdListDTO rcmFmeaCdListDTO = new RcmFmeaCdListDTO();
	/** 답변  Detail DTO  */
    private RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO = new RcmFmeaCdDetailDTO();
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
    
	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}
	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}
	public RcmFmeaCdListDTO getRcmFmeaCdListDTO() {
		return rcmFmeaCdListDTO;
	}
	public void setRcmFmeaCdListDTO(RcmFmeaCdListDTO rcmFmeaCdListDTO) {
		this.rcmFmeaCdListDTO = rcmFmeaCdListDTO;
	}
	public RcmFmeaCdDetailDTO getRcmFmeaCdDetailDTO() {
		return rcmFmeaCdDetailDTO;
	}
	public void setRcmFmeaCdDetailDTO(RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO) {
		this.rcmFmeaCdDetailDTO = rcmFmeaCdDetailDTO;
	}
	public RcmFmeaCommonDTO getRcmFmeaCommonDTO() {
		return rcmFmeaCommonDTO;
	}
	public void setRcmFmeaCommonDTO(RcmFmeaCommonDTO rcmFmeaCommonDTO) {
		this.rcmFmeaCommonDTO = rcmFmeaCommonDTO;
	}
	
}
