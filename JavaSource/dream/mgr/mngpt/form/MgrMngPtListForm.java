package dream.mgr.mngpt.form;

import common.struts.BaseForm;
import dream.mgr.mngpt.dto.MgrMngPtCommonDTO;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts.form name="mgrMngPtListForm"
 */
public class MgrMngPtListForm extends BaseForm
{    
    private MgrMngPtCommonDTO mgrMngPtCommonDTO=new MgrMngPtCommonDTO();
   
    public MgrMngPtCommonDTO getMgrMngPtCommonDTO()
    {
        return mgrMngPtCommonDTO;
    }
    public void setMgrMngPtCommonDTO(MgrMngPtCommonDTO mgrMngPtCommonDTO)
    {
        this.mgrMngPtCommonDTO = mgrMngPtCommonDTO;
    }
}
