package enhance.kac.edu.hist.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 교육훈련기록 교육 상세 DTO
 * @author  jung7126
 * @version $Id: EduHistUsrplanDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class EduHistUsrplanDetailDTO extends BaseDTO
{
	/** 교육훈련기록 교육ID */
	private String eduUsrplanId			= "";
	/** 교육과정명 */
	private String description			= "";
	/** 교육종류 */
	private String eduCrslstType		= "";
	/** 교육기관 */
	private String eduInst				= "";
	/** 입교일자 */
	private String startDate			= "";
	/** 수료일자 */
	private String endDate				= "";
	/** 비고 */
	private String remark				= "";
	
	public String getEduCrslstType() {
		return eduCrslstType;
	}
	public void setEduCrslstType(String eduCrslstType) {
		this.eduCrslstType = eduCrslstType;
	}
	public String getEduUsrplanId() {
		return eduUsrplanId;
	}
	public void setEduUsrplanId(String eduUsrplanId) {
		this.eduUsrplanId = eduUsrplanId;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getEduInst() {
		return eduInst;
	}
	public void setEduInst(String eduInst) {
		this.eduInst = eduInst;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
}