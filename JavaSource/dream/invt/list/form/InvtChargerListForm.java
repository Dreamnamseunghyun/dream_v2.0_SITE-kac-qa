package dream.invt.list.form;

import common.struts.BaseForm;
import dream.invt.list.dto.InvtChargerListDTO;
import dream.invt.list.dto.InvtCommonDTO;

/**
 * 감독관 목록
 * @author  kim21017
 * @version $Id: InvtChargerListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="invtChargerListForm"
 */
public class InvtChargerListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private InvtCommonDTO invtCommonDTO=new InvtCommonDTO();
    /**  감독관 목록  */
    private InvtChargerListDTO invtChargerListDTO =new InvtChargerListDTO();
    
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
    
}
