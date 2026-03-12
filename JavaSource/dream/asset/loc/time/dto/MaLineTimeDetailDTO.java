package dream.asset.loc.time.dto;

import common.bean.BaseDTO;

/**
 * 가동시간설정 - 상세
 * @author  kim21017
 * @version $Id: MaLineTimeDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class MaLineTimeDetailDTO extends BaseDTO
{
	/** 위치분류ID */
	private String eqLocId 			= "";
	/** 위치코드 */
	private String eqLocNo 			= "";
	/** 위치명 */
	private String eqLocDesc 		= "";
	/** 가동시간을 관리하는 위치여부 */
	private String isOperation 		= "";
	/** 1교대(주간조) */
	private String dayRunTime		= "";
	/** 2교대(야간조) */
	private String nightRunTime		= "";
	/** 3교대(새벽조) */
	private String extraRunTime		= "";
	
	public String getEqLocId() {
		return eqLocId;
	}
	public void setEqLocId(String eqLocId) {
		this.eqLocId = eqLocId;
	}
	public String getEqLocNo() {
		return eqLocNo;
	}
	public void setEqLocNo(String eqLocNo) {
		this.eqLocNo = eqLocNo;
	}
	public String getEqLocDesc() {
		return eqLocDesc;
	}
	public void setEqLocDesc(String eqLocDesc) {
		this.eqLocDesc = eqLocDesc;
	}
	public String getIsOperation() {
		return isOperation;
	}
	public void setIsOperation(String isOperation) {
		this.isOperation = isOperation;
	}
	public String getDayRunTime() {
		return dayRunTime;
	}
	public void setDayRunTime(String dayRunTime) {
		this.dayRunTime = dayRunTime;
	}
	public String getNightRunTime() {
		return nightRunTime;
	}
	public void setNightRunTime(String nightRunTime) {
		this.nightRunTime = nightRunTime;
	}
	public String getExtraRunTime() {
		return extraRunTime;
	}
	public void setExtraRunTime(String extraRunTime) {
		this.extraRunTime = extraRunTime;
	}
}
