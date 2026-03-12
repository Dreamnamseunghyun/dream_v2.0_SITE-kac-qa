package enhance.dymos.mamolds.form;

import common.struts.BaseForm;
import enhance.dymos.mamolds.dto.MaMoldsCommonDTO;
import enhance.dymos.mamolds.dto.MaMoldsDetailDTO;

/**
 * 금형관리- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maMoldsDetailForm"
 */
public class MaMoldsDetailForm extends BaseForm
{
    //========================================================================
    /** 금형관리 공통 */ 
    private MaMoldsCommonDTO maMoldsCommonDTO = new MaMoldsCommonDTO();
    //========================================================================
    /** 금형관리 상세 */
    private MaMoldsDetailDTO maMoldsDetailDTO = new MaMoldsDetailDTO();
    
	public MaMoldsCommonDTO getMaMoldsCommonDTO() 
	{
		return maMoldsCommonDTO;
	}

	public void setMaMoldsCommonDTO(MaMoldsCommonDTO maMoldsCommonDTO) 
	{
		this.maMoldsCommonDTO = maMoldsCommonDTO;
	}

	public MaMoldsDetailDTO getMaMoldsDetailDTO() 
	{
		return maMoldsDetailDTO;
	}

	public void setMaMoldsDetailDTO(MaMoldsDetailDTO maMoldsDetailDTO) 
	{
		this.maMoldsDetailDTO = maMoldsDetailDTO;
	}

}
