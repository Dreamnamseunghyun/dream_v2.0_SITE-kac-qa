package enhance.ottogi.maeq.mamstr.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 설비기안 상세 dto
 * @author  kim21017
 * @version $Id: MaEqNotesAppDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaEqNotesAppDetailDTO extends BaseDTO
{
	/** 기안품의 id */
	private String eqAppListId		= "";
	/** 품의ID */
	private String eqAppId			= "";
	/** 품의No*/
	private String eqAppNo			= "";
	/** 기안일자 */
	private String reqDate			= "";
	/** 결제일자 */
	private String appDate			= "";
	/** 수신 */
	private String receiver			= "";
	/** 제목 */
	private String title			= "";
	/** 내용 */
	private String contents			= "";
	
	
	public String getEqAppNo() {
		return eqAppNo;
	}
	public void setEqAppNo(String eqAppNo) {
		this.eqAppNo = eqAppNo;
	}
	public String getEqAppListId() {
		return eqAppListId;
	}
	public void setEqAppListId(String eqAppListId) {
		this.eqAppListId = eqAppListId;
	}
	public String getEqAppId() {
		return eqAppId;
	}
	public void setEqAppId(String eqAppId) {
		this.eqAppId = eqAppId;
	}
	public String getReqDate() {
		return reqDate;
	}
	public void setReqDate(String reqDate) {
		this.reqDate = CommonUtil.convertDate(reqDate);
	}
	public String getAppDate() {
		return appDate;
	}
	public void setAppDate(String appDate) {
		this.appDate = CommonUtil.convertDate(appDate);
	}
	public String getReceiver() {
		return receiver;
	}
	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getContents() {
		return contents;
	}
	public void setContents(String contents) {
		this.contents = contents;
	}
	
}