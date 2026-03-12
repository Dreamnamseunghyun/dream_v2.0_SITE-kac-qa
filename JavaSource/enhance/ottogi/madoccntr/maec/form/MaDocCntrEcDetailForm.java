package enhance.ottogi.madoccntr.maec.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcCommonDTO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcDetailDTO;

/**
 * 동종기계정보 - 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maDocCntrEcDetailForm"
 */
public class MaDocCntrEcDetailForm extends BaseForm
{
    //========================================================================
    /** 자재마스터 공통 */ 
    private MaDocCntrEcCommonDTO maDocCntrEcCommonDTO = new MaDocCntrEcCommonDTO();
    //========================================================================
    /** 자재마스터 상세 */
    private MaDocCntrEcDetailDTO maDocCntrEcDetailDTO = new MaDocCntrEcDetailDTO();
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
    
	public MaDocLibCommonDTO getMaDocLibCommonDTO()
    {
        return maDocLibCommonDTO;
    }

    public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO)
    {
        this.maDocLibCommonDTO = maDocLibCommonDTO;
    }

    public MaDocCntrEcCommonDTO getMaDocCntrEcCommonDTO() {
		return maDocCntrEcCommonDTO;
	}

	public void setMaDocCntrEcCommonDTO(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO) 
	{
		this.maDocCntrEcCommonDTO = maDocCntrEcCommonDTO;
	}

	public MaDocCntrEcDetailDTO getMaDocCntrEcDetailDTO() {
		return maDocCntrEcDetailDTO;
	}

	public void setMaDocCntrEcDetailDTO(MaDocCntrEcDetailDTO maDocCntrEcDetailDTO) 
	{
		this.maDocCntrEcDetailDTO = maDocCntrEcDetailDTO;
	}
}
