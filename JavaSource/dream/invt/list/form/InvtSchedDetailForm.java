package dream.invt.list.form;

import common.struts.BaseForm;
import dream.invt.list.dto.InvtSchedDetailDTO;
import dream.invt.list.dto.InvtSchedListDTO;
import dream.invt.list.dto.InvtCommonDTO;

/**
 * 일정
 * @author  kim2107
 * @version $Id: InvtSchedDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="invtSchedDetailForm"
 */
public class InvtSchedDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private InvtCommonDTO invtCommonDTO=new InvtCommonDTO();
	/** 감독관 목록 DTO  */
    private InvtSchedListDTO invtSchedListDTO = new InvtSchedListDTO();
	/** 감독관 상세 DTO  */
    private InvtSchedDetailDTO invtSchedDetailDTO = new InvtSchedDetailDTO();
    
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
    public InvtSchedDetailDTO getInvtSchedDetailDTO()
    {
        return invtSchedDetailDTO;
    }
    public void setInvtSchedDetailDTO(
            InvtSchedDetailDTO invtSchedDetailDTO)
    {
        this.invtSchedDetailDTO = invtSchedDetailDTO;
    }
}
