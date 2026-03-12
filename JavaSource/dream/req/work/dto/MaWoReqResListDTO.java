package dream.req.work.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 처리사항 DTO
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * 
 */
public class MaWoReqResListDTO extends BaseDTO
{
    /** 처리사항 ID */
    private String woReqResId       = 	"";

    /** Event ADD 파라미터*/
    private String eventWoreqId		=	"";
    private String eventDate		=	"";
    private String eventRemark		=	"";
	public String getWoReqResId() {
		return woReqResId;
	}

	public void setWoReqResId(String woReqResId) {
		this.woReqResId = woReqResId;
	}

	public String getEventDate() {
		return eventDate;
	}

	public void setEventDate(String eventDate) {
		this.eventDate = CommonUtil.convertDate(eventDate);
	}

	public String getEventRemark() {
		return eventRemark;
	}

	public void setEventRemark(String eventRemark) {
		this.eventRemark = eventRemark;
	}

	public String getEventWoreqId() {
		return eventWoreqId;
	}

	public void setEventWoreqId(String eventWoreqId) {
		this.eventWoreqId = eventWoreqId;
	}
}
