package enhance.kac.report.dto;

import common.bean.BaseDTO;

public class MaReportListDTO extends BaseDTO
{
    /** report Id */
    private String filterReportId   = "";
    /** report명 */
    private String filterReportDesc = "";

    public String getFilterReportId()
    {
        return filterReportId;
    }
    public void setFilterReportId(String filterReportId)
    {
        this.filterReportId = filterReportId;
    }
    public String getFilterReportDesc()
    {
        return filterReportDesc;
    }
    public void setFilterReportDesc(String filterReportDesc)
    {
        this.filterReportDesc = filterReportDesc;
    }
}
