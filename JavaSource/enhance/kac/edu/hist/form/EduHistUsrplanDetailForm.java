package enhance.kac.edu.hist.form;

import common.struts.BaseForm;
import enhance.kac.edu.hist.dto.EduHistUsrplanDetailDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrplanListDTO;

/**
 * 교육훈련기록 교육 
 * @author  kim21017
 * @version $Id: EduHistUsrplanDetailForm.java,v 1.0 2015/12/04 09:09:54 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduHistUsrplanDetailForm"
 */
public class EduHistUsrplanDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private EduHistCommonDTO eduHistCommonDTO = new EduHistCommonDTO();
    /** 기능정의 목록 DTO  */
    private EduHistUsrplanListDTO eduHistUsrplanListDTO = new EduHistUsrplanListDTO();
	/** 기능정의 상세 DTO  */
    private EduHistUsrplanDetailDTO eduHistUsrplanDetailDTO = new EduHistUsrplanDetailDTO();

	public EduHistUsrplanDetailDTO getEduHistUsrplanDetailDTO() {
		return eduHistUsrplanDetailDTO;
	}
	public void setEduHistUsrplanDetailDTO(EduHistUsrplanDetailDTO eduHistUsrplanDetailDTO) {
		this.eduHistUsrplanDetailDTO = eduHistUsrplanDetailDTO;
	}
	public EduHistUsrplanListDTO getEduHistUsrplanListDTO() {
		return eduHistUsrplanListDTO;
	}
	public void setEduHistUsrplanListDTO(EduHistUsrplanListDTO eduHistUsrplanListDTO) {
		this.eduHistUsrplanListDTO = eduHistUsrplanListDTO;
	}
	public EduHistCommonDTO getEduHistCommonDTO() {
		return eduHistCommonDTO;
	}
	public void setEduHistCommonDTO(EduHistCommonDTO eduHistCommonDTO) {
		this.eduHistCommonDTO = eduHistCommonDTO;
	}
	
}
