package dream.asset.list.dto;

import common.bean.BaseDTO;

/**
 * 성능확인점검 dto
 * @author  euna0207
 * @version $Id: AssetListTcycleListDTO.java,v 1.1 2015/12/04 09:10:45 euna0207 Exp $
 * @since   1.0
 */
public class MaEqMachMstrFunCheckListDTO extends BaseDTO
{
	private String pmId 	= "";
	private String wcodeId 	= "";
	private String equipId 	= "";
	
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getPmId() {
		return pmId;
	}
	public void setPmId(String pmId) {
		this.pmId = pmId;
	}
	public String getWcodeId() {
		return wcodeId;
	}
	public void setWcodeId(String wcodeId) {
		this.wcodeId = wcodeId;
	}

}