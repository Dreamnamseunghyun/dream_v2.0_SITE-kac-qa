package dream.pers.appreq.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 결제요청내역 공통 DTO
 * @author  kim21017
 * @version $Id: AppReqPrcCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class AppReqPrcCommonDTO extends BaseDTO
{
    /** APPR LIST ID */
    private String apprlistId   			= "";
    /** Filter Title  */
    private String title        			= "";
	/** 요청 시작일자 */
	private String filterStartDate 			= "";
	/** 요청 종료일자 */
	private String filterEndDate			= "";
	/** 필터 요청타입 */
	private String filterApprType			= "";
	/** 필터 요청타입명 */
	private String filterApprTypeDesc		= "";
	/** 필터 요청상태 */
	private String filterApprStatus			= "";
	/** 필터 요청상태명  */
	private String filterApprStatusDesc		= "";
	/** 필터 요청자 */
	private String filterApprReqBy			= "";
	/** 필터 요청자명  */
	private String filterApprReqByDesc		= "";
	/** 필터 내용 */
	private String remark					= "";
	/** 필터 결재번호  */
	private String filterApprNo				= "";
	/** 필터 결재번호  */
	private String filterDeptId				= "";
	/** 필터 결재번호  */
	private String filterDeptDesc			= "";
	/** 필터 결재번호  */
	private String filterEqLocId			= "";
	/** 필터 결재번호  */
	private String filterEqLocDesc			= "";
    /** 필터 결재요청번호 */
    private String filterAppReqNo           = "";
	
	public String getFilterDeptId() {
		return filterDeptId;
	}
	public void setFilterDeptId(String filterDeptId) {
		this.filterDeptId = filterDeptId;
	}
	public String getFilterDeptDesc() {
		return filterDeptDesc;
	}
	public void setFilterDeptDesc(String filterDeptDesc) {
		this.filterDeptDesc = filterDeptDesc;
	}
	public String getFilterEqLocId() {
		return filterEqLocId;
	}
	public void setFilterEqLocId(String filterEqLocId) {
		this.filterEqLocId = filterEqLocId;
	}
	public String getFilterEqLocDesc() {
		return filterEqLocDesc;
	}
	public void setFilterEqLocDesc(String filterEqLocDesc) {
		this.filterEqLocDesc = filterEqLocDesc;
	}
	public String getFilterApprNo() {
		return filterApprNo;
	}
	public void setFilterApprNo(String filterApprNo) {
		this.filterApprNo = filterApprNo;
	}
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
	public String getFilterStartDate() {
		return filterStartDate;
	}
	public void setFilterStartDate(String filterStartDate) {
		this.filterStartDate = CommonUtil.convertDate(filterStartDate);
	}
	public String getFilterEndDate() {
		return filterEndDate;
	}
	public void setFilterEndDate(String filterEndDate) {
		this.filterEndDate = CommonUtil.convertDate(filterEndDate);
	}
	public String getFilterApprType() {
		return filterApprType;
	}
	public void setFilterApprType(String filterApprType) {
		this.filterApprType = filterApprType;
	}
	public String getFilterApprTypeDesc() {
		return filterApprTypeDesc;
	}
	public void setFilterApprTypeDesc(String filterApprTypeDesc) {
		this.filterApprTypeDesc = filterApprTypeDesc;
	}
	public String getFilterApprStatus() {
		return filterApprStatus;
	}
	public void setFilterApprStatus(String filterApprStatus) {
		this.filterApprStatus = filterApprStatus;
	}
	public String getFilterApprStatusDesc() {
		return filterApprStatusDesc;
	}
	public void setFilterApprStatusDesc(String filterApprStatusDesc) {
		this.filterApprStatusDesc = filterApprStatusDesc;
	}
	public String getFilterApprReqBy() {
		return filterApprReqBy;
	}
	public void setFilterApprReqBy(String filterApprReqBy) {
		this.filterApprReqBy = filterApprReqBy;
	}
	public String getFilterApprReqByDesc() {
		return filterApprReqByDesc;
	}
	public void setFilterApprReqByDesc(String filterApprReqByDesc) {
		this.filterApprReqByDesc = filterApprReqByDesc;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}

    public String getFilterAppReqNo() {

        return filterAppReqNo;
    }

    public void setFilterAppReqNo(String filterAppReqNo) {

        this.filterAppReqNo = filterAppReqNo;
    }
}
