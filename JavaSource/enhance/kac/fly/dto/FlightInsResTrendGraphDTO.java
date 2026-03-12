package enhance.kac.fly.dto;

import common.bean.BaseDTO;

public class FlightInsResTrendGraphDTO extends BaseDTO
{
    private String compNo                   = "";
    
    private String flyinshdrId              = "";
    
    private String filterInsFromDate        = "";
    private String filterInsToDate          = "";
    
    private String filterFlyinsTypeId       = "";
    private String filterFlyinsTypeDesc     = "";
    
    private String filterEquipId            = "";
    private String filterEquipDesc          = "";
    
    private String filterFlyinsPointId      = "";
    private String filterFlyinsPointDesc    = "";
    
    private String param                    = "";

    public String getCompNo()
    {
        return compNo;
    }

    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }

    public String getFlyinshdrId()
    {
        return flyinshdrId;
    }

    public void setFlyinshdrId(String flyinshdrId)
    {
        this.flyinshdrId = flyinshdrId;
    }

    public String getFilterInsFromDate()
    {
        return filterInsFromDate;
    }

    public void setFilterInsFromDate(String filterInsFromDate)
    {
        this.filterInsFromDate = filterInsFromDate;
    }

    public String getFilterInsToDate()
    {
        return filterInsToDate;
    }

    public void setFilterInsToDate(String filterInsToDate)
    {
        this.filterInsToDate = filterInsToDate;
    }

    public String getFilterFlyinsTypeId()
    {
        return filterFlyinsTypeId;
    }

    public void setFilterFlyinsTypeId(String filterFlyinsTypeId)
    {
        this.filterFlyinsTypeId = filterFlyinsTypeId;
    }

    public String getFilterFlyinsTypeDesc()
    {
        return filterFlyinsTypeDesc;
    }

    public void setFilterFlyinsTypeDesc(String filterFlyinsTypeDesc)
    {
        this.filterFlyinsTypeDesc = filterFlyinsTypeDesc;
    }

    public String getFilterEquipId()
    {
        return filterEquipId;
    }

    public void setFilterEquipId(String filterEquipId)
    {
        this.filterEquipId = filterEquipId;
    }

    public String getFilterEquipDesc()
    {
        return filterEquipDesc;
    }

    public void setFilterEquipDesc(String filterEquipDesc)
    {
        this.filterEquipDesc = filterEquipDesc;
    }

    public String getFilterFlyinsPointId()
    {
        return filterFlyinsPointId;
    }

    public void setFilterFlyinsPointId(String filterFlyinsPointId)
    {
        this.filterFlyinsPointId = filterFlyinsPointId;
    }

    public String getFilterFlyinsPointDesc()
    {
        return filterFlyinsPointDesc;
    }

    public void setFilterFlyinsPointDesc(String filterFlyinsPointDesc)
    {
        this.filterFlyinsPointDesc = filterFlyinsPointDesc;
    }

    public String getParam()
    {
        return param;
    }

    public void setParam(String param)
    {
        this.param = param;
    }

}