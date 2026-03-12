package enhance.kac.edu.hist.form;

import common.struts.BaseForm;
import enhance.kac.edu.hist.dto.EduHistUsrcertDetailDTO;
import enhance.kac.edu.hist.dto.EduHistUsrcertHistListDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;

/**
 * 자격 발급이력- 목록
 * @author  kim21017
 * @version $Id: EduHistUsrcertHistListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduHistUsrcertHistListForm"
 */
public class EduHistUsrcertHistListForm extends BaseForm
{    
    //===============================================================
    /** 질의 공통 */
    private EduHistCommonDTO eduHistCommonDTO = new EduHistCommonDTO();
    /** 답변  */
    private EduHistUsrcertHistListDTO eduHistUsrcertHistListDTO = new EduHistUsrcertHistListDTO();
    
    private EduHistUsrcertDetailDTO eduHistUsrcertDetailDTO = new EduHistUsrcertDetailDTO();
    
	public EduHistCommonDTO getEduHistCommonDTO() {
		return eduHistCommonDTO;
	}

	public void setEduHistCommonDTO(EduHistCommonDTO eduHistCommonDTO) {
		this.eduHistCommonDTO = eduHistCommonDTO;
	}

	public EduHistUsrcertHistListDTO getEduHistUsrcertHistListDTO() {
		return eduHistUsrcertHistListDTO;
	}

	public void setEduHistUsrcertHistListDTO(EduHistUsrcertHistListDTO eduHistUsrcertHistListDTO) {
		this.eduHistUsrcertHistListDTO = eduHistUsrcertHistListDTO;
	}

	public EduHistUsrcertDetailDTO getEduHistUsrcertDetailDTO() {
		return eduHistUsrcertDetailDTO;
	}

	public void setEduHistUsrcertDetailDTO(EduHistUsrcertDetailDTO eduHistUsrcertDetailDTO) {
		this.eduHistUsrcertDetailDTO = eduHistUsrcertDetailDTO;
	}

	
}
