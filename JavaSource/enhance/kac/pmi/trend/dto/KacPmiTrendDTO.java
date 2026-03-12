package enhance.kac.pmi.trend.dto;

import common.bean.BaseDTO;

/**
 * 최근3개년점검결과추이 - DTO
 * @author  nhkim8548
 * @version $Id$
 * @since   1.0
 * 
 */
public class KacPmiTrendDTO extends BaseDTO
{
	/** filter 설비 ID */
	private String filterEquipId 		= "";
	/** filter 설비 DESC */
	private String filterEquipDesc 		= "";
	/** filter 기간(시작일자) */
	private String filterFromDate 		= "";
	/** filter 기간(종료일자) */
    private String filterToDate        = "";
    
    public String getFilterEquipId()
    {
        return filterEquipId;
    }
    public void setFilterEquipId(String filterEquipId)
    {
        this.filterEquipId = filterEquipId;
    }
    public String getFilterEquipDesc()
    {
        return filterEquipDesc;
    }
    public void setFilterEquipDesc(String filterEquipDesc)
    {
        this.filterEquipDesc = filterEquipDesc;
    }
    public String getFilterFromDate()
    {
        return filterFromDate;
    }
    public void setFilterFromDate(String filterFromDate)
    {
        this.filterFromDate = filterFromDate;
    }
    public String getFilterToDate()
    {
        return filterToDate;
    }
    public void setFilterToDate(String filterToDate)
    {
        this.filterToDate = filterToDate;
    }
}
