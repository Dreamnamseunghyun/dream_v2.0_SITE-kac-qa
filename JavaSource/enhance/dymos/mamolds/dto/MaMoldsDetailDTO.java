package enhance.dymos.mamolds.dto;

import common.bean.BaseDTO;

/**
 * 금형관리 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class MaMoldsDetailDTO extends BaseDTO
{
	/** 금형설비id */
	private String equipId      = "";
	/** 금형설비No */
	private String itemNo       = "";
	/** 금형설비명 */
	private String equipDesc    = "";
	/** 금형보관위치no */
	private String moldsNo	    = "";
	/** 금형보관위치명 */
	private String moldsDesc    = "";
	
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getItemNo() {
		return itemNo;
	}
	public void setItemNo(String itemNo) {
		this.itemNo = itemNo;
	}
	public String getEquipDesc() {
		return equipDesc;
	}
	public void setEquipDesc(String equipDesc) {
		this.equipDesc = equipDesc;
	}
	public String getMoldsNo() {
		return moldsNo;
	}
	public void setMoldsNo(String moldsNo) {
		this.moldsNo = moldsNo;
	}
	public String getMoldsDesc() {
		return moldsDesc;
	}
	public void setMoldsDesc(String moldsDesc) {
		this.moldsDesc = moldsDesc;
	}
}
