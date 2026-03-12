package enhance.kac.mgr.excel.download.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 관리과학화자료다운로드 DTO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * 
 */
public class KacMgrExcelDownloadDTO extends BaseDTO
{
	/** filter 다운로드 유형 ID */
	private String filterDownloadTypeId 	= "";
	/** filter 다운로드 유형 DESC */
	private String filterDownloadType 		= "";
	
	/** filter 공항명 */
	private String filterAirportId  		= "";
	private String filterAirportDesc 		= "";
	
	/** filter 조회기간 */
	private String filterFromDate 		    = "";
	private String filterToDate 		    = "";
	/** filter 부서 */
	private String filterDeptId 		    = "";
	private String filterDeptDesc 		    = "";
	
    public String getFilterAirportId()
    {
        return filterAirportId;
    }
    public void setFilterAirportId(String filterAirportId)
    {
        this.filterAirportId = filterAirportId;
    }
    public String getFilterAirportDesc()
    {
        return filterAirportDesc;
    }
    public void setFilterAirportDesc(String filterAirportDesc)
    {
        this.filterAirportDesc = filterAirportDesc;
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
    public String getFilterDownloadTypeId()
    {
        return filterDownloadTypeId;
    }
    public void setFilterDownloadTypeId(String filterDownloadTypeId)
    {
        this.filterDownloadTypeId = filterDownloadTypeId;
    }
    public String getFilterDownloadType()
    {
        return filterDownloadType;
    }
    public void setFilterDownloadType(String filterDownloadType)
    {
        this.filterDownloadType = filterDownloadType;
    }
	public String getFilterDeptId() {
		return filterDeptId;
	}
	public void setFilterDeptId(String filterDeptId) {
		this.filterDeptId = filterDeptId;
	}
	public String getFilterDeptDesc() {
		return filterDeptDesc;
	}
	public void setFilterDeptDesc(String filterDeptDesc) {
		this.filterDeptDesc = filterDeptDesc;
	}
    
}
