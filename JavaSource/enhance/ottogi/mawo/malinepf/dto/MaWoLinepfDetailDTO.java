package enhance.ottogi.mawo.malinepf.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 라인가동내역 - 상세 DTO
 * @author  kim21017
 * @version $Id: MaWoLinepfDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class MaWoLinepfDetailDTO extends BaseDTO
{
	/** 비고 */
	private String remark = "";
	/** 사용여부 */
	private String isUse = "";
	/** 창고분류(ERP, MMS) */
	private String whType = "";
	/** 창고명 */
	private String wname = "";
	/** 창고코드 */
	private String wcode = "";
	/** 창고ID */
	private String wcodeId = "";
	/** 회사코드 */
	private String compNo = "";
	/**  */
	private String plant = "";
	/** 계획종료시간 */
	private String oriPlanEtime = "";
	/** 계획시작시간 */
	private String oriPlanStime = "";
	/** 총정지횟수 */
	private String oriBmCnt = "";
	/** 가동율 */
	private String oriRunRate = "";
	/** 총정지시간 */
	private String oriBmTime = "";
	/** 총가동시간 */
	private String oriRunTime = "";
	/** 총계획시간 */
	private String oriPlanTime = "";
	/** 마감(확정)여부 */
	private String isClose = "";
	/** 순번 */
	private String ordNo = "";
	/** 계획종료시간 */
	private String planEtime = "";
	/** 계획시작시간 */
	private String planStime = "";
	/** 총정지횟수 */
	private String bmCnt = "";
	/** 가동율 */
	private String runRate = "";
	/** 총정지시간 */
	private String bmTime = "";
	/** 총가동시간 */
	private String runTime = "";
	/** 총계획시간 */
	private String planTime = "";
	/** 일자 */
	private String workDate = "";
	/** 라인 */
	private String popLine = "";
	/** 과 */
	private String popDeptNo = "";
	/** 공장 */
	private String popPlant = "";
	/** Interface alter key */
	private String lnrunlistId = "";
	/** 일별라인가동내역KEY */
	private String poplnrunlistId = "";
	
	private String deptNo		= "";
	
	private String plantDesc	= "";
	
	private String workDateDesc	= "";
	
	public String getDeptNo() {
		return deptNo;
	}
	public void setDeptNo(String deptNo) {
		this.deptNo = deptNo;
	}
	public String getPlantDesc() {
		return plantDesc;
	}
	public void setPlantDesc(String plantDesc) {
		this.plantDesc = plantDesc;
	}
	public String getWorkDateDesc() {
		return workDateDesc;
	}
	public void setWorkDateDesc(String workDateDesc) {
		this.workDateDesc = workDateDesc;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getIsUse() {
		return isUse;
	}
	public void setIsUse(String isUse) {
		this.isUse = isUse;
	}
	public String getWhType() {
		return whType;
	}
	public void setWhType(String whType) {
		this.whType = whType;
	}
	public String getWname() {
		return wname;
	}
	public void setWname(String wname) {
		this.wname = wname;
	}
	public String getWcode() {
		return wcode;
	}
	public void setWcode(String wcode) {
		this.wcode = wcode;
	}
	public String getWcodeId() {
		return wcodeId;
	}
	public void setWcodeId(String wcodeId) {
		this.wcodeId = wcodeId;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getPlant() {
		return plant;
	}
	public void setPlant(String plant) {
		this.plant = plant;
	}
	public String getOriPlanEtime() {
		return oriPlanEtime;
	}
	public void setOriPlanEtime(String oriPlanEtime) {
		this.oriPlanEtime = oriPlanEtime;
	}
	public String getOriPlanStime() {
		return oriPlanStime;
	}
	public void setOriPlanStime(String oriPlanStime) {
		this.oriPlanStime = oriPlanStime;
	}
	public String getOriBmCnt() {
		return oriBmCnt;
	}
	public void setOriBmCnt(String oriBmCnt) {
		this.oriBmCnt = oriBmCnt;
	}
	public String getOriRunRate() {
		return oriRunRate;
	}
	public void setOriRunRate(String oriRunRate) {
		this.oriRunRate = oriRunRate;
	}
	public String getOriBmTime() {
		return oriBmTime;
	}
	public void setOriBmTime(String oriBmTime) {
		this.oriBmTime = oriBmTime;
	}
	public String getOriRunTime() {
		return oriRunTime;
	}
	public void setOriRunTime(String oriRunTime) {
		this.oriRunTime = oriRunTime;
	}
	public String getOriPlanTime() {
		return oriPlanTime;
	}
	public void setOriPlanTime(String oriPlanTime) {
		this.oriPlanTime = oriPlanTime;
	}
	public String getIsClose() {
		return isClose;
	}
	public void setIsClose(String isClose) {
		this.isClose = isClose;
	}
	public String getOrdNo() {
		return ordNo;
	}
	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}
	public String getPlanEtime() {
		return planEtime;
	}
	public void setPlanEtime(String planEtime) {
		this.planEtime = planEtime;
	}
	public String getPlanStime() {
		return planStime;
	}
	public void setPlanStime(String planStime) {
		this.planStime = planStime;
	}
	public String getBmCnt() {
		return bmCnt;
	}
	public void setBmCnt(String bmCnt) {
		this.bmCnt = bmCnt;
	}
	public String getRunRate() {
		return runRate;
	}
	public void setRunRate(String runRate) {
		this.runRate = runRate;
	}
	public String getBmTime() {
		return bmTime;
	}
	public void setBmTime(String bmTime) {
		this.bmTime = bmTime;
	}
	public String getRunTime() {
		return runTime;
	}
	public void setRunTime(String runTime) {
		this.runTime = runTime;
	}
	public String getPlanTime() {
		return planTime;
	}
	public void setPlanTime(String planTime) {
		this.planTime = planTime;
	}
	public String getWorkDate() {
		return workDate;
	}
	public void setWorkDate(String workDate) {
		this.workDate = workDate;
	}
	public String getPopLine() {
		return popLine;
	}
	public void setPopLine(String popLine) {
		this.popLine = popLine;
	}
	public String getPopDeptNo() {
		return popDeptNo;
	}
	public void setPopDeptNo(String popDeptNo) {
		this.popDeptNo = popDeptNo;
	}
	public String getPopPlant() {
		return popPlant;
	}
	public void setPopPlant(String popPlant) {
		this.popPlant = popPlant;
	}
	public String getLnrunlistId() {
		return lnrunlistId;
	}
	public void setLnrunlistId(String lnrunlistId) {
		this.lnrunlistId = lnrunlistId;
	}
	public String getPoplnrunlistId() {
		return poplnrunlistId;
	}
	public void setPoplnrunlistId(String poplnrunlistId) {
		this.poplnrunlistId = poplnrunlistId;
	}
	
	
}
