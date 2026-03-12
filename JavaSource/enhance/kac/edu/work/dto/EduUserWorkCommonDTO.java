package enhance.kac.edu.work.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 개인별근무표 CommonDTO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public class EduUserWorkCommonDTO extends BaseDTO
{
    /** 사원 ID */
    private String filterEmpId              = "";
    /** 사원명 */
    private String filterEmpName            = "";
    /** 부서 ID */
    private String filterDeptId             = "";
    /** 부서명 */
    private String filterDeptDesc           = "";
    /** 최초배정일 */
    private String filterFirstStartDate    = "";
    /** 최초배정일 */
    private String filterFirstEndDate      = "";
    /** 배정일 */
    private String filterWorkStartDate      = "";
    /** 배정일 */
    private String filterWorkEndDate        = "";
    /** 설비위치 ID */
    private String filterEqLocId            = "";
    /** 설비위치명 */
    private String filterEqLocDesc          = "";
    /** 근무그룹 */
    private String filterWorkGroup          = "";
    /** 근무그룹명 */
    private String filterWorkGroupDesc      = "";
    /** 근무조 */
    private String filterWorkTeam           = "";
    /** 근무조명 */
    private String filterWorkTeamDesc       = "";
    /** 근무종료일 null 확인컬림 (팝업용) */
    private String filterWorkEndDateNull	= "";
    /** 훈련계획 ID */
    private String workTableId              = "";
    /** 설비위치 ID */
    private String eqLocId                  = "";
    /** 근무배치타입 */
    private String assignType               = "";
    /** 사원 ID */
    private String empId                    = "";
    /** 근무일 */
    private String workDate                 = "";
    
    public String getFilterWorkEndDateNull() {
		return filterWorkEndDateNull;
	}
	public void setFilterWorkEndDateNull(String filterWorkEndDateNull) {
		this.filterWorkEndDateNull = filterWorkEndDateNull;
	}
	public String getFilterEmpId()
    {
        return filterEmpId;
    }
    public void setFilterEmpId(String filterEmpId)
    {
        this.filterEmpId = filterEmpId;
    }
    public String getFilterEmpName()
    {
        return filterEmpName;
    }
    public void setFilterEmpName(String filterEmpName)
    {
        this.filterEmpName = filterEmpName;
    }
    public String getFilterDeptId()
    {
        return filterDeptId;
    }
    public void setFilterDeptId(String filterDeptId)
    {
        this.filterDeptId = filterDeptId;
    }
    public String getFilterDeptDesc()
    {
        return filterDeptDesc;
    }
    public void setFilterDeptDesc(String filterDeptDesc)
    {
        this.filterDeptDesc = filterDeptDesc;
    }
    public String getFilterFirstStartDate()
    {
        return filterFirstStartDate;
    }
    public void setFilterFirstStartDate(String filterFirstStartDate)
    {
        this.filterFirstStartDate = filterFirstStartDate;
    }
    public String getFilterFirstEndDate()
    {
        return filterFirstEndDate;
    }
    public void setFilterFirstEndDate(String filterFirstEndDate)
    {
        this.filterFirstEndDate = filterFirstEndDate;
    }
    public String getFilterWorkStartDate()
    {
        return filterWorkStartDate;
    }
    public void setFilterWorkStartDate(String filterWorkStartDate)
    {
        this.filterWorkStartDate = filterWorkStartDate;
    }
    public String getFilterWorkEndDate()
    {
        return filterWorkEndDate;
    }
    public void setFilterWorkEndDate(String filterWorkEndDate)
    {
        this.filterWorkEndDate = filterWorkEndDate;
    }
    public String getFilterEqLocId()
    {
        return filterEqLocId;
    }
    public void setFilterEqLocId(String filterEqLocId)
    {
        this.filterEqLocId = filterEqLocId;
    }
    public String getFilterEqLocDesc()
    {
        return filterEqLocDesc;
    }
    public void setFilterEqLocDesc(String filterEqLocDesc)
    {
        this.filterEqLocDesc = filterEqLocDesc;
    }
    public String getFilterWorkGroup()
    {
        return filterWorkGroup;
    }
    public void setFilterWorkGroup(String filterWorkGroup)
    {
        this.filterWorkGroup = filterWorkGroup;
    }
    public String getFilterWorkGroupDesc()
    {
        return filterWorkGroupDesc;
    }
    public void setFilterWorkGroupDesc(String filterWorkGroupDesc)
    {
        this.filterWorkGroupDesc = filterWorkGroupDesc;
    }
    public String getFilterWorkTeam()
    {
        return filterWorkTeam;
    }
    public void setFilterWorkTeam(String filterWorkTeam)
    {
        this.filterWorkTeam = filterWorkTeam;
    }
    public String getFilterWorkTeamDesc()
    {
        return filterWorkTeamDesc;
    }
    public void setFilterWorkTeamDesc(String filterWorkTeamDesc)
    {
        this.filterWorkTeamDesc = filterWorkTeamDesc;
    }
    public String getWorkTableId()
    {
        return workTableId;
    }
    public void setWorkTableId(String workTableId)
    {
        this.workTableId = workTableId;
    }
    public String getEqLocId()
    {
        return eqLocId;
    }
    public void setEqLocId(String eqLocId)
    {
        this.eqLocId = eqLocId;
    }
    public String getAssignType()
    {
        return assignType;
    }
    public void setAssignType(String assignType)
    {
        this.assignType = assignType;
    }
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
    public String getWorkDate()
    {
        return workDate;
    }
    public void setWorkDate(String workDate)
    {
        this.workDate = CommonUtil.convertDate(workDate);
    }
}