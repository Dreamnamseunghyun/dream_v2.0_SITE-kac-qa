package enhance.kac.rcm.pmtask.dto;

import common.bean.BaseDTO;

/**
 * RCM 예방업무적용 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class RcmPmtaskPointListDTO extends BaseDTO
{
	/** RCM Point Id */
	private String rcmpmtaskPointId			= "";

	public String getRcmpmtaskPointId() {
		return rcmpmtaskPointId;
	}

	public void setRcmpmtaskPointId(String rcmpmtaskPointId) {
		this.rcmpmtaskPointId = rcmpmtaskPointId;
	}
	
}
