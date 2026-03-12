package enhance.ottogi.madoccntr.maec.form;

import common.struts.BaseForm;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcCommonDTO;

/**
 * 동종기계정보 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maDocCntrEcListForm"
 */
public class MaDocCntrEcListForm extends BaseForm
{    
    //===============================================================
    /** 동종기계정보 공통 */
    private MaDocCntrEcCommonDTO maDocCntrEcCommonDTO = new MaDocCntrEcCommonDTO();;

	public MaDocCntrEcCommonDTO getMaDocCntrEcCommonDTO() 
	{
		return maDocCntrEcCommonDTO;
	}

	public void setMaDocCntrEcCommonDTO(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO) 
	{
		this.maDocCntrEcCommonDTO = maDocCntrEcCommonDTO;
	}

}
