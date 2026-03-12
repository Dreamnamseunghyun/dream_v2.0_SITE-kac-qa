package enhance.kac.edu.mng.cert.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO;

/**
 * 자격증관리- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduMngCertDetailForm"
 */
public class EduMngCertDetailForm extends BaseForm
{
    //========================================================================
    /** System분석 공통 */ 
    private EduMngCertCommonDTO eduMngCertCommonDTO = new EduMngCertCommonDTO();
    //========================================================================
    /** System분석 상세 */
    private EduMngCertDetailDTO eduMngCertDetailDTO = new EduMngCertDetailDTO();
    
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}

	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}

	public EduMngCertCommonDTO getEduMngCertCommonDTO() 
	{
		return eduMngCertCommonDTO;
	}

	public void setEduMngCertCommonDTO(EduMngCertCommonDTO eduMngCertCommonDTO) 
	{
		this.eduMngCertCommonDTO = eduMngCertCommonDTO;
	}

	public EduMngCertDetailDTO getEduMngCertDetailDTO() 
	{
		return eduMngCertDetailDTO;
	}

	public void setEduMngCertDetailDTO(EduMngCertDetailDTO eduMngCertDetailDTO) 
	{
		this.eduMngCertDetailDTO = eduMngCertDetailDTO;
	}

}
