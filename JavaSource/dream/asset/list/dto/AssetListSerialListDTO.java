package dream.asset.list.dto;

import common.bean.BaseDTO;

/**
 * 장착품 목록 dto
 * @author  kim21017
 * @version $Id: AssetListTcycleListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class AssetListSerialListDTO extends BaseDTO
{
	/** equip id */
	private String equipId 		= "";
	/** In Equip Id */
	private String inEquipId	= "";
	/** Serial Action Log */
	private String wopartSerialId	= "";

	
	public String getWopartSerialId() {
		return wopartSerialId;
	}

	public void setWopartSerialId(String wopartSerialId) {
		this.wopartSerialId = wopartSerialId;
	}

	public String getInEquipId() {
		return inEquipId;
	}

	public void setInEquipId(String inEquipId) {
		this.inEquipId = inEquipId;
	}

	public String getEquipId() {
		return equipId;
	}

	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
}