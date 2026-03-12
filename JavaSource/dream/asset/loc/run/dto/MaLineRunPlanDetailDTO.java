package dream.asset.loc.run.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 라인가동계획 - 상세 DTO
 * @author kim21017
 * @version $Id: $
 * @since   1.0
 *
 */
public class MaLineRunPlanDetailDTO extends BaseDTO
{
	/** 라인가동계획ID */
	private String lnWrkTimeId			= "";
	/** 공장Id */
	private String plantId				= "";
	/** 공장명 */
	private String plantDesc			= "";
	/** 일자 */
	private String wrkDate				= "";
	/** 라인Id */
	private String lineId				= "";
	/** 라인명 */
	private String lineDesc				= "";
	/** 낮 가동시간 */
	private String dayRunTime			= "";
	/** 밤 가동시간 */
	private String nightRunTime			= "";
	/** 밤 가동시간 */
	private String evenRunTime			= "";
	/** 비고 */
	private String remark				= "";
	private String lnStr				= "";
	
	public String getLnStr() {
		return lnStr;
	}
	public void setLnStr(String lnStr) {
		this.lnStr = lnStr;
	}
	public String getLnWrkTimeId() {
		return lnWrkTimeId;
	}
	public void setLnWrkTimeId(String lnWrkTimeId) {
		this.lnWrkTimeId = lnWrkTimeId;
	}
	public String getPlantId() {
		return plantId;
	}
	public void setPlantId(String plantId) {
		this.plantId = plantId;
	}
	public String getPlantDesc() {
		return plantDesc;
	}
	public void setPlantDesc(String plantDesc) {
		this.plantDesc = plantDesc;
	}
	public String getWrkDate() {
		return wrkDate;
	}
	public void setWrkDate(String wrkDate) {
		this.wrkDate = CommonUtil.convertDate(wrkDate);
	}
	public String getLineId() {
		return lineId;
	}
	public void setLineId(String lineId) {
		this.lineId = lineId;
	}
	public String getLineDesc() {
		return lineDesc;
	}
	public void setLineDesc(String lineDesc) {
		this.lineDesc = lineDesc;
	}
	public String getDayRunTime() {
		return dayRunTime;
	}
	public void setDayRunTime(String dayRunTime) {
		this.dayRunTime = dayRunTime;
	}
	public String getNightRunTime() {
		return nightRunTime;
	}
	public void setNightRunTime(String nightRunTime) {
		this.nightRunTime = nightRunTime;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getEvenRunTime() {
		return evenRunTime;
	}
	public void setEvenRunTime(String evenRunTime) {
		this.evenRunTime = evenRunTime;
	}
	
	
}