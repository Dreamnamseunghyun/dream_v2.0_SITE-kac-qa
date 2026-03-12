package dream.pers.appreq.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 결제요청내역 상세 DTO
 * @author  kim21017
 * @version $Id: AppReqPrcDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class AppReqPrcDetailDTO extends BaseDTO
{
	/** 결재ID */
    private String apprlistId = "";
    /** 제목 */
    private String title = "";
    /** 요청상태 */
    private String apprStatus = "";
    /** 요청상태명 */
    private String apprStatusDesc = "";
    /** 요청타입 */
    private String apprType = "";
    /** 요청타입명 */
    private String apprTypeDesc = "";
    /** 요청일자 */
    private String apprReqDate = "";
    /** 내용 */
    private String remark = "";
    
	public String getApprlistId() {
		return apprlistId;
	}
	public void setApprlistId(String apprlistId) {
		this.apprlistId = apprlistId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getApprStatus() {
		return apprStatus;
	}
	public void setApprStatus(String apprStatus) {
		this.apprStatus = apprStatus;
	}
	public String getApprStatusDesc() {
		return apprStatusDesc;
	}
	public void setApprStatusDesc(String apprStatusDesc) {
		this.apprStatusDesc = apprStatusDesc;
	}
	public String getApprType() {
		return apprType;
	}
	public void setApprType(String apprType) {
		this.apprType = apprType;
	}
	public String getApprTypeDesc() {
		return apprTypeDesc;
	}
	public void setApprTypeDesc(String apprTypeDesc) {
		this.apprTypeDesc = apprTypeDesc;
	}
	public String getApprReqDate() {
		return apprReqDate;
	}
	public void setApprReqDate(String apprReqDate) {
		this.apprReqDate = CommonUtil.convertDate(apprReqDate);
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
}
