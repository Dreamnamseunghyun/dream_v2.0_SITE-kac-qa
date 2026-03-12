package dream.asset.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 설비마스터 - 상세 DTO
 * @author  kim21017
 * @version $Id: MaEqMstrDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class MaEqMstrMoldDetailDTO extends BaseDTO
{
	/** 설비ID */
	private String equipId 				= "";
	private String eqMoldAtype  		= "";
	private String eqMoldBtype  		= "";
	private String material  			= "";
	private String method  				= "";
	private String structure  			= "";
	private String storage  			= "";
	private String setCnt  				= "";
	private String outPut  				= "";
	private String ownerShip			= "";
	private String isDisUse  			= "";
	private String disUseDate  			= "";
	private String disUseAmt  			= "";
	private String disUseVendor  		= "";
	private String usePeriod  			= "";
	private String cavity  			    = "";
	
	
	
	public String getCavity() {
		return cavity;
	}
	public void setCavity(String cavity) {
		this.cavity = cavity;
	}
	public String getOwnerShip() {
		return ownerShip;
	}
	public void setOwnerShip(String ownerShip) {
		this.ownerShip = ownerShip;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getEqMoldAtype() {
		return eqMoldAtype;
	}
	public void setEqMoldAtype(String eqMoldAtype) {
		this.eqMoldAtype = eqMoldAtype;
	}
	public String getEqMoldBtype() {
		return eqMoldBtype;
	}
	public void setEqMoldBtype(String eqMoldBtype) {
		this.eqMoldBtype = eqMoldBtype;
	}
	public String getMaterial() {
		return material;
	}
	public void setMaterial(String material) {
		this.material = material;
	}
	public String getMethod() {
		return method;
	}
	public void setMethod(String method) {
		this.method = method;
	}
	public String getStructure() {
		return structure;
	}
	public void setStructure(String structure) {
		this.structure = structure;
	}
	public String getStorage() {
		return storage;
	}
	public void setStorage(String storage) {
		this.storage = storage;
	}
	public String getSetCnt() {
		return setCnt;
	}
	public void setSetCnt(String setCnt) {
		this.setCnt = CommonUtil.convertMoney(setCnt);
	}
	public String getOutPut() {
		return outPut;
	}
	public void setOutPut(String outPut) {
		this.outPut = CommonUtil.convertMoney(outPut);
	}
	public String getIsDisUse() {
		return isDisUse;
	}
	public void setIsDisUse(String isDisUse) {
		this.isDisUse = isDisUse;
	}
	public String getDisUseDate() {
		return disUseDate;
	}
	public void setDisUseDate(String disUseDate) {
		this.disUseDate = CommonUtil.convertDate(disUseDate);
	}
	public String getDisUseAmt() {
		return disUseAmt;
	}
	public void setDisUseAmt(String disUseAmt) {
		this.disUseAmt = CommonUtil.convertMoney(disUseAmt);
	}
	public String getDisUseVendor() {
		return disUseVendor;
	}
	public void setDisUseVendor(String disUseVendor) {
		this.disUseVendor = disUseVendor;
	}
	public String getUsePeriod() {
		return usePeriod;
	}
	public void setUsePeriod(String usePeriod) {
		this.usePeriod = CommonUtil.convertMoney(usePeriod);
	}
	
	




	
}
