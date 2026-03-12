package dream.part.iss.emg.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 긴급출고 - 상세 DTO
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 *
 */
public class MaPtIssEmgDetailDTO extends BaseDTO
{
	/** 회사코드 */
	private String compNo = "";
	/** 긴급출고ID */
	private String ptemgisslistId = "";
	/** 긴급출고완료상태[미출고,출고완료] */
	private String ptemgissStatus = "";
	/** 긴급출고완료상태명  */
	private String ptemgissStatusDesc	= "";
	
	/** 출고구분[COST->WOISS로 변경] */
	private String ptissType = "";
	
	private String ptissTypeDesc = "";
	/** 작업연결상태[W:연결대기,C:연결완료] */
	private String ptemgTaskStatus = "";
	
	private String ptemgTaskStatusDesc	="";
	/** 작업자재ID */
	private String wopartId = "";
	/** 작업ID */
	private String wkorId = "";
	/** 출고창고 */
	private String wcodeId = "";
	/**  */
	private String wname = "";
	/** 긴급출고일자 */
	private String issueDate = "";
	/** 긴급출고부서 */
	private String issueDept = "";
	
	private String issueDeptDesc = "";
	/** 긴급출고자 */
	private String issueBy = "";
	
	private String issueByName = "";
	/** 수령자 */
	private String recBy = "";
	
	private String recByName = "";
	/** 출고품목 */
	private String partId = "";
	/** 자재상태 */
	private String partGrade = "";
	
	private String partGradeDesc = "";
	/** 출고수량 */
	private String issueQty = "";
	/** 비고 */
	private String remark = "";
	
	private String partNo	= "";
	
	private String partDesc	= "";
	
	private String woDesc	= "";
	
	
	public String getWoDesc() {
		return woDesc;
	}
	public void setWoDesc(String woDesc) {
		this.woDesc = woDesc;
	}
	public String getPartNo() {
		return partNo;
	}
	public void setPartNo(String partNo) {
		this.partNo = partNo;
	}
	public String getPartDesc() {
		return partDesc;
	}
	public void setPartDesc(String partDesc) {
		this.partDesc = partDesc;
	}
	public String getWname() {
		return wname;
	}
	public void setWname(String wname) {
		this.wname = wname;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getPtemgisslistId() {
		return ptemgisslistId;
	}
	public void setPtemgisslistId(String ptemgisslistId) {
		this.ptemgisslistId = ptemgisslistId;
	}
	public String getPtemgissStatus() {
		return ptemgissStatus;
	}
	public void setPtemgissStatus(String ptemgissStatus) {
		this.ptemgissStatus = ptemgissStatus;
	}
	public String getPtemgissStatusDesc() {
		return ptemgissStatusDesc;
	}
	public void setPtemgissStatusDesc(String ptemgissStatusDesc) {
		this.ptemgissStatusDesc = ptemgissStatusDesc;
	}
	public String getPtissType() {
		return ptissType;
	}
	public void setPtissType(String ptissType) {
		this.ptissType = ptissType;
	}
	public String getPtissTypeDesc() {
		return ptissTypeDesc;
	}
	public void setPtissTypeDesc(String ptissTypeDesc) {
		this.ptissTypeDesc = ptissTypeDesc;
	}
	public String getPtemgTaskStatus() {
		return ptemgTaskStatus;
	}
	public void setPtemgTaskStatus(String ptemgTaskStatus) {
		this.ptemgTaskStatus = ptemgTaskStatus;
	}
	public String getPtemgTaskStatusDesc() {
		return ptemgTaskStatusDesc;
	}
	public void setPtemgTaskStatusDesc(String ptemgTaskStatusDesc) {
		this.ptemgTaskStatusDesc = ptemgTaskStatusDesc;
	}
	public String getWopartId() {
		return wopartId;
	}
	public void setWopartId(String wopartId) {
		this.wopartId = wopartId;
	}
	public String getWkorId() {
		return wkorId;
	}
	public void setWkorId(String wkorId) {
		this.wkorId = wkorId;
	}
	public String getWcodeId() {
		return wcodeId;
	}
	public void setWcodeId(String wcodeId) {
		this.wcodeId = wcodeId;
	}
	public String getIssueDate() {
		return issueDate;
	}
	public void setIssueDate(String issueDate) {
		this.issueDate = CommonUtil.convertDate(issueDate);
	}
	public String getIssueDept() {
		return issueDept;
	}
	public void setIssueDept(String issueDept) {
		this.issueDept = issueDept;
	}
	public String getIssueDeptDesc() {
		return issueDeptDesc;
	}
	public void setIssueDeptDesc(String issueDeptDesc) {
		this.issueDeptDesc = issueDeptDesc;
	}
	public String getIssueBy() {
		return issueBy;
	}
	public void setIssueBy(String issueBy) {
		this.issueBy = issueBy;
	}
	public String getIssueByName() {
		return issueByName;
	}
	public void setIssueByName(String issueByName) {
		this.issueByName = issueByName;
	}
	public String getRecBy() {
		return recBy;
	}
	public void setRecBy(String recBy) {
		this.recBy = recBy;
	}
	public String getRecByName() {
		return recByName;
	}
	public void setRecByName(String recByName) {
		this.recByName = recByName;
	}
	public String getPartId() {
		return partId;
	}
	public void setPartId(String partId) {
		this.partId = partId;
	}
	public String getPartGrade() {
		return partGrade;
	}
	public void setPartGrade(String partGrade) {
		this.partGrade = partGrade;
	}
	public String getPartGradeDesc() {
		return partGradeDesc;
	}
	public void setPartGradeDesc(String partGradeDesc) {
		this.partGradeDesc = partGradeDesc;
	}
	public String getIssueQty() {
		return issueQty;
	}
	public void setIssueQty(String issueQty) {
		this.issueQty = issueQty;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	
}
