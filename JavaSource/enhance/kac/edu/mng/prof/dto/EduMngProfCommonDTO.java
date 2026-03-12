package enhance.kac.edu.mng.prof.dto;

import common.bean.BaseDTO;

/**
 * 교수목록 dto
 * @author  hyosung
 * @version $Id: EduMngProfCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduMngProfCommonDTO extends BaseDTO
{
	/** 회사번호 */
    private String compNo                   ="";
    /** 교수ID*/
    private String eduProfId                ="";
    /** 교수NO */
    private String eduProfNo                ="";
    /** 성명ID*/
    private String empId                    ="";
    /** 성명*/
    private String empName                  ="";
    /** 교육부서ID*/
    private String eduDeptId                =""; 
    /** 교육부서명*/
    private String eduDeptDesc              ="";
    /** 담당업무*/
    private String respWork                 ="";
    /** 담당교수여부 */
    private String filterIsCharge           ="";
    /** 담당교수여부 */
    private String filterIsChargeDesc       ="";

    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getEduProfId()
    {
        return eduProfId;
    }
    public void setEduProfId(String eduProfId)
    {
        this.eduProfId = eduProfId;
    }
    public String getEduProfNo()
    {
        return eduProfNo;
    }
    public void setEduProfNo(String eduProfNo)
    {
        this.eduProfNo = eduProfNo;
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
    public String getEduDeptId()
    {
        return eduDeptId;
    }
    public void setEduDeptId(String eduDeptId)
    {
        this.eduDeptId = eduDeptId;
    }
    public String getEduDeptDesc()
    {
        return eduDeptDesc;
    }
    public void setEduDeptDesc(String eduDeptDesc)
    {
        this.eduDeptDesc = eduDeptDesc;
    }
    public String getRespWork()
    {
        return respWork;
    }
    public void setRespWork(String respWork)
    {
        this.respWork = respWork;
    }
    public String getFilterIsCharge()
    {
        return filterIsCharge;
    }
    public void setFilterIsCharge(String filterIsCharge)
    {
        this.filterIsCharge = filterIsCharge;
    }
    public String getFilterIsChargeDesc()
    {
        return filterIsChargeDesc;
    }
    public void setFilterIsChargeDesc(String filterIsChargeDesc)
    {
        this.filterIsChargeDesc = filterIsChargeDesc;
    }
}
