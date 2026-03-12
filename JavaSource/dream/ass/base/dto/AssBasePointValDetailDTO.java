package dream.ass.base.dto;

import common.bean.BaseDTO;

/**
 * 평가기준 - Detail DTO
 * @author kim21017
 * @version $Id: AssBasePointValDetailDTO.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 *
 */
public class AssBasePointValDetailDTO extends BaseDTO
{
	/** 평가기준 ID */
	private String assBaseListId			= "";
	/** 평가항목 ID*/
	private String assBasePointId 			= "";
	/** 평가기준 ID*/
	private String assBasePointValId 		= "";
	/** 평가기준 */
	private String assEval					= "";
	/** 점수 */
	private String evalValue				= "";
	/** 조회순서*/
	private String ordNo 					= "";
	/** 사용여부 ID */
	private String isUseId					= "";
	/** 사용여부 명 */
	private String isUseDesc				= "";
	/** 비고 */
	private String remark					= "";
	
	public String getAssBaseListId() {
		return assBaseListId;
	}
	public void setAssBaseListId(String assBaseListId) {
		this.assBaseListId = assBaseListId;
	}
	public String getAssBasePointId() {
		return assBasePointId;
	}
	public void setAssBasePointId(String assBasePointId) {
		this.assBasePointId = assBasePointId;
	}
	public String getAssBasePointValId() {
		return assBasePointValId;
	}
	public void setAssBasePointValId(String assBasePointValId) {
		this.assBasePointValId = assBasePointValId;
	}
	public String getAssEval() {
		return assEval;
	}
	public void setAssEval(String assEval) {
		this.assEval = assEval;
	}
	public String getEvalValue() {
		return evalValue;
	}
	public void setEvalValue(String evalValue) {
		this.evalValue = evalValue;
	}
	public String getOrdNo() {
		return ordNo;
	}
	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}
	public String getIsUseId() {
		return isUseId;
	}
	public void setIsUseId(String isUseId) {
		this.isUseId = isUseId;
	}
	public String getIsUseDesc() {
		return isUseDesc;
	}
	public void setIsUseDesc(String isUseDesc) {
		this.isUseDesc = isUseDesc;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
}
