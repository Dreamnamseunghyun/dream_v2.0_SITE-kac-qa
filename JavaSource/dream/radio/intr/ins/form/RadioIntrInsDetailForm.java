package dream.radio.intr.ins.form;

import common.struts.BaseForm;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.ins.dto.RadioIntrInsDetailDTO;
import dream.radio.intr.ins.dto.RadioIntrInsListDTO;

/**
 * 전파혼신관리-점검일자
 * @author  kim2107
 * @version $Id: RadioIntrInsDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="radioIntrInsDetailForm"
 */
public class RadioIntrInsDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private RadioIntrCommonDTO radioIntrCommonDTO=new RadioIntrCommonDTO();
	/** 전파혼신관리-점검일자 목록 DTO  */
    private RadioIntrInsListDTO radioIntrInsListDTO = new RadioIntrInsListDTO();
	/** 전파혼신관리-점검일자 상세 DTO  */
    private RadioIntrInsDetailDTO radioIntrInsDetailDTO = new RadioIntrInsDetailDTO();
   
    public RadioIntrCommonDTO getRadioIntrCommonDTO() {
		return radioIntrCommonDTO;
	}
	public void setRadioIntrCommonDTO(RadioIntrCommonDTO radioIntrCommonDTO) {
		this.radioIntrCommonDTO = radioIntrCommonDTO;
	}
	public RadioIntrInsListDTO getRadioIntrInsListDTO()
    {
        return radioIntrInsListDTO;
    }
    public void setRadioIntrInsListDTO(
            RadioIntrInsListDTO radioIntrInsListDTO)
    {
        this.radioIntrInsListDTO = radioIntrInsListDTO;
    }
    public RadioIntrInsDetailDTO getRadioIntrInsDetailDTO()
    {
        return radioIntrInsDetailDTO;
    }
    public void setRadioIntrInsDetailDTO(
            RadioIntrInsDetailDTO radioIntrInsDetailDTO)
    {
        this.radioIntrInsDetailDTO = radioIntrInsDetailDTO;
    }
}
