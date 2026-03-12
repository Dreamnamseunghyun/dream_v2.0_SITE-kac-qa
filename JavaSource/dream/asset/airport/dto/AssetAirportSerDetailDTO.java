package dream.asset.airport.dto;

import common.bean.BaseDTO;

/**
 * 항공정보통신시설 상세 dto
 * @author  kim21017
 * @version $Id: AssetAirportSerDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class AssetAirportSerDetailDTO extends BaseDTO
{
    /** 회사*/
    private String compNo                   ="";
    /** 항공정보통신시설 id */
    private String airportServiceId         = "";
    /** 공항정보Id*/
    private String airportId                ="";
	/** service Designation*/
    private String serviceDesign            ="";
    /** call Sign*/
    private String callSign                 ="";
    /** Frequence*/
    private String frequence                ="";
    /** Hours of Operation*/
    private String operHours                ="";
    /** remarks*/
    private String remark                   ="";
    /** 공항명*/
    private String description              ="";
    /** 공항코드*/
    private String airportCode              ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getAirportServiceId()
    {
        return airportServiceId;
    }
    public void setAirportServiceId(String airportServiceId)
    {
        this.airportServiceId = airportServiceId;
    }
    public String getAirportId()
    {
        return airportId;
    }
    public void setAirportId(String airportId)
    {
        this.airportId = airportId;
    }
    public String getServiceDesign()
    {
        return serviceDesign;
    }
    public void setServiceDesign(String serviceDesign)
    {
        this.serviceDesign = serviceDesign;
    }
    public String getCallSign()
    {
        return callSign;
    }
    public void setCallSign(String callSign)
    {
        this.callSign = callSign;
    }
    public String getFrequence()
    {
        return frequence;
    }
    public void setFrequence(String frequence)
    {
        this.frequence = frequence;
    }
    public String getOperHours()
    {
        return operHours;
    }
    public void setOperHours(String operHours)
    {
        this.operHours = operHours;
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