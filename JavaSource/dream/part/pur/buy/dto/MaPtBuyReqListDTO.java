package dream.part.pur.buy.dto;

import common.bean.BaseDTO;

/**
 * 구매신청 부품   DTO
 * @author  kim21017
 * @version $Id: MaPtBuyReqListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaPtBuyReqListDTO extends BaseDTO
{
	/** 자재요청Item ID */
	private String ptPrItemId 	= "";

	public String getPtPrItemId() {
		return ptPrItemId;
	}

	public void setPtPrItemId(String ptPrItemId) {
		this.ptPrItemId = ptPrItemId;
	}
	
}