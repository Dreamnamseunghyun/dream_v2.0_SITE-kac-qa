package dream.note.dayrpt.dto;

import common.bean.BaseDTO;

/**
 *  상세 DTO
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 *
 */
public class MaWoDayRptWoListDTO extends BaseDTO
{
	/** ID */
	private String wrkDayRptWoId    = "";
	/** 점검결과ID */
    private String wkor_id          = "";
    
	public String getWrkDayRptWoId() {
		return wrkDayRptWoId;
	}
	public void setWrkDayRptWoId(String wrkDayRptWoId) {
		this.wrkDayRptWoId = wrkDayRptWoId;
	}
	public String getWkor_id() {
		return wkor_id;
	}
	public void setWkor_id(String wkor_id) {
		this.wkor_id = wkor_id;
	}
    
}
