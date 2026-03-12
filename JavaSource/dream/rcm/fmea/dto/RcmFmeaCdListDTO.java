package dream.rcm.fmea.dto;

import common.bean.BaseDTO;

/**
 * DTO
 * @author  kim21017
 * @version $Id: RcmFmeaCdListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class RcmFmeaCdListDTO extends BaseDTO
{
	/**  */
	private String rcmfmeaCdId 	= "";

	public String getRcmfmeaCdId() {
		return rcmfmeaCdId;
	}
	public void setRcmfmeaCdId(String rcmfmeaCdId) {
		this.rcmfmeaCdId = rcmfmeaCdId;
	}
}