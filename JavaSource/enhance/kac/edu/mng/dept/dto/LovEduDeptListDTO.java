package enhance.kac.edu.mng.dept.dto;

import common.bean.BaseDTO;

/**
 * LOV교육부서  dto
 * @author  hyosung
 * @version $Id: LovEduDeptListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovEduDeptListDTO extends BaseDTO
{
    /**회사NO */
    private String compNo                       ="";
    /** 교육부서*/
    private String eduDeptId                    ="";
    /** 교육부서#*/
    private String eduDeptNo                    ="";
    /** 부서명*/
    private String description                  ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getEduDeptId()
    {
        return eduDeptId;
    }
    public void setEduDeptId(String eduDeptId)
    {
        this.eduDeptId = eduDeptId;
    }
    public String getEduDeptNo()
    {
        return eduDeptNo;
    }
    public void setEduDeptNo(String eduDeptNo)
    {
        this.eduDeptNo = eduDeptNo;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    
}

