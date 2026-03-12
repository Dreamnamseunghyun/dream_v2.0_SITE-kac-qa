package enhance.kac.edu.mng.tool.dto;

import common.bean.BaseDTO;

public class EduMngToolCommonDTO extends BaseDTO
{
    /** 구분 */
    private String filterToolType       = "";
    /** 구분명 */
    private String filterToolTypeDesc   = "";
    /** 대상공항 */
    private String filterAirport        = "";
    /** 교육교재명 */
    private String filterToolDesc       = "";
    /** ID */
    private String eduToolId            = "";
    
    public String getFilterToolType()
    {
        return filterToolType;
    }
    public void setFilterToolType(String filterToolType)
    {
        this.filterToolType = filterToolType;
    }
    public String getFilterToolTypeDesc()
    {
        return filterToolTypeDesc;
    }
    public void setFilterToolTypeDesc(String filterToolTypeDesc)
    {
        this.filterToolTypeDesc = filterToolTypeDesc;
    }
    public String getFilterAirport()
    {
        return filterAirport;
    }
    public void setFilterAirport(String filterAirport)
    {
        this.filterAirport = filterAirport;
    }
    public String getFilterToolDesc()
    {
        return filterToolDesc;
    }
    public void setFilterToolDesc(String filterToolDesc)
    {
        this.filterToolDesc = filterToolDesc;
    }
    public String getEduToolId()
    {
        return eduToolId;
    }
    public void setEduToolId(String eduToolId)
    {
        this.eduToolId = eduToolId;
    }
}
