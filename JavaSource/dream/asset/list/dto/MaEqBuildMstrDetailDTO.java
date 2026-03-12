package dream.asset.list.dto;

import common.bean.BaseDTO;

/**
 * 설비마스터 - 건물 상세 DTO
 * @author  kim21017
 * @version $Id: MaEqBuildMstrDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class MaEqBuildMstrDetailDTO extends BaseDTO
{
	/** 설비ID */
	private String equipId 					= "";
	/** 소재지  */
	private String eqBuildAddr 				= "";
	/** 면적  */
	private String eqBuildArea 				= "";
	/** 구조 */
	private String eqBuildStruct				= "";
	/** 층 */
	private String eqBuildFloor 				= "";
	/** 실 */
	private String eqBuildSection 			= "";
	
	
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getEqBuildAddr() {
		return eqBuildAddr;
	}
	public void setEqBuildAddr(String eqBuildAddr) {
		this.eqBuildAddr = eqBuildAddr;
	}
	public String getEqBuildArea() {
		return eqBuildArea;
	}
	public void setEqBuildArea(String eqBuildArea) {
		this.eqBuildArea = eqBuildArea;
	}
	public String getEqBuildStruct() {
		return eqBuildStruct;
	}
	public void setEqBuildStruct(String eqBuildStruct) {
		this.eqBuildStruct = eqBuildStruct;
	}
	public String getEqBuildFloor() {
		return eqBuildFloor;
	}
	public void setEqBuildFloor(String eqBuildFloor) {
		this.eqBuildFloor = eqBuildFloor;
	}
	public String getEqBuildSection() {
		return eqBuildSection;
	}
	public void setEqBuildSection(String eqBuildSection) {
		this.eqBuildSection = eqBuildSection;
	}
}
