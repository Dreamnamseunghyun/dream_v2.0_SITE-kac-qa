package dream.asset.list.dto;

import common.bean.BaseDTO;

/**
 * 설비부위 상세 dto
 * @author  kim21017
 * @version $Id: MaEqMstrAsmbDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaEqMstrAsmbDetailDTO extends BaseDTO
{
	/** 부위 id */
	private String eqAsmbId			= "";
	/** 부위 명 */
	private String eqAsmbDesc		= "";
	/** 유사설비공통부위 여부 */
	private String isEqTypeAsmb		= "";
	/** 사용여부 */
	private String isUse			= "";
	/** 순서 */
	private String ordNo			= "";
	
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
	public String getIsEqTypeAsmb() {
		return isEqTypeAsmb;
	}
	public void setIsEqTypeAsmb(String isEqTypeAsmb) {
		this.isEqTypeAsmb = isEqTypeAsmb;
	}
	public String getIsUse() {
		return isUse;
	}
	public void setIsUse(String isUse) {
		this.isUse = isUse;
	}
	public String getOrdNo() {
		return ordNo;
	}
	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}
}