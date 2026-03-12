package dream.radio.intr.req.form;

import common.struts.BaseForm;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.req.dto.RadioIntrReqDetailDTO;
import dream.radio.intr.req.dto.RadioIntrReqListDTO;

/**
 * 전파혼신관리-긴급출동
 * @author  kim2107
 * @version $Id: RadioIntrReqDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="radioIntrReqDetailForm"
 */
public class RadioIntrReqDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private RadioIntrCommonDTO radioIntrCommonDTO=new RadioIntrCommonDTO();
	/** 전파혼신관리-긴급출동 목록 DTO  */
    private RadioIntrReqListDTO radioIntrReqListDTO = new RadioIntrReqListDTO();
	/** 전파혼신관리-긴급출동 상세 DTO  */
    private RadioIntrReqDetailDTO radioIntrReqDetailDTO = new RadioIntrReqDetailDTO();
   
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
    public RadioIntrReqDetailDTO getRadioIntrReqDetailDTO()
    {
        return radioIntrReqDetailDTO;
    }
    public void setRadioIntrReqDetailDTO(
            RadioIntrReqDetailDTO radioIntrReqDetailDTO)
    {
        this.radioIntrReqDetailDTO = radioIntrReqDetailDTO;
    }
}
