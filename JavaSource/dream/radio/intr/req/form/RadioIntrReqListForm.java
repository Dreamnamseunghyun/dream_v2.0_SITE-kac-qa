package dream.radio.intr.req.form;

import common.struts.BaseForm;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.req.dto.RadioIntrReqListDTO;

/**
 * 전파혼신관리-긴급출동 목록
 * @author  kim21017
 * @version $Id: RadioIntrReqListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="radioIntrReqListForm"
 */
public class RadioIntrReqListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private RadioIntrCommonDTO radioIntrCommonDTO =new RadioIntrCommonDTO();
    /**  전파혼신관리-긴급출동 목록  */
    private RadioIntrReqListDTO radioIntrReqListDTO =new RadioIntrReqListDTO();
    
    
    public RadioIntrCommonDTO getRadioIntrCommonDTO() {
		return radioIntrCommonDTO;
	}
	public void setRadioIntrCommonDTO(RadioIntrCommonDTO radioIntrCommonDTO) {
		this.radioIntrCommonDTO = radioIntrCommonDTO;
	}
	public RadioIntrReqListDTO getRadioIntrReqListDTO()
    {
        return radioIntrReqListDTO;
    }
    public void setRadioIntrReqListDTO(
            RadioIntrReqListDTO radioIntrReqListDTO)
    {
        this.radioIntrReqListDTO = radioIntrReqListDTO;
    }
    
}
