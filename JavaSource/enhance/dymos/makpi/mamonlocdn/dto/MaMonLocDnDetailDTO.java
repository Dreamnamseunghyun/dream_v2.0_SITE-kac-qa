package enhance.dymos.makpi.mamonlocdn.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 월간보전지표 - 상세 DTO
 * @author  kim21017
 * @version $Id: MaMonLocDnDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class MaMonLocDnDetailDTO extends BaseDTO
{
	/** 회사코드 */
	private String compNo 			= "";
	/** 년월 */
	private String yyyymm 			= "";
	/** 공장 */
	private String plant 			= "";
	/** 구분 */
	private String kpiMpoint		= "";
	/** 계획 */
	private String plan 			= "";
	/** 실적 */
	private String actual 			= "";
	/** 비고 */
	private String remark 			= "";
	/** 구분명 */
	private String classification	= "";
	
	public String getClassification() {
		return classification;
	}
	public void setClassification(String classification) {
		this.classification = classification;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getYyyymm() {
		return yyyymm;
	}
	public void setYyyymm(String yyyymm) {
		this.yyyymm = yyyymm;
	}
	public String getPlant() {
		return plant;
	}
	public void setPlant(String plant) {
		this.plant = plant;
	}
	public String getKpiMpoint() {
		return kpiMpoint;
	}
	public void setKpiMpoint(String kpiMpoint) {
		this.kpiMpoint = kpiMpoint;
	}
	public String getPlan() {
		return plan;
	}
	public void setPlan(String plan) {
		this.plan = CommonUtil.convertMoney(plan);
	}
	public String getActual() {
		return actual;
	}
	public void setActual(String actual) {
		this.actual = CommonUtil.convertMoney(actual);
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
}
