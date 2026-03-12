package dream.radio.intr.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.dto.RadioIntrDetailDTO;

/**
 * 상세 Form
 * @author  kim21017
 * @version $Id: RadioIntrDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="radioIntrDetailForm"
 */
public class RadioIntrDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private RadioIntrCommonDTO radioIntrCommonDTO = new RadioIntrCommonDTO();
    //========================================================================
    /** 상세 */
    private RadioIntrDetailDTO radioIntrDetailDTO = new RadioIntrDetailDTO();
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

    
	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}

	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}

	public RadioIntrCommonDTO getRadioIntrCommonDTO() {
		return radioIntrCommonDTO;
	}

	public void setRadioIntrCommonDTO(RadioIntrCommonDTO radioIntrCommonDTO) {
		this.radioIntrCommonDTO = radioIntrCommonDTO;
	}

	public RadioIntrDetailDTO getRadioIntrDetailDTO() {
		return radioIntrDetailDTO;
	}

	public void setRadioIntrDetailDTO(RadioIntrDetailDTO radioIntrDetailDTO) {
		this.radioIntrDetailDTO = radioIntrDetailDTO;
	}
}