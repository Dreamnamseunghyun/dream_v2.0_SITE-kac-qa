package dream.asset.loc.time.dto;

import common.bean.BaseDTO;

/**
 * 가동시간설정 공통
 * @author  kim21017
 * @version $Id: MaLineTimeCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaLineTimeCommonDTO extends BaseDTO
{
	/** 위치분류ID */
	private String eqLocId 					= "";
	/** 필터 위치 */
	private String filterEqLocNo 			= "";
	/** 필터 위치명 */
	private String filterEqLocDesc 			= "";
	
	public String getEqLocId() {
		return eqLocId;
	}
	public void setEqLocId(String eqLocId) {
		this.eqLocId = eqLocId;
	}
	public String getFilterEqLocNo() {
		return filterEqLocNo;
	}
	public void setFilterEqLocNo(String filterEqLocNo) {
		this.filterEqLocNo = filterEqLocNo;
	}
	public String getFilterEqLocDesc() {
		return filterEqLocDesc;
	}
	public void setFilterEqLocDesc(String filterEqLocDesc) {
		this.filterEqLocDesc = filterEqLocDesc;
	}
}
