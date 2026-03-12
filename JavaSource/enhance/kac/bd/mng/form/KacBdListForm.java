package enhance.kac.bd.mng.form;

import common.struts.BaseForm;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;

/**
 * 장애보고- 목록 form
 * @author  hyosung
 * @version $Id: KacBdListForm.java,v 1.0 2015/12/01 09:13:09 ssong Exp $
 * @since   1.0
 *
 * @struts.form name="kacBdListForm"
 */
public class KacBdListForm extends BaseForm
{    
    //===============================================================
    /**장애보고DTO */
	private KacBdCommonDTO kacBdCommonDTO=new KacBdCommonDTO();

    public KacBdCommonDTO getKacBdCommonDTO()
    {
        return kacBdCommonDTO;
    }

    public void setKacBdCommonDTO(KacBdCommonDTO kacBdCommonDTO)
    {
        this.kacBdCommonDTO = kacBdCommonDTO;
    }
	
	
}
