package dream.part.stk.dto;

import common.bean.BaseDTO;

/**
 * 현재고 - 예비품 입고일자 DTO
 * @author  euna0207
 * @version $Id:$
 * @since   1.0
 *
 */
public class MaPtStckPutDateListDTO extends BaseDTO
{
	/** 회사 */
	private String compNo			= "";
	/** partId*/
	private String partId			= "";
	/** wcodeId*/
	private String wcodeId			= "";

	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getPartId() {
		return partId;
	}
	public void setPartId(String partId) {
		this.partId = partId;
	}
	public String getWcodeId() {
		return wcodeId;
	}
	public void setWcodeId(String wcodeId) {
		this.wcodeId = wcodeId;
	}
	
}
