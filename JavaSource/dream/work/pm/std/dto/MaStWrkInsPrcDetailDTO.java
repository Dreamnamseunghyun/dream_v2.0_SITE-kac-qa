package dream.work.pm.std.dto;

import common.bean.BaseDTO;

/**
 * 표준항목 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class MaStWrkInsPrcDetailDTO extends BaseDTO
{
	/** 점검Id */
	private String stwrkinsprcId		= "";
	
	private String stWrkPointId			= "";
	
	private String stWrkId				= "";
	
	private String stepNum				= "";
	
	private String eqAsmbDesc			= "";
	
	private String eqAsmbDesc2			= "";
	
	private String eqAsmbDesc3			= "";
	
	private String description 			= "";
	
	private String woDesc				= "";
	
	private String remark				= "";
		
	private String woTypeDesc			= "";

	public String getStwrkinsprcId() {
		return stwrkinsprcId;
	}

	public void setStwrkinsprcId(String stwrkinsprcId) {
		this.stwrkinsprcId = stwrkinsprcId;
	}

	public String getStWrkPointId() {
		return stWrkPointId;
	}

	public void setStWrkPointId(String stWrkPointId) {
		this.stWrkPointId = stWrkPointId;
	}

	public String getStWrkId() {
		return stWrkId;
	}

	public void setStWrkId(String stWrkId) {
		this.stWrkId = stWrkId;
	}

	public String getStepNum() {
		return stepNum;
	}

	public void setStepNum(String stepNum) {
		this.stepNum = stepNum;
	}

	public String getEqAsmbDesc() {
		return eqAsmbDesc;
	}

	public void setEqAsmbDesc(String eqAsmbDesc) {
		this.eqAsmbDesc = eqAsmbDesc;
	}

	public String getEqAsmbDesc2() {
		return eqAsmbDesc2;
	}

	public void setEqAsmbDesc2(String eqAsmbDesc2) {
		this.eqAsmbDesc2 = eqAsmbDesc2;
	}

	public String getEqAsmbDesc3() {
		return eqAsmbDesc3;
	}

	public void setEqAsmbDesc3(String eqAsmbDesc3) {
		this.eqAsmbDesc3 = eqAsmbDesc3;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getWoDesc() {
		return woDesc;
	}

	public void setWoDesc(String woDesc) {
		this.woDesc = woDesc;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getPointDesc() {
		return woTypeDesc;
	}

	public void setPointDesc(String woTypeDesc) {
		this.woTypeDesc = woTypeDesc;
	}

}
