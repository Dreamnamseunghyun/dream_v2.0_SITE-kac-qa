package dream.asset.airport.dto;

import java.util.List;

import common.bean.BaseDTO;

/**
 * 공항현황 - 상세
 * @author  kim21017
 * @version $Id: AssetAirportDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class AssetAirportDetailDTO extends BaseDTO
{
	/** 공항ID */
	private String airportId 		= "";
	/** 공항명 */
	private String description 		= "";
	/** 공항위치 */
	private String airportLoc 		= "";
	/** ICAO 식별 */
	private String icao 			= "";
	/** ARP 위도 */
	private String arpLati 			= "";
	/** ARP 경도 */
	private String arpLong			= "";
	/** ARP 거리 */
	private String arpDist 			= "";
	/** 공항해발고도 */
	private String elevation 		= "";
	/** 지자기편차 */
	private String magvar 			= "";
	/** Annual Change */
	private String annualChange 	= "";
	/** 활주로번호 */
	private String runwayNo 		= "";
	/** Runway True Bearing */
	private String runwayTb 		= "";
	/** TH ELEV */
	private String thElev 			= "";
	/** TCH */
	private String tch				= "";
	/** 활주로길이 */
	private String runwayLen 		= "";
	/** THR Coordinates */
	private String thrRwyThr		= "";
	/** THR elevation */
	private String thrElevation		= "";
	/** Highest Elevation of TDZ */
	private String tdzElevation		= "";
	/** 용도 */
	private String usage			= "";
	/** 종류/범주 */
	private String category			= "";
	/** 착륙시설 */
	private String landingFacility	= "";
	/** 주파수 */
	private String frequence		= "";
	/** 채널 */
	private String channel			= "";
	/** 식별ID */
	private String identity			= "";
	/** 운용개시일 */
	private String runDate			= "";
	/** 최저착륙운고 */
	private String lowLandFt		= "";
	/** 최저착륙시정 */
	private String lowLandM			= "";
	/** 최저이륙운고 */
	private String lowTakeoffFt		= "";
	/** 최저이륙시정 */
	private String lowTakeoffM		= "";
	/** 착륙항공기 등급 */
	private String landedAircraftGd	= "";
	/** ILS/PAR/VGSI */
	private String coincidence		= "";
	/** Restricted */
	private String restricted		= "";
	/** 비고 */
	private String remark			= "";
	/** 공항코드*/
	private String airportCode      ="";
	/** 공항코드*/
	private String airportCodeDesc  ="";
	
	private List slideFileList          = null;
	
	public List getSlideFileList() {
		return slideFileList;
	}
	public void setSlideFileList(List slideFileList) {
		this.slideFileList = slideFileList;
	}
	public String getAirportId() {
		return airportId;
	}
	public void setAirportId(String airportId) {
		this.airportId = airportId;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getAirportLoc() {
		return airportLoc;
	}
	public void setAirportLoc(String airportLoc) {
		this.airportLoc = airportLoc;
	}
	public String getIcao() {
		return icao;
	}
	public void setIcao(String icao) {
		this.icao = icao;
	}
	public String getArpLati() {
		return arpLati;
	}
	public void setArpLati(String arpLati) {
		this.arpLati = arpLati;
	}
	public String getArpLong() {
		return arpLong;
	}
	public void setArpLong(String arpLong) {
		this.arpLong = arpLong;
	}
	public String getArpDist() {
		return arpDist;
	}
	public void setArpDist(String arpDist) {
		this.arpDist = arpDist;
	}
	public String getElevation() {
		return elevation;
	}
	public void setElevation(String elevation) {
		this.elevation = elevation;
	}
	public String getMagvar() {
		return magvar;
	}
	public void setMagvar(String magvar) {
		this.magvar = magvar;
	}
	public String getAnnualChange() {
		return annualChange;
	}
	public void setAnnualChange(String annualChange) {
		this.annualChange = annualChange;
	}
	public String getRunwayNo() {
		return runwayNo;
	}
	public void setRunwayNo(String runwayNo) {
		this.runwayNo = runwayNo;
	}
	public String getRunwayTb() {
		return runwayTb;
	}
	public void setRunwayTb(String runwayTb) {
		this.runwayTb = runwayTb;
	}
	public String getThElev() {
		return thElev;
	}
	public void setThElev(String thElev) {
		this.thElev = thElev;
	}
	public String getTch() {
		return tch;
	}
	public void setTch(String tch) {
		this.tch = tch;
	}
	public String getRunwayLen() {
		return runwayLen;
	}
	public void setRunwayLen(String runwayLen) {
		this.runwayLen = runwayLen;
	}
	public String getThrRwyThr() {
		return thrRwyThr;
	}
	public void setThrRwyThr(String thrRwyThr) {
		this.thrRwyThr = thrRwyThr;
	}
	public String getThrElevation() {
		return thrElevation;
	}
	public void setThrElevation(String thrElevation) {
		this.thrElevation = thrElevation;
	}
	public String getTdzElevation() {
		return tdzElevation;
	}
	public void setTdzElevation(String tdzElevation) {
		this.tdzElevation = tdzElevation;
	}
	public String getUsage() {
		return usage;
	}
	public void setUsage(String usage) {
		this.usage = usage;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getLandingFacility() {
		return landingFacility;
	}
	public void setLandingFacility(String landingFacility) {
		this.landingFacility = landingFacility;
	}
	public String getFrequence() {
		return frequence;
	}
	public void setFrequence(String frequence) {
		this.frequence = frequence;
	}
	public String getChannel() {
		return channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}
	public String getIdentity() {
		return identity;
	}
	public void setIdentity(String identity) {
		this.identity = identity;
	}
	public String getRunDate() {
		return runDate;
	}
	public void setRunDate(String runDate) {
		this.runDate = runDate;
	}
	public String getLowLandFt() {
		return lowLandFt;
	}
	public void setLowLandFt(String lowLandFt) {
		this.lowLandFt = lowLandFt;
	}
	public String getLowLandM() {
		return lowLandM;
	}
	public void setLowLandM(String lowLandM) {
		this.lowLandM = lowLandM;
	}
	public String getLowTakeoffFt() {
		return lowTakeoffFt;
	}
	public void setLowTakeoffFt(String lowTakeoffFt) {
		this.lowTakeoffFt = lowTakeoffFt;
	}
	public String getLowTakeoffM() {
		return lowTakeoffM;
	}
	public void setLowTakeoffM(String lowTakeoffM) {
		this.lowTakeoffM = lowTakeoffM;
	}
	public String getLandedAircraftGd() {
		return landedAircraftGd;
	}
	public void setLandedAircraftGd(String landedAircraftGd) {
		this.landedAircraftGd = landedAircraftGd;
	}
	public String getCoincidence() {
		return coincidence;
	}
	public void setCoincidence(String coincidence) {
		this.coincidence = coincidence;
	}
	public String getRestricted() {
		return restricted;
	}
	public void setRestricted(String restricted) {
		this.restricted = restricted;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getAirportCode() {
		return airportCode;
	}
	public void setAirportCode(String airportCode) {
		this.airportCode = airportCode;
	}
	public String getAirportCodeDesc() {
		return airportCodeDesc;
	}
	public void setAirportCodeDesc(String airportCodeDesc) {
		this.airportCodeDesc = airportCodeDesc;
	}
    
}
