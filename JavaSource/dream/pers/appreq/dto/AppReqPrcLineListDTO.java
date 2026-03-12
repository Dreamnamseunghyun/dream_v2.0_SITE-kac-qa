package dream.pers.appreq.dto;

import common.bean.BaseDTO;

/**
 * 결재요청목록 결재선 목록 DTO
 * @author  kim21017
 * @version $Id: AppReqPrcLineListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class AppReqPrcLineListDTO extends BaseDTO
{
    /** KEY ID */
    private String apprusrId    = "";

	public String getApprusrId() {
		return apprusrId;
	}

	public void setApprusrId(String apprusrId) {
		this.apprusrId = apprusrId;
	}
}