package enhance.kac.edu.yearplan.dto;

import common.bean.BaseDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class EduYearPlanTargetDetailDTO extends BaseDTO
{
    private String eduCrslstDesc        = "";
    private String eduCrslstTypeDesc    = "";
    private String eduTarget            = "";
    private String eduNumPeople         = "";
    private String eduNumTime           = ""; 
    private String remark               = ""; 
    private String eduCrslstId          = ""; 
    private String eduYearPlanId        = ""; 
    private String eduYearPlanTargetId  = "";
    
    public String getEduCrslstDesc()
    {
        return eduCrslstDesc;
    }
    public void setEduCrslstDesc(String eduCrslstDesc)
    {
        this.eduCrslstDesc = eduCrslstDesc;
    }
    public String getEduCrslstTypeDesc()
    {
        return eduCrslstTypeDesc;
    }
    public void setEduCrslstTypeDesc(String eduCrslstTypeDesc)
    {
        this.eduCrslstTypeDesc = eduCrslstTypeDesc;
    }
    public String getEduTarget()
    {
        return eduTarget;
    }
    public void setEduTarget(String eduTarget)
    {
        this.eduTarget = eduTarget;
    }
    public String getEduNumPeople()
    {
        return eduNumPeople;
    }
    public void setEduNumPeople(String eduNumPeople)
    {
        this.eduNumPeople = eduNumPeople;
    }
    public String getEduNumTime()
    {
        return eduNumTime;
    }
    public void setEduNumTime(String eduNumTime)
    {
        this.eduNumTime = eduNumTime;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getEduCrslstId()
    {
        return eduCrslstId;
    }
    public void setEduCrslstId(String eduCrslstId)
    {
        this.eduCrslstId = eduCrslstId;
    }
    public String getEduYearPlanId()
    {
        return eduYearPlanId;
    }
    public void setEduYearPlanId(String eduYearPlanId)
    {
        this.eduYearPlanId = eduYearPlanId;
    }
    public String getEduYearPlanTargetId()
    {
        return eduYearPlanTargetId;
    }
    public void setEduYearPlanTargetId(String eduYearPlanTargetId)
    {
        this.eduYearPlanTargetId = eduYearPlanTargetId;
    }
}
