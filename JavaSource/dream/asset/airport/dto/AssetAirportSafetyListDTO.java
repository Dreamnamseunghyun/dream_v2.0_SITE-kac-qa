package dream.asset.airport.dto;

import common.bean.BaseDTO;

/**
 * 항공안전무선시설 목록 dto
 * @author  kim21017
 * @version $Id: AssetAirportSafetyListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class AssetAirportSafetyListDTO extends BaseDTO
{
	/** 회사*/
    private String compNo       ="";
    /** 항공안전무선시설 id */
    private String airportLandingId 	= "";
    /** 공항정보Id*/
    private String airporId     ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getAirportLandingId()
    {
        return airportLandingId;
    }
    public void setAirportLandingId(String airportLandingId)
    {
        this.airportLandingId = airportLandingId;
    }
    public String getAirporId()
    {
        return airporId;
    }
    public void setAirporId(String airporId)
    {
        this.airporId = airporId;
    }
}