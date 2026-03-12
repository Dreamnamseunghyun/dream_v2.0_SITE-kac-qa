package dream.part.pur.buy.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 구매신청 item - 상세  DTO
 * @author  kim21017
 * @version $Id: MaPtBuyReqDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaPtBuyReqDetailDTO extends BaseDTO
{
	/** 구매신청 itemID */
	private String ptPrItemId 	= "";
	/** 자재Id */
	private String partId 		= "";
	/** 자재No */
	private String partNo 		= "";
	/** 품명 */
	private String partDesc 	= "";
	/** 규격 */	
	private String ptSize 		= "";
	/** 수량 */
	private String recQty 		= "";
	/** 비고 */
	private String remark 		= "";
	/** 타이틀 */
	private String partDescSize	= "";
	/** 가격 */
	private String unitPrice	= "";
	/** 화폐 */
	private String curr			= "";
	/** 화폐명 */
	private String currDesc		= "";
	/** 대표부품 */
	private String parentPart   = "";
	
	public String getCurr() {
		return curr;
	}
	public void setCurr(String curr) {
		this.curr = curr;
	}
	public String getCurrDesc() {
		return currDesc;
	}
	public void setCurrDesc(String currDesc) {
		this.currDesc = currDesc;
	}
	public String getUnitPrice() {
		return unitPrice;
	}
	public void setUnitPrice(String unitPrice) {
		this.unitPrice = CommonUtil.convertMoney(unitPrice);
	}
	public String getPartDescSize() {
		return partDescSize;
	}
	public void setPartDescSize(String partDescSize) {
		this.partDescSize = partDescSize;
	}
	public String getPtPrItemId() {
		return ptPrItemId;
	}
	public void setPtPrItemId(String ptPrItemId) {
		this.ptPrItemId = ptPrItemId;
	}
	public String getPartId() {
		return partId;
	}
	public void setPartId(String partId) {
		this.partId = partId;
	}
	public String getPartNo() {
		return partNo;
	}
	public void setPartNo(String partNo) {
		this.partNo = partNo;
	}
	public String getPartDesc() {
		return partDesc;
	}
	public void setPartDesc(String partDesc) {
		this.partDesc = partDesc;
	}
	public String getPtSize() {
		return ptSize;
	}
	public void setPtSize(String ptSize) {
		this.ptSize = ptSize;
	}
	public String getRecQty() {
		return recQty;
	}
	public void setRecQty(String recQty) {
		this.recQty = recQty;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
    public String getParentPart()
    {
        return parentPart;
    }
    public void setParentPart(String parentPart)
    {
        this.parentPart = parentPart;
    }
}