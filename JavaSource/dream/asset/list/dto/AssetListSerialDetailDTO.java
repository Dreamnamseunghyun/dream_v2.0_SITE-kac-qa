package dream.asset.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 장착품 상세 dto
 * @author  kim21017
 * @version $Id: AssetListSerialDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class AssetListSerialDetailDTO extends BaseDTO
{
	/** equip Id */
	private String inEquipId			= "";
	/** 장착품명 */
	private String partDesc			= "";
	/** 부위명 */
	private String eqAsmbDesc		= "";
	/** 부위 */
	private String eqAsmb			= "";
	/** 장착일 */
	private String workDate			= "";
	/** Serial No */
	private String inSerialNo		= "";
	
	private String woSerialId		= "";
	
	
	public String getWoSerialId() {
		return woSerialId;
	}
	public void setWoSerialId(String woSerialId) {
		this.woSerialId = woSerialId;
	}
	public String getInEquipId() {
		return inEquipId;
	}
	public void setInEquipId(String inEquipId) {
		this.inEquipId = inEquipId;
	}
	public String getPartDesc() {
		return partDesc;
	}
	public void setPartDesc(String partDesc) {
		this.partDesc = partDesc;
	}
	public String getEqAsmbDesc() {
		return eqAsmbDesc;
	}
	public void setEqAsmbDesc(String eqAsmbDesc) {
		this.eqAsmbDesc = eqAsmbDesc;
	}
	public String getEqAsmb() {
		return eqAsmb;
	}
	public void setEqAsmb(String eqAsmb) {
		this.eqAsmb = eqAsmb;
	}
	public String getWorkDate() {
		return workDate;
	}
	public void setWorkDate(String workDate) {
		this.workDate = CommonUtil.convertDate(workDate);
	}
	public String getInSerialNo() {
		return inSerialNo;
	}
	public void setInSerialNo(String inSerialNo) {
		this.inSerialNo = inSerialNo;
	}

}