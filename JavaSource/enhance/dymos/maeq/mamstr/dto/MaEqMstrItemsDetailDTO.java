package enhance.dymos.maeq.mamstr.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 설비(악세사리) 상세 dto
 * @author  kim21017
 * @version $Id: MaEqMstrItemsDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaEqMstrItemsDetailDTO extends BaseDTO
{
	/** 악세사리 id */
	private String eqItemsId		= "";
	/** 구성품명*/
	private String itemName			= "";
	/** 구성품 수량 */
	private String itemQty			= "";
	/** 비고 */
	private String remark			= "";
	/** 정렬값 */
	private String ordNo			= "";
	
	
	public String getEqItemsId() {
		return eqItemsId;
	}
	public void setEqItemsId(String eqItemsId) {
		this.eqItemsId = eqItemsId;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getItemQty() {
		return itemQty;
	}
	public void setItemQty(String itemQty) {
		this.itemQty = CommonUtil.convertMoney(itemQty);
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getOrdNo() {
		return ordNo;
	}
	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}
	
}