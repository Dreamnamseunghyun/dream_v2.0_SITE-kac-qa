package enhance.kac.edu.trplan.job.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobDetailDTO;

/**
 * 직무교육훈련- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduTrplanJobDetailForm"
 */
public class EduTrplanJobDetailForm extends BaseForm
{
    //========================================================================
    /** System분석 공통 */ 
    private EduTrplanJobCommonDTO eduTrplanJobCommonDTO = new EduTrplanJobCommonDTO();
    //========================================================================
    /** System분석 상세 */
    private EduTrplanJobDetailDTO eduTrplanJobDetailDTO = new EduTrplanJobDetailDTO();
    
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}

	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}

	public EduTrplanJobCommonDTO getEduTrplanJobCommonDTO() 
	{
		return eduTrplanJobCommonDTO;
	}

	public void setEduTrplanJobCommonDTO(EduTrplanJobCommonDTO eduTrplanJobCommonDTO) 
	{
		this.eduTrplanJobCommonDTO = eduTrplanJobCommonDTO;
	}

	public EduTrplanJobDetailDTO getEduTrplanJobDetailDTO() 
	{
		return eduTrplanJobDetailDTO;
	}

	public void setEduTrplanJobDetailDTO(EduTrplanJobDetailDTO eduTrplanJobDetailDTO) 
	{
		this.eduTrplanJobDetailDTO = eduTrplanJobDetailDTO;
	}

}
