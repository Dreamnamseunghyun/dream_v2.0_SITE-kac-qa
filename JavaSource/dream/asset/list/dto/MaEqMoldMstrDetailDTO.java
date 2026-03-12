package dream.asset.list.dto;

import common.bean.BaseDTO;

/**
 * 설비마스터 - 금형 상세 DTO
 * @author  kim21017
 * @version $Id: MaEqMoldMstrDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class MaEqMoldMstrDetailDTO extends BaseDTO
{
	/** 설비ID */
	private String equipId 					= "";
	/** 금형 차종  */
	private String eqMoldAtype 				= "";
	/** 금형 차종  */
	private String eqMoldAtypeDesc 			= "";
	/** 금형 door */
	private String eqMoldBtype 				= "";
	/** 금형 door */
	private String eqMoldBtypeDesc 			= "";
	
	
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
	public String getEqMoldAtypeDesc() {
		return eqMoldAtypeDesc;
	}
	public void setEqMoldAtypeDesc(String eqMoldAtypeDesc) {
		this.eqMoldAtypeDesc = eqMoldAtypeDesc;
	}
	public String getEqMoldBtype() {
		return eqMoldBtype;
	}
	public void setEqMoldBtype(String eqMoldBtype) {
		this.eqMoldBtype = eqMoldBtype;
	}
	public String getEqMoldBtypeDesc() {
		return eqMoldBtypeDesc;
	}
	public void setEqMoldBtypeDesc(String eqMoldBtypeDesc) {
		this.eqMoldBtypeDesc = eqMoldBtypeDesc;
	}
	
}
