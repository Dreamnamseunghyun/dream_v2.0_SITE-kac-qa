package dream.asset.list.dto;

import common.bean.BaseDTO;

/**
 * 설비마스터 공통 DTO
 * @author  kim21017
 * @version $Id: MaEqMstrCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaEqMstrCommonDTO extends BaseDTO
{
	/** 설비ID */
	private String equipId					= "";
	/** 설비명 */
	private String equipDesc				= "";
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
	/** 필터-설비중요도ID */
	private String filterEqGradeId			= "";
	/** 필터-설비중요도명 */
	private String filterEqGradeDesc		= "";
	/** 필터-Old Eq # */
	private String filterOldEqNo			= "";
	/** 설비상태 id */
	private String eqStatusId				= "";
	/** 설비상태 명 */
	private String eqStatusDesc				= "";
	/** Filter-설비유형Id */
	private String filterEqCtgTypeId		= "";
	/** Filter-설비유형 */
	private String filterEqCtgTypeDesc		= "";
	/** select 팝업에서 선택된 설비유형 */
	private String selectedEqCtgTypeId		= "";
	/** 설비 관리부서 */
	private String deptId					= "";
	/** 소재지 */
	private String eqBuildAddr				="";
	/** 필터-상위설비 ID */
    private String filterPEqId				= "";
    /** 필터-상위설비 번호 */
    private String filterPEqNo				= "";
    /** 필터-상위설비 명 */
    private String filterPEqDesc			= "";
    /** 필터-최신 version 여부 */
    private String filterIsLastVersionId	= "";
    /** 필터-최신 version 여부 */
    private String filterIsLastVersionDesc	= "";
    /** 필터-문서번호  */
    private String filterDocNo				= "";
    /** 필터-Revision version No */
    private String filterRevNo				= "";
    /** 필터-항행안전시설여부 */
    private String filterAirSafety			= "";
    /** 필터-항행안전시설여부 */
    private String filterAirSafetyDesc		= "";
    /** 필터-항행안전시설여부 */
    private String isNotice      = "";
    /** 필터-무선국시설여부*/
    private String filterIsRadiost          ="";
    /** 필터-비행검사항목*/
    private String filterIsFins             ="";
    /** 필터-시설분류*/
    private String filterEqFamily           ="";
    /** 필터-시설분류*/
    private String filterEqFamilyDesc       ="";
    
	public String getFilterEqFamily()
    {
        return filterEqFamily;
    }
    public void setFilterEqFamily(String filterEqFamily)
    {
        this.filterEqFamily = filterEqFamily;
    }
    public String getFilterEqFamilyDesc()
    {
        return filterEqFamilyDesc;
    }
    public void setFilterEqFamilyDesc(String filterEqFamilyDesc)
    {
        this.filterEqFamilyDesc = filterEqFamilyDesc;
    }
    public String getIsNotice()
    {
        return isNotice;
    }
    public void setIsNotice(String isNotice)
    {
        this.isNotice = isNotice;
    }
    public String getFilterAirSafety() {
		return filterAirSafety;
	}
	public void setFilterAirSafety(String filterAirSafety) {
		this.filterAirSafety = filterAirSafety;
	}
	public String getFilterAirSafetyDesc() {
		return filterAirSafetyDesc;
	}
	public void setFilterAirSafetyDesc(String filterAirSafetyDesc) {
		this.filterAirSafetyDesc = filterAirSafetyDesc;
	}
	public String getFilterDocNo() {
		return filterDocNo;
	}
	public void setFilterDocNo(String filterDocNo) {
		this.filterDocNo = filterDocNo;
	}
	public String getFilterRevNo() {
		return filterRevNo;
	}
	public void setFilterRevNo(String filterRevNo) {
		this.filterRevNo = filterRevNo;
	}
	public String getFilterIsLastVersionId() {
		return filterIsLastVersionId;
	}
	public void setFilterIsLastVersionId(String filterIsLastVersionId) {
		this.filterIsLastVersionId = filterIsLastVersionId;
	}
	public String getFilterIsLastVersionDesc() {
		return filterIsLastVersionDesc;
	}
	public void setFilterIsLastVersionDesc(String filterIsLastVersionDesc) {
		this.filterIsLastVersionDesc = filterIsLastVersionDesc;
	}
	public String getDeptId() {
		return deptId;
	}
	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	public String getEquipDesc() {
		return equipDesc;
	}
	public void setEquipDesc(String equipDesc) {
		this.equipDesc = equipDesc;
	}
	public String getSelectedEqCtgTypeId() {
		return selectedEqCtgTypeId;
	}
	public void setSelectedEqCtgTypeId(String selectedEqCtgTypeId) {
		this.selectedEqCtgTypeId = selectedEqCtgTypeId;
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
	
	public String getFilterEqGradeId() {
		return filterEqGradeId;
	}

	public void setFilterEqGradeId(String filterEqGradeId) {
		this.filterEqGradeId = filterEqGradeId;
	}

	public String getFilterEqGradeDesc() {
		return filterEqGradeDesc;
	}

	public void setFilterEqGradeDesc(String filterEqGradeDesc) {
		this.filterEqGradeDesc = filterEqGradeDesc;
	}

	public String getFilterOldEqNo() {
		return filterOldEqNo;
	}

	public void setFilterOldEqNo(String filterOldEqNo) {
		this.filterOldEqNo = filterOldEqNo;
	}

	public String getEqStatusId()
    {
        return eqStatusId;
    }

    public void setEqStatusId(String eqStatusId)
    {
        this.eqStatusId = eqStatusId;
    }

    public String getEqStatusDesc()
    {
        return eqStatusDesc;
    }

    public void setEqStatusDesc(String eqStatusDesc)
    {
        this.eqStatusDesc = eqStatusDesc;
    }

    public String getEquipId() {
		return equipId;
	}

	public void setEquipId(String equipId) {
		this.equipId = equipId;
		super.setAuditKey(equipId);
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
    public String getEqBuildAddr()
    {
        return eqBuildAddr;
    }
    public void setEqBuildAddr(String eqBuildAddr)
    {
        this.eqBuildAddr = eqBuildAddr;
    }
    public String getFilterPEqId()
    {
        return filterPEqId;
    }
    public void setFilterPEqId(String filterPEqId)
    {
        this.filterPEqId = filterPEqId;
    }
    public String getFilterPEqDesc()
    {
        return filterPEqDesc;
    }
    public void setFilterPEqDesc(String filterPEqDesc)
    {
        this.filterPEqDesc = filterPEqDesc;
    }
    public String getFilterPEqNo()
    {
        return filterPEqNo;
    }
    public void setFilterPEqNo(String filterPEqNo)
    {
        this.filterPEqNo = filterPEqNo;
    }
    public String getFilterIsRadiost()
    {
        return filterIsRadiost;
    }
    public void setFilterIsRadiost(String filterIsRadiost)
    {
        this.filterIsRadiost = filterIsRadiost;
    }
    public String getFilterIsFins()
    {
        return filterIsFins;
    }
    public void setFilterIsFins(String filterIsFins)
    {
        this.filterIsFins = filterIsFins;
    }

}
