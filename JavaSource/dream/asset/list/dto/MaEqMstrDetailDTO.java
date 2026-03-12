package dream.asset.list.dto;

import java.util.List;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 설비마스터 - 상세 DTO
 * @author  kim21017
 * @version $Id: MaEqMstrDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class MaEqMstrDetailDTO extends BaseDTO
{
	/** 설비ID */
	private String equipId 				= "";
	/** 설비번호 */
	private String itemNo 				= "";
	/** 설비명 */
	private String equipDesc 			= "";
	/** 위치ID */
	private String eqLocId 				= "";
	/** 위치명 */
	private String eqLocDesc 			= "";
	/** 종류ID */
	private String eqCtgId 				= "";
	/** 종류명 */
	private String eqCtgDesc 			= "";
	/** 제작사 */
	private String maker 				= "";
	/** 모델 */
	private String modelNo 				= "";
	/** 설비상태ID */
	private String eqStatusId 			= "";
	/** 설비상태명 */
	private String eqStatusDesc 		= "";
	/** 설치일자 */
	private String setupDate 			= "";
	/** 용량 */
	private String capacity 			= "";
	/** 사용Utility */
	private String utilCapa 			= "";
	/** 내/외자 id */
	private String plfTypeId 			= "";
	/** 내/외자 명 */
	private String plfTypeDesc 			= "";
	/** 구매금액 */
	private String buyAmt 				= "";
	/** 구매일자 */
	private String buyDate 				= "";
	/** 부서id */
	private String deptId 				= "";
	/** 부서명 */
	private String deptDesc 			= "";
	/** 관리자(정) id */
	private String mainMngId 			= "";
	/** 관리자(정) 명 */
	private String mainMngName 			= "";
	/** 관리자(부) id */
	private String subMngId 			= "";
	/** 관리자(부) 명 */
	private String subMngName 			= "";
	/** 법정설비여부 */
	private String isLawEq 				= "";
	/** 정렬순서 */
	private String ordNo 				= "";
	/** 특이사항 */
	private String remark 				= "";
	/** Old EQNO */
	private String oldEqNo 				= "";
	/** Serial# */
	private String serialNo 			= "";
	/** AS업체명 */
	private String asVendor 			= "";
	/** AS담당자 */
	private String asName 				= "";
	/** AS전화번호 */
	private String asPhone 				= "";
	/** 설비중요도Id */
	private String eqGradeId 			= "";
	/** 설비중요도명 */
	private String eqGradeDesc 			= "";
	/** 부서 validation 시 조건  */
	private String deptCateg 			= "";
	/** 위치 validation 시 조건  */
	private String eqLocType	 		= "";
	/** Excel No  */
	private String excelNo	 			= "";
	/** Plant  */
	private String plant	 			= "";
	/** 설비유형Id  */
	private String eqCtgTypeId	 		= "";
	/** 설비유형명  */
	private String eqCtgTypeDesc		= "";
	/** 운용개시일자*/
	private String runDate              ="";
	/** 사진파일Lists*/
	private List slideFileList          = null;
	/** 상위 설비코드 */
	private String parentEquipId 		= "";
	/** 상위 설비번호 */
	private String parentItemNo 		= "";
	/** 상위 설비명 */
	private String parentEquipDesc 		= "";
	/** 개정이력 id */
	private String revisionhistId 		= "";
	/** 개정 상태 */
	private String revisionStatusId 	= "";
	/** 마지막 버전 여부 */
	private String isLastVersion 		= "";
	/** 항행안전시설여부 */
	private String airSafety	 		= "";
	/** 항행안전시설여부 */
	private String airSafetyDesc 		= "";
	/** 사용연한 */
    private String limitYear        = "";
    /** 시설긴급도 */
    private String emgGrade			= "";
    /** 시설긴급도명 */
    private String emgGradeDesc		= "";
    /** 시설중요도 */
    private String impGrade			= "";
    /** 시설중요도명 */
    private String impGradeDesc		= "";
    /** 주기*/
    private String cycle            ="";
    /** 기간 타입*/
    private String periodType       ="";
    /** 기간 명*/
    private String periodTypeDesc   ="";
    /** 유지보수비용 */
    private String totMaintPrice   	="";
    /** 설비분류 ID */
    private String eqFamily         = "";
    /** 설비분류 DESC */
    private String eqFamilyDesc     = "";
    /** 일일 운영예정시간(H/D) */
    private String drunHour			= "";
    /** 유지보수교범 제목 */
    private String manualTitle			= "";
    /** 발간일자 */
    private String manualInitDate			= "";
    
    public String getDrunHour() {
		return drunHour;
	}

	public void setDrunHour(String drunHour) {
		this.drunHour = CommonUtil.convertMoney(drunHour);
	}

	public String getEqFamily()
    {
        return eqFamily;
    }

    public void setEqFamily(String eqFamily)
    {
        this.eqFamily = eqFamily;
    }

    public String getEqFamilyDesc()
    {
        return eqFamilyDesc;
    }

    public void setEqFamilyDesc(String eqFamilyDesc)
    {
        this.eqFamilyDesc = eqFamilyDesc;
    }

    public String getTotMaintPrice() {
		return totMaintPrice;
	}

	public void setTotMaintPrice(String totMaintPrice) {
		this.totMaintPrice = CommonUtil.convertMoney(totMaintPrice);
	}

	public String getEmgGradeDesc() {
		return emgGradeDesc;
	}

	public void setEmgGradeDesc(String emgGradeDesc) {
		this.emgGradeDesc = emgGradeDesc;
	}

	public String getImpGradeDesc() {
		return impGradeDesc;
	}

	public void setImpGradeDesc(String impGradeDesc) {
		this.impGradeDesc = impGradeDesc;
	}

	public String getEmgGrade() {
		return emgGrade;
	}

	public void setEmgGrade(String emgGrade) {
		this.emgGrade = emgGrade;
	}

	public String getImpGrade() {
		return impGrade;
	}

	public void setImpGrade(String impGrade) {
		this.impGrade = impGrade;
	}

	public String getLimitYear()
    {
        return limitYear;
    }

    public void setLimitYear(String limitYear)
    {
        this.limitYear = limitYear;
    }

    public String getAirSafety() {
		return airSafety;
	}

	public void setAirSafety(String airSafety) {
		this.airSafety = airSafety;
	}

	public String getAirSafetyDesc() {
		return airSafetyDesc;
	}

	public void setAirSafetyDesc(String airSafetyDesc) {
		this.airSafetyDesc = airSafetyDesc;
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

	public String getParentEquipId() {
		return parentEquipId;
	}

	public void setParentEquipId(String parentEquipId) {
		this.parentEquipId = parentEquipId;
	}

	public String getParentItemNo() {
		return parentItemNo;
	}

	public void setParentItemNo(String parentItemNo) {
		this.parentItemNo = parentItemNo;
	}

	public String getParentEquipDesc() {
		return parentEquipDesc;
	}

	public void setParentEquipDesc(String parentEquipDesc) {
		this.parentEquipDesc = parentEquipDesc;
	}

	public String getBuyDate() {
		return buyDate;
	}

	public void setBuyDate(String buyDate) {
		this.buyDate = CommonUtil.convertDate(buyDate);
	}

	public String getEqCtgTypeId() {
		return eqCtgTypeId;
	}

	public void setEqCtgTypeId(String eqCtgTypeId) {
		this.eqCtgTypeId = eqCtgTypeId;
	}

	public String getEqCtgTypeDesc() {
		return eqCtgTypeDesc;
	}

	public void setEqCtgTypeDesc(String eqCtgTypeDesc) {
		this.eqCtgTypeDesc = eqCtgTypeDesc;
	}
    
	public String getRunDate()
    {
        return runDate;
    }

    public void setRunDate(String runDate)
    {
        this.runDate = CommonUtil.convertDate(runDate);
    }

    public String getExcelNo() {
		return excelNo;
	}

	public void setExcelNo(String excelNo) {
		this.excelNo = excelNo;
	}

	public String getEqLocType() {
		return eqLocType;
	}

	public void setEqLocType(String eqLocType) {
		this.eqLocType = eqLocType;
	}

	public String getDeptCateg() {
		return deptCateg;
	}

	public void setDeptCateg(String deptCateg) {
		this.deptCateg = deptCateg;
	}

	public String getOldEqNo() {
		return oldEqNo;
	}

	public void setOldEqNo(String oldEqNo) {
		this.oldEqNo = oldEqNo;
	}

	public String getSerialNo() {
		return serialNo;
	}

	public void setSerialNo(String serialNo) {
		this.serialNo = serialNo;
	}

	public String getAsVendor() {
		return asVendor;
	}

	public void setAsVendor(String asVendor) {
		this.asVendor = asVendor;
	}

	public String getAsName() {
		return asName;
	}

	public void setAsName(String asName) {
		this.asName = asName;
	}

	public String getAsPhone() {
		return asPhone;
	}

	public void setAsPhone(String asPhone) {
		this.asPhone = asPhone;
	}

	public String getEqGradeId() {
		return eqGradeId;
	}

	public void setEqGradeId(String eqGradeId) {
		this.eqGradeId = eqGradeId;
	}

	public String getEqGradeDesc() {
		return eqGradeDesc;
	}

	public void setEqGradeDesc(String eqGradeDesc) {
		this.eqGradeDesc = eqGradeDesc;
	}

	public List getSlideFileList()
    {
        return slideFileList;
    }

    public void setSlideFileList(List slideFileList)
    {
        this.slideFileList = slideFileList;
    }

    public String getItemNo() {
		return itemNo;
	}

	public void setItemNo(String itemNo) {
		this.itemNo = itemNo;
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

	public String getEqLocId() {
		return eqLocId;
	}

	public void setEqLocId(String eqLocId) {
		this.eqLocId = eqLocId;
	}

	public String getEqLocDesc() {
		return eqLocDesc;
	}

	public void setEqLocDesc(String eqLocDesc) {
		this.eqLocDesc = eqLocDesc;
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

	public String getMaker() {
		return maker;
	}

	public void setMaker(String maker) {
		this.maker = maker;
	}

	public String getModelNo() {
		return modelNo;
	}

	public void setModelNo(String modelNo) {
		this.modelNo = modelNo;
	}

	public String getEqStatusId() {
		return eqStatusId;
	}

	public void setEqStatusId(String eqStatusId) {
		this.eqStatusId = eqStatusId;
	}

	public String getEqStatusDesc() {
		return eqStatusDesc;
	}

	public void setEqStatusDesc(String eqStatusDesc) {
		this.eqStatusDesc = eqStatusDesc;
	}

	public String getSetupDate() {
		return setupDate;
	}

	public void setSetupDate(String setupDate) {
		this.setupDate = CommonUtil.convertDate(setupDate);
	}

	public String getCapacity() {
		return capacity;
	}

	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}

	public String getUtilCapa() {
		return utilCapa;
	}

	public void setUtilCapa(String utilCapa) {
		this.utilCapa = utilCapa;
	}

	public String getPlfTypeId() {
		return plfTypeId;
	}

	public void setPlfTypeId(String plfTypeId) {
		this.plfTypeId = plfTypeId;
	}

	public String getPlfTypeDesc() {
		return plfTypeDesc;
	}

	public void setPlfTypeDesc(String plfTypeDesc) {
		this.plfTypeDesc = plfTypeDesc;
	}

	public String getBuyAmt() {
		return buyAmt;
	}

	public void setBuyAmt(String buyAmt) {
		this.buyAmt = CommonUtil.convertMoney(buyAmt);
	}

	public String getDeptId() {
		return deptId;
	}

	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}

	public String getDeptDesc() {
		return deptDesc;
	}

	public void setDeptDesc(String deptDesc) {
		this.deptDesc = deptDesc;
	}

	public String getMainMngId() {
		return mainMngId;
	}

	public void setMainMngId(String mainMngId) {
		this.mainMngId = mainMngId;
	}

	public String getMainMngName() {
		return mainMngName;
	}

	public void setMainMngName(String mainMngName) {
		this.mainMngName = mainMngName;
	}

	public String getSubMngId() {
		return subMngId;
	}

	public void setSubMngId(String subMngId) {
		this.subMngId = subMngId;
	}

	public String getSubMngName() {
		return subMngName;
	}

	public void setSubMngName(String subMngName) {
		this.subMngName = subMngName;
	}

	public String getIsLawEq() {
		return isLawEq;
	}

	public void setIsLawEq(String isLawEq) {
		this.isLawEq = isLawEq;
	}

	public String getOrdNo() {
		return ordNo;
	}

	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getPlant() {
		return plant;
	}

	public void setPlant(String plant) {
		this.plant = plant;
	}

    public String getCycle()
    {
        return cycle;
    }

    public void setCycle(String cycle)
    {
        this.cycle = cycle;
    }

    public String getPeriodType()
    {
        return periodType;
    }

    public void setPeriodType(String periodType)
    {
        this.periodType = periodType;
    }

    public String getPeriodTypeDesc()
    {
        return periodTypeDesc;
    }

    public void setPeriodTypeDesc(String periodTypeDesc)
    {
        this.periodTypeDesc = periodTypeDesc;
    }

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
}
