package enhance.kac.edu.mng.tch.dto;

import common.bean.BaseDTO;

/**
 * LOV교관관리  dto
 * @author  hyosung
 * @version $Id: LovEduMngTchListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovEduMngTchListDTO extends BaseDTO
{
    /**회사NO */
    private String compNo                       ="";
    /** 교관*/
    private String eduTchId                     ="";
    /** 교육과명id*/
    private String eduCrsLstId                  ="";
    /** 교육과정명*/
    private String trainDesc                    ="";
    /** 교관Id*/
    private String empId                        ="";
    /** 교관명*/
    private String empName                      ="";
    /** 자격증Id*/
    private String eduCrsCertId                 ="";
    /** 자격증명*/
    private String eduCrsCertDesc               ="";
    /** 부서 */
    private String deptId                       ="";
    /** 부서명 */
    private String deptDesc                     ="";
    
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getEduTchId()
    {
        return eduTchId;
    }
    public void setEduTchId(String eduTchId)
    {
        this.eduTchId = eduTchId;
    }
    public String getEduCrsLstId()
    {
        return eduCrsLstId;
    }
    public void setEduCrsLstId(String eduCrsLstId)
    {
        this.eduCrsLstId = eduCrsLstId;
    }
    public String getTrainDesc()
    {
        return trainDesc;
    }
    public void setTrainDesc(String trainDesc)
    {
        this.trainDesc = trainDesc;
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
    public String getEduCrsCertId()
    {
        return eduCrsCertId;
    }
    public void setEduCrsCertId(String eduCrsCertId)
    {
        this.eduCrsCertId = eduCrsCertId;
    }
    public String getEduCrsCertDesc()
    {
        return eduCrsCertDesc;
    }
    public void setEduCrsCertDesc(String eduCrsCertDesc)
    {
        this.eduCrsCertDesc = eduCrsCertDesc;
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
}
