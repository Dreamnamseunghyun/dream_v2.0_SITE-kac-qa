package dream.asset.categ.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 설비종류별 부품 상세 dto
 * @author  kim21017
 * @version $Id: MaEqCtgPartDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaEqCtgPartDetailDTO extends BaseDTO
{
	/** 설비종류별 부품 id */
	private String eqCtgPartId		= "";
	/** 자재 id*/
	private String partId			= "";
	/** 자재코드*/
	private String partNo			= "";
	/** 자재명/규격*/
	private String partDesc			= "";
	/** 사용수량*/
	private String useQty			= "";
	/** 작업부위id*/
	private String eqCtgAsmbId		= "";
	/** 작업부위명*/
	private String eqCtgAsmbDesc	= "";
	/** 조회순서 */
	private String ordNo			= "";
	/** 사용여부 */
	private String isUse			= "";
	
	
	public String getEqCtgPartId() {
		return eqCtgPartId;
	}
	public void setEqCtgPartId(String eqCtgPartId) {
		this.eqCtgPartId = eqCtgPartId;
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
	public String getUseQty() {
		return useQty;
	}
	public void setUseQty(String useQty) {
		this.useQty = CommonUtil.convertMoney(useQty);
	}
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
	public String getIsUse() {
		return isUse;
	}
	public void setIsUse(String isUse) {
		this.isUse = isUse;
	}
	
}