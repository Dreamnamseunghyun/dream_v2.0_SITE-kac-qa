package enhance.kac.mngins.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 관리검사 item - 상세  DTO
 * @author  kim21017
 * @version $Id: WorkMnginsEquipDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkMnginsEquipDetailDTO extends BaseDTO
{
	/** 관리검사 itemID */
	private String mnginsEqlstId 	= "";
	/** 관리검사 itemID */
	private String equipDesc 	= "";
	/** 관리검사 itemID */
	private String eqTypeDesc 	= "";
	/** 관리검사 itemID */
	private String eqLocDesc 	= "";
	/** 관리검사 itemID */
	private String firInsDate 	= "";
	/** 관리검사 itemID */
	private String secInsDate 	= "";
	/** 관리검사 itemID */
	private String perfInsDate 	= "";
	/** 관리검사 itemID */
	private String remark 	= "";
	/** 관리검사 itemID */
	private String equipId 	= "";

	public String getMnginsEqlstId() {
		return mnginsEqlstId;
	}
	public void setMnginsEqlstId(String mnginsEqlstId) {
		this.mnginsEqlstId = mnginsEqlstId;
	}
	public String getFirInsDate() {
		return firInsDate;
	}
	public void setFirInsDate(String firInsDate) {
		this.firInsDate = CommonUtil.convertDate(firInsDate);
	}
	public String getSecInsDate() {
		return secInsDate;
	}
	public void setSecInsDate(String secInsDate) {
		this.secInsDate = CommonUtil.convertDate(secInsDate);
	}
	public String getPerfInsDate() {
		return perfInsDate;
	}
	public void setPerfInsDate(String perfInsDate) {
		this.perfInsDate = CommonUtil.convertDate(perfInsDate);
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