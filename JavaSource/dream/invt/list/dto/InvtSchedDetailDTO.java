package dream.invt.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 일정 상세 dto
 * @author  kim21017
 * @version $Id: InvtSchedDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class InvtSchedDetailDTO extends BaseDTO
{
	/** 비고 */
	private String remark 			= "";
	/** 순서 */
	private String ordNo 			= "";
	/** 진행상태 */
	private String invtschedStatus 	= "";
	/** 진행상태명 */
	private String invtschedStatusDesc 	= "";
	/** 종료일 */
	private String endDate 			= "";
	/** 시작일 */
	private String startDate 		= "";
	/** 절차명 */
	private String description 		= "";
	/** 투자 ID */
	private String invtlistId 		= "";
	/** 추진일정 ID */
	private String invtschedId 		= "";
	/** 회사코드 */
	private String compNo 			= "";
	
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getOrdNo() {
		return ordNo;
	}
	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}
	public String getInvtschedStatus() {
		return invtschedStatus;
	}
	public void setInvtschedStatus(String invtschedStatus) {
		this.invtschedStatus = invtschedStatus;
	}
	public String getInvtschedStatusDesc() {
		return invtschedStatusDesc;
	}
	public void setInvtschedStatusDesc(String invtschedStatusDesc) {
		this.invtschedStatusDesc = invtschedStatusDesc;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = CommonUtil.convertDate(endDate);
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = CommonUtil.convertDate(startDate);
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getInvtlistId() {
		return invtlistId;
	}
	public void setInvtlistId(String invtlistId) {
		this.invtlistId = invtlistId;
	}
	public String getInvtschedId() {
		return invtschedId;
	}
	public void setInvtschedId(String invtschedId) {
		this.invtschedId = invtschedId;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}

}