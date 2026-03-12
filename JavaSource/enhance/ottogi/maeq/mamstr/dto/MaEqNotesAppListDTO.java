package enhance.ottogi.maeq.mamstr.dto;

import common.bean.BaseDTO;

/**
 * 설비기안 목록 dto
 * @author  kim21017
 * @version $Id: MaEqNotesAppListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaEqNotesAppListDTO extends BaseDTO
{
	/** 기안품의 id */
	private String eqAppListId 	= "";

	public String getEqAppListId() {
		return eqAppListId;
	}

	public void setEqAppListId(String eqAppListId) {
		this.eqAppListId = eqAppListId;
	}
	
}