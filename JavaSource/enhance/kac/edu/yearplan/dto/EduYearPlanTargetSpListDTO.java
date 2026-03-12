package enhance.kac.edu.yearplan.dto;

import common.bean.BaseDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class EduYearPlanTargetSpListDTO extends BaseDTO
{
    private String eduId               = "";
	private String eduSpecialId        = "";
	
    public String getEduId()
    {
        return eduId;
    }
    public void setEduId(String eduId)
    {
        this.eduId = eduId;
    }
    public String getEduSpecialId()
    {
        return eduSpecialId;
    }
    public void setEduSpecialId(String eduSpecialId)
    {
        this.eduSpecialId = eduSpecialId;
    }
}
