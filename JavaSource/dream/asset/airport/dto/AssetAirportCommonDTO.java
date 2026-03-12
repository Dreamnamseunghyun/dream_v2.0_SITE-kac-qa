package dream.asset.airport.dto;

import common.bean.BaseDTO;

/**
 * 공항현황 공통
 * @author  kim21017
 * @version $Id: AssetAirportCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class AssetAirportCommonDTO extends BaseDTO
{
	/** 공항ID */
	private String airportId 				= "";
	/** 공항 */
    private String airportCode              = "";
    /** 필터 공항코드 */
    private String filterPlant              = "";
	/** 필터 공항명 */
	private String filterAirportDesc 		= "";
	/** 필터 공항위치 */
	private String filterAirportLoc 		= "";
	/** 필터 공항ID */
	private String filterAirportId 			= "";
	/** filter ICAO 식별 */
	private String filterIcao               = "";
	
	public String getAirportId() {
		return airportId;
	}
	public void setAirportId(String airportId) {
		this.airportId = airportId;
	}
	public String getFilterAirportDesc() {
		return filterAirportDesc;
	}
	public void setFilterAirportDesc(String filterAirportDesc) {
		this.filterAirportDesc = filterAirportDesc;
	}
	public String getFilterAirportLoc() {
		return filterAirportLoc;
	}
	public void setFilterAirportLoc(String filterAirportLoc) {
		this.filterAirportLoc = filterAirportLoc;
	}
	public String getFilterAirportId() {
		return filterAirportId;
	}
	public void setFilterAirportId(String filterAirportId) {
		this.filterAirportId = filterAirportId;
	}
    public String getAirportCode() {
		return airportCode;
	}
	public void setAirportCode(String airportCode) {
		this.airportCode = airportCode;
	}
	public String getFilterPlant()
    {
        return filterPlant;
    }
    public void setFilterPlant(String filterPlant)
    {
        this.filterPlant = filterPlant;
    }
    public String getFilterIcao()
    {
        return filterIcao;
    }
    public void setFilterIcao(String filterIcao)
    {
        this.filterIcao = filterIcao;
    }
}
