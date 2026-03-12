package dream.radio.intr.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 상세 DTO
 * @author  kim21017
 * @version $Id: RcmFmeaDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class RadioIntrDetailDTO extends BaseDTO
{
	/** 회사*/
	private String compNo					="";
	/** 전파혼신관리Id*/
	private String radiointrmngId			="";
	/** 전파혼신관리상탱*/
	private String radiointrmngStatus		="";
	/** 전파혼신관리상태명*/
	private String radiointrmngStatusDesc	="";
	/** 피혼신국설비*/
	private String equipId					="";
	/** 피혼신설비명*/
	private String equipDesc				="";
	/** 위치Id*/
	private String eqlocId					="";
	/** 위치명*/
	private String eqlocDesc				="";
	/** 주파수*/
	private String freq						="";
	/** 혼신발생일시*/
	private String intrDate					="";
	/** 측정장비*/
	private String insGear					="";
	/** 조사위치*/
	private String insLoc					="";
	/** 점검일자*/
	private String insDate					="";
	/** 점검기관*/
	private String insInsti					="";
	/** 조사결과*/
	private String insResult				="";
	/** 추진경위*/
	private String insReason				="";
	/** 비고*/
	private String remark					="";
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getRadiointrmngId() {
		return radiointrmngId;
	}
	public void setRadiointrmngId(String radiointrmngId) {
		this.radiointrmngId = radiointrmngId;
	}
	public String getRadiointrmngStatus() {
		return radiointrmngStatus;
	}
	public void setRadiointrmngStatus(String radiointrmngStatus) {
		this.radiointrmngStatus = radiointrmngStatus;
	}
	public String getRadiointrmngStatusDesc() {
		return radiointrmngStatusDesc;
	}
	public void setRadiointrmngStatusDesc(String radiointrmngStatusDesc) {
		this.radiointrmngStatusDesc = radiointrmngStatusDesc;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getEquipDesc() {
		return equipDesc;
	}
	public void setEquipDesc(String equipDesc) {
		this.equipDesc = equipDesc;
	}
	public String getEqlocId() {
		return eqlocId;
	}
	public void setEqlocId(String eqlocId) {
		this.eqlocId = eqlocId;
	}
	public String getEqlocDesc() {
		return eqlocDesc;
	}
	public void setEqlocDesc(String eqlocDesc) {
		this.eqlocDesc = eqlocDesc;
	}
	public String getFreq() {
		return freq;
	}
	public void setFreq(String freq) {
		this.freq = freq;
	}
	public String getIntrDate() {
		return intrDate;
	}
	public void setIntrDate(String intrDate) {
		this.intrDate = CommonUtil.convertDate(intrDate);
	}
	public String getInsGear() {
		return insGear;
	}
	public void setInsGear(String insGear) {
		this.insGear = insGear;
	}
	public String getInsLoc() {
		return insLoc;
	}
	public void setInsLoc(String insLoc) {
		this.insLoc = insLoc;
	}
	public String getInsDate() {
		return insDate;
	}
	public void setInsDate(String insDate) {
		this.insDate = CommonUtil.convertDate(insDate);
	}
	public String getInsInsti() {
		return insInsti;
	}
	public void setInsInsti(String insInsti) {
		this.insInsti = insInsti;
	}
	public String getInsResult() {
		return insResult;
	}
	public void setInsResult(String insResult) {
		this.insResult = insResult;
	}
	public String getInsReason() {
		return insReason;
	}
	public void setInsReason(String insReason) {
		this.insReason = insReason;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
}