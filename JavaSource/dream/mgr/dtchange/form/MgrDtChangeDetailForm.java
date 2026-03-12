package dream.mgr.dtchange.form;

import common.struts.BaseForm;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.dto.MgrDtChangeDetailDTO;
import dream.mgr.dtchange.dto.MgrDtChangeHistListDTO;

/**
 * 상세 Form
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="mgrDtChangeDetailForm"
 */
public class MgrDtChangeDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private MgrDtChangeCommonDTO mgrDtChangeCommonDTO = new MgrDtChangeCommonDTO();
    //========================================================================
    /** 상세 DTO */ 
    private MgrDtChangeDetailDTO mgrDtChangeDetailDTO = new MgrDtChangeDetailDTO();
    private MgrDtChangeHistListDTO mgrDtChangeHistListDTO = new MgrDtChangeHistListDTO();
    
	public MgrDtChangeCommonDTO getMgrDtChangeCommonDTO() {
		return mgrDtChangeCommonDTO;
	}
	public MgrDtChangeHistListDTO getMgrDtChangeHistListDTO() {
		return mgrDtChangeHistListDTO;
	}
	public void setMgrDtChangeHistListDTO(MgrDtChangeHistListDTO mgrDtChangeHistListDTO) {
		this.mgrDtChangeHistListDTO = mgrDtChangeHistListDTO;
	}
	public void setMgrDtChangeCommonDTO(MgrDtChangeCommonDTO mgrDtChangeCommonDTO) {
		this.mgrDtChangeCommonDTO = mgrDtChangeCommonDTO;
	}
	public MgrDtChangeDetailDTO getMgrDtChangeDetailDTO() {
		return mgrDtChangeDetailDTO;
	}
	public void setMgrDtChangeDetailDTO(MgrDtChangeDetailDTO mgrDtChangeDetailDTO) {
		this.mgrDtChangeDetailDTO = mgrDtChangeDetailDTO;
	}
}
