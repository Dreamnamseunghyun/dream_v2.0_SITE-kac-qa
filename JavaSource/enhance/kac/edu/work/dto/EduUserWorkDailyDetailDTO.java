package enhance.kac.edu.work.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 개인별근무표일정 상세 DTO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public class EduUserWorkDailyDetailDTO extends BaseDTO
{
    /** 근무일 */
    private String workDate         = "";
    /** 근무시간종류 */
    private String workType         = "";
    /** 근무시간종류명 */
    private String workTypeDesc     = "";
    /** 근무시간 */
    private String workTime         = "";
    /** 사원 ID */
    private String empId            = "";
    /** 개인별근무표 ID */
    private String workTableId      = "";
    
    public String getWorkDate()
    {
        return workDate;
    }
    public void setWorkDate(String workDate)
    {
        this.workDate = CommonUtil.convertDate(workDate);
    }
    public String getWorkType()
    {
        return workType;
    }
    public void setWorkType(String workType)
    {
        this.workType = workType;
    }
    public String getWorkTypeDesc()
    {
        return workTypeDesc;
    }
    public void setWorkTypeDesc(String workTypeDesc)
    {
        this.workTypeDesc = workTypeDesc;
    }
    public String getWorkTime()
    {
        return workTime;
    }
    public void setWorkTime(String workTime)
    {
        this.workTime = workTime;
    }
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
