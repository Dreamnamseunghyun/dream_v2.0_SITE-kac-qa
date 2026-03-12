package enhance.kac.fins.rslt.dto;

import common.bean.BaseDTO;

/**
 * 비행검사결과입력 - 목록 DTO
 * 
 * @author gnhan
 * @version $Id: KacFInsRsltInputListDTO.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since 1.0
 */
public class KacFInsRsltInputListDTO extends BaseDTO
{
    private String flyinshdrId             = "";
    private String filterStartDate         = "";
    private String filterEndDate           = "";
    private String filterFlyinsTypeId      = "";
    private String filterFlyinsTypeDesc    = "";
    private String filterEquipId           = "";
    private String filterEquipDesc         = "";

    public String getFlyinshdrId()
    {
        return flyinshdrId;
    }

    public void setFlyinshdrId(String flyinshdrId)
    {
        this.flyinshdrId = flyinshdrId;
    }

    public String getFilterStartDate()
    {
        return filterStartDate;
    }

    public void setFilterStartDate(String filterStartDate)
    {
        this.filterStartDate = filterStartDate;
    }

    public String getFilterEndDate()
    {
        return filterEndDate;
    }

    public void setFilterEndDate(String filterEndDate)
    {
        this.filterEndDate = filterEndDate;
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
}
