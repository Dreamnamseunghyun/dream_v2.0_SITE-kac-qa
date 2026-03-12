package dream.invt.list.form;

import common.struts.BaseForm;
import dream.invt.list.dto.InvtSchedListDTO;
import dream.invt.list.dto.InvtCommonDTO;

/**
 * 감독관 목록
 * @author  kim21017
 * @version $Id: InvtSchedListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="invtSchedListForm"
 */
public class InvtSchedListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private InvtCommonDTO invtCommonDTO=new InvtCommonDTO();
    /**  감독관 목록  */
    private InvtSchedListDTO invtSchedListDTO =new InvtSchedListDTO();
    
    public InvtCommonDTO getInvtCommonDTO()
    {
        return invtCommonDTO;
    }
    public void setInvtCommonDTO(
            InvtCommonDTO invtCommonDTO)
    {
        this.invtCommonDTO = invtCommonDTO;
    }
    public InvtSchedListDTO getInvtSchedListDTO()
    {
        return invtSchedListDTO;
    }
    public void setInvtSchedListDTO(
            InvtSchedListDTO invtSchedListDTO)
    {
        this.invtSchedListDTO = invtSchedListDTO;
    }
    
}
