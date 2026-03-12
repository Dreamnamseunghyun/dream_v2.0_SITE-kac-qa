package enhance.kac.edu.mng.cert.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistListDTO;

/**
 * 자격증관리 이력 
 * @author  kim21017
 * @version $Id: EduMngCertHistListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduMngCertHistListForm"
 */
public class EduMngCertHistListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private EduMngCertCommonDTO eduMngCertCommonDTO = new EduMngCertCommonDTO();
    
    private EduMngCertHistListDTO eduMngCertHistListDTO = new EduMngCertHistListDTO();

	public EduMngCertCommonDTO getEduMngCertCommonDTO() {
		return eduMngCertCommonDTO;
	}

	public void setEduMngCertCommonDTO(EduMngCertCommonDTO eduMngCertCommonDTO) {
		this.eduMngCertCommonDTO = eduMngCertCommonDTO;
	}

	public EduMngCertHistListDTO getEduMngCertHistListDTO() {
		return eduMngCertHistListDTO;
	}

	public void setEduMngCertHistListDTO(EduMngCertHistListDTO eduMngCertHistListDTO) {
		this.eduMngCertHistListDTO = eduMngCertHistListDTO;
	}
	
	
}
