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
public class MaEqNaviMstrDetailDTO extends BaseDTO
{
	/** 작성자 직책 */
	private String creuserPosition = "";
	/** 작성자 성명 */
	private String creBy = "";
	/** 작성일자 */
	private String creDate = "";
	/** 추가기록자료 */
	private String addRemark = "";
	/** 시설소유주 */
	private String eqOwner = "";
	/** 신설후 NOTAM 내역 */
	private String notam = "";
	/** 제어시설 위치 */
	private String cntreqLoc = "";
	/** 무선국 주파수 */
	private String radiostFreq = "";
	/** 무선국시설명 */
	private String radiostDesc = "";
	/** 유지보수소(연락처) */
	private String maintenancePhone = "";
	/** 유지보수책임자 */
	private String maintenanceManager = "";
	/** 주요도시로부터 */
	private String lenFromCity = "";
	/** 공항으로부터 */
	private String lenFromAirport = "";
	/** 활주로 말단 거리(m) */
	private String rwyEndLen = "";
	/** 활주로 중심 거리(m) */
	private String rwyCenterLen = "";
	/** 표고 */
	private String altitude = "";
	/** 좌표(WGS-84) 경도 */
	private String longitude = "";
	/** 좌표(WGS-84) 위도 */
	private String latitude = "";
	/** 운영개시검사시 특이사항 */
	private String operinspRemark = "";
	/** 운영개시검사 합격일자 */
	private String operinspPassDate = "";
	/** 최초 항행시설 조정시 특이사항 */
	private String firstAdjRemark = "";
	/** 운용(신설/개량) 일자 */
	private String runDate = "";
	/** 항행시설명 */
	private String eqDesc = "";
	/** 지역명(설치위치) */
	private String airportLoc = "";
	/** 공항명 또는 무선표지소명 */
	private String finsAirportDesc = "";
	/** 비행검사대상여부 */
	private String isFins = "";
	/** 기능 */
	private String radiostFunc = "";
	/** 무선국검사기관 */
	private String radiostInspAgency = "";
	/** 무선국최종검사일 */
	private String radiostLastInspDate = "";
	/** 무선국유효기간 */
	private String radiostValPeriod = "";
	/** 무선국검사주기(연) */
	private String radiostInspCycle = "";
	/** 무선국검사주기(연) */
	private String radiostInspCycleDesc = "";
	/** 무선국허가일자 */
	private String radiostPmDate = "";
	/** 전파형식 */
	private String waveType = "";
	/** 안테나형식 */
	private String antennaType = "";
	/** 식별부호/호출부호 */
	private String callSign = "";
	/** 출력 */
	private String output = "";
	/** 내용연수 */
	private String useYear = "";
	/** 채널 */
	private String channel = "";
	/** 주파수 */
	private String frequency = "";
	/** 무선국허가번호 */
	private String radiostLicenseNo = "";
	/** 무선국종별 */
	private String radiostType = "";
	/** 무선국시설여부 */
	private String isRadiost = "";
	/** 설비 ID */
	private String equipId = "";
	/** 회사코드 */
	private String compNo = "";
	/** 주기 */
	private String cycle   ="";
	/** 주기 */
	private String cycleDesc   ="";
	/** 주기타입*/
	private String periodType      ="";
	/** 주기타입명*/
	private String periodTypeDesc          ="";
	
	private String radiostperiodTypeDesc	= "";
	
	private String radiostperiodType		= "";
	/** 성능확인점검여부 */
	private String isFunc		= "";
	/** 성능검사주기 */
	private String funcCycle	= "";
	/** 성능검사주기 */
	private String funcCycleDesc	= "";
	/** 성능검사주기타입 */
	private String funcPeriodType		= "";
	/** 성능검사주기타입명 */
	private String funcPeriodTypeDesc	= "";
	/** 성능검사주차  */
	private String funcWeekNd			= "";
	/** 성능검사요일  */
	private String funcDow				= "";
	
	private String funcDowDesc			= "";
	
	/** 최종비행검사수검일 */
	private String finalFinsDate        = "";
	
	public String getRadiostInspCycleDesc() {
		return radiostInspCycleDesc;
	}
	public void setRadiostInspCycleDesc(String radiostInspCycleDesc) {
		this.radiostInspCycleDesc = radiostInspCycleDesc;
	}
	public String getCycleDesc() {
		return cycleDesc;
	}
	public void setCycleDesc(String cycleDesc) {
		this.cycleDesc = cycleDesc;
	}
	public String getFuncCycleDesc() {
		return funcCycleDesc;
	}
	public void setFuncCycleDesc(String funcCycleDesc) {
		this.funcCycleDesc = funcCycleDesc;
	}
	public String getFinalFinsDate() {
		return finalFinsDate;
	}
	public void setFinalFinsDate(String finalFinsDate) {
		this.finalFinsDate = finalFinsDate;
	}
	public String getFuncDowDesc() {
		return funcDowDesc;
	}
	public void setFuncDowDesc(String funcDowDesc) {
		this.funcDowDesc = funcDowDesc;
	}
	public String getIsFunc() {
		return isFunc;
	}
	public void setIsFunc(String isFunc) {
		this.isFunc = isFunc;
	}
	public String getFuncCycle() {
		return funcCycle;
	}
	public void setFuncCycle(String funcCycle) {
		this.funcCycle = funcCycle;
	}
	public String getFuncPeriodType() {
		return funcPeriodType;
	}
	public void setFuncPeriodType(String funcPeriodType) {
		this.funcPeriodType = funcPeriodType;
	}
	public String getFuncPeriodTypeDesc() {
		return funcPeriodTypeDesc;
	}
	public void setFuncPeriodTypeDesc(String funcPeriodTypeDesc) {
		this.funcPeriodTypeDesc = funcPeriodTypeDesc;
	}
	public String getFuncWeekNd() {
		return funcWeekNd;
	}
	public void setFuncWeekNd(String funcWeekNd) {
		this.funcWeekNd = funcWeekNd;
	}
	public String getFuncDow() {
		return funcDow;
	}
	public void setFuncDow(String funcDow) {
		this.funcDow = funcDow;
	}
	public String getRadiostperiodTypeDesc() {
		return radiostperiodTypeDesc;
	}
	public void setRadiostperiodTypeDesc(String radiostperiodTypeDesc) {
		this.radiostperiodTypeDesc = radiostperiodTypeDesc;
	}
	public String getRadiostperiodType() {
		return radiostperiodType;
	}
	public void setRadiostperiodType(String radiostperiodType) {
		this.radiostperiodType = radiostperiodType;
	}
	public String getCreuserPosition() {
		return creuserPosition;
	}
	public void setCreuserPosition(String creuserPosition) {
		this.creuserPosition = creuserPosition;
	}
	public String getCreBy() {
		return creBy;
	}
	public void setCreBy(String creBy) {
		this.creBy = creBy;
	}
	public String getCreDate() {
		return creDate;
	}
	public void setCreDate(String creDate) {
		this.creDate = CommonUtil.convertDate(creDate);
	}
	public String getAddRemark() {
		return addRemark;
	}
	public void setAddRemark(String addRemark) {
		this.addRemark = addRemark;
	}
	public String getEqOwner() {
		return eqOwner;
	}
	public void setEqOwner(String eqOwner) {
		this.eqOwner = eqOwner;
	}
	public String getNotam() {
		return notam;
	}
	public void setNotam(String notam) {
		this.notam = notam;
	}
	public String getCntreqLoc() {
		return cntreqLoc;
	}
	public void setCntreqLoc(String cntreqLoc) {
		this.cntreqLoc = cntreqLoc;
	}
	public String getRadiostFreq() {
		return radiostFreq;
	}
	public void setRadiostFreq(String radiostFreq) {
		this.radiostFreq = radiostFreq;
	}
	public String getRadiostDesc() {
		return radiostDesc;
	}
	public void setRadiostDesc(String radiostDesc) {
		this.radiostDesc = radiostDesc;
	}
	public String getMaintenancePhone() {
		return maintenancePhone;
	}
	public void setMaintenancePhone(String maintenancePhone) {
		this.maintenancePhone = maintenancePhone;
	}
	public String getMaintenanceManager() {
		return maintenanceManager;
	}
	public void setMaintenanceManager(String maintenanceManager) {
		this.maintenanceManager = maintenanceManager;
	}
	public String getLenFromCity() {
		return lenFromCity;
	}
	public void setLenFromCity(String lenFromCity) {
		this.lenFromCity = lenFromCity;
	}
	public String getLenFromAirport() {
		return lenFromAirport;
	}
	public void setLenFromAirport(String lenFromAirport) {
		this.lenFromAirport = lenFromAirport;
	}
	public String getRwyEndLen() {
		return rwyEndLen;
	}
	public void setRwyEndLen(String rwyEndLen) {
		this.rwyEndLen = rwyEndLen;
	}
	public String getRwyCenterLen() {
		return rwyCenterLen;
	}
	public void setRwyCenterLen(String rwyCenterLen) {
		this.rwyCenterLen = rwyCenterLen;
	}
	public String getAltitude() {
		return altitude;
	}
	public void setAltitude(String altitude) {
		this.altitude = altitude;
	}
	public String getLongitude() {
		return longitude;
	}
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}
	public String getLatitude() {
		return latitude;
	}
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}
	public String getOperinspRemark() {
		return operinspRemark;
	}
	public void setOperinspRemark(String operinspRemark) {
		this.operinspRemark = operinspRemark;
	}
	public String getOperinspPassDate() {
		return operinspPassDate;
	}
	public void setOperinspPassDate(String operinspPassDate) {
		this.operinspPassDate = CommonUtil.convertDate(operinspPassDate);
	}
	public String getFirstAdjRemark() {
		return firstAdjRemark;
	}
	public void setFirstAdjRemark(String firstAdjRemark) {
		this.firstAdjRemark = firstAdjRemark;
	}
	public String getRunDate() {
		return runDate;
	}
	public void setRunDate(String runDate) {
		this.runDate = CommonUtil.convertDate(runDate);
	}
	public String getEqDesc() {
		return eqDesc;
	}
	public void setEqDesc(String eqDesc) {
		this.eqDesc = eqDesc;
	}
	public String getAirportLoc() {
		return airportLoc;
	}
	public void setAirportLoc(String airportLoc) {
		this.airportLoc = airportLoc;
	}
	public String getFinsAirportDesc() {
		return finsAirportDesc;
	}
	public void setFinsAirportDesc(String finsAirportDesc) {
		this.finsAirportDesc = finsAirportDesc;
	}
	public String getIsFins() {
		return isFins;
	}
	public void setIsFins(String isFins) {
		this.isFins = isFins;
	}
	public String getRadiostFunc() {
		return radiostFunc;
	}
	public void setRadiostFunc(String radiostFunc) {
		this.radiostFunc = radiostFunc;
	}
	public String getRadiostInspAgency() {
		return radiostInspAgency;
	}
	public void setRadiostInspAgency(String radiostInspAgency) {
		this.radiostInspAgency = radiostInspAgency;
	}
	public String getRadiostLastInspDate() {
		return radiostLastInspDate;
	}
	public void setRadiostLastInspDate(String radiostLastInspDate) {
		this.radiostLastInspDate = CommonUtil.convertDate(radiostLastInspDate);
	}
	public String getRadiostValPeriod() {
		return radiostValPeriod;
	}
	public void setRadiostValPeriod(String radiostValPeriod) {
		this.radiostValPeriod = CommonUtil.convertDate(radiostValPeriod);
	}
	public String getRadiostInspCycle() {
		return radiostInspCycle;
	}
	public void setRadiostInspCycle(String radiostInspCycle) {
		this.radiostInspCycle = radiostInspCycle;
	}
	public String getRadiostPmDate() {
		return radiostPmDate;
	}
	public void setRadiostPmDate(String radiostPmDate) {
		this.radiostPmDate = CommonUtil.convertDate(radiostPmDate);
	}
	public String getWaveType() {
		return waveType;
	}
	public void setWaveType(String waveType) {
		this.waveType = waveType;
	}
	public String getAntennaType() {
		return antennaType;
	}
	public void setAntennaType(String antennaType) {
		this.antennaType = antennaType;
	}
	public String getCallSign() {
		return callSign;
	}
	public void setCallSign(String callSign) {
		this.callSign = callSign;
	}
	public String getOutput() {
		return output;
	}
	public void setOutput(String output) {
		this.output = output;
	}
	public String getUseYear() {
		return useYear;
	}
	public void setUseYear(String useYear) {
		this.useYear = useYear;
	}
	public String getChannel() {
		return channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}
	public String getFrequency() {
		return frequency;
	}
	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}
	public String getRadiostLicenseNo() {
		return radiostLicenseNo;
	}
	public void setRadiostLicenseNo(String radiostLicenseNo) {
		this.radiostLicenseNo = radiostLicenseNo;
	}
	public String getRadiostType() {
		return radiostType;
	}
	public void setRadiostType(String radiostType) {
		this.radiostType = radiostType;
	}
	public String getIsRadiost() {
		return isRadiost;
	}
	public void setIsRadiost(String isRadiost) {
		this.isRadiost = isRadiost;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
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
}
