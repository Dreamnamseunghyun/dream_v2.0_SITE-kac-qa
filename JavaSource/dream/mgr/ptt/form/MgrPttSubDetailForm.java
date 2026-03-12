package dream.mgr.ptt.form;

import common.struts.BaseForm;
import dream.mgr.ptt.dto.MgrPttSubDetailDTO;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttSubListDTO;

/**
 * 파티션관리 파티션테이블
 * @author  kim21017
 * @version $Id: MgrPttSubDetailForm.java,v 1.0 2015/12/04 09:09:54 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="mgrPttSubDetailForm"
 */
public class MgrPttSubDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MgrPttCommonDTO mgrPttCommonDTO = new MgrPttCommonDTO();
    /** 기능정의 목록 DTO  */
    private MgrPttSubListDTO mgrPttSubListDTO = new MgrPttSubListDTO();
	/** 기능정의 상세 DTO  */
    private MgrPttSubDetailDTO mgrPttSubDetailDTO = new MgrPttSubDetailDTO();

	public MgrPttSubDetailDTO getMgrPttSubDetailDTO() {
		return mgrPttSubDetailDTO;
	}
	public void setMgrPttSubDetailDTO(MgrPttSubDetailDTO mgrPttSubDetailDTO) {
		this.mgrPttSubDetailDTO = mgrPttSubDetailDTO;
	}
	public MgrPttSubListDTO getMgrPttSubListDTO() {
		return mgrPttSubListDTO;
	}
	public void setMgrPttSubListDTO(MgrPttSubListDTO mgrPttSubListDTO) {
		this.mgrPttSubListDTO = mgrPttSubListDTO;
	}
	public MgrPttCommonDTO getMgrPttCommonDTO() {
		return mgrPttCommonDTO;
	}
	public void setMgrPttCommonDTO(MgrPttCommonDTO mgrPttCommonDTO) {
		this.mgrPttCommonDTO = mgrPttCommonDTO;
	}
	
}
