package dream.req.work.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 공통 DTO
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 *
 */
public class ReqWorkCommonDTO extends BaseDTO
{
	/** 요청일자 From */
	private String filterReqStartDate     = "";
	/** 요청일자 To */
	private String filterReqEndDate       = "";
	/** 진행상태 ID */
	private String filterWoReqStatusId    = "";
	/** 진행상태 명 */
	private String filterWoReqStatusDesc  = "";
	/** 제목 */
	private String filterWoReqDesc        = "";
	/** 요청내용 */
	private String filterRequest          = "";
	/** 설비 ID */
	private String filterEquipId          = "";
	/** 설비 명 */
	private String filterEquipDesc        = "";
	/** 설비위치 ID */
	private String filterEqLocId          = "";
	/** 설비위치 명 */
	private String filterEqLocDesc        = "";
	/** 요청자 ID */
	private String filterReqEmpId         = "";
	/** 요청자 명 */
	private String filterReqEmpDesc       = "";
	/** 요청부서 ID */
	private String filterReqDeptId        = "";
	/** 요청부서 명 */
	private String filterReqDeptDesc      = "";

	private String wkorId				  = "";
	
	private String woReqResId			  = "";
	/** 작업요청 ID */
	private String woReqId				  = "";
	/** 우선순위 ID */
	private String filterReqPriorityId    = "";
	/** 우선순위 명 */
	private String filterReqPriorityDesc  = "";
	
	public String getFilterReqPriorityId() {
		return filterReqPriorityId;
	}
	public void setFilterReqPriorityId(String filterReqPriorityId) {
		this.filterReqPriorityId = filterReqPriorityId;
	}
	public String getFilterReqPriorityDesc() {
		return filterReqPriorityDesc;
	}
	public void setFilterReqPriorityDesc(String filterReqPriorityDesc) {
		this.filterReqPriorityDesc = filterReqPriorityDesc;
	}
	public String getFilterReqStartDate() {
		return filterReqStartDate;
	}
	public void setFilterReqStartDate(String filterReqStartDate) {
		this.filterReqStartDate = filterReqStartDate;
	}
	public String getFilterReqEndDate() {
		return filterReqEndDate;
	}
	public void setFilterReqEndDate(String filterReqEndDate) {
		this.filterReqEndDate = filterReqEndDate;
	}
	public String getFilterWoReqStatusId() {
		return filterWoReqStatusId;
	}
	public void setFilterWoReqStatusId(String filterWoReqStatusId) {
		this.filterWoReqStatusId = filterWoReqStatusId;
	}
	public String getFilterWoReqStatusDesc() {
		return filterWoReqStatusDesc;
	}
	public void setFilterWoReqStatusDesc(String filterWoReqStatusDesc) {
		this.filterWoReqStatusDesc = filterWoReqStatusDesc;
	}
	public String getFilterWoReqDesc() {
		return filterWoReqDesc;
	}
	public void setFilterWoReqDesc(String filterWoReqDesc) {
		this.filterWoReqDesc = filterWoReqDesc;
	}
	public String getFilterRequest() {
		return filterRequest;
	}
	public void setFilterRequest(String filterRequest) {
		this.filterRequest = filterRequest;
	}
	public String getFilterEquipId() {
		return filterEquipId;
	}
	public void setFilterEquipId(String filterEquipId) {
		this.filterEquipId = filterEquipId;
	}
	public String getFilterEquipDesc() {
		return filterEquipDesc;
	}
	public void setFilterEquipDesc(String filterEquipDesc) {
		this.filterEquipDesc = filterEquipDesc;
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
	public String getFilterReqEmpId() {
		return filterReqEmpId;
	}
	public void setFilterReqEmpId(String filterReqEmpId) {
		this.filterReqEmpId = filterReqEmpId;
	}
	public String getFilterReqEmpDesc() {
		return filterReqEmpDesc;
	}
	public void setFilterReqEmpDesc(String filterReqEmpDesc) {
		this.filterReqEmpDesc = filterReqEmpDesc;
	}
	public String getFilterReqDeptId() {
		return filterReqDeptId;
	}
	public void setFilterReqDeptId(String filterReqDeptId) {
		this.filterReqDeptId = filterReqDeptId;
	}
	public String getFilterReqDeptDesc() {
		return filterReqDeptDesc;
	}
	public void setFilterReqDeptDesc(String filterReqDeptDesc) {
		this.filterReqDeptDesc = filterReqDeptDesc;
	}
	public String getWkorId() {
		return wkorId;
	}
	public void setWkorId(String wkorId) {
		this.wkorId = wkorId;
	}
	public String getWoReqResId() {
		return woReqResId;
	}
	public void setWoReqResId(String woReqResId) {
		this.woReqResId = woReqResId;
	}
	public String getWoReqId() {
		return woReqId;
	}
	public void setWoReqId(String woReqId) {
		this.woReqId = woReqId;
	}
	
	
	
	

}
