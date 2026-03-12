package enhance.kac.bd.safety.form;

import common.struts.BaseForm;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;

/**
 * 안전컨설팅- 목록 form
 * @author  hyosung
 * @version $Id: KacBdSafetyListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="kacBdSafetyListForm"
 */
public class KacBdSafetyListForm extends BaseForm
{    

    /**안전컨설팅 공통 DTO*/
    private KacBdSafetyCommonDTO kacBdSafetyCommonDTO=new KacBdSafetyCommonDTO();

    public KacBdSafetyCommonDTO getKacBdSafetyCommonDTO()
    {
        return kacBdSafetyCommonDTO;
    }

    public void setKacBdSafetyCommonDTO(KacBdSafetyCommonDTO kacBdSafetyCommonDTO)
    {
        this.kacBdSafetyCommonDTO = kacBdSafetyCommonDTO;
    }
	
}
