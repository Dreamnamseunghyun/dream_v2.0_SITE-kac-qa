package dream.asset.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 설비 구성자재 상세 dto
 * @author  kim21017
 * @version $Id: MaEqMstrPartDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaEqMstrPartDetailDTO extends BaseDTO
{
	/** 구성자재 id */
	private String eqPartId			= "";
	/** 자재ID */
	private String partId			= "";
	/** 자재코드 */
	private String partNo			= "";
	/** 자재명, 규격 */
	private String partDesc			= "";
	/** 구성수량 */
	private String consistQty		= "";
	/** 부위id */
	private String eqAsmbId			= "";
	/** 부위명 */
	private String eqAsmbDesc		= "";
	/** 총출고수량 */
	private String useQty			= "";
	/** 출고횟수 */
	private String issueTime		= "";
	/** 최초출고일자 */
	private String issueFirstDate	= "";
	/** 최종출고일자 */
	private String issueLastDate	= "";
	/** 설비번호 */
	private String equipId			= "";
	/** 유지보수비용 */
	private String totMaintPrice	= "";

	public String getTotMaintPrice() {
		return totMaintPrice;
	}
	public void setTotMaintPrice(String totMaintPrice) {
		this.totMaintPrice = totMaintPrice;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getEqPartId() {
		return eqPartId;
	}
	public void setEqPartId(String eqPartId) {
		this.eqPartId = eqPartId;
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
	public String getConsistQty() {
		return consistQty;
	}
	public void setConsistQty(String consistQty) {
		this.consistQty = CommonUtil.convertMoney(consistQty);
	}
	public String getEqAsmbId() {
		return eqAsmbId;
	}
	public void setEqAsmbId(String eqAsmbId) {
		this.eqAsmbId = eqAsmbId;
	}
	public String getEqAsmbDesc() {
		return eqAsmbDesc;
	}
	public void setEqAsmbDesc(String eqAsmbDesc) {
		this.eqAsmbDesc = eqAsmbDesc;
	}
	public String getUseQty() {
		return useQty;
	}
	public void setUseQty(String useQty) {
		this.useQty = CommonUtil.convertMoney(useQty);
	}
	public String getIssueTime() {
		return issueTime;
	}
	public void setIssueTime(String issueTime) {
		this.issueTime = CommonUtil.convertMoney(issueTime);
	}
	public String getIssueFirstDate() {
		return issueFirstDate;
	}
	public void setIssueFirstDate(String issueFirstDate) {
		this.issueFirstDate = CommonUtil.convertDate(issueFirstDate);
	}
	public String getIssueLastDate() {
		return issueLastDate;
	}
	public void setIssueLastDate(String issueLastDate) {
		this.issueLastDate = CommonUtil.convertDate(issueLastDate);
	}
}