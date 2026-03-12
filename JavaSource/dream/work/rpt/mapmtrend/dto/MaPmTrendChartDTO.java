package dream.work.rpt.mapmtrend.dto;

import common.bean.BaseDTO;

/**
 * 예방점검경향분석 DTO
 * @author  kim21017
 * @version $Id: MaPmTrendChartDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaPmTrendChartDTO extends BaseDTO
{
	/** 필터-설비id*/
	private String filterEquipId			= "";
	/** 필터-설비명 */
	private String filterEquipDesc			= "";
	/** 필터-위치id */
	private String filterEqLocId			= "";
	/** 필터-위치명 */
	private String filterEqLocDesc			= "";
	/** 필터-기능코드id(종류) */
	private String filterEqCtgId			= "";
	/** 필터-기능코드명(종류) */
	private String filterEqCtgDesc			= "";
	/** 필터-내/외자 */
	private String filterPlfTypeId			= "";
	/** 필터-내/외자 명 */
	private String filterPlfTypeDesc		= "";
	/** 필터-관리부서id */
	private String filterDeptId				= "";
	/** 필터-관리부서명 */
	private String filterDeptDesc			= "";
	/** 필터-법정설비여부 */
	private String filterIsLawEq			= "";
	/** 필터-관리자(정)id */
	private String filterMainMngId			= "";
	/** 필터-관리자(정)명 */
	private String filterMainMngName		= "";
	/** 필터-관리자(부)id */
	private String filterSubMngId			= "";
	/** 필터-관리자(부)명 */
	private String filterSubMngName			= "";
	/** 필터-제작사 */
	private String filterMaker				= "";
	/** 필터-모델번호 */
	private String filterModelNo			= "";
	/** 필터-점검시작일자 */
	private String filterStartDate			= "";
	/** 필터-점검끝일자 */
	private String filterEndDate			= "";
	/** pmPointId */
	private String pmPointId				= "";
	/** 작업분류ID */
    private String filterWorkKindId     = "";
    /** 작업분류명 */
    private String filterWorkKindDesc   = "";
    /** 필터-작업종류 */
    private String filterWoTypeId       = "";
    /** 필터-작업종류 명 */
    private String filterWoTypeDesc     = "";

    /** 필터-작업형태 */
    private String filterPmTypeId       = "";
    /** 필터-작업형태 명 */
    private String filterPmTypeDesc     = "";
    
    /** 필터-표준항목id*/
    private String filterStwrkPointId	= "";
    /** 필터-표준항목Desc*/
    private String filterStwrkPointDesc	= "";
    
    private String equipId				= "";
    
    private String pmType               = "";
    
    private String pmNo                 = "";
    
    private String pmPointNo			= "";
    /** 필터-점검항목명 */
    private String filterCheckPoint		= "";
    /** 필터-주기 */
    private String filterCycle			= "";
    /** 필터-주기타입 */
    private String filterPeriodType		= "";
    private String filterPeriodTypeDesc	= "";
    
	public String getPmNo()
    {
        return pmNo;
    }
    public void setPmNo(String pmNo)
    {
        this.pmNo = pmNo;
    }
    public String getPmType()
    {
        return pmType;
    }
    public void setPmType(String pmType)
    {
        this.pmType = pmType;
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
	public String getFilterCheckPoint() {
		return filterCheckPoint;
	}
	public void setFilterCheckPoint(String filterCheckPoint) {
		this.filterCheckPoint = filterCheckPoint;
	}
	public String getPmPointNo() {
		return pmPointNo;
	}
	public void setPmPointNo(String pmPointNo) {
		this.pmPointNo = pmPointNo;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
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
	public String getFilterPlfTypeId() {
		return filterPlfTypeId;
	}
	public void setFilterPlfTypeId(String filterPlfTypeId) {
		this.filterPlfTypeId = filterPlfTypeId;
	}
	public String getFilterPlfTypeDesc() {
		return filterPlfTypeDesc;
	}
	public void setFilterPlfTypeDesc(String filterPlfTypeDesc) {
		this.filterPlfTypeDesc = filterPlfTypeDesc;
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
	public String getFilterMaker() {
		return filterMaker;
	}
	public void setFilterMaker(String filterMaker) {
		this.filterMaker = filterMaker;
	}
	public String getFilterModelNo() {
		return filterModelNo;
	}
	public void setFilterModelNo(String filterModelNo) {
		this.filterModelNo = filterModelNo;
	}
	public String getFilterStartDate() {
		return filterStartDate;
	}
	public void setFilterStartDate(String filterStartDate) {
		this.filterStartDate = filterStartDate;
	}
	public String getFilterEndDate() {
		return filterEndDate;
	}
	public void setFilterEndDate(String filterEndDate) {
		this.filterEndDate = filterEndDate;
	}
	public String getPmPointId() {
		return pmPointId;
	}
	public void setPmPointId(String pmPointId) {
		this.pmPointId = pmPointId;
	}
    public String getFilterWorkKindId()
    {
        return filterWorkKindId;
    }
    public void setFilterWorkKindId(String filterWorkKindId)
    {
        this.filterWorkKindId = filterWorkKindId;
    }
    public String getFilterWorkKindDesc()
    {
        return filterWorkKindDesc;
    }
    public void setFilterWorkKindDesc(String filterWorkKindDesc)
    {
        this.filterWorkKindDesc = filterWorkKindDesc;
    }
    public String getFilterWoTypeId()
    {
        return filterWoTypeId;
    }
    public void setFilterWoTypeId(String filterWoTypeId)
    {
        this.filterWoTypeId = filterWoTypeId;
    }
    public String getFilterWoTypeDesc()
    {
        return filterWoTypeDesc;
    }
    public void setFilterWoTypeDesc(String filterWoTypeDesc)
    {
        this.filterWoTypeDesc = filterWoTypeDesc;
    }
    public String getFilterPmTypeId()
    {
        return filterPmTypeId;
    }
    public void setFilterPmTypeId(String filterPmTypeId)
    {
        this.filterPmTypeId = filterPmTypeId;
    }
    public String getFilterPmTypeDesc()
    {
        return filterPmTypeDesc;
    }
    public void setFilterPmTypeDesc(String filterPmTypeDesc)
    {
        this.filterPmTypeDesc = filterPmTypeDesc;
    }
	public String getFilterEquipId() {
		return filterEquipId;
	}
	public void setFilterEquipId(String filterEquipId) {
		this.filterEquipId = filterEquipId;
	}
	public String getFilterStwrkPointId() {
		return filterStwrkPointId;
	}
	public void setFilterStwrkPointId(String filterStwrkPointId) {
		this.filterStwrkPointId = filterStwrkPointId;
	}
	public String getFilterStwrkPointDesc() {
		return filterStwrkPointDesc;
	}
	public void setFilterStwrkPointDesc(String filterStwrkPointDesc) {
		this.filterStwrkPointDesc = filterStwrkPointDesc;
	}
	
}
