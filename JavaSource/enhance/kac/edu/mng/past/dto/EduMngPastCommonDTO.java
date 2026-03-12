package enhance.kac.edu.mng.past.dto;

import common.bean.BaseDTO;

public class EduMngPastCommonDTO extends BaseDTO
{
    /** 성명ID*/
    private String filterEmpId      = "";
    /** 성명*/
    private String filterEmpName    = "";
    /** ID */
    private String workHistTimeId   = "";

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
    public String getWorkHistTimeId()
    {
        return workHistTimeId;
    }
    public void setWorkHistTimeId(String workHistTimeId)
    {
        this.workHistTimeId = workHistTimeId;
    }
}
