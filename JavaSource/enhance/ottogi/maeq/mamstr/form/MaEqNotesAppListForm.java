package enhance.ottogi.maeq.mamstr.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqNotesAppListDTO;

/**
 * 설비기안 목록
 * @author  kim21017
 * @version $Id: MaEqNotesAppListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqNotesAppListForm"
 */
public class MaEqNotesAppListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
    /**  설비기안 목록  */
    private MaEqNotesAppListDTO maEqNotesAppListDTO = new MaEqNotesAppListDTO();
	

	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}

	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}

	public MaEqNotesAppListDTO getMaEqNotesAppListDTO() {
		return maEqNotesAppListDTO;
	}

	public void setMaEqNotesAppListDTO(MaEqNotesAppListDTO maEqNotesAppListDTO) {
		this.maEqNotesAppListDTO = maEqNotesAppListDTO;
	}
}
