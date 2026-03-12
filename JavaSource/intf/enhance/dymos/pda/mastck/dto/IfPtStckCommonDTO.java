package intf.enhance.dymos.pda.mastck.dto;

import common.bean.BaseDTO;

/**
 * 자재재고 공통 DTO
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * 
 */
public class IfPtStckCommonDTO extends BaseDTO
{
	/** 창고코드 */
	private String wCode		= "";

	public String getwCode() {
		return wCode;
	}

	public void setwCode(String wCode) {
		this.wCode = wCode;
	}
	
	
}
