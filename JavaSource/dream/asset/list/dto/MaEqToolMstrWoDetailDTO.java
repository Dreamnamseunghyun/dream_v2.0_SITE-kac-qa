package dream.asset.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 측정기기이력 상세 dto
 * @author  euna0207
 * @version $Id: MaEqToolMstrWoDetailDTO.java,v 1.1 2015/12/04 09:10:45 euna0207 Exp $
 * @since   1.0
 */
public class MaEqToolMstrWoDetailDTO extends BaseDTO
{

	/** 설비ID */
	private String equipId			=	"";
	/** 측정기기 이력정보 ID (key)*/
	private String eqToolWoHistId	=	"";
	/** 수리일자 */
	private String repDate			=	"";
	/** 증빙서번호 */
	private String voucherNo		=	"";
	/** 수리내역 */
	private String repDetail		=	"";
	/** 수리처 */
	private String repVendor		=	"";
	/** 금액 */
	private String repAmt			=	"";
	/** 계정과목 */
	private String accountCode		=	"";
	/** 비고 */
	private String remark			=	"";
	
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getEqToolWoHistId() {
		return eqToolWoHistId;
	}
	public void setEqToolWoHistId(String eqToolWoHistId) {
		this.eqToolWoHistId = eqToolWoHistId;
	}
	public String getRepDate() {
		return repDate;
	}
	public void setRepDate(String repDate) {
		this.repDate = CommonUtil.convertDate(repDate);
	}
	public String getVoucherNo() {
		return voucherNo;
	}
	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}
	public String getRepDetail() {
		return repDetail;
	}
	public void setRepDetail(String repDetail) {
		this.repDetail = repDetail;
	}
	public String getRepVendor() {
		return repVendor;
	}
	public void setRepVendor(String repVendor) {
		this.repVendor = repVendor;
	}
	public String getRepAmt() {
		return repAmt;
	}
	public void setRepAmt(String repAmt) {
		this.repAmt = CommonUtil.convertMoney(repAmt);
	}
	public String getAccountCode() {
		return accountCode;
	}
	public void setAccountCode(String accountCode) {
		this.accountCode = accountCode;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
}