package dream.asset.airport.dto;

import common.bean.BaseDTO;

/**
 * 항공등화시설 목록 dto
 * @author  kim21017
 * @version $Id: AssetAirportRwyListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class AssetAirportRwyListDTO extends BaseDTO
{
	/** 회사*/
    private String compNo       ="";
    /** 항공등화시설 id */
    private String airportrwyId 	= "";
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
    public String getAirportrwyId()
    {
        return airportrwyId;
    }
    public void setAirportrwyId(String airportrwyId)
    {
        this.airportrwyId = airportrwyId;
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