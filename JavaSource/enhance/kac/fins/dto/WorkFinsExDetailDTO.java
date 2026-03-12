package enhance.kac.fins.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 비행검사 item - 상세  DTO
 * @author  kim21017
 * @version $Id: WorkFinsExDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkFinsExDetailDTO extends BaseDTO
{
	/** 비행검사 itemID */
	private String finsExId 	= "";
	
	private String finslstId 	= "";
	
	private String empId 	= "";
	
	private String empName 	= "";
	
	private String deptName 	= "";
	
	private String remark 	= "";

	public String getFinsExId() {
		return finsExId;
	}

	public void setFinsExId(String finsExId) {
		this.finsExId = finsExId;
	}

	public String getFinslstId() {
		return finslstId;
	}

	public void setFinslstId(String finslstId) {
		this.finslstId = finslstId;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	
	
}