package dream.work.pmi.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 점검작업 - 상세 DTO
 * @author  kim21017
 * @version $Id: WorkPmiDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class WorkPmiFInsDetailDTO extends BaseDTO
{
	/** 점검작업Id */
	private String pminslistId 		= "";
	/** 점검스케쥴Id */
	private String pminsschedId 	= "";
	/** 점검ID */
	private String pmId				= "";
	/** 설비ID */
	private String equipId 			= "";
	/** 점검항공기 */
	private String aircraft 		= "";
	/** 수검자 */
	private String examiner         = "";
	/** 비행검사 장비조정 내용 */
	private String uniqueness 		= "";
	/** 식별ID */
	private String identification	= "";
	/** 시설주 */
	private String owner 			= "";
	/** 제한사항 */
	private String limitation 		= "";
	/** 검사관 */
	private String inspector 		= "";
	/** 조종사 */
	private String pilot 			= "";
	/** 작업일자 시작일 */
	private String startDate 		= "";
	/** 작업시간 시작시간 */
	private String startTime		= "";
	/** 작업일자 종료일 */
	private String endDate 			= "";
	/** 작업시간 종료시간 */
	private String endTime 			= "";
	/** 다음검사만기일자 */
	private String nextDueDate		= "";
	/** 검사장비 */
	private String fcInspected		= "";
	/** 장비상태 */
	private String general 			= "";
	/** 비행시간 */
	private String flyTime 			= "";
	
	public String getFlyTime() {
		return flyTime;
	}
	public void setFlyTime(String flyTime) {
		this.flyTime = CommonUtil.convertMoney(flyTime);
	}
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = CommonUtil.convertTime(startTime);
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = CommonUtil.convertTime(endTime);
	}
	public String getNextDueDate() {
		return nextDueDate;
	}
	public void setNextDueDate(String nextDueDate) {
		this.nextDueDate = CommonUtil.convertDate(nextDueDate);
	}
	public String getFcInspected() {
		return fcInspected;
	}
	public void setFcInspected(String fcInspected) {
		this.fcInspected = fcInspected;
	}
	public String getGeneral() {
		return general;
	}
	public void setGeneral(String general) {
		this.general = general;
	}
	public String getPminslistId() {
		return pminslistId;
	}
	public void setPminslistId(String pminslistId) {
		this.pminslistId = pminslistId;
		super.setAuditKey(pminslistId);
	}
	public String getPminsschedId() {
		return pminsschedId;
	}
	public void setPminsschedId(String pminsschedId) {
		this.pminsschedId = pminsschedId;
	}
	public String getPmId() {
		return pmId;
	}
	public void setPmId(String pmId) {
		this.pmId = pmId;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getAircraft() {
		return aircraft;
	}
	public void setAircraft(String aircraft) {
		this.aircraft = aircraft;
	}
	public String getExaminer() {
		return examiner;
	}
	public void setExaminer(String examiner) {
		this.examiner = examiner;
	}
	public String getUniqueness() {
		return uniqueness;
	}
	public void setUniqueness(String uniqueness) {
		this.uniqueness = uniqueness;
	}
	public String getIdentification() {
		return identification;
	}
	public void setIdentification(String identification) {
		this.identification = identification;
	}
	public String getOwner() {
		return owner;
	}
	public void setOwner(String owner) {
		this.owner = owner;
	}
	public String getLimitation() {
		return limitation;
	}
	public void setLimitation(String limitation) {
		this.limitation = limitation;
	}
	public String getInspector() {
		return inspector;
	}
	public void setInspector(String inspector) {
		this.inspector = inspector;
	}
	public String getPilot() {
		return pilot;
	}
	public void setPilot(String pilot) {
		this.pilot = pilot;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = CommonUtil.convertDate(startDate);
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = CommonUtil.convertDate(endDate);
	}
}
