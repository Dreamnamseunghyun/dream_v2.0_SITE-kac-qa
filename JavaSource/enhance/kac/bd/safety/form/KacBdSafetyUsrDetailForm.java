package enhance.kac.bd.safety.form;

import common.struts.BaseForm;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrDetailDTO;

/**
 * 안전컨설팅- 상세 Form
 * @author  hyosungg
 * @version $Id: KacBdSafetyUsrDetailForm.java hyosungg Exp $
 * @since   1.0
 *
 * @struts.form name="kacBdSafetyUsrDetailForm"
 */
public class KacBdSafetyUsrDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private KacBdSafetyCommonDTO kacBdSafetyCommonDTO=new KacBdSafetyCommonDTO();
    //========================================================================
    
    /**  수행자공통*/
    private KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO =new KacBdSafetyUsrCommonDTO();
    /** 수행자 상세*/
    private KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO=new KacBdSafetyUsrDetailDTO();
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
    public KacBdSafetyUsrDetailDTO getKacBdSafetyUsrDetailDTO()
    {
        return kacBdSafetyUsrDetailDTO;
    }
    public void setKacBdSafetyUsrDetailDTO(
            KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO)
    {
        this.kacBdSafetyUsrDetailDTO = kacBdSafetyUsrDetailDTO;
    }
    
}
