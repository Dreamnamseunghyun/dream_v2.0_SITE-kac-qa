package dream.req.work.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 *  상세 DTO
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 *
 */
public class ReqWorkDetailDTO extends BaseDTO
{
	/** 작업요청 ID */
	private String woReqId				= "";
	/** 작업요청 No */
	private String woReqNo				= "";
	/** 진행상태 ID */
	private String woReqStatusId		= "";
	/** 진행상태 명 */
	private String woReqStatusDesc		= "";
	/** 요청일자 */
	private String reqDate				= "";
	/** 요청자ID */
	private String reqEmpId				= "";
	/** 요청부서ID */
	private String reqDeptId			= "";
	/** 요청자명 */
	private String reqEmpDesc			= "";
	/** 요청자 전화번호 */
	private String reqPhone				= "";
	/** 요청자 이메일 */
	private String reqEmail				= "";
	/** 위치Id */
	private String reqEqLocId			= "";
	/** 위치명 */
	private String reqEqLocDesc			= "";
	/** 설비Id */
	private String reqEquipId			= "";
	/** 설비명 */
	private String reqEquipDesc			= "";
	/** 요청명 */
	private String reqDesc				= "";
	/** 요청상세내용 */
	private String reqRequest			= "";
	/** 처리부서id */
	private String recDeptId 			= "";
	/** 처리부서명 */
	private String recDeptDesc 			= "";
	/** 작업그룹Id */
	private String recWkCtrId			= "";
	/** 작업그룹명 */
	private String recWkCtrDesc			= "";
	/** 처리부서담당자 id */
	private String recEmpId 			= "";
	/** 처리부서담당자 명 */
	private String recEmpName 			= "";
	/** 우선순위 id */
	private String reqPriorityId 		= "";
	/** 우선순위 명 */
	private String reqPriorityDesc 		= "";
	/** 처리요청일 */
	private String reqComDate	 		= "";
	
	/** 전파혼신보고 -Commonid*/
	private String radiointrmngId		="";
	/** 전파혼신보고 -reqId*/
	private String radiointrreqId		="";
	
	/** 구분자*/
	private String objectType			="";
	
	
	public String getReqPriorityId() {
		return reqPriorityId;
	}
	public void setReqPriorityId(String reqPriorityId) {
		this.reqPriorityId = reqPriorityId;
	}
	public String getReqPriorityDesc() {
		return reqPriorityDesc;
	}
	public void setReqPriorityDesc(String reqPriorityDesc) {
		this.reqPriorityDesc = reqPriorityDesc;
	}
	public String getReqComDate() {
		return reqComDate;
	}
	public void setReqComDate(String reqComDate) {
		this.reqComDate = CommonUtil.convertDate(reqComDate);
	}
	public String getRecDeptId() {
		return recDeptId;
	}
	public void setRecDeptId(String recDeptId) {
		this.recDeptId = recDeptId;
	}
	public String getRecDeptDesc() {
		return recDeptDesc;
	}
	public void setRecDeptDesc(String recDeptDesc) {
		this.recDeptDesc = recDeptDesc;
	}
	public String getRecWkCtrId() {
		return recWkCtrId;
	}
	public void setRecWkCtrId(String recWkCtrId) {
		this.recWkCtrId = recWkCtrId;
	}
	public String getRecWkCtrDesc() {
		return recWkCtrDesc;
	}
	public void setRecWkCtrDesc(String recWkCtrDesc) {
		this.recWkCtrDesc = recWkCtrDesc;
	}
	public String getRecEmpId() {
		return recEmpId;
	}
	public void setRecEmpId(String recEmpId) {
		this.recEmpId = recEmpId;
	}
	public String getRecEmpName() {
		return recEmpName;
	}
	public void setRecEmpName(String recEmpName) {
		this.recEmpName = recEmpName;
	}
	public String getWoReqId() {
		return woReqId;
	}
	public void setWoReqId(String woReqId) {
		this.woReqId = woReqId;
	}
	public String getWoReqNo() {
		return woReqNo;
	}
	public void setWoReqNo(String woReqNo) {
		this.woReqNo = woReqNo;
	}
	public String getWoReqStatusId() {
		return woReqStatusId;
	}
	public void setWoReqStatusId(String woReqStatusId) {
		this.woReqStatusId = woReqStatusId;
	}
	public String getWoReqStatusDesc() {
		return woReqStatusDesc;
	}
	public void setWoReqStatusDesc(String woReqStatusDesc) {
		this.woReqStatusDesc = woReqStatusDesc;
	}
	public String getReqDate() {
		return reqDate;
	}
	public void setReqDate(String reqDate) {
		this.reqDate = CommonUtil.convertDate(reqDate);
	}
	public String getReqEmpId() {
		return reqEmpId;
	}
	public void setReqEmpId(String reqEmpId) {
		this.reqEmpId = reqEmpId;
	}
	public String getReqDeptId() {
		return reqDeptId;
	}
	public void setReqDeptId(String reqDeptId) {
		this.reqDeptId = reqDeptId;
	}
	public String getReqEmpDesc() {
		return reqEmpDesc;
	}
	public void setReqEmpDesc(String reqEmpDesc) {
		this.reqEmpDesc = reqEmpDesc;
	}
	public String getReqPhone() {
		return reqPhone;
	}
	public void setReqPhone(String reqPhone) {
		this.reqPhone = reqPhone;
	}
	public String getReqEmail() {
		return reqEmail;
	}
	public void setReqEmail(String reqEmail) {
		this.reqEmail = reqEmail;
	}
	public String getReqEqLocId() {
		return reqEqLocId;
	}
	public void setReqEqLocId(String reqEqLocId) {
		this.reqEqLocId = reqEqLocId;
	}
	public String getReqEqLocDesc() {
		return reqEqLocDesc;
	}
	public void setReqEqLocDesc(String reqEqLocDesc) {
		this.reqEqLocDesc = reqEqLocDesc;
	}
	public String getReqEquipId() {
		return reqEquipId;
	}
	public void setReqEquipId(String reqEquipId) {
		this.reqEquipId = reqEquipId;
	}
	public String getReqEquipDesc() {
		return reqEquipDesc;
	}
	public void setReqEquipDesc(String reqEquipDesc) {
		this.reqEquipDesc = reqEquipDesc;
	}
	public String getReqDesc() {
		return reqDesc;
	}
	public void setReqDesc(String reqDesc) {
		this.reqDesc = reqDesc;
	}
	public String getReqRequest() {
		return reqRequest;
	}
	public void setReqRequest(String reqRequest) {
		this.reqRequest = reqRequest;
	}
	public String getRadiointrmngId() {
		return radiointrmngId;
	}
	public void setRadiointrmngId(String radiointrmngId) {
		this.radiointrmngId = radiointrmngId;
	}
	public String getRadiointrreqId() {
		return radiointrreqId;
	}
	public void setRadiointrreqId(String radiointrreqId) {
		this.radiointrreqId = radiointrreqId;
	}
	public String getObjectType() {
		return objectType;
	}
	public void setObjectType(String objectType) {
		this.objectType = objectType;
	}

}
