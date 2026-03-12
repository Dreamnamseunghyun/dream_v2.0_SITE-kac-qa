package enhance.kac.edu.mng.eqtype.dto;

import common.bean.BaseDTO;

/**
 * @author  hyosung
 * @version $Id: LovEduMngEqTypeListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovEduMngEqTypeListDTO extends BaseDTO
{
    /** 교육시설구분번호 */
    private String filterEduEqTypeNo    = "";
    /** 교육시설구분명 */
    private String filterEduEqTypeDesc  = "";
    /** ID */
    private String eduEqTypeId          = "";
    
    public String getFilterEduEqTypeNo()
    {
        return filterEduEqTypeNo;
    }
    public void setFilterEduEqTypeNo(String filterEduEqTypeNo)
    {
        this.filterEduEqTypeNo = filterEduEqTypeNo;
    }
    public String getFilterEduEqTypeDesc()
    {
        return filterEduEqTypeDesc;
    }
    public void setFilterEduEqTypeDesc(String filterEduEqTypeDesc)
    {
        this.filterEduEqTypeDesc = filterEduEqTypeDesc;
    }
    public String getEduEqTypeId()
    {
        return eduEqTypeId;
    }
    public void setEduEqTypeId(String eduEqTypeId)
    {
        this.eduEqTypeId = eduEqTypeId;
    }
}
