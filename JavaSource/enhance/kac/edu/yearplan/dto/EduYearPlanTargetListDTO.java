package enhance.kac.edu.yearplan.dto;

import common.bean.BaseDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class EduYearPlanTargetListDTO extends BaseDTO
{
	private String eduYearPlanTargetId = "";

    public String getEduYearPlanTargetId()
    {
        return eduYearPlanTargetId;
    }

    public void setEduYearPlanTargetId(String eduYearPlanTargetId)
    {
        this.eduYearPlanTargetId = eduYearPlanTargetId;
    }
}
