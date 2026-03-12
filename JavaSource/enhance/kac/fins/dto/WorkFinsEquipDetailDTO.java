package enhance.kac.fins.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 비행검사 item - 상세  DTO
 * @author  kim21017
 * @version $Id: WorkFinsEquipDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkFinsEquipDetailDTO extends BaseDTO
{
	/** 비행검사 itemID */
	private String finsEqlstId 	= "";
	/** 비행검사 itemID */
	private String equipDesc 	= "";
	/** 비행검사 itemID */
	private String eqTypeDesc 	= "";
	/** 비행검사 itemID */
	private String eqLocDesc 	= "";
	/** 비행검사 itemID */
	private String preInsDate 	= "";
	/** 비행검사 itemID */
	private String posInsDate 	= "";
	/** 비행검사 itemID */
	private String rsltInsDate 	= "";
	/** 비행검사 itemID */
	private String remark 	= "";
	/** 비행검사 itemID */
	private String equipId 	= "";
	/** 불합격여부 */
	private String isFail 	= "";
	
	public String getIsFail() {
		return isFail;
	}
	public void setIsFail(String isFail) {
		this.isFail = isFail;
	}
	public String getFinsEqlstId() {
		return finsEqlstId;
	}
	public void setFinsEqlstId(String finsEqlstId) {
		this.finsEqlstId = finsEqlstId;
	}
	public String getEquipDesc() {
		return equipDesc;
	}
	public void setEquipDesc(String equipDesc) {
		this.equipDesc = equipDesc;
	}
	public String getEqTypeDesc() {
		return eqTypeDesc;
	}
	public void setEqTypeDesc(String eqTypeDesc) {
		this.eqTypeDesc = eqTypeDesc;
	}
	public String getEqLocDesc() {
		return eqLocDesc;
	}
	public void setEqLocDesc(String eqLocDesc) {
		this.eqLocDesc = eqLocDesc;
	}
	public String getPreInsDate() {
		return preInsDate;
	}
	public void setPreInsDate(String preInsDate) {
		this.preInsDate = CommonUtil.convertDate(preInsDate);
	}
	public String getPosInsDate() {
		return posInsDate;
	}
	public void setPosInsDate(String posInsDate) {
		this.posInsDate = CommonUtil.convertDate(posInsDate);
	}
	public String getRsltInsDate() {
		return rsltInsDate;
	}
	public void setRsltInsDate(String rsltInsDate) {
		this.rsltInsDate = CommonUtil.convertDate(rsltInsDate);
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	
	
}