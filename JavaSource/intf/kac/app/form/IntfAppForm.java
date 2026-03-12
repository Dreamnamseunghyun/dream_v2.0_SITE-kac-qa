package intf.kac.app.form;

import common.struts.BaseForm;
import intf.kac.app.dto.IntfAppDTO;
/**
 * 관리검사- 상세 Form
 * @author  kim21017
 * @version $Id: WorkMnginsDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="intfAppForm"
 */
public class IntfAppForm extends BaseForm
{
    //========================================================================
    /** 관리검사 공통 */ 
    private IntfAppDTO intfAppDTO = new IntfAppDTO();
    //========================================================================

    public IntfAppDTO getIntfAppDTO()
    {
        return intfAppDTO;
    }

    public void setIntfAppDTO(IntfAppDTO intfAppDTO)
    {
        this.intfAppDTO = intfAppDTO;
    }

    
    
}