package enhance.kac.edu.hist.form;

import common.struts.BaseForm;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrplanListDTO;

/**
 * 교육훈련기록 교육 
 * @author  kim21017
 * @version $Id: EduHistUsrplanListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduHistUsrplanListForm"
 */
public class EduHistUsrplanListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private EduHistCommonDTO eduHistCommonDTO = new EduHistCommonDTO();
    
    private EduHistUsrplanListDTO eduHistUsrplanListDTO = new EduHistUsrplanListDTO();

	public EduHistCommonDTO getEduHistCommonDTO() {
		return eduHistCommonDTO;
	}

	public void setEduHistCommonDTO(EduHistCommonDTO eduHistCommonDTO) {
		this.eduHistCommonDTO = eduHistCommonDTO;
	}

	public EduHistUsrplanListDTO getEduHistUsrplanListDTO() {
		return eduHistUsrplanListDTO;
	}

	public void setEduHistUsrplanListDTO(EduHistUsrplanListDTO eduHistUsrplanListDTO) {
		this.eduHistUsrplanListDTO = eduHistUsrplanListDTO;
	}
	
	
}
