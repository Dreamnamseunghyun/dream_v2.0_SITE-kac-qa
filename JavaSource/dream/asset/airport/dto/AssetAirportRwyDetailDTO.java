package dream.asset.airport.dto;

import common.bean.BaseDTO;

/**
 * 항공등화시설 상세 dto
 * @author  kim21017
 * @version $Id: AssetAirportRwyDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class AssetAirportRwyDetailDTO extends BaseDTO
{
    /** 회사*/
    private String compNo               ="";
    /** 항공등화시설 id */
    private String airportrwyId         = "";
    /** 공항정보Id*/
    private String airportId            ="";
	/** Rwy*/
    private String rwy                  ="";
    /** Apch lgt type len intst*/
	private String apchlgtType          ="";
	/** THRLGT Color Wbar*/
	private String thrlgtColor          ="";
	/** vasis(MEHT) PAPi*/
	private String vasisPapi            ="";
	/** tdzlgtLen*/
	private String tdzlgtLen            ="";
	/** rwy Center Line LGT LEN Spacing Color, ints*/
	private String centerSpec           ="";
	/** edge Spec*/
	private String edgeSpec             ="";
	/** end Color*/
	private String endColor             ="";
	/** lgt Spec*/
	private String lgtSpec              ="";
	/** remark*/
	private String remark               ="";
	/** 공항명*/
	private String description          ="";
	/** 공항코드*/
    private String airportCode          ="";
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
  
    public String getAirportId()
    {
        return airportId;
    }
    public void setAirportId(String airportId)
    {
        this.airportId = airportId;
    }
    public String getRwy()
    {
        return rwy;
    }
    public void setRwy(String rwy)
    {
        this.rwy = rwy;
    }
    public String getApchlgtType()
    {
        return apchlgtType;
    }
    public void setApchlgtType(String apchlgtType)
    {
        this.apchlgtType = apchlgtType;
    }
    public String getThrlgtColor()
    {
        return thrlgtColor;
    }
    public void setThrlgtColor(String thrlgtColor)
    {
        this.thrlgtColor = thrlgtColor;
    }
    public String getVasisPapi()
    {
        return vasisPapi;
    }
    public void setVasisPapi(String vasisPapi)
    {
        this.vasisPapi = vasisPapi;
    }
    public String getTdzlgtLen()
    {
        return tdzlgtLen;
    }
    public void setTdzlgtLen(String tdzlgtLen)
    {
        this.tdzlgtLen = tdzlgtLen;
    }
    public String getCenterSpec()
    {
        return centerSpec;
    }
    public void setCenterSpec(String centerSpec)
    {
        this.centerSpec = centerSpec;
    }
    public String getEdgeSpec()
    {
        return edgeSpec;
    }
    public void setEdgeSpec(String edgeSpec)
    {
        this.edgeSpec = edgeSpec;
    }
    public String getEndColor()
    {
        return endColor;
    }
    public void setEndColor(String endColor)
    {
        this.endColor = endColor;
    }
    public String getLgtSpec()
    {
        return lgtSpec;
    }
    public void setLgtSpec(String lgtSpec)
    {
        this.lgtSpec = lgtSpec;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
	public String getAirportCode() {
		return airportCode;
	}
	public void setAirportCode(String airportCode) {
		this.airportCode = airportCode;
	}
    
}