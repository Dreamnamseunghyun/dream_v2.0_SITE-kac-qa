package dream.radio.intr.ins.form;

import common.struts.BaseForm;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.ins.dto.RadioIntrInsListDTO;

/**
 * 전파혼신관리-점검일자 목록
 * @author  kim21017
 * @version $Id: RadioIntrInsListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="radioIntrInsListForm"
 */
public class RadioIntrInsListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private RadioIntrCommonDTO radioIntrCommonDTO =new RadioIntrCommonDTO();
    /**  전파혼신관리-점검일자 목록  */
    private RadioIntrInsListDTO radioIntrInsListDTO =new RadioIntrInsListDTO();
    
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
    
}
