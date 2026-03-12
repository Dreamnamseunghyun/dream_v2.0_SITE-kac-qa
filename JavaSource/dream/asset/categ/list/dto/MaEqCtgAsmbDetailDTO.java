package dream.asset.categ.list.dto;

import common.bean.BaseDTO;

/**
 * 설비종류별 작업부위 상세 dto
 * @author  kim21017
 * @version $Id: MaEqCtgAsmbDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaEqCtgAsmbDetailDTO extends BaseDTO
{
	/** 설비종류별 작업부위 id */
	private String eqCtgAsmbId		= "";
	/** 설비종류별 작업부위 명*/
	private String eqCtgAsmbDesc	= "";
	/** 조회순서 */
	private String ordNo			= "";
	/** 부위설명 */
	private String remark			= "";
	/** 사용여부 */
	private String isUse			= "";
	
	public String getEqCtgAsmbId() {
		return eqCtgAsmbId;
	}
	public void setEqCtgAsmbId(String eqCtgAsmbId) {
		this.eqCtgAsmbId = eqCtgAsmbId;
	}
	public String getEqCtgAsmbDesc() {
		return eqCtgAsmbDesc;
	}
	public void setEqCtgAsmbDesc(String eqCtgAsmbDesc) {
		this.eqCtgAsmbDesc = eqCtgAsmbDesc;
	}
	public String getOrdNo() {
		return ordNo;
	}
	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getIsUse() {
		return isUse;
	}
	public void setIsUse(String isUse) {
		this.isUse = isUse;
	}
	
}