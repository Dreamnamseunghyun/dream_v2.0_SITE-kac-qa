package dream.mgr.ptt.form;

import common.struts.BaseForm;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttSubListDTO;

/**
 * 파티션관리 파티션테이블 
 * @author  kim21017
 * @version $Id: MgrPttSubListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="mgrPttSubListForm"
 */
public class MgrPttSubListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MgrPttCommonDTO mgrPttCommonDTO = new MgrPttCommonDTO();
    
    private MgrPttSubListDTO mgrPttSubListDTO = new MgrPttSubListDTO();

	public MgrPttCommonDTO getMgrPttCommonDTO() {
		return mgrPttCommonDTO;
	}

	public void setMgrPttCommonDTO(MgrPttCommonDTO mgrPttCommonDTO) {
		this.mgrPttCommonDTO = mgrPttCommonDTO;
	}

	public MgrPttSubListDTO getMgrPttSubListDTO() {
		return mgrPttSubListDTO;
	}

	public void setMgrPttSubListDTO(MgrPttSubListDTO mgrPttSubListDTO) {
		this.mgrPttSubListDTO = mgrPttSubListDTO;
	}
	
	
}
