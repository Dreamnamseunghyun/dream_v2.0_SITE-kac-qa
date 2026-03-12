package enhance.kac.mngins.dto;

import common.bean.BaseDTO;

/**
 * 관리검사 부품   DTO
 * @author  kim21017
 * @version $Id: WorkMnginsEquipListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkMnginsEquipListDTO extends BaseDTO
{
	/** 자재요청Item ID */
	private String mnginsEqLstId 	= "";

	public String getMnginsEqLstId() {
		return mnginsEqLstId;
	}

	public void setMnginsEqLstId(String mnginsEqLstId) {
		this.mnginsEqLstId = mnginsEqLstId;
	}

	
}