package enhance.kac.edu.mng.tool.dto;

import common.bean.BaseDTO;

public class EduMngToolDetailDTO extends BaseDTO
{
    /** ID */
    private String eduToolId    = "";
    /** 교육교재명 */
    private String toolDesc     = "";
    /** 구분 */
    private String toolType     = "";
    /** 구분 */
    private String toolTypeDesc = "";
    /** 대상공항 */
    private String airport      = "";
    /** 비고 */
    private String remark       = "";
    
    public String getEduToolId()
    {
        return eduToolId;
    }
    public void setEduToolId(String eduToolId)
    {
        this.eduToolId = eduToolId;
    }
    public String getToolDesc()
    {
        return toolDesc;
    }
    public void setToolDesc(String toolDesc)
    {
        this.toolDesc = toolDesc;
    }
    public String getToolType()
    {
        return toolType;
    }
    public void setToolType(String toolType)
    {
        this.toolType = toolType;
    }
    public String getToolTypeDesc()
    {
        return toolTypeDesc;
    }
    public void setToolTypeDesc(String toolTypeDesc)
    {
        this.toolTypeDesc = toolTypeDesc;
    }
    public String getAirport()
    {
        return airport;
    }
    public void setAirport(String airport)
    {
        this.airport = airport;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
}
