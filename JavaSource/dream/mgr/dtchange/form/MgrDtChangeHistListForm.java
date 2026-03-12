package dream.mgr.dtchange.form;

import common.struts.BaseForm;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.dto.MgrDtChangeHistListDTO;

/**
 * Audit Trail Hist Page - List Form
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * @struts.form name="mgrDtChangeHistListForm"
 * */
public class MgrDtChangeHistListForm extends BaseForm {
    
    private MgrDtChangeCommonDTO mgrDtChangeCommonDTO = new MgrDtChangeCommonDTO();
    private MgrDtChangeHistListDTO mgrDtChangeHistListDTO = new MgrDtChangeHistListDTO();

    
    public MgrDtChangeCommonDTO getMgrDtChangeCommonDTO()
    {
        return mgrDtChangeCommonDTO;
    }

    public void setMgrDtChangeCommonDTO(MgrDtChangeCommonDTO mgrDtChangeCommonDTO)
    {
        this.mgrDtChangeCommonDTO = mgrDtChangeCommonDTO;
    }

    public MgrDtChangeHistListDTO getMgrDtChangeHistListDTO() {
        return mgrDtChangeHistListDTO;
    }

    public void setMgrDtChangeHistListDTO(MgrDtChangeHistListDTO mgrDtChangeHistListDTO) {
        this.mgrDtChangeHistListDTO = mgrDtChangeHistListDTO;
    }
}