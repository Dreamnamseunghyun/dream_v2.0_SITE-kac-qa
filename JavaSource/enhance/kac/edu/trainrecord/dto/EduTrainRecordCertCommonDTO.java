package enhance.kac.edu.trainrecord.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련기록부 자격 dto
 * @author  hyosung
 * @version $Id: EduTrainRecordCertCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduTrainRecordCertCommonDTO extends BaseDTO
{
    /** 사원 ID */
    private String empId            = "";
    /** 자격 ID */
    private String eduUsrCertId     = "";
    
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
    public String getEduUsrCertId()
    {
        return eduUsrCertId;
    }
    public void setEduUsrCertId(String eduUsrCertId)
    {
        this.eduUsrCertId = eduUsrCertId;
    }
}
