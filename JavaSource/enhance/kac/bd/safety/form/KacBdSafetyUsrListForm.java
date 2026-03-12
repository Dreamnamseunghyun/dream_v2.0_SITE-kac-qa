package enhance.kac.bd.safety.form;

import common.struts.BaseForm;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyDetailDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrCommonDTO;

/**
 * 수행자 목록 form
 * @author  hyosung
 * @version $Id: KacBdSafetyUsrListForm.java,hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="kacBdSafetyUsrListForm"
 */
public class KacBdSafetyUsrListForm extends BaseForm
{    

    /**안전컨설팅 공통 DTO*/
    private KacBdSafetyCommonDTO kacBdSafetyCommonDTO=new KacBdSafetyCommonDTO();
    /** 안전컨설팅 상세 DTO*/
    private KacBdSafetyDetailDTO kacBdSafetyDetailDTO=new KacBdSafetyDetailDTO();
    /**안전컨설팅 수행자 DTO*/
    private KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO= new KacBdSafetyUsrCommonDTO();
    
    public KacBdSafetyCommonDTO getKacBdSafetyCommonDTO()
    {
        return kacBdSafetyCommonDTO;
    }

    public void setKacBdSafetyCommonDTO(KacBdSafetyCommonDTO kacBdSafetyCommonDTO)
    {
        this.kacBdSafetyCommonDTO = kacBdSafetyCommonDTO;
    }

    public KacBdSafetyUsrCommonDTO getKacBdSafetyUsrCommonDTO()
    {
        return kacBdSafetyUsrCommonDTO;
    }

    public void setKacBdSafetyUsrCommonDTO(
            KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO)
    {
        this.kacBdSafetyUsrCommonDTO = kacBdSafetyUsrCommonDTO;
    }

    public KacBdSafetyDetailDTO getKacBdSafetyDetailDTO()
    {
        return kacBdSafetyDetailDTO;
    }

    public void setKacBdSafetyDetailDTO(KacBdSafetyDetailDTO kacBdSafetyDetailDTO)
    {
        this.kacBdSafetyDetailDTO = kacBdSafetyDetailDTO;
    }
	
}
