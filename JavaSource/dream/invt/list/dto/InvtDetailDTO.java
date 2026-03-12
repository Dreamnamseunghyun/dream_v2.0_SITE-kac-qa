package dream.invt.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 상세 DTO
 * @author  kim21017
 * @version $Id: RcmFmeaDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class InvtDetailDTO extends BaseDTO
{
	/** 비고[주의사항] */
	private String remark = "";
	/** 실제완료일자 */
	private String endDate = "";
	/** 완료시기 */
	private String planEdate = "";
	/** 투자시기 */
	private String planSdate = "";
	/** 예상금액 */
	private String planAmt = "";
	/** 투자금액 */
	private String invtAmt	= "";
	/** 담당자 */
	private String empId = "";
	
	private String empDesc	= "";
	/** 부서 */
	private String deptId = "";
	
	private String deptDesc	= "";
	/** 설비ID */
	private String equipId = "";
	
	private String equipDesc	= "";
	/** 투자분류정보 */
	private String invtCateg = "";
	
	private String invtCategDesc	= "";
	/** 기능코드ID */
	private String eqctgId = "";
	
	private String eqctgDesc	= "";
	/** 위치분류ID */
	private String eqlocId = "";
	
	private String eqlocDesc	= "";
	/** 구매절차 종류ID */
	private String invtprctpId = "";
	/** 설비투자 상태 */
	private String invtlistStatus = "";
	
	private String invtlistStatusDesc	= "";
	/** 설비투자 명 */
	private String description = "";
	/** 설비투자 리스트 코드 */
	private String invtlistNo = "";
	/** 설비투자 리스트 id */
	private String invtlistId = "";
	/** 회사코드 */
	private String compNo = "";
	/** 진행단계 */
	private String invtphaseStatusDesc	= "";
	/** 구매절차명 */
	private String invtDesc	= "";
	/** 상태 */
	private String invtStatusDesc 	= "";

	private String eqLocDesc		= "";
	/** 투자분류Id */
	private String invtTypeId 		= "";
	/** 투자분류명 */
	private String invtTypeDesc 	= "";
	
	/** 사업금액(계약금액) */
	private String businessAmount = "";
	/** 예정가격 */
	private String plannedPrice = "";
	/** 협정여부 */
	private String agreementType = "";
	
	private String agreementTypeDesc = "";
	/** 연락처 */
	private String contactNum = "";
	/** 총부기금액 */
	private String totBookamount = "";
	/** 년도집행금액 */
	private String yearAmount = "";
	/** 집행잔액 */
	private String execBalance = "";
	/** 기타 */
	private String etc = "";
	/** 관급자재대 */
	private String monetaryBase = "";
	/** 도급액 */
	private String contAmount = "";
	/** 단위 */
	private String uomType = "";
	/** 단위 */
	private String uomTypeDesc = "";
	/** 수량 */
	private String qty = "";
	/** 용도 */
	private String usage = "";
	/** 주요규격 */
	private String mainSpec = "";
	/** 품명 */
	private String eqdesc = "";
	/** 세부품명번호 */
	private String eqdescDetail = "";
	/** 공종 */
	private String coworkType = "";
	
	private String coworkTypeDesc = "";
	/** 업무유형(용역) */
	private String contworkType = "";
	
	private String contworkTypeDesc = "";
	/** 계약방법 */
	private String contType = "";
	
	private String contTypeDesc = "";
	/** 공사지역 */
	private String isKacloc = "";
	/** 공항개발사업대상여부 */
	private String isAirportdev = "";
	/** 사업내용 */
	private String businessInfo = "";
	/** 사업개요 */
	private String businessOverview = "";
	/** 조달방식 */
	private String delMethod = "";
	/** 조달방식 */
	private String delMethodDesc = "";
	/** 발주년월 */
	private String orderYearmon = "";
	/** 사업분야 */
	private String businessType = "";
	/** 사업분야명 */
	private String businessTypeDesc	= "";
	/** 생성자 */
	private String creBy	= "";
	/** 계약자회사명 */
	private String contCompname		= "";
	/** 계약자주소 */
	private String contAddr			= "";
	/** 계약자대표자명 */
	private String contCeoname		= "";
	/** 계약자대표인휴대폰번호 */
	private String contCeophone		= "";
	/** 계약자현장대리인 */
	private String contFa			= "";
	/** 계약자대리인휴대폰번호 */
	private String contFaphone		= "";
	
	/** 사업기간(종료) */
	private String orderEndYearmon  = "";
	/** 추진일정 기록항목 */
	private String businessContent  = "";
	
	public String getContCompname() {
		return contCompname;
	}
	public void setContCompname(String contCompname) {
		this.contCompname = contCompname;
	}
	public String getContAddr() {
		return contAddr;
	}
	public void setContAddr(String contAddr) {
		this.contAddr = contAddr;
	}
	public String getContCeoname() {
		return contCeoname;
	}
	public void setContCeoname(String contCeoname) {
		this.contCeoname = contCeoname;
	}
	public String getContCeophone() {
		return contCeophone;
	}
	public void setContCeophone(String contCeophone) {
		this.contCeophone = contCeophone;
	}
	public String getContFa() {
		return contFa;
	}
	public void setContFa(String contFa) {
		this.contFa = contFa;
	}
	public String getContFaphone() {
		return contFaphone;
	}
	public void setContFaphone(String contFaphone) {
		this.contFaphone = contFaphone;
	}
	public String getCreBy() {
		return creBy;
	}
	public void setCreBy(String creBy) {
		this.creBy = creBy;
	}
	public String getDelMethodDesc() {
		return delMethodDesc;
	}
	public void setDelMethodDesc(String delMethodDesc) {
		this.delMethodDesc = delMethodDesc;
	}
	public String getCoworkTypeDesc() {
		return coworkTypeDesc;
	}
	public void setCoworkTypeDesc(String coworkTypeDesc) {
		this.coworkTypeDesc = coworkTypeDesc;
	}
	public String getContworkTypeDesc() {
		return contworkTypeDesc;
	}
	public void setContworkTypeDesc(String contworkTypeDesc) {
		this.contworkTypeDesc = contworkTypeDesc;
	}
	public String getContTypeDesc() {
		return contTypeDesc;
	}
	public void setContTypeDesc(String contTypeDesc) {
		this.contTypeDesc = contTypeDesc;
	}
	public String getBusinessTypeDesc() {
		return businessTypeDesc;
	}
	public void setBusinessTypeDesc(String businessTypeDesc) {
		this.businessTypeDesc = businessTypeDesc;
	}
	public String getBusinessAmount() {
		return businessAmount;
	}
	public void setBusinessAmount(String businessAmount) {
		this.businessAmount = CommonUtil.convertMoney(businessAmount);
	}
	public String getPlannedPrice() {
		return plannedPrice;
	}
	public void setPlannedPrice(String plannedPrice) {
		this.plannedPrice = CommonUtil.convertMoney(plannedPrice);
	}
	public String getContactNum() {
		return contactNum;
	}
	public void setContactNum(String contactNum) {
		this.contactNum = contactNum;
	}
	public String getTotBookamount() {
		return totBookamount;
	}
	public void setTotBookamount(String totBookamount) {
		this.totBookamount = CommonUtil.convertMoney(totBookamount);
	}
	public String getYearAmount() {
		return yearAmount;
	}
	public void setYearAmount(String yearAmount) {
		this.yearAmount = CommonUtil.convertMoney(yearAmount);
	}
	public String getExecBalance() {
		return execBalance;
	}
	public void setExecBalance(String execBalance) {
		this.execBalance = CommonUtil.convertMoney(execBalance);
	}
	public String getEtc() {
		return etc;
	}
	public void setEtc(String etc) {
		this.etc = etc;
	}
	public String getMonetaryBase() {
		return monetaryBase;
	}
	public void setMonetaryBase(String monetaryBase) {
		this.monetaryBase = monetaryBase;
	}
	public String getContAmount() {
		return contAmount;
	}
	public void setContAmount(String contAmount) {
		this.contAmount = CommonUtil.convertMoney(contAmount);
	}
	public String getQty() {
		return qty;
	}
	public void setQty(String qty) {
		this.qty = CommonUtil.convertMoney(qty);
	}
	public String getUsage() {
		return usage;
	}
	public void setUsage(String usage) {
		this.usage = usage;
	}
	public String getMainSpec() {
		return mainSpec;
	}
	public void setMainSpec(String mainSpec) {
		this.mainSpec = mainSpec;
	}
	public String getEqdesc() {
		return eqdesc;
	}
	public void setEqdesc(String eqdesc) {
		this.eqdesc = eqdesc;
	}
	public String getEqdescDetail() {
		return eqdescDetail;
	}
	public void setEqdescDetail(String eqdescDetail) {
		this.eqdescDetail = eqdescDetail;
	}
	public String getCoworkType() {
		return coworkType;
	}
	public void setCoworkType(String coworkType) {
		this.coworkType = coworkType;
	}
	public String getContworkType() {
		return contworkType;
	}
	public void setContworkType(String contworkType) {
		this.contworkType = contworkType;
	}
	public String getContType() {
		return contType;
	}
	public void setContType(String contType) {
		this.contType = contType;
	}
	public String getIsKacloc() {
		return isKacloc;
	}
	public void setIsKacloc(String isKacloc) {
		this.isKacloc = isKacloc;
	}
	public String getIsAirportdev() {
		return isAirportdev;
	}
	public void setIsAirportdev(String isAirportdev) {
		this.isAirportdev = isAirportdev;
	}
	public String getBusinessInfo() {
		return businessInfo;
	}
	public void setBusinessInfo(String businessInfo) {
		this.businessInfo = businessInfo;
	}
	public String getBusinessOverview() {
		return businessOverview;
	}
	public void setBusinessOverview(String businessOverview) {
		this.businessOverview = businessOverview;
	}
	public String getDelMethod() {
		return delMethod;
	}
	public void setDelMethod(String delMethod) {
		this.delMethod = delMethod;
	}
	public String getOrderYearmon() {
		return orderYearmon;
	}
	public void setOrderYearmon(String orderYearmon) {
		this.orderYearmon = orderYearmon;
	}
	public String getBusinessType() {
		return businessType;
	}
	public void setBusinessType(String businessType) {
		this.businessType = businessType;
	}
	public String getInvtTypeId() {
		return invtTypeId;
	}
	public void setInvtTypeId(String invtTypeId) {
		this.invtTypeId = invtTypeId;
	}
	public String getInvtTypeDesc() {
		return invtTypeDesc;
	}
	public void setInvtTypeDesc(String invtTypeDesc) {
		this.invtTypeDesc = invtTypeDesc;
	}
	public String getEqLocDesc() {
		return eqLocDesc;
	}
	public void setEqLocDesc(String eqLocDesc) {
		this.eqLocDesc = eqLocDesc;
	}
	public String getInvtStatusDesc() {
		return invtStatusDesc;
	}
	public void setInvtStatusDesc(String invtStatusDesc) {
		this.invtStatusDesc = invtStatusDesc;
	}
	public String getInvtDesc() {
		return invtDesc;
	}
	public void setInvtDesc(String invtDesc) {
		this.invtDesc = invtDesc;
	}
	public String getInvtphaseStatusDesc() {
		return invtphaseStatusDesc;
	}
	public void setInvtphaseStatusDesc(String invtphaseStatusDesc) {
		this.invtphaseStatusDesc = invtphaseStatusDesc;
	}
	public String getInvtAmt() {
		return invtAmt;
	}
	public void setInvtAmt(String invtAmt) {
		this.invtAmt = CommonUtil.convertMoney(invtAmt);
	}
	public String getEmpDesc() {
		return empDesc;
	}
	public void setEmpDesc(String empDesc) {
		this.empDesc = empDesc;
	}
	public String getDeptDesc() {
		return deptDesc;
	}
	public void setDeptDesc(String deptDesc) {
		this.deptDesc = deptDesc;
	}
	public String getEquipDesc() {
		return equipDesc;
	}
	public void setEquipDesc(String equipDesc) {
		this.equipDesc = equipDesc;
	}
	public String getInvtCategDesc() {
		return invtCategDesc;
	}
	public void setInvtCategDesc(String invtCategDesc) {
		this.invtCategDesc = invtCategDesc;
	}
	public String getEqctgDesc() {
		return eqctgDesc;
	}
	public void setEqctgDesc(String eqctgDesc) {
		this.eqctgDesc = eqctgDesc;
	}
	public String getEqlocDesc() {
		return eqlocDesc;
	}
	public void setEqlocDesc(String eqlocDesc) {
		this.eqlocDesc = eqlocDesc;
	}
	public String getInvtlistStatusDesc() {
		return invtlistStatusDesc;
	}
	public void setInvtlistStatusDesc(String invtlistStatusDesc) {
		this.invtlistStatusDesc = invtlistStatusDesc;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = CommonUtil.convertDate(endDate);
	}
	public String getPlanEdate() {
		return planEdate;
	}
	public void setPlanEdate(String planEdate) {
		this.planEdate = CommonUtil.convertDate(planEdate);
	}
	public String getPlanSdate() {
		return planSdate;
	}
	public void setPlanSdate(String planSdate) {
		this.planSdate = CommonUtil.convertDate(planSdate);
	}
	public String getPlanAmt() {
		return planAmt;
	}
	public void setPlanAmt(String planAmt) {
		this.planAmt = CommonUtil.convertMoney(planAmt);
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getDeptId() {
		return deptId;
	}
	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getInvtCateg() {
		return invtCateg;
	}
	public void setInvtCateg(String invtCateg) {
		this.invtCateg = invtCateg;
	}
	public String getEqctgId() {
		return eqctgId;
	}
	public void setEqctgId(String eqctgId) {
		this.eqctgId = eqctgId;
	}
	public String getEqlocId() {
		return eqlocId;
	}
	public void setEqlocId(String eqlocId) {
		this.eqlocId = eqlocId;
	}
	public String getInvtprctpId() {
		return invtprctpId;
	}
	public void setInvtprctpId(String invtprctpId) {
		this.invtprctpId = invtprctpId;
	}
	public String getInvtlistStatus() {
		return invtlistStatus;
	}
	public void setInvtlistStatus(String invtlistStatus) {
		this.invtlistStatus = invtlistStatus;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getInvtlistNo() {
		return invtlistNo;
	}
	public void setInvtlistNo(String invtlistNo) {
		this.invtlistNo = invtlistNo;
	}
	public String getInvtlistId() {
		return invtlistId;
	}
	public void setInvtlistId(String invtlistId) {
		this.invtlistId = invtlistId;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getAgreementType() {
		return agreementType;
	}
	public void setAgreementType(String agreementType) {
		this.agreementType = agreementType;
	}
	public String getAgreementTypeDesc() {
		return agreementTypeDesc;
	}
	public void setAgreementTypeDesc(String agreementTypeDesc) {
		this.agreementTypeDesc = agreementTypeDesc;
	}
	public String getUomType() {
		return uomType;
	}
	public void setUomType(String uomType) {
		this.uomType = uomType;
	}
	public String getUomTypeDesc() {
		return uomTypeDesc;
	}
	public void setUomTypeDesc(String uomTypeDesc) {
		this.uomTypeDesc = uomTypeDesc;
	}
    public String getOrderEndYearmon()
    {
        return orderEndYearmon;
    }
    public void setOrderEndYearmon(String orderEndYearmon)
    {
        this.orderEndYearmon = orderEndYearmon;
    }
    public String getBusinessContent()
    {
        return businessContent;
    }
    public void setBusinessContent(String businessContent)
    {
        this.businessContent = businessContent;
    }
}
