package enhance.daewoong.kpi.oee.monthly.dto;

import common.bean.BaseDTO;

/**
 * 설비효율(월별) dto
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 */
public class DaewoongKpiOeeMonthlyCommonDTO extends BaseDTO
{
    /** 일자(시작) */
    private String filterStartDate    = "";
    /** 일자(끝) */
    private String filterEndDate    = "";
    /** 조회구분 */
    private String filterSeparation    = "";
    /** 조회구분 desc */
    private String filterSeparationDesc    = "";
	
	
    public String getFilterStartDate()
    {
        return filterStartDate;
    }
    public void setFilterStartDate(String filterStartDate)
    {
        this.filterStartDate = filterStartDate;
    }
    public String getFilterEndDate()
    {
        return filterEndDate;
    }
    public void setFilterEndDate(String filterEndDate)
    {
        this.filterEndDate = filterEndDate;
    }
    public String getFilterSeparation()
    {
        return filterSeparation;
    }
    public void setFilterSeparation(String filterSeparation)
    {
        this.filterSeparation = filterSeparation;
    }
    public String getFilterSeparationDesc()
    {
        return filterSeparationDesc;
    }
    public void setFilterSeparationDesc(String filterSeparationDesc)
    {
        this.filterSeparationDesc = filterSeparationDesc;
    }
	
}