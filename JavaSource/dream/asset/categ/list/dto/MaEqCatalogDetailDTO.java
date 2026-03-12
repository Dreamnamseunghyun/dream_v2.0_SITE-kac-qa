package dream.asset.categ.list.dto;

import common.bean.BaseDTO;

/**
 * 설비종류 - 상세 DTO
 * @author  kim21017
 * @version $Id: MaEqCatalogDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class MaEqCatalogDetailDTO extends BaseDTO
{
	/** 설비종류ID */
	private String eqCtgId 			= "";
	/** 코드 */
	private String eqCtgCode 		= "";
	/** 코드명 */
	private String eqCtgDesc 		= "";
	/** 상위종류ID */
	private String peqCtgId 		= "";
	/** 상위종류명 */
	private String peqCtgDesc 		= "";
	/** 설비구분ID */
	private String eqTypeId 		= "";
	/** 설비구분명 */
	private String eqTypeDesc 		= "";
	/** 순서 */
	private String ordNo 			= "";
	/** 설명 */
	private String remark 			= "";
	/** 사용여부 */
	private String isUse 			= "";
	
	private String eqctgLvlType		= "";
	
	private String eqctgLvlTypeDesc	= "";
	
	
	public String getEqctgLvlType() {
		return eqctgLvlType;
	}
	public void setEqctgLvlType(String eqctgLvlType) {
		this.eqctgLvlType = eqctgLvlType;
	}
	public String getEqctgLvlTypeDesc() {
		return eqctgLvlTypeDesc;
	}
	public void setEqctgLvlTypeDesc(String eqctgLvlTypeDesc) {
		this.eqctgLvlTypeDesc = eqctgLvlTypeDesc;
	}
	public String getEqTypeId() {
		return eqTypeId;
	}
	public void setEqTypeId(String eqTypeId) {
		this.eqTypeId = eqTypeId;
	}
	public String getEqTypeDesc() {
		return eqTypeDesc;
	}
	public void setEqTypeDesc(String eqTypeDesc) {
		this.eqTypeDesc = eqTypeDesc;
	}
	public String getEqCtgId() {
		return eqCtgId;
	}
	public void setEqCtgId(String eqCtgId) {
		this.eqCtgId = eqCtgId;
	}
	public String getEqCtgCode() {
		return eqCtgCode;
	}
	public void setEqCtgCode(String eqCtgCode) {
		this.eqCtgCode = eqCtgCode;
	}
	public String getEqCtgDesc() {
		return eqCtgDesc;
	}
	public void setEqCtgDesc(String eqCtgDesc) {
		this.eqCtgDesc = eqCtgDesc;
	}
	public String getPeqCtgId() {
		return peqCtgId;
	}
	public void setPeqCtgId(String peqCtgId) {
		this.peqCtgId = peqCtgId;
	}
	public String getPeqCtgDesc() {
		return peqCtgDesc;
	}
	public void setPeqCtgDesc(String peqCtgDesc) {
		this.peqCtgDesc = peqCtgDesc;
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
