package enhance.ottogi.maeq.mamstr.dto;

import common.bean.BaseDTO;

/**
 * 설비거래처 목록 dto
 * @author  kim21017
 * @version $Id: MaEqMstrVendorListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaEqMstrVendorListDTO extends BaseDTO
{
	/** 설비거래처 id */
	private String eqVendorId 	= "";

	public String getEqVendorId() {
		return eqVendorId;
	}

	public void setEqVendorId(String eqVendorId) {
		this.eqVendorId = eqVendorId;
	}
	
}