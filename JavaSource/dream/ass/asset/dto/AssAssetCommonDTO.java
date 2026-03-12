package dream.ass.asset.dto;

import common.bean.BaseDTO;

/**
 * AssAsset Page - 공통 DTO
 * @author youngjoo38
 * @version $Id: AssAssetCommonDTO.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 *
 */
public class AssAssetCommonDTO extends BaseDTO
{
    /**Key 설비등급평가ID */ 
    private String eqasslistId                  = "";
    
    /**Filter 평가시작일자*/
    private String filterAssStartDate           = "";    
    /**Filter 평가종료일자*/
    private String filterAssEndDate             = "";    
    /**Filter 상태ID*/
    private String filterEqasslistStatusId      = "";    
    /**Filter 상태Desc*/
    private String filterEqasslistStatusDesc    = "";    
    /**Filter 설비ID*/
    private String filterEquipId                = "";    
    /**Filter 설비명*/
    private String filterEquipDesc              = "";    
    /**Filter 설비위치ID */
    private String filterEqLocId                = "";
    /**Filter 설비위치명 */ 
    private String filterEqLocDesc              = "";
    /**Filter 담당자ID */ 
    private String filterEmpId                  = "";
    /**Filter 담당자명 */ 
    private String filterEmpName                = "";
    /**Filter 평가등급ID */ 
    private String filterEqGradeId              = "";
    /**Filter 평가등급DESC */ 
    private String filterEqGradeDesc            = "";
    
    public String getFilterEqGradeId()
    {
        return filterEqGradeId;
    }
    public void setFilterEqGradeId(String filterEqGradeId)
    {
        this.filterEqGradeId = filterEqGradeId;
    }
    public String getFilterEqGradeDesc()
    {
        return filterEqGradeDesc;
    }
    public void setFilterEqGradeDesc(String filterEqGradeDesc)
    {
        this.filterEqGradeDesc = filterEqGradeDesc;
    }
    public String getEqasslistId()
    {
        return eqasslistId;
    }
    public void setEqasslistId(String eqasslistId)
    {
        this.eqasslistId = eqasslistId;
    }
    public String getFilterAssStartDate()
    {
        return filterAssStartDate;
    }
    public void setFilterAssStartDate(String filterAssStartDate)
    {
        this.filterAssStartDate = filterAssStartDate;
    }
    public String getFilterAssEndDate()
    {
        return filterAssEndDate;
    }
    public void setFilterAssEndDate(String filterAssEndDate)
    {
        this.filterAssEndDate = filterAssEndDate;
    }
    public String getFilterEqasslistStatusId()
    {
        return filterEqasslistStatusId;
    }
    public void setFilterEqasslistStatusId(String filterEqasslistStatusId)
    {
        this.filterEqasslistStatusId = filterEqasslistStatusId;
    }
    public String getFilterEqasslistStatusDesc()
    {
        return filterEqasslistStatusDesc;
    }
    public void setFilterEqasslistStatusDesc(String filterEqasslistStatusDesc)
    {
        this.filterEqasslistStatusDesc = filterEqasslistStatusDesc;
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
    public String getFilterEqLocId()
    {
        return filterEqLocId;
    }
    public void setFilterEqLocId(String filterEqLocId)
    {
        this.filterEqLocId = filterEqLocId;
    }
    public String getFilterEqLocDesc()
    {
        return filterEqLocDesc;
    }
    public void setFilterEqLocDesc(String filterEqLocDesc)
    {
        this.filterEqLocDesc = filterEqLocDesc;
    }
    public String getFilterEmpId()
    {
        return filterEmpId;
    }
    public void setFilterEmpId(String filterEmpId)
    {
        this.filterEmpId = filterEmpId;
    }
    public String getFilterEmpName()
    {
        return filterEmpName;
    }
    public void setFilterEmpName(String filterEmpName)
    {
        this.filterEmpName = filterEmpName;
    }

    
    
    
}
