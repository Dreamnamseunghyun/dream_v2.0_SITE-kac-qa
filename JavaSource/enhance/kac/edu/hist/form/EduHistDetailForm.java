package enhance.kac.edu.hist.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistDetailDTO;

/**
 * 교육훈련기록- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduHistDetailForm"
 */
public class EduHistDetailForm extends BaseForm
{
    //========================================================================
    /** System분석 공통 */ 
    private EduHistCommonDTO eduHistCommonDTO = new EduHistCommonDTO();
    //========================================================================
    /** System분석 상세 */
    private EduHistDetailDTO eduHistDetailDTO = new EduHistDetailDTO();
    
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}

	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}

	public EduHistCommonDTO getEduHistCommonDTO() 
	{
		return eduHistCommonDTO;
	}

	public void setEduHistCommonDTO(EduHistCommonDTO eduHistCommonDTO) 
	{
		this.eduHistCommonDTO = eduHistCommonDTO;
	}

	public EduHistDetailDTO getEduHistDetailDTO() 
	{
		return eduHistDetailDTO;
	}

	public void setEduHistDetailDTO(EduHistDetailDTO eduHistDetailDTO) 
	{
		this.eduHistDetailDTO = eduHistDetailDTO;
	}

}
