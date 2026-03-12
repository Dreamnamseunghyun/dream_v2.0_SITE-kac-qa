package enhance.kac.edu.yearplan.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련계획  리스트 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class EduYearPlanCrsListDTO extends BaseDTO
{
	/** 점검Id */
	private String eduCrsId			= "";

    public String getEduCrsId()
    {
        return eduCrsId;
    }

    public void setEduCrsId(String eduCrsId)
    {
        this.eduCrsId = eduCrsId;
    }
	
	
}
