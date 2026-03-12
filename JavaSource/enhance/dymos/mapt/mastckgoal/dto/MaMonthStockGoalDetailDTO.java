package enhance.dymos.mapt.mastckgoal.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 월별재고목표 - 상세 DTO
 * @author kim21017
 * @version $Id: $
 * @since   1.0
 *
 */
public class MaMonthStockGoalDetailDTO extends BaseDTO
{
	/** 창고ID */
	private String wcodeId				= "";
	/** 창고명 */
	private String wcodeDesc			= "";
	/** 공장Id */
	private String plantId				= "";
	/** 공장명 */
	private String plantDesc			= "";
	/** 년월 */
	private String yyyymm				= "";
	/** 목표금액 */
	private String planAmt				= "";
	/** 비고 */
	private String remark				= "";
	public String getWcodeId() {
		return wcodeId;
	}
	public void setWcodeId(String wcodeId) {
		this.wcodeId = wcodeId;
	}
	public String getWcodeDesc() {
		return wcodeDesc;
	}
	public void setWcodeDesc(String wcodeDesc) {
		this.wcodeDesc = wcodeDesc;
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
	public String getYyyymm() {
		return yyyymm;
	}
	public void setYyyymm(String yyyymm) {
		this.yyyymm = CommonUtil.convertDate(yyyymm);
	}
	public String getPlanAmt() {
		return planAmt;
	}
	public void setPlanAmt(String planAmt) {
		this.planAmt = CommonUtil.convertMoney(planAmt);
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
}