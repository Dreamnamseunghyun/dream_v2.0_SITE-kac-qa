package enhance.kac.kpi.locinfo.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 현장개요 DTO
 * @author  euna0207
 * @version $Id$
 * @since   1.0
 * 
 */
public class KacLocInfoDTO extends BaseDTO
{
	/** filter from date */
	private String filterFromDate 		= "";
	/** filter to date */
	private String filterToDate 		= "";
	/** filter 설비위치 ID */
	private String filterEqLocId 		= "";
	/** filter 설비위치 DESC */
	private String filterEqLocDesc 		= "";
	/** KEY */
	private String eqlocId 				= "";
	/** 현장명 */
	private String eqlocDesc 			= "";
	/** 근무자 */
	private String workerDesc 			= "";
	/** 자격인증서 */
	private String certifiDesc 			= "";
	/** 관리시설 */
	private String manageFacDesc 		= "";
	/** 관리시설 (항행안전시설) */
	private String manageFacS 			= "";
	/** 관리시설 (부대시설) */
	private String manageFacF 			= "";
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
	public String getWorkerDesc() {
		return workerDesc;
	}
	public void setWorkerDesc(String workerDesc) {
		this.workerDesc = workerDesc;
	}
	public String getCertifiDesc() {
		return certifiDesc;
	}
	public void setCertifiDesc(String certifiDesc) {
		this.certifiDesc = certifiDesc;
	}
	public String getManageFacDesc() {
		return manageFacDesc;
	}
	public void setManageFacDesc(String manageFacDesc) {
		this.manageFacDesc = manageFacDesc;
	}
	public String getManageFacS() {
		return manageFacS;
	}
	public void setManageFacS(String manageFacS) {
		this.manageFacS = manageFacS;
	}
	public String getManageFacF() {
		return manageFacF;
	}
	public void setManageFacF(String manageFacF) {
		this.manageFacF = manageFacF;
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
