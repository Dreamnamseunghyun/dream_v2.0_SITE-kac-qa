package enhance.kac.edu.work.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 개인별근무표 상세 DTO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public class EduUserWorkDetailDTO extends BaseDTO
{
    /** 사원 ID */
    private String empId              = "";
    /** 사원명 */
    private String empName            = "";
    /** 부서 ID */
    private String deptId             = "";
    /** 부서명 */
    private String deptDesc           = "";
    /** 최초배정일 */
    private String firstAssignDate    = "";
    /** 배정일 */
    private String workStartDate      = "";
    /** 배정종료일 */
    private String workEndDate        = "";
    /** 위치 */
    private String eqLocId            = "";
    /** 위치명 */
    private String eqLocDesc          = "";
    /** 근무그룹 */
    private String workGroup          = "";
    /** 근무그룹명 */
    private String workGroupDesc      = "";
    /** 근무조 */
    private String workTeam           = "";
    /** 근무조명 */
    private String workTeamDesc       = "";
    /** 비고 */
    private String remark             = "";
    /** 훈련계획 ID */
    private String workTableId        = "";
    /** 배정/파견 구분 */
    private String assignType         = "";
    /** 근무그룹 변경일 */
    private String workChangeDate     = "";
    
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
    public String getDeptId()
    {
        return deptId;
    }
    public void setDeptId(String deptId)
    {
        this.deptId = deptId;
    }
    public String getDeptDesc()
    {
        return deptDesc;
    }
    public void setDeptDesc(String deptDesc)
    {
        this.deptDesc = deptDesc;
    }
    public String getFirstAssignDate()
    {
        return firstAssignDate;
    }
    public void setFirstAssignDate(String firstAssignDate)
    {
        this.firstAssignDate = CommonUtil.convertDate(firstAssignDate);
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
    public String getEqLocId()
    {
        return eqLocId;
    }
    public void setEqLocId(String eqLocId)
    {
        this.eqLocId = eqLocId;
    }
    public String getEqLocDesc()
    {
        return eqLocDesc;
    }
    public void setEqLocDesc(String eqLocDesc)
    {
        this.eqLocDesc = eqLocDesc;
    }
    public String getWorkGroup()
    {
        return workGroup;
    }
    public void setWorkGroup(String workGroup)
    {
        this.workGroup = workGroup;
    }
    public String getWorkGroupDesc()
    {
        return workGroupDesc;
    }
    public void setWorkGroupDesc(String workGroupDesc)
    {
        this.workGroupDesc = workGroupDesc;
    }
    public String getWorkTeam()
    {
        return workTeam;
    }
    public void setWorkTeam(String workTeam)
    {
        this.workTeam = workTeam;
    }
    public String getWorkTeamDesc()
    {
        return workTeamDesc;
    }
    public void setWorkTeamDesc(String workTeamDesc)
    {
        this.workTeamDesc = workTeamDesc;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getWorkTableId()
    {
        return workTableId;
    }
    public void setWorkTableId(String workTableId)
    {
        this.workTableId = workTableId;
    }
    public String getAssignType()
    {
        return assignType;
    }
    public void setAssignType(String assignType)
    {
        this.assignType = assignType;
    }
    public String getWorkChangeDate()
    {
        return workChangeDate;
    }
    public void setWorkChangeDate(String workChangeDate)
    {
        this.workChangeDate = CommonUtil.convertDate(workChangeDate);
    }
}
