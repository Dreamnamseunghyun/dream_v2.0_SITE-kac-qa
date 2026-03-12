package enhance.kac.edu.mng.cert.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistDetailDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistListDTO;

/**
 * 자격증관리 이력
 * @author  kim21017
 * @version $Id: EduMngCertHistDetailForm.java,v 1.0 2015/12/04 09:09:54 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="eduMngCertHistDetailForm"
 */
public class EduMngCertHistDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private EduMngCertCommonDTO eduMngCertCommonDTO = new EduMngCertCommonDTO();
    /** 기능정의 목록 DTO  */
    private EduMngCertHistListDTO eduMngCertHistListDTO = new EduMngCertHistListDTO();
	/** 기능정의 상세 DTO  */
    private EduMngCertHistDetailDTO eduMngCertHistDetailDTO = new EduMngCertHistDetailDTO();
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}
	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}
	public EduMngCertHistDetailDTO getEduMngCertHistDetailDTO() {
		return eduMngCertHistDetailDTO;
	}
	public void setEduMngCertHistDetailDTO(EduMngCertHistDetailDTO eduMngCertHistDetailDTO) {
		this.eduMngCertHistDetailDTO = eduMngCertHistDetailDTO;
	}
	public EduMngCertHistListDTO getEduMngCertHistListDTO() {
		return eduMngCertHistListDTO;
	}
	public void setEduMngCertHistListDTO(EduMngCertHistListDTO eduMngCertHistListDTO) {
		this.eduMngCertHistListDTO = eduMngCertHistListDTO;
	}
	public EduMngCertCommonDTO getEduMngCertCommonDTO() {
		return eduMngCertCommonDTO;
	}
	public void setEduMngCertCommonDTO(EduMngCertCommonDTO eduMngCertCommonDTO) {
		this.eduMngCertCommonDTO = eduMngCertCommonDTO;
	}
	
}
