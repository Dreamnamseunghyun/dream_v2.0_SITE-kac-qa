package enhance.kac.kpi.equip.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 시설목록 DTO
 * @author  euna0207
 * @version $Id$
 * @since   1.0
 * 
 */
public class KacKpiEquipDTO extends BaseDTO
{
	/** filter from date */
	private String filterFromDate 		= "";
	private String fromDate 			= "";
	/** filter to date */
	private String filterToDate 		= "";
	private String toDate 				= "";
	/** filter 설비위치 ID */
	private String filterEqLocId 		= "";
	/** filter 설비위치 DESC */
	private String filterEqLocDesc 		= "";
	/** KEY */
	private String equipId 			= "";
	private String equipDesc 		= "";
	/** 제작사 */
	private String makerId 			= "";
	private String makerDesc 		= "";
	/** 모델 */
	private String modelId 			= "";
	private String modelDesc 		= "";
	/** 설치일자 */
	private String setupDateDesc 		= "";
	/** 운용율 */
	private String workRunRateDesc 		= "";
	/** 운용율 (장애)*/
	private String workRunRateDis 		= "";
	/** 운용율 (점검)*/
	private String workRunRatePmi 		= "";
	/** 운용율 (공사)*/
	private String workRunRateWor 		= "";
	/** 운용율 (기타)*/
	private String workRunRateEtc 		= "";
	/** 예방점검 이행율 */
	private String pmInspectRateDesc 	= "";
	/** 성능점검 (계획) */
	private String perInspectPlan 		= "";
	/** 성능점검 (완료) */
	private String perInspectEnd 		= "";
	/** 성능점검 (이상) */
	private String perInspectNg 		= "";
	/** 성능확인점검 (계획) */
	private String perCheckPlan 		= "";
	/** 성능확인점검 (완료) */
	private String perCheckEnd 			= "";
	/** 성능확인점검 (합격) */
	private String perCheckPass 		= "";
	/** 성능확인점검 (불합격) */
	private String perCheckFail 		= "";
    /** 선택한 eqloc */
    private String eqLocId              = "";
    private String eqLocDesc            = "";
	
    public String getEqLocId()
    {
        return eqLocId;
    }
    public void setEqLocId(String eqLocId)
    {
        this.eqLocId = eqLocId;
    }
    public String getEqLocDesc()
    {
        return eqLocDesc;
    }
    public void setEqLocDesc(String eqLocDesc)
    {
        this.eqLocDesc = eqLocDesc;
    }
    public String getPerCheckPass() {
		return perCheckPass;
	}
	public void setPerCheckPass(String perCheckPass) {
		this.perCheckPass = perCheckPass;
	}
	public String getPerCheckFail() {
		return perCheckFail;
	}
	public void setPerCheckFail(String perCheckFail) {
		this.perCheckFail = perCheckFail;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = CommonUtil.convertDate(fromDate);
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = CommonUtil.convertDate(toDate);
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
	public String getMakerId() {
		return makerId;
	}
	public void setMakerId(String makerId) {
		this.makerId = makerId;
	}
	public String getMakerDesc() {
		return makerDesc;
	}
	public void setMakerDesc(String makerDesc) {
		this.makerDesc = makerDesc;
	}
	public String getModelId() {
		return modelId;
	}
	public void setModelId(String modelId) {
		this.modelId = modelId;
	}
	public String getModelDesc() {
		return modelDesc;
	}
	public void setModelDesc(String modelDesc) {
		this.modelDesc = modelDesc;
	}
	public String getSetupDateDesc() {
		return setupDateDesc;
	}
	public void setSetupDateDesc(String setupDateDesc) {
		this.setupDateDesc = CommonUtil.convertDate(setupDateDesc);
	}
	public String getWorkRunRateDesc() {
		return workRunRateDesc;
	}
	public void setWorkRunRateDesc(String workRunRateDesc) {
		this.workRunRateDesc = workRunRateDesc;
	}
	public String getWorkRunRateDis() {
		return workRunRateDis;
	}
	public void setWorkRunRateDis(String workRunRateDis) {
		this.workRunRateDis = workRunRateDis;
	}
	public String getWorkRunRatePmi() {
		return workRunRatePmi;
	}
	public void setWorkRunRatePmi(String workRunRatePmi) {
		this.workRunRatePmi = workRunRatePmi;
	}
	public String getWorkRunRateWor() {
		return workRunRateWor;
	}
	public void setWorkRunRateWor(String workRunRateWor) {
		this.workRunRateWor = workRunRateWor;
	}
	public String getWorkRunRateEtc() {
		return workRunRateEtc;
	}
	public void setWorkRunRateEtc(String workRunRateEtc) {
		this.workRunRateEtc = workRunRateEtc;
	}
	public String getPmInspectRateDesc() {
		return pmInspectRateDesc;
	}
	public void setPmInspectRateDesc(String pmInspectRateDesc) {
		this.pmInspectRateDesc = pmInspectRateDesc;
	}
	public String getPerInspectPlan() {
		return perInspectPlan;
	}
	public void setPerInspectPlan(String perInspectPlan) {
		this.perInspectPlan = perInspectPlan;
	}
	public String getPerInspectEnd() {
		return perInspectEnd;
	}
	public void setPerInspectEnd(String perInspectEnd) {
		this.perInspectEnd = perInspectEnd;
	}
	public String getPerInspectNg() {
		return perInspectNg;
	}
	public void setPerInspectNg(String perInspectNg) {
		this.perInspectNg = perInspectNg;
	}
	public String getPerCheckPlan() {
		return perCheckPlan;
	}
	public void setPerCheckPlan(String perCheckPlan) {
		this.perCheckPlan = perCheckPlan;
	}
	public String getPerCheckEnd() {
		return perCheckEnd;
	}
	public void setPerCheckEnd(String perCheckEnd) {
		this.perCheckEnd = perCheckEnd;
	}
	public String getFilterFromDate()
    {
        return filterFromDate;
    }
    public void setFilterFromDate(String filterFromDate)
    {
        this.filterFromDate = CommonUtil.convertDate(filterFromDate);
    }
    public String getFilterToDate()
    {
        return filterToDate;
    }
    public void setFilterToDate(String filterToDate)
    {
        this.filterToDate = CommonUtil.convertDate(filterToDate);
    }
    public String getFilterEqLocId()
    {
        return filterEqLocId;
    }
    public void setFilterEqLocId(String filterEqLocId)
    {
        this.filterEqLocId = filterEqLocId;
    }
    public String getFilterEqLocDesc()
    {
        return filterEqLocDesc;
    }
    public void setFilterEqLocDesc(String filterEqLocDesc)
    {
        this.filterEqLocDesc = filterEqLocDesc;
    }
}
