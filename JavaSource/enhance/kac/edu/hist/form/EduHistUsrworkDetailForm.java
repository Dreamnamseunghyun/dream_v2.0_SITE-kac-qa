package enhance.kac.edu.hist.form;

import common.struts.BaseForm;
import enhance.kac.edu.hist.dto.EduHistUsrworkDetailDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrworkListDTO;

/**
 * 교육훈련기록 업무이력 
 * @author  kim21017
 * @version $Id: EduHistUsrworkDetailForm.java,v 1.0 2015/12/04 09:09:54 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduHistUsrworkDetailForm"
 */
public class EduHistUsrworkDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private EduHistCommonDTO eduHistCommonDTO = new EduHistCommonDTO();
    /** 설비설정 목록 DTO  */
    private EduHistUsrworkListDTO eduHistUsrworkListDTO = new EduHistUsrworkListDTO();
	/** 설비설정 상세 DTO  */
    private EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO = new EduHistUsrworkDetailDTO();

	public EduHistUsrworkDetailDTO getEduHistUsrworkDetailDTO() {
		return eduHistUsrworkDetailDTO;
	}
	public void setEduHistUsrworkDetailDTO(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO) {
		this.eduHistUsrworkDetailDTO = eduHistUsrworkDetailDTO;
	}
	public EduHistUsrworkListDTO getEduHistUsrworkListDTO() {
		return eduHistUsrworkListDTO;
	}
	public void setEduHistUsrworkListDTO(EduHistUsrworkListDTO eduHistUsrworkListDTO) {
		this.eduHistUsrworkListDTO = eduHistUsrworkListDTO;
	}
	public EduHistCommonDTO getEduHistCommonDTO() {
		return eduHistCommonDTO;
	}
	public void setEduHistCommonDTO(EduHistCommonDTO eduHistCommonDTO) {
		this.eduHistCommonDTO = eduHistCommonDTO;
	}
	
}
