package enhance.kac.edu.hist.form;

import common.struts.BaseForm;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrworkListDTO;

/**
 * 교육훈련기록 업무이력 
 * @author  kim21017
 * @version $Id: EduHistUsrworkListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduHistUsrworkListForm"
 */
public class EduHistUsrworkListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private EduHistCommonDTO eduHistCommonDTO = new EduHistCommonDTO();
    
    private EduHistUsrworkListDTO eduHistUsrworkListDTO = new EduHistUsrworkListDTO();

	public EduHistCommonDTO getEduHistCommonDTO() {
		return eduHistCommonDTO;
	}

	public void setEduHistCommonDTO(EduHistCommonDTO eduHistCommonDTO) {
		this.eduHistCommonDTO = eduHistCommonDTO;
	}

	public EduHistUsrworkListDTO getEduHistUsrworkListDTO() {
		return eduHistUsrworkListDTO;
	}

	public void setEduHistUsrworkListDTO(EduHistUsrworkListDTO eduHistUsrworkListDTO) {
		this.eduHistUsrworkListDTO = eduHistUsrworkListDTO;
	}
	
	
}
