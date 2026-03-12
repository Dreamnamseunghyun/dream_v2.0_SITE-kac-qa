package enhance.kac.mngins.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 관리검사 - 상세 DTO
 * @author  kim21017
 * @version $Id: WorkMnginsDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class WorkMnginsDetailDTO extends BaseDTO
{
	/** 요청ID */
	private String mngInsLstId 					= "";
		
	/** 요청ID */
	private String mngStatus 					= "";
	/** 요청ID */
	private String equipId 					= "";
	/** 요청ID */
	private String mngInsStatus 					= "";
	/** 요청ID */
	private String eqLocId 					= "";
	/** 요청ID */
	private String mngInsGrade 					= "";
	/** 요청ID */
	private String deptId 					= "";
	/** 요청ID */
	private String mngDesc 					= "";
	/** 요청ID */
	private String mngStatusDesc 					= "";
	/** 요청ID */
	private String equipDesc 					= "";
	/** 요청ID */
	private String mngInsStatusDesc 					= "";
	/** 요청ID */
	private String eqLocDesc 					= "";
	/** 요청ID */
	private String regulation 					= "";
	/** 요청ID */
	private String mngInsGradeDesc 					= "";
	/** 요청ID */
	private String teamLeader 					= "";
	/** 요청ID */
	private String deptDesc 					= "";
	/** 요청ID */
	private String examiner 					= "";
	/** 요청ID */
	private String mnginsDate 					= "";
	/** 요청ID */
	private String mocdDesc 					= "";
	/** 요청ID */
	private String sucdDesc 					= "";
	/** 요청ID */
	private String recdDesc 					= "";
	/** 요청ID */
	private String remark 					= "";
	/** 요청ID */
	private String writeBy 					= "";
	/** 요청ID */
	private String writeByDesc 					= "";
	/** 요청ID */
	private String updDate 					= "";
	public String getMngInsLstId() {
		return mngInsLstId;
	}
	public void setMngInsLstId(String mngInsLstId) {
		this.mngInsLstId = mngInsLstId;
	}
	public String getMngStatus() {
		return mngStatus;
	}
	public void setMngStatus(String mngStatus) {
		this.mngStatus = mngStatus;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getMngInsStatus() {
		return mngInsStatus;
	}
	public void setMngInsStatus(String mngInsStatus) {
		this.mngInsStatus = mngInsStatus;
	}
	public String getEqLocId() {
		return eqLocId;
	}
	public void setEqLocId(String eqLocId) {
		this.eqLocId = eqLocId;
	}
	public String getMngInsGrade() {
		return mngInsGrade;
	}
	public void setMngInsGrade(String mngInsGrade) {
		this.mngInsGrade = mngInsGrade;
	}
	public String getDeptId() {
		return deptId;
	}
	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	public String getMngDesc() {
		return mngDesc;
	}
	public void setMngDesc(String mngDesc) {
		this.mngDesc = mngDesc;
	}
	public String getMngStatusDesc() {
		return mngStatusDesc;
	}
	public void setMngStatusDesc(String mngStatusDesc) {
		this.mngStatusDesc = mngStatusDesc;
	}
	public String getEquipDesc() {
		return equipDesc;
	}
	public void setEquipDesc(String equipDesc) {
		this.equipDesc = equipDesc;
	}
	public String getMngInsStatusDesc() {
		return mngInsStatusDesc;
	}
	public void setMngInsStatusDesc(String mngInsStatusDesc) {
		this.mngInsStatusDesc = mngInsStatusDesc;
	}
	public String getEqLocDesc() {
		return eqLocDesc;
	}
	public void setEqLocDesc(String eqLocDesc) {
		this.eqLocDesc = eqLocDesc;
	}
	public String getRegulation() {
		return regulation;
	}
	public void setRegulation(String regulation) {
		this.regulation = regulation;
	}
	public String getMngInsGradeDesc() {
		return mngInsGradeDesc;
	}
	public void setMngInsGradeDesc(String mngInsGradeDesc) {
		this.mngInsGradeDesc = mngInsGradeDesc;
	}
	public String getTeamLeader() {
		return teamLeader;
	}
	public void setTeamLeader(String teamLeader) {
		this.teamLeader = teamLeader;
	}
	public String getDeptDesc() {
		return deptDesc;
	}
	public void setDeptDesc(String deptDesc) {
		this.deptDesc = deptDesc;
	}
	public String getExaminer() {
		return examiner;
	}
	public void setExaminer(String examiner) {
		this.examiner = examiner;
	}
	public String getMnginsDate() {
		return mnginsDate;
	}
	public void setMnginsDate(String mnginsDate) {
		this.mnginsDate = CommonUtil.convertDate(mnginsDate);
	}
	public String getSucdDesc() {
		return sucdDesc;
	}
	public void setSucdDesc(String sucdDesc) {
		this.sucdDesc = sucdDesc;
	}
	public String getRecdDesc() {
		return recdDesc;
	}
	public void setRecdDesc(String recdDesc) {
		this.recdDesc = recdDesc;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getWriteByDesc() {
		return writeByDesc;
	}
	public void setWriteByDesc(String writeByDesc) {
		this.writeByDesc = writeByDesc;
	}
	public String getUpdDate() {
		return updDate;
	}
	public void setUpdDate(String updDate) {
		this.updDate = CommonUtil.convertDate(updDate);
	}
	public String getMocdDesc() {
		return mocdDesc;
	}
	public void setMocdDesc(String mocdDesc) {
		this.mocdDesc = mocdDesc;
	}
	public String getWriteBy() {
		return writeBy;
	}
	public void setWriteBy(String writeBy) {
		this.writeBy = writeBy;
	}
	
	
}
