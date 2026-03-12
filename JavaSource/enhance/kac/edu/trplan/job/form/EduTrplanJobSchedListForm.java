package enhance.kac.edu.trplan.job.form;

import common.struts.BaseForm;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;

/**
 * 직무교육훈련 교과목 
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrplanJobSchedListForm"
 */
public class EduTrplanJobSchedListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private EduTrplanJobCommonDTO eduTrplanJobCommonDTO = new EduTrplanJobCommonDTO();
    
    private EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO = new EduTrplanJobSchedListDTO();

	public EduTrplanJobCommonDTO getEduTrplanJobCommonDTO() {
		return eduTrplanJobCommonDTO;
	}

	public void setEduTrplanJobCommonDTO(EduTrplanJobCommonDTO eduTrplanJobCommonDTO) {
		this.eduTrplanJobCommonDTO = eduTrplanJobCommonDTO;
	}

	public EduTrplanJobSchedListDTO getEduTrplanJobSchedListDTO() {
		return eduTrplanJobSchedListDTO;
	}

	public void setEduTrplanJobSchedListDTO(EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO) {
		this.eduTrplanJobSchedListDTO = eduTrplanJobSchedListDTO;
	}
	
	
}
