package enhance.ottogi.maeq.mamstr.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqNotesAppDetailDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqNotesAppListDTO;

/**
 * 설비기안
 * @author  kim2107
 * @version $Id: MaEqNotesAppDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqNotesAppDetailForm"
 */
public class MaEqNotesAppDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaEqMstrCommonDTO maEqMstrCommonDTO 		= new MaEqMstrCommonDTO();
	/** 설비기안 목록 DTO  */
    private MaEqNotesAppListDTO maEqNotesAppListDTO 	= new MaEqNotesAppListDTO();
	/** 설비기안 상세 DTO  */
    private MaEqNotesAppDetailDTO maEqNotesAppDetailDTO = new MaEqNotesAppDetailDTO();
    
	public MaEqNotesAppListDTO getMaEqNotesAppListDTO() {
		return maEqNotesAppListDTO;
	}
	public void setMaEqNotesAppListDTO(MaEqNotesAppListDTO maEqNotesAppListDTO) {
		this.maEqNotesAppListDTO = maEqNotesAppListDTO;
	}
	public MaEqNotesAppDetailDTO getMaEqNotesAppDetailDTO() {
		return maEqNotesAppDetailDTO;
	}
	public void setMaEqNotesAppDetailDTO(MaEqNotesAppDetailDTO maEqNotesAppDetailDTO) {
		this.maEqNotesAppDetailDTO = maEqNotesAppDetailDTO;
	}
	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}
	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}
}
