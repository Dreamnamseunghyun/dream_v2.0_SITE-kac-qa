package enhance.dymos.maeq.mamstr.dto;

import common.bean.BaseDTO;

/**
 * 설비(악세사리) 목록 dto
 * @author  kim21017
 * @version $Id: MaEqMstrItemsListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaEqMstrItemsListDTO extends BaseDTO
{
	/** 악세사리 id */
	private String eqItemsId 	= "";

	public String getEqItemsId() {
		return eqItemsId;
	}

	public void setEqItemsId(String eqItemsId) {
		this.eqItemsId = eqItemsId;
	}
	
}