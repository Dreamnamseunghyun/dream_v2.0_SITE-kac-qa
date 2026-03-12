package enhance.dymos.mamolds.form;

import common.struts.BaseForm;
import enhance.dymos.mamolds.dto.MaMoldsCommonDTO;

/**
 * 금형관리 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maMoldsListForm"
 */
public class MaMoldsListForm extends BaseForm
{    
    //===============================================================
    /** 금형관리 공통 */
    private MaMoldsCommonDTO maMoldsCommonDTO = new MaMoldsCommonDTO();;

	public MaMoldsCommonDTO getMaMoldsCommonDTO() 
	{
		return maMoldsCommonDTO;
	}

	public void setMaMoldsCommonDTO(MaMoldsCommonDTO maMoldsCommonDTO) 
	{
		this.maMoldsCommonDTO = maMoldsCommonDTO;
	}

}
