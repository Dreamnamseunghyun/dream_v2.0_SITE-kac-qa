package dream.invt.list.dto;

import common.bean.BaseDTO;

/**
 * 감독관 상세 dto
 * @author  kim21017
 * @version $Id: InvtChargerDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class InvtChargerDetailDTO extends BaseDTO
{
	/** Remarks */
	private String remark 		= "";
	/** 전화번호 */
	private String mobilePhone 	= "";
	/** 직급 */
	private String position 	= "";
	/** 성명 */
	private String empName 		= "";
	/** 사번 */
	private String empNo 		= "";
	/** 사원ID */
	private String empId 		= "";
	/** 투자 ID */
	private String invtlistId 	= "";
	/** 감독관정보 ID */
	private String invtchargerId = "";
	/** 회사코드 */
	private String compNo 		= "";
	
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getMobilePhone() {
		return mobilePhone;
	}
	public void setMobilePhone(String mobilePhone) {
		this.mobilePhone = mobilePhone;
	}
	public String getPosition() {
		return position;
	}
	public void setPosition(String position) {
		this.position = position;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpNo() {
		return empNo;
	}
	public void setEmpNo(String empNo) {
		this.empNo = empNo;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getInvtlistId() {
		return invtlistId;
	}
	public void setInvtlistId(String invtlistId) {
		this.invtlistId = invtlistId;
	}
	public String getInvtchargerId() {
		return invtchargerId;
	}
	public void setInvtchargerId(String invtchargerId) {
		this.invtchargerId = invtchargerId;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
}