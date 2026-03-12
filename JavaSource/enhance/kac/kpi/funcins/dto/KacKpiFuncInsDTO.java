package enhance.kac.kpi.funcins.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 성능확인점검실적 DTO
 * @author  ghlee
 * @version $Id$
 * @since   1.0
 * 
 */
public class KacKpiFuncInsDTO extends BaseDTO
{
	/** date */
	private String dateArrStr 		    = "";
	/** filter from date */
	private String filterFromDate 		= "";
	/** filter to date */
	private String filterToDate 		= "";
	/** filter 설비위치 ID */
	private String filterEqLocId 		= "";
	/** filter 설비위치 DESC */
	private String filterEqLocDesc 		= "";
	
	public String getDateArrStr() {
        return dateArrStr;
    }
    public void setDateArrStr(String dateArrStr) {
        this.dateArrStr = dateArrStr;
    }
    public String getFilterFromDate()
    {
        return filterFromDate;
    }
    public void setFilterFromDate(String filterFromDate)
    {
        this.filterFromDate = CommonUtil.convertDate(filterFromDate);
    }
    public String getFilterToDate()
    {
        return filterToDate;
    }
    public void setFilterToDate(String filterToDate)
    {
        this.filterToDate = CommonUtil.convertDate(filterToDate);
    }
    public String getFilterEqLocId()
    {
        return filterEqLocId;
    }
    public void setFilterEqLocId(String filterEqLocId)
    {
        this.filterEqLocId = filterEqLocId;
    }
    public String getFilterEqLocDesc()
    {
        return filterEqLocDesc;
    }
    public void setFilterEqLocDesc(String filterEqLocDesc)
    {
        this.filterEqLocDesc = filterEqLocDesc;
    }
}
