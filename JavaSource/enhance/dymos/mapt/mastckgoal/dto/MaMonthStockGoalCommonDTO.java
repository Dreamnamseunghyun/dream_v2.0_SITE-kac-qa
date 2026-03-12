package enhance.dymos.mapt.mastckgoal.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 월별재고목표 공통 DTO
 * @author kim21017
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaMonthStockGoalCommonDTO extends BaseDTO
{
    
    /** 창고Id */
    private String wcodeId					= "";
    /** 년월 */
    private String yyyymm					= "";
    /** filter - 시작일자 */
    private String filterStartDate			= "";
    /** filter - 끝일자 */
    private String filterEndDate			= "";
    /** filter - 공장Id */
    private String filterPlantId			= "";
    /** filter - 공장명 */
    private String filterPlantDesc			= "";
    /** filter - 창고Id */
    private String filterWcodeId			= "";
    /** filter - 창고 명 */
    private String filterWcodeDesc			= "";
	public String getWcodeId() {
		return wcodeId;
	}
	public void setWcodeId(String wcodeId) {
		this.wcodeId = wcodeId;
	}
	public String getYyyymm() {
		return yyyymm;
	}
	public void setYyyymm(String yyyymm) {
		this.yyyymm = CommonUtil.convertDate(yyyymm);
	}
	public String getFilterStartDate() {
		return filterStartDate;
	}
	public void setFilterStartDate(String filterStartDate) {
		this.filterStartDate = CommonUtil.convertDate(filterStartDate);
	}
	public String getFilterEndDate() {
		return filterEndDate;
	}
	public void setFilterEndDate(String filterEndDate) {
		this.filterEndDate = CommonUtil.convertDate(filterEndDate);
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
	public String getFilterWcodeId() {
		return filterWcodeId;
	}
	public void setFilterWcodeId(String filterWcodeId) {
		this.filterWcodeId = filterWcodeId;
	}
	public String getFilterWcodeDesc() {
		return filterWcodeDesc;
	}
	public void setFilterWcodeDesc(String filterWcodeDesc) {
		this.filterWcodeDesc = filterWcodeDesc;
	}
    
    
}
