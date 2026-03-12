package dream.work.pmi.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 점검작업 공통 DTO
 * @author  kim21017
 * @version $Id: WorkPmiCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class WorkPmiCommonDTO extends BaseDTO
{
	/** 작업결과ID */
	private String pminslistId			= "";
	/** 작업요청 ID */
	private String woReqId				= "";
	/** 작업번호 - 필터 */
	private String filterWoNo			= "";
	/** 작업일자 시작일 - 필터 */
	private String filterStartDate		= "";
	/** 작업일자 종료일 - 필터 */
	private String filterEndDate		= "";
	/** 부서id - 필터 */
	private String filterDeptId			= "";
	/** 부서명 - 필터 */
	private String filterDeptDesc		= "";
	/** 설비id - 필터 */
	private String filterEquipId		= "";
	/** 설비id - 필터 */
	private String filterEquipNo		= "";
	/** 설비명 - 필터 */
	private String filterEquipDesc		= "";
	/** 위치id - 필터 */
	private String filterEqLocId		= "";
	/** 위치명 - 필터 */
	private String filterEqLocDesc		= "";
	/** 종류id - 필터 */
	private String filterEqCtgId		= "";
	/** 종류명 - 필터 */
	private String filterEqCtgDesc		= "";
	/** 필터-작업종류 */
	private String filterWoTypeId		= "";
	/** 필터-작업종류 명 */
	private String filterWoTypeDesc		= "";
	/** 필터-작업형태 */
	private String filterPmTypeId		= "";
	/** 필터-작업형태 명 */
	private String filterPmTypeDesc		= "";
	/** 필터-법정설비여부 */
	private String filterIsLawEq		= "";
	/** 필터-관리자(정)id */
	private String filterMainMngId		= "";
	/** 필터-관리자(정)명 */
	private String filterMainMngName	= "";
	/** 필터-관리자(부)id */
	private String filterSubMngId		= "";
	/** 필터-관리자(부)명 */
	private String filterSubMngName		= "";
	/** 필터 - 작업그룹Id */
	private String filterWkCtrId		= "";
	/** 필터 - 작업그룹명 */
	private String filterWkCtrDesc		= "";
	/** 필터 - 예방작업# */
	private String filterPmNo			= "";
	/** 선택된 wkorId */
	private String selectedWkorId		= "";
	/** 선택된 작업형태 */
	private String selectedPmType          = "";
	/** 선택된 작업종류 */
	private String selectedWoType          = "";
	/** Filter-설비유형Id */
	private String filterEqCtgTypeId 	   = "";
	/** Filter-설비유형 */
	private String filterEqCtgTypeDesc 	   = "";
	/** 작업분류  */
    private String workKind              = "";
    /** 작업분류명  */
    private String workKindDesc          = "";
    /** 점검작업상태 */
    private String pmschedStatus		 = "";
    /** 점검작업상태명 */
    private String pmschedStatusDesc	 = "";
    /** 선택된 작업분류 */
    private String selectedWorkKindType	 = "";
    /** ref_type  */
    private String refType               ="";
    /** 관리검사  */
    private String filterMngIns          ="";
    /** 작업분류그룹  */
    private String workKindGrp           ="";
    
    /** 운용중지점검대상 */
    private String filterIsStopEq        ="";
    /** 점검작업명 */
    private String filterWkOrDesc        ="";
    
    /** 점검결과상태ID */
    private String filterRsltStatusId    ="";
    
    /** 점검결과상태명 */
    private String filterRsltStatusDesc  ="";
    /** 필터-주기 */
    private String filterCycle			= "";
    /** 필터-주기타입 */
    private String filterPeriodType		= "";
    private String filterPeriodTypeDesc	= "";
    /** 필터-점검기한 초과예정Id */
    private String filterExcSchedId		= "";
    /** 필터-점검기한 초과예정Desc*/
    private String filterExcSchedDesc	= "";
    /** 필터-데이터수정여부*/
    private String filterIsDataChanged	= "";
    
	public String getFilterIsDataChanged() {
		return filterIsDataChanged;
	}
	public void setFilterIsDataChanged(String filterIsDataChanged) {
		this.filterIsDataChanged = filterIsDataChanged;
	}
	public String getFilterExcSchedId() {
		return filterExcSchedId;
	}
	public void setFilterExcSchedId(String filterExcSchedId) {
		this.filterExcSchedId = filterExcSchedId;
	}
	public String getFilterExcSchedDesc() {
		return filterExcSchedDesc;
	}
	public void setFilterExcSchedDesc(String filterExcSchedDesc) {
		this.filterExcSchedDesc = filterExcSchedDesc;
	}
	public String getFilterCycle() {
		return filterCycle;
	}
	public void setFilterCycle(String filterCycle) {
		this.filterCycle = filterCycle;
	}
	public String getFilterPeriodType() {
		return filterPeriodType;
	}
	public void setFilterPeriodType(String filterPeriodType) {
		this.filterPeriodType = filterPeriodType;
	}
	public String getFilterPeriodTypeDesc() {
		return filterPeriodTypeDesc;
	}
	public void setFilterPeriodTypeDesc(String filterPeriodTypeDesc) {
		this.filterPeriodTypeDesc = filterPeriodTypeDesc;
	}
	public String getFilterRsltStatusId() {
		return filterRsltStatusId;
	}
	public void setFilterRsltStatusId(String filterRsltStatusId) {
		this.filterRsltStatusId = filterRsltStatusId;
	}
	public String getFilterRsltStatusDesc() {
		return filterRsltStatusDesc;
	}
	public void setFilterRsltStatusDesc(String filterRsltStatusDesc) {
		this.filterRsltStatusDesc = filterRsltStatusDesc;
	}
	public String getFilterWkOrDesc() {
		return filterWkOrDesc;
	}
	public void setFilterWkOrDesc(String filterWkOrDesc) {
		this.filterWkOrDesc = filterWkOrDesc;
	}
	public String getWorkKindGrp() {
		return workKindGrp;
	}
	public void setWorkKindGrp(String workKindGrp) {
		this.workKindGrp = workKindGrp;
	}
	public String getFilterMngIns() {
		return filterMngIns;
	}
	public void setFilterMngIns(String filterMngIns) {
		this.filterMngIns = filterMngIns;
	}
	public String getSelectedWorkKindType() {
		return selectedWorkKindType;
	}
	public void setSelectedWorkKindType(String selectedWorkKindType) {
		this.selectedWorkKindType = selectedWorkKindType;
	}
	public String getPmschedStatusDesc() {
		return pmschedStatusDesc;
	}
	public void setPmschedStatusDesc(String pmschedStatusDesc) {
		this.pmschedStatusDesc = pmschedStatusDesc;
	}
	public String getPmschedStatus() {
		return pmschedStatus;
	}
	public void setPmschedStatus(String pmschedStatus) {
		this.pmschedStatus = pmschedStatus;
	}
	public String getPminslistId() {
		return pminslistId;
	}
	public void setPminslistId(String pminslistId) {
		this.pminslistId = pminslistId;
		super.setAuditKey(pminslistId);
	}
	public String getWoReqId() {
		return woReqId;
	}
	public void setWoReqId(String woReqId) {
		this.woReqId = woReqId;
	}
	public String getFilterEquipNo() {
		return filterEquipNo;
	}
	public void setFilterEquipNo(String filterEquipNo) {
		this.filterEquipNo = filterEquipNo;
	}
	public String getFilterEqCtgTypeId() {
		return filterEqCtgTypeId;
	}
	public void setFilterEqCtgTypeId(String filterEqCtgTypeId) {
		this.filterEqCtgTypeId = filterEqCtgTypeId;
	}
	public String getFilterEqCtgTypeDesc() {
		return filterEqCtgTypeDesc;
	}
	public void setFilterEqCtgTypeDesc(String filterEqCtgTypeDesc) {
		this.filterEqCtgTypeDesc = filterEqCtgTypeDesc;
	}
	public String getFilterWkCtrId() {
		return filterWkCtrId;
	}
	public void setFilterWkCtrId(String filterWkCtrId) {
		this.filterWkCtrId = filterWkCtrId;
	}
	public String getFilterWkCtrDesc() {
		return filterWkCtrDesc;
	}
	public void setFilterWkCtrDesc(String filterWkCtrDesc) {
		this.filterWkCtrDesc = filterWkCtrDesc;
	}
    public String getSelectedPmType() {
		return selectedPmType;
	}
	public void setSelectedPmType(String selectedPmType) {
		this.selectedPmType = selectedPmType;
	}
	public String getSelectedWoType() {
		return selectedWoType;
	}
	public void setSelectedWoType(String selectedWoType) {
		this.selectedWoType = selectedWoType;
	}
	public String getFilterPmNo() {
		return filterPmNo;
	}
	public void setFilterPmNo(String filterPmNo) {
		this.filterPmNo = filterPmNo;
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
	public String getFilterWoNo() {
		return filterWoNo;
	}
	public void setFilterWoNo(String filterWoNo) {
		this.filterWoNo = filterWoNo;
	}
	public String getSelectedWkorId() {
		return selectedWkorId;
	}
	public void setSelectedWkorId(String selectedWkorId) {
		this.selectedWkorId = selectedWkorId;
	}
	public String getFilterWoTypeId() {
		return filterWoTypeId;
	}
	public void setFilterWoTypeId(String filterWoTypeId) {
		this.filterWoTypeId = filterWoTypeId;
	}
	public String getFilterWoTypeDesc() {
		return filterWoTypeDesc;
	}
	public void setFilterWoTypeDesc(String filterWoTypeDesc) {
		this.filterWoTypeDesc = filterWoTypeDesc;
	}
	public String getFilterPmTypeId() {
		return filterPmTypeId;
	}
	public void setFilterPmTypeId(String filterPmTypeId) {
		this.filterPmTypeId = filterPmTypeId;
	}
	public String getFilterPmTypeDesc() {
		return filterPmTypeDesc;
	}
	public void setFilterPmTypeDesc(String filterPmTypeDesc) {
		this.filterPmTypeDesc = filterPmTypeDesc;
	}
	public String getFilterIsLawEq() {
		return filterIsLawEq;
	}
	public void setFilterIsLawEq(String filterIsLawEq) {
		this.filterIsLawEq = filterIsLawEq;
	}
	public String getFilterMainMngId() {
		return filterMainMngId;
	}
	public void setFilterMainMngId(String filterMainMngId) {
		this.filterMainMngId = filterMainMngId;
	}
	public String getFilterMainMngName() {
		return filterMainMngName;
	}
	public void setFilterMainMngName(String filterMainMngName) {
		this.filterMainMngName = filterMainMngName;
	}
	public String getFilterSubMngId() {
		return filterSubMngId;
	}
	public void setFilterSubMngId(String filterSubMngId) {
		this.filterSubMngId = filterSubMngId;
	}
	public String getFilterSubMngName() {
		return filterSubMngName;
	}
	public void setFilterSubMngName(String filterSubMngName) {
		this.filterSubMngName = filterSubMngName;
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
	public String getFilterEqCtgId() {
		return filterEqCtgId;
	}
	public void setFilterEqCtgId(String filterEqCtgId) {
		this.filterEqCtgId = filterEqCtgId;
	}
	public String getFilterEqCtgDesc() {
		return filterEqCtgDesc;
	}
	public void setFilterEqCtgDesc(String filterEqCtgDesc) {
		this.filterEqCtgDesc = filterEqCtgDesc;
	}
    public String getWorkKind()
    {
        return workKind;
    }
    public void setWorkKind(String workKind)
    {
        this.workKind = workKind;
    }
    public String getWorkKindDesc()
    {
        return workKindDesc;
    }
    public void setWorkKindDesc(String workKindDesc)
    {
        this.workKindDesc = workKindDesc;
    }
    public String getRefType()
    {
        return refType;
    }
    public void setRefType(String refType)
    {
        this.refType = refType;
    }
    public String getFilterIsStopEq()
    {
        return filterIsStopEq;
    }
    public void setFilterIsStopEq(String filterIsStopEq)
    {
        this.filterIsStopEq = filterIsStopEq;
    }
	
}
