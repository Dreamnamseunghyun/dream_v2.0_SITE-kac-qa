package enhance.kac.edu.hist.form;

import common.struts.BaseForm;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrcertListDTO;

/**
 * 교육훈련기록 자격 
 * @author  kim21017
 * @version $Id: EduHistUsrcertListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduHistUsrcertListForm"
 */
public class EduHistUsrcertListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private EduHistCommonDTO eduHistCommonDTO = new EduHistCommonDTO();
    
    private EduHistUsrcertListDTO eduHistUsrcertListDTO = new EduHistUsrcertListDTO();

	public EduHistCommonDTO getEduHistCommonDTO() {
		return eduHistCommonDTO;
	}

	public void setEduHistCommonDTO(EduHistCommonDTO eduHistCommonDTO) {
		this.eduHistCommonDTO = eduHistCommonDTO;
	}

	public EduHistUsrcertListDTO getEduHistUsrcertListDTO() {
		return eduHistUsrcertListDTO;
	}

	public void setEduHistUsrcertListDTO(EduHistUsrcertListDTO eduHistUsrcertListDTO) {
		this.eduHistUsrcertListDTO = eduHistUsrcertListDTO;
	}
	
	
}
