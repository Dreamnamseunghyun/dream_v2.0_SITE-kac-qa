package enhance.kac.edu.trainrecord.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련기록부 업무이력 dto
 * @author  hyosung
 * @version $Id: EduTrainRecordWorkCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduTrainRecordWorkCommonDTO extends BaseDTO
{
    /** 사원 ID */
    private String empId            = "";
    /** 업무이력 ID */
    private String workTableId      = "";
    
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
    public String getWorkTableId()
    {
        return workTableId;
    }
    public void setWorkTableId(String workTableId)
    {
        this.workTableId = workTableId;
    }
}
