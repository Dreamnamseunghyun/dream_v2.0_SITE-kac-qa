package enhance.kac.edu.mng.past.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

public class EduMngPastDetailDTO extends BaseDTO
{
    /** ID */
    private String workHistTimeId   = "";
    /** description */
    private String description      = "";
    /** 시작일 */
    private String workStartDate    = "";
    /** 종료일 */
    private String workEndDate      = "";
    /** 근무일 */
    private String workDate         = "";
    /** 성명ID*/
    private String empId            = "";
    /** 성명*/
    private String empName          = "";
    /** 시설종류 ID */
    private String eqCtgId          = "";
    /** 시설종류 */
    private String eqCtgDesc        = "";
    /** 시설종류 */
    private String eqCtgFullDesc    = "";
    /** 비고 */
    private String remark           = "";
    /** 근무시작 */
    private String workTime         = "";
    /** 부서명*/
    private String deptDesc         = "";
    
    public String getWorkHistTimeId()
    {
        return workHistTimeId;
    }
    public void setWorkHistTimeId(String workHistTimeId)
    {
        this.workHistTimeId = workHistTimeId;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getWorkStartDate()
    {
        return workStartDate;
    }
    public void setWorkStartDate(String workStartDate)
    {
        this.workStartDate = CommonUtil.convertDate(workStartDate);
    }
    public String getWorkEndDate()
    {
        return workEndDate;
    }
    public void setWorkEndDate(String workEndDate)
    {
        this.workEndDate = CommonUtil.convertDate(workEndDate);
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
    public String getEmpName()
    {
        return empName;
    }
    public void setEmpName(String empName)
    {
        this.empName = empName;
    }
    public String getEqCtgId()
    {
        return eqCtgId;
    }
    public void setEqCtgId(String eqCtgId)
    {
        this.eqCtgId = eqCtgId;
    }
    public String getEqCtgDesc()
    {
        return eqCtgDesc;
    }
    public void setEqCtgDesc(String eqCtgDesc)
    {
        this.eqCtgDesc = eqCtgDesc;
    }
    public String getEqCtgFullDesc()
    {
        return eqCtgFullDesc;
    }
    public void setEqCtgFullDesc(String eqCtgFullDesc)
    {
        this.eqCtgFullDesc = eqCtgFullDesc;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getWorkTime()
    {
        return workTime;
    }
    public void setWorkTime(String workTime)
    {
        this.workTime = workTime;
    }
    public String getDeptDesc()
    {
        return deptDesc;
    }
    public void setDeptDesc(String deptDesc)
    {
        this.deptDesc = deptDesc;
    }
}
