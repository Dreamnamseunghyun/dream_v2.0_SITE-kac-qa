package dream.asset.loc.run.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 라인가동계획 공통 DTO
 * @author kim21017
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaLineRunPlanCommonDTO extends BaseDTO
{
    
    /** 일별라인가동Id */
    private String lnWrkTimeId				= "";
    /** filter - 시작일자 */
    private String filterStartWrkDate		= "";
    /** filter - 끝일자 */
    private String filterEndWrkDate			= "";
    /** filter - 공장Id */
    private String filterPlantId			= "";
    /** filter - 공장명 */
    private String filterPlantDesc			= "";
    /** filter - 라인Id */
    private String filterLineId				= "";
    /** filter - 라인명 */
    private String filterLineDesc			= "";
    
	public String getLnWrkTimeId() {
		return lnWrkTimeId;
	}
	public void setLnWrkTimeId(String lnWrkTimeId) {
		this.lnWrkTimeId = lnWrkTimeId;
	}
	public String getFilterStartWrkDate() {
		return filterStartWrkDate;
	}
	public void setFilterStartWrkDate(String filterStartWrkDate) {
		this.filterStartWrkDate = CommonUtil.convertDate(filterStartWrkDate);
	}
	public String getFilterEndWrkDate() {
		return filterEndWrkDate;
	}
	public void setFilterEndWrkDate(String filterEndWrkDate) {
		this.filterEndWrkDate = CommonUtil.convertDate(filterEndWrkDate);
	}
	public String getFilterPlantId() {
		return filterPlantId;
	}
	public void setFilterPlantId(String filterPlantId) {
		this.filterPlantId = filterPlantId;
	}
	public String getFilterPlantDesc() {
		return filterPlantDesc;
	}
	public void setFilterPlantDesc(String filterPlantDesc) {
		this.filterPlantDesc = filterPlantDesc;
	}
	public String getFilterLineId() {
		return filterLineId;
	}
	public void setFilterLineId(String filterLineId) {
		this.filterLineId = filterLineId;
	}
	public String getFilterLineDesc() {
		return filterLineDesc;
	}
	public void setFilterLineDesc(String filterLineDesc) {
		this.filterLineDesc = filterLineDesc;
	}
    
}
