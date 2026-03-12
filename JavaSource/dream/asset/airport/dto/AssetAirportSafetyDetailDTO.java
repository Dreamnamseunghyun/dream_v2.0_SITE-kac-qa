package dream.asset.airport.dto;

import common.bean.BaseDTO;

/**
 * 항공안전무선시설 상세 dto
 * @author  kim21017
 * @version $Id: AssetAirportSafetyDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class AssetAirportSafetyDetailDTO extends BaseDTO
{
    /** 회사*/
    private String compNo                   ="";
    /** 항공안전무선시설 id */
    private String airportLandingId         = "";
    /** 공항정보Id*/
    private String airportId                ="";
	/** Identification*/
    private String identification           ="";
    /** frequence   */
    private String frequence                ="";
    /** oper_hours*/
    private String operHours                ="";
    /** position*/
    private String position                 ="";
    /** elevation*/
    private String elevation                ="";
    /** remarks*/
    private String remark                   ="";
    /** 공항명*/
    private String description              =""; 
    /** 공항코드*/
    private String airportCode              ="";
    /** TypeAod*/
    private String typeAid                  ="";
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
    public String getAirportId()
    {
        return airportId;
    }
    public void setAirportId(String airportId)
    {
        this.airportId = airportId;
    }
    public String getIdentification()
    {
        return identification;
    }
    public void setIdentification(String identification)
    {
        this.identification = identification;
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
    public String getPosition()
    {
        return position;
    }
    public void setPosition(String position)
    {
        this.position = position;
    }
    public String getElevation()
    {
        return elevation;
    }
    public void setElevation(String elevation)
    {
        this.elevation = elevation;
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
	public String getTypeAid()
    {
        return typeAid;
    }
    public void setTypeAid(String typeAid)
    {
        this.typeAid = typeAid;
    }
}