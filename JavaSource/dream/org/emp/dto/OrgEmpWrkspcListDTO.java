package dream.org.emp.dto;

import common.bean.BaseDTO;

/**
 * 사원별전문분야 부품 DTO
 * 
 * @author hyosung
 * @version $Id: OrgEmpWrkspcListDTO.java,v 1.1 2015/12/04 09:10:45 hyosung Exp
 *          $
 * @since 1.0
 */
public class OrgEmpWrkspcListDTO
        extends BaseDTO
{
    /** 사원별전문분야 ID */
    private String empWrkspcId = "";

    public String getEmpWrkspcId()
    {
        return empWrkspcId;
    }

    public void setEmpWrkspcId(String empWrkspcId)
    {
        this.empWrkspcId = empWrkspcId;
    }
}
