package enhance.kac.edu.hist.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 교육훈련기록 업무이력 상세 DTO
 * @author  jung7126
 * @version $Id: EduHistUsrworkDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class EduHistUsrworkDetailDTO extends BaseDTO
{
	/** 업무이력ID */
	private String eduUsrworkId		= "";
	/** 설비ID */
	private String equipId			= "";
	/** 설비명 */
	private String equipDesc		= "";
	/** 부서ID */
	private String deptId			= "";
	/** 부서명 */
	private String deptDesc			= "";
	/** 시작일 */
	private String startDate		= "";
	/** 종료일 */
	private String endDate			= "";
	/** 비고 */
	private String remark			= "";
	
	public String getEquipDesc() {
		return equipDesc;
	}
	public void setEquipDesc(String equipDesc) {
		this.equipDesc = equipDesc;
	}
	public String getEduUsrworkId() {
		return eduUsrworkId;
	}
	public void setEduUsrworkId(String eduUsrworkId) {
		this.eduUsrworkId = eduUsrworkId;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getDeptId() {
		return deptId;
	}
	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	public String getDeptDesc() {
		return deptDesc;
	}
	public void setDeptDesc(String deptDesc) {
		this.deptDesc = deptDesc;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = CommonUtil.convertDate(startDate);
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = CommonUtil.convertDate(endDate);
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
}