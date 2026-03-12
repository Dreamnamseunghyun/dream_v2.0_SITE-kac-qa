package dream.asset.list.dto;

import common.bean.BaseDTO;

/**
 * 측정기기이력 목록 dto
 * @author  euna0207
 * @version $Id: MaEqToolMstrWoListDTO.java,v 1.1 2015/12/04 09:10:45 euna0207 Exp $
 * @since   1.0
 */
public class MaEqToolMstrWoListDTO extends BaseDTO
{
	/** 설비ID */
	private String equipId	= "";
	/** 측정기기 이력정보 ID (key) */ 
	private String eqToolWoHistId	= "";
	
	public String getEqToolWoHistId() {
		return eqToolWoHistId;
	}
	public void setEqToolWoHistId(String eqToolWoHistId) {
		this.eqToolWoHistId = eqToolWoHistId;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
}