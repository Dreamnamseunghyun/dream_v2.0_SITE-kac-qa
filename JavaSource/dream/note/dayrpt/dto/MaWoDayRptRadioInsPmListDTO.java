package dream.note.dayrpt.dto;

import common.bean.BaseDTO;

/**
 *  상세 DTO
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 *
 */
public class MaWoDayRptRadioInsPmListDTO extends BaseDTO
{
	/** ID */
	private String wrkDayRptPmId    = "";
	/** 점검결과ID */
    private String pminsId          = "";
    /** 점검 작업형태 */
    private String pmType           = "";
    
    /** MultiSelect ID */
	private String multiSchedKey 	= "";
	/** MultiSelect DESC */
	private String multiSchedDesc 	= "";
	
	
	public String getMultiSchedKey() {
		return multiSchedKey;
	}
	public void setMultiSchedKey(String multiSchedKey) {
		this.multiSchedKey = multiSchedKey;
	}
	public String getMultiSchedDesc() {
		return multiSchedDesc;
	}
	public void setMultiSchedDesc(String multiSchedDesc) {
		this.multiSchedDesc = multiSchedDesc;
	}
	public String getWrkDayRptPmId() {
		return wrkDayRptPmId;
	}
	public void setWrkDayRptPmId(String wrkDayRptPmId) {
		this.wrkDayRptPmId = wrkDayRptPmId;
	}
	public String getPminsId() {
		return pminsId;
	}
	public void setPminsId(String pminsId) {
		this.pminsId = pminsId;
	}
	public String getPmType() {
		return pmType;
	}
	public void setPmType(String pmType) {
		this.pmType = pmType;
	}
}
