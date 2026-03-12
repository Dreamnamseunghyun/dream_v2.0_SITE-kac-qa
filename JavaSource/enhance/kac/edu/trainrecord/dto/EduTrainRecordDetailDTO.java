package enhance.kac.edu.trainrecord.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 교육훈련기록부 상세 dto
 * @author  hyosung
 * @version $Id: EduTrainRecordDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduTrainRecordDetailDTO extends BaseDTO
{
    /** 사원 ID */
    private String empId    = "";
    /** 사원명 */
    private String empName  = "";
    /** 부서 ID */
    private String deptId   = "";
    /** 부서명 */
    private String deptDesc = "";
    /** 직급 */
    private String grade    = "";
    /** 직위 */
    private String position = "";
    /** 임용일자 */
    private String hireDate = "";
    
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
    public String getGrade()
    {
        return grade;
    }
    public void setGrade(String grade)
    {
        this.grade = grade;
    }
    public String getPosition()
    {
        return position;
    }
    public void setPosition(String position)
    {
        this.position = position;
    }
    public String getHireDate()
    {
        return hireDate;
    }
    public void setHireDate(String hireDate)
    {
        this.hireDate = CommonUtil.convertDate(hireDate);
    }
}
