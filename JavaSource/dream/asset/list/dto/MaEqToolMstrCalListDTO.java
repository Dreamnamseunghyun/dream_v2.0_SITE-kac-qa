package dream.asset.list.dto;

import common.bean.BaseDTO;

/**
 * 검교정 이력등록 목록 dto
 * @author  euna0207
 * @version $Id: MaEqToolMstrCalListDTO.java,v 1.1 2015/12/04 09:10:45 euna0207 Exp $
 * @since   1.0
 */
public class MaEqToolMstrCalListDTO extends BaseDTO
{
	/** 설비ID */
	private String equipId	= "";
	/** 계측기 이력정보 ID (key) */ 
	private String eqToolHistId	= "";
	
	public String getEqToolHistId() {
		return eqToolHistId;
	}
	public void setEqToolHistId(String eqToolHistId) {
		this.eqToolHistId = eqToolHistId;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
}