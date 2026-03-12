package dream.rcm.fmea.dto;

import common.bean.BaseDTO;

/**
 * 상세  DTO
 * @author  kim21017
 * @version $Id: RcmFmeaCdDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class RcmFmeaCdDetailDTO extends BaseDTO
{
	/**  */
	private String rcmfmeaCdId	= "";
	/**  */
	private String effailDesc = "";
	/**  */
	private String effcd = "";
	/**  */
	private String effailId = "";
	/**  */
	private String cafailDesc = "";
	/**  */
	private String cafcd = "";
	/**  */
	private String cafailId = "";
	/**  */
	private String mofailDesc = "";
	/**  */
	private String mofcd = "";
	/**  */
	private String mofailId = "";
	/**  */
	private String remark = "";
	
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getRcmfmeaCdId() {
		return rcmfmeaCdId;
	}
	public void setRcmfmeaCdId(String rcmfmeaCdId) {
		this.rcmfmeaCdId = rcmfmeaCdId;
	}
	public String getEffailDesc() {
		return effailDesc;
	}
	public void setEffailDesc(String effailDesc) {
		this.effailDesc = effailDesc;
	}
	public String getEffcd() {
		return effcd;
	}
	public void setEffcd(String effcd) {
		this.effcd = effcd;
	}
	public String getEffailId() {
		return effailId;
	}
	public void setEffailId(String effailId) {
		this.effailId = effailId;
	}
	public String getCafailDesc() {
		return cafailDesc;
	}
	public void setCafailDesc(String cafailDesc) {
		this.cafailDesc = cafailDesc;
	}
	public String getCafcd() {
		return cafcd;
	}
	public void setCafcd(String cafcd) {
		this.cafcd = cafcd;
	}
	public String getCafailId() {
		return cafailId;
	}
	public void setCafailId(String cafailId) {
		this.cafailId = cafailId;
	}
	public String getMofailDesc() {
		return mofailDesc;
	}
	public void setMofailDesc(String mofailDesc) {
		this.mofailDesc = mofailDesc;
	}
	public String getMofcd() {
		return mofcd;
	}
	public void setMofcd(String mofcd) {
		this.mofcd = mofcd;
	}
	public String getMofailId() {
		return mofailId;
	}
	public void setMofailId(String mofailId) {
		this.mofailId = mofailId;
	}
}