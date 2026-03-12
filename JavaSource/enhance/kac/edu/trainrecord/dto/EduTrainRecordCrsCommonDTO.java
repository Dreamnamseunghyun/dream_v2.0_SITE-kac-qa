package enhance.kac.edu.trainrecord.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련기록부 교육과정 dto
 * @author  hyosung
 * @version $Id: EduTrainRecordCrsCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduTrainRecordCrsCommonDTO extends BaseDTO
{
    /** 사원 ID */
    private String empId            = "";
    /** 교육과정 ID */
    private String eduUserPlanId    = "";
    
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
    public String getEduUserPlanId()
    {
        return eduUserPlanId;
    }
    public void setEduUserPlanId(String eduUserPlanId)
    {
        this.eduUserPlanId = eduUserPlanId;
    }
}
