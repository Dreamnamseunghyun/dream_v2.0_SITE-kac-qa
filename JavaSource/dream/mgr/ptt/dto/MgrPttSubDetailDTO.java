package dream.mgr.ptt.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 파티션관리 파티션테이블 상세 DTO
 * @author  jung7126
 * @version $Id: MgrPttSubDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class MgrPttSubDetailDTO extends BaseDTO
{
	/** 파티션관리 파티션테이블ID */
	private String tablePttSubId	= "";
	/** 조건id */
	private String pttType			= "";
	/** 테이블명 */
	private String description		= "";
	/** 조건명 */
	private String pttTypeDesc		= "";
	/** 숫자 */
	private String pttNum			= "";
	/** 날짜 */
	private String pttDate			= "";
	/** 사용여부 */
	private String isUse			= "";
	/** 파티션적용 */
	private String isPartitoned		= "";
	/** 비고 */
	private String remark			= "";
	
	public String getTablePttSubId() {
		return tablePttSubId;
	}
	public void setTablePttSubId(String tablePttSubId) {
		this.tablePttSubId = tablePttSubId;
	}
	public String getPttType() {
		return pttType;
	}
	public void setPttType(String pttType) {
		this.pttType = pttType;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getPttTypeDesc() {
		return pttTypeDesc;
	}
	public void setPttTypeDesc(String pttTypeDesc) {
		this.pttTypeDesc = pttTypeDesc;
	}
	public String getPttNum() {
		return pttNum;
	}
	public void setPttNum(String pttNum) {
		this.pttNum = pttNum;
	}
	public String getPttDate() {
		return pttDate;
	}
	public void setPttDate(String pttDate) {
		this.pttDate = CommonUtil.convertDate(pttDate);
	}
	public String getIsUse() {
		return isUse;
	}
	public void setIsUse(String isUse) {
		this.isUse = isUse;
	}
	public String getIsPartitoned() {
		return isPartitoned;
	}
	public void setIsPartitoned(String isPartitoned) {
		this.isPartitoned = isPartitoned;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
}