package dream.work.list.dto;

import common.bean.BaseDTO;

/**
 * 작업결과 투입자재 목록 DTO
 * @author  kim21017
 * @version $Id: MaWoResultPartListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaWoResultPartListDTO extends BaseDTO
{
	/** 작업결과 투입자재 id */
	private String woPartId 	= "";

	public String getWoPartId() {
		return woPartId;
	}

	public void setWoPartId(String woPartId) {
		this.woPartId = woPartId;
	}
	
}