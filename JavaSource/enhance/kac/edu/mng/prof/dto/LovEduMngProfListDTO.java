package enhance.kac.edu.mng.prof.dto;

import common.bean.BaseDTO;

/**
 * LOV교수관리  dto
 * @author  hyosung
 * @version $Id: LovEduMngProfListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovEduMngProfListDTO extends BaseDTO
{
    /** 교수 */
    private String eduProfId                     ="";
    /** 교관Id*/
    private String empId                        ="";
    /** 교관명*/
    private String empName                      ="";
    
    public String getEduProfId()
    {
        return eduProfId;
    }
    public void setEduProfId(String eduProfId)
    {
        this.eduProfId = eduProfId;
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
}
