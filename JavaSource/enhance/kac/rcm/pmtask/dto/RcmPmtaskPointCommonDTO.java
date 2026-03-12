package enhance.kac.rcm.pmtask.dto;

import common.bean.BaseDTO;

/**
 * 표준항목 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class RcmPmtaskPointCommonDTO extends BaseDTO
{
	/** 표준항목Id */
	private String rcmpmtaskId				= "";

	public String getRcmpmtaskId() {
		return rcmpmtaskId;
	}
	public void setRcmpmtaskId(String rcmpmtaskId) {
		this.rcmpmtaskId = rcmpmtaskId;
	}

}
