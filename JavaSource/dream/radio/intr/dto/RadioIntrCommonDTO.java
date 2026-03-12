package dream.radio.intr.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * DTO
 * @author  jung7126
 * @version $Id: RcmFmeaCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class RadioIntrCommonDTO extends BaseDTO
{
	/** 회사*/
	private String compNo								=	"";
	/** 전파혼신관리ID*/
	private String radiointrmngId						=	"";
	
	/** filter-피혼신국id */
	private String filterEquipid						=	"";
	/** filter-피혼신국명 */
	private String filterEquipDesc						=	"";
	/** filter- 전파혼신상태*/
	private String filterRadiointrmngStatus				=	"";
	/** filter- 전파혼신상태명*/
	private String filterRadiointrmngStatusDesc			=	"";
	/** filter- 주파수*/
	private String filterFreq							=	"";
	/** filter-위치id*/
	private String filterEqlocId						=	"";
	/** filter-위치명*/
	private String filterEqlocDesc						=	"";
	/**  filter-혼신발생일자START*/
	private String filterIntrStartDate					=	"";
	/** filter- 혼신발생일자END*/
	private String filterIntrEndDate					=	"";
	/** filter- 조사결과*/
	private String filterInsResult						=	"";
	/**  filter-추진경위*/
	private String filterInsReason						=	"";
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
	public String getFilterEquipid() {
		return filterEquipid;
	}
	public void setFilterEquipid(String filterEquipid) {
		this.filterEquipid = filterEquipid;
	}
	public String getFilterEquipDesc() {
		return filterEquipDesc;
	}
	public void setFilterEquipDesc(String filterEquipDesc) {
		this.filterEquipDesc = filterEquipDesc;
	}
	public String getFilterRadiointrmngStatus() {
		return filterRadiointrmngStatus;
	}
	public void setFilterRadiointrmngStatus(String filterRadiointrmngStatus) {
		this.filterRadiointrmngStatus = filterRadiointrmngStatus;
	}
	public String getFilterRadiointrmngStatusDesc() {
		return filterRadiointrmngStatusDesc;
	}
	public void setFilterRadiointrmngStatusDesc(String filterRadiointrmngStatusDesc) {
		this.filterRadiointrmngStatusDesc = filterRadiointrmngStatusDesc;
	}
	public String getFilterFreq() {
		return filterFreq;
	}
	public void setFilterFreq(String filterFreq) {
		this.filterFreq = filterFreq;
	}
	public String getFilterEqlocId() {
		return filterEqlocId;
	}
	public void setFilterEqlocId(String filterEqlocId) {
		this.filterEqlocId = filterEqlocId;
	}
	public String getFilterEqlocDesc() {
		return filterEqlocDesc;
	}
	public void setFilterEqlocDesc(String filterEqlocDesc) {
		this.filterEqlocDesc = filterEqlocDesc;
	}
	public String getFilterIntrStartDate() {
		return filterIntrStartDate;
	}
	public void setFilterIntrStartDate(String filterIntrStartDate) {
		this.filterIntrStartDate = CommonUtil.convertDate(filterIntrStartDate);
	}
	public String getFilterIntrEndDate() {
		return filterIntrEndDate;
	}
	public void setFilterIntrEndDate(String filterIntrEndDate) {
		this.filterIntrEndDate = CommonUtil.convertDate(filterIntrEndDate);
	}
	public String getFilterInsResult() {
		return filterInsResult;
	}
	public void setFilterInsResult(String filterInsResult) {
		this.filterInsResult = filterInsResult;
	}
	public String getFilterInsReason() {
		return filterInsReason;
	}
	public void setFilterInsReason(String filterInsReason) {
		this.filterInsReason = filterInsReason;
	}
}
