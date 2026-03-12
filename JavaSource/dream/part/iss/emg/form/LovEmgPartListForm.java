package dream.part.iss.emg.form;

import common.struts.BaseForm;
import dream.part.iss.emg.dto.LovEmgPartListDTO;

/**
 * 긴급출고 자재선택  Form
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="lovEmgPartListForm"
 */
public class LovEmgPartListForm extends BaseForm
{
    /**  DTO */
    private LovEmgPartListDTO lovEmgPartListDTO = new LovEmgPartListDTO();

	public LovEmgPartListDTO getLovEmgPartListDTO() 
	{
		return lovEmgPartListDTO;
	}

	public void setLovEmgPartListDTO(LovEmgPartListDTO lovEmgPartListDTO) 
	{
		this.lovEmgPartListDTO = lovEmgPartListDTO;
	}
}
