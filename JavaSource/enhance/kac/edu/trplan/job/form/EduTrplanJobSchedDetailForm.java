package enhance.kac.edu.trplan.job.form;

import common.struts.BaseForm;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;

/**
 * 직무교육훈련 교과목 
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedDetailForm.java,v 1.0 2015/12/04 09:09:54 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrplanJobSchedDetailForm"
 */
public class EduTrplanJobSchedDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private EduTrplanJobCommonDTO eduTrplanJobCommonDTO = new EduTrplanJobCommonDTO();
    /** 직무교육 교과목 목록 DTO  */
    private EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO = new EduTrplanJobSchedListDTO();
	/** 직무교육 교과목 상세 DTO  */
    private EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO = new EduTrplanJobSchedDetailDTO();

	public EduTrplanJobSchedDetailDTO getEduTrplanJobSchedDetailDTO() {
		return eduTrplanJobSchedDetailDTO;
	}
	public void setEduTrplanJobSchedDetailDTO(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO) {
		this.eduTrplanJobSchedDetailDTO = eduTrplanJobSchedDetailDTO;
	}
	public EduTrplanJobSchedListDTO getEduTrplanJobSchedListDTO() {
		return eduTrplanJobSchedListDTO;
	}
	public void setEduTrplanJobSchedListDTO(EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO) {
		this.eduTrplanJobSchedListDTO = eduTrplanJobSchedListDTO;
	}
	public EduTrplanJobCommonDTO getEduTrplanJobCommonDTO() {
		return eduTrplanJobCommonDTO;
	}
	public void setEduTrplanJobCommonDTO(EduTrplanJobCommonDTO eduTrplanJobCommonDTO) {
		this.eduTrplanJobCommonDTO = eduTrplanJobCommonDTO;
	}
	
}
