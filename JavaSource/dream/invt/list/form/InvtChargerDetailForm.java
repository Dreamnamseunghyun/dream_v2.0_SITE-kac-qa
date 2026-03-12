package dream.invt.list.form;

import common.struts.BaseForm;
import dream.invt.list.dto.InvtChargerDetailDTO;
import dream.invt.list.dto.InvtChargerListDTO;
import dream.invt.list.dto.InvtCommonDTO;

/**
 * 감독관
 * @author  kim2107
 * @version $Id: InvtChargerDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="invtChargerDetailForm"
 */
public class InvtChargerDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private InvtCommonDTO invtCommonDTO=new InvtCommonDTO();
	/** 감독관 목록 DTO  */
    private InvtChargerListDTO invtChargerListDTO = new InvtChargerListDTO();
	/** 감독관 상세 DTO  */
    private InvtChargerDetailDTO invtChargerDetailDTO = new InvtChargerDetailDTO();
    
    public InvtCommonDTO getInvtCommonDTO()
    {
        return invtCommonDTO;
    }
    public void setInvtCommonDTO(
            InvtCommonDTO invtCommonDTO)
    {
        this.invtCommonDTO = invtCommonDTO;
    }
    public InvtChargerListDTO getInvtChargerListDTO()
    {
        return invtChargerListDTO;
    }
    public void setInvtChargerListDTO(
            InvtChargerListDTO invtChargerListDTO)
    {
        this.invtChargerListDTO = invtChargerListDTO;
    }
    public InvtChargerDetailDTO getInvtChargerDetailDTO()
    {
        return invtChargerDetailDTO;
    }
    public void setInvtChargerDetailDTO(
            InvtChargerDetailDTO invtChargerDetailDTO)
    {
        this.invtChargerDetailDTO = invtChargerDetailDTO;
    }
}
