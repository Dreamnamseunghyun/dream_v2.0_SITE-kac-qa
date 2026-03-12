package enhance.kac.edu.work.dto;

import common.bean.BaseDTO;

/**
 * 개인별근무표일정 CommonDTO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public class EduUserWorkDailyCommonDTO extends BaseDTO
{
    /** 개인별근무표 ID */
    private String workTableId  = "";
    /** 근무일 */
    private String workDate     = "";
    /** 사원 ID */
    private String empId        = "";
    
    public String getWorkTableId()
    {
        return workTableId;
    }
    public void setWorkTableId(String workTableId)
    {
        this.workTableId = workTableId;
    }
    public String getWorkDate()
    {
        return workDate;
    }
    public void setWorkDate(String workDate)
    {
        this.workDate = workDate;
    }
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
}