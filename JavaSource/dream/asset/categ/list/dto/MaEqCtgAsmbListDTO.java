package dream.asset.categ.list.dto;

import common.bean.BaseDTO;

/**
 * 설비종류별 작업부위 목록 dto
 * @author  kim21017
 * @version $Id: MaEqCtgAsmbListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaEqCtgAsmbListDTO extends BaseDTO
{
	/** 설비종류별 작업부위 id */
	private String eqCtgAsmbId 	= "";

	public String getEqCtgAsmbId() {
		return eqCtgAsmbId;
	}

	public void setEqCtgAsmbId(String eqCtgAsmbId) {
		this.eqCtgAsmbId = eqCtgAsmbId;
	}
	
	
}