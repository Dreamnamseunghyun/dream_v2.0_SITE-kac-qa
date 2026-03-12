package dream.work.pm.std.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 표준항목 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class MaStdPointHdrDetailDTO extends BaseDTO
{
	/** 표준항목Id */
	private String stWrkId						= "";
	/** 표준항목No */
	private String stWrkNo						= "";
	/** 표준명 */
	private String stWrkDesc					= "";
	/** 설비종류Id */
	private String eqCtgId						= "";
	/** 설비종류명 */
	private String eqCtgDesc					= "";
	/** 작성자Id */
	private String regBy						= "";
	/** 작성자명 */
	private String regName						= "";
	/** 비고 */
	private String remark						= "";
	
	/** 최종수정자Id */
	private String updBy						= "";
	/** 최종수정자명 */
	private String updName						= "";
	/** 작업분류 */
	private String workKind						= "";
	/** 작업분류명  */
	private String workKindDesc					= "";
	/** 개정이력 id */
	private String revisionhistId 		= "";
	/** 개정 상태 */
	private String revisionStatusId 	= "";
	/** 마지막 버전 여부 */
	private String isLastVersion 		= "";
	/** 유지보수교범 제목 */
	private String manualTitle			= "";
	/** 유지보수교범 발간일자 */
	private String manualInitDate		= "";
	/** 시설ID */
	private String equipId		= "";
	
	public String getManualTitle() {
		return manualTitle;
	}
	public void setManualTitle(String manualTitle) {
		this.manualTitle = manualTitle;
	}
	public String getManualInitDate() {
		return manualInitDate;
	}
	public void setManualInitDate(String manualInitDate) {
		this.manualInitDate = CommonUtil.convertDate(manualInitDate);
	}
	public String getWorkKindDesc() {
		return workKindDesc;
	}
	public void setWorkKindDesc(String workKindDesc) {
		this.workKindDesc = workKindDesc;
	}
	public String getWorkKind() {
		return workKind;
	}
	public void setWorkKind(String workKind) {
		this.workKind = workKind;
	}
	
	public String getRevisionhistId() {
		return revisionhistId;
	}
	public void setRevisionhistId(String revisionhistId) {
		this.revisionhistId = revisionhistId;
	}
	public String getRevisionStatusId() {
		return revisionStatusId;
	}
	public void setRevisionStatusId(String revisionStatusId) {
		this.revisionStatusId = revisionStatusId;
	}
	public String getIsLastVersion() {
		return isLastVersion;
	}
	public void setIsLastVersion(String isLastVersion) {
		this.isLastVersion = isLastVersion;
	}
	public String getUpdBy() {
		return updBy;
	}
	public void setUpdBy(String updBy) {
		this.updBy = updBy;
	}
	public String getUpdName() {
		return updName;
	}
	public void setUpdName(String updName) {
		this.updName = updName;
	}
	public String getStWrkId() {
		return stWrkId;
	}
	public void setStWrkId(String stWrkId) {
		this.stWrkId = stWrkId;
	}
	public String getStWrkNo() {
		return stWrkNo;
	}
	public void setStWrkNo(String stWrkNo) {
		this.stWrkNo = stWrkNo;
	}
	public String getStWrkDesc() {
		return stWrkDesc;
	}
	public void setStWrkDesc(String stWrkDesc) {
		this.stWrkDesc = stWrkDesc;
	}
	public String getEqCtgId() {
		return eqCtgId;
	}
	public void setEqCtgId(String eqCtgId) {
		this.eqCtgId = eqCtgId;
	}
	public String getEqCtgDesc() {
		return eqCtgDesc;
	}
	public void setEqCtgDesc(String eqCtgDesc) {
		this.eqCtgDesc = eqCtgDesc;
	}
	public String getRegBy() {
		return regBy;
	}
	public void setRegBy(String regBy) {
		this.regBy = regBy;
	}
	public String getRegName() {
		return regName;
	}
	public void setRegName(String regName) {
		this.regName = regName;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
}
