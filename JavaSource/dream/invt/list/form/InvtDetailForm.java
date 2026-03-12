package dream.invt.list.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.dto.InvtDetailDTO;

/**
 * 상세 Form
 * @author  kim21017
 * @version $Id: InvtDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="invtDetailForm"
 */
public class InvtDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private InvtCommonDTO invtCommonDTO = new InvtCommonDTO();
    //========================================================================
    /** 상세 */
    private InvtDetailDTO invtDetailDTO = new InvtDetailDTO();
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

    
	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}

	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}

	public InvtCommonDTO getInvtCommonDTO() {
		return invtCommonDTO;
	}

	public void setInvtCommonDTO(InvtCommonDTO invtCommonDTO) {
		this.invtCommonDTO = invtCommonDTO;
	}

	public InvtDetailDTO getInvtDetailDTO() {
		return invtDetailDTO;
	}

	public void setInvtDetailDTO(InvtDetailDTO invtDetailDTO) {
		this.invtDetailDTO = invtDetailDTO;
	}
}