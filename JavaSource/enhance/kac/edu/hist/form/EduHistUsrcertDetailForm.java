package enhance.kac.edu.hist.form;

import common.struts.BaseForm;
import enhance.kac.edu.hist.dto.EduHistUsrcertDetailDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrcertListDTO;

/**
 * 교육훈련기록 자격 
 * @author  kim21017
 * @version $Id: EduHistUsrcertDetailForm.java,v 1.0 2015/12/04 09:09:54 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduHistUsrcertDetailForm"
 */
public class EduHistUsrcertDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private EduHistCommonDTO eduHistCommonDTO = new EduHistCommonDTO();
    /** 기능정의 목록 DTO  */
    private EduHistUsrcertListDTO eduHistUsrcertListDTO = new EduHistUsrcertListDTO();
	/** 기능정의 상세 DTO  */
    private EduHistUsrcertDetailDTO eduHistUsrcertDetailDTO = new EduHistUsrcertDetailDTO();

	public EduHistUsrcertDetailDTO getEduHistUsrcertDetailDTO() {
		return eduHistUsrcertDetailDTO;
	}
	public void setEduHistUsrcertDetailDTO(EduHistUsrcertDetailDTO eduHistUsrcertDetailDTO) {
		this.eduHistUsrcertDetailDTO = eduHistUsrcertDetailDTO;
	}
	public EduHistUsrcertListDTO getEduHistUsrcertListDTO() {
		return eduHistUsrcertListDTO;
	}
	public void setEduHistUsrcertListDTO(EduHistUsrcertListDTO eduHistUsrcertListDTO) {
		this.eduHistUsrcertListDTO = eduHistUsrcertListDTO;
	}
	public EduHistCommonDTO getEduHistCommonDTO() {
		return eduHistCommonDTO;
	}
	public void setEduHistCommonDTO(EduHistCommonDTO eduHistCommonDTO) {
		this.eduHistCommonDTO = eduHistCommonDTO;
	}
	
}
