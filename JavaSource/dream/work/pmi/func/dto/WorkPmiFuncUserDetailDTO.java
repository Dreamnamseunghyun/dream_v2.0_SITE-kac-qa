package dream.work.pmi.func.dto;

import common.bean.BaseDTO;

/**
 * WorkPmiFuncUser Page - Detail DTO
 * @author hyosung
 * @version $Id: WorkPmiFuncUserDetailDTO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public class WorkPmiFuncUserDetailDTO extends BaseDTO
{
	/** 회사No*/
    private String compNo                   ="";
    /** 성능관리id*/
    private String pmifuncuserId			="";
    /** 설비위치 id*/
    private String eqlocId					="";
    /** 설비위치*/
    private String eqlocDesc				="";
    /** 설비종류*/
    private String eqctgId					="";
    /** 설비종류명*/
    private String eqctgDesc				="";
    /** 담장자*/
    private String empId					="";
    /** 담당자*/
    private String empName					="";
    /** 비고*/
    private String remark					="";
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getPmifuncuserId() {
		return pmifuncuserId;
	}
	public void setPmifuncuserId(String pmifuncuserId) {
		this.pmifuncuserId = pmifuncuserId;
	}
	public String getEqlocId() {
		return eqlocId;
	}
	public void setEqlocId(String eqlocId) {
		this.eqlocId = eqlocId;
	}
	public String getEqlocDesc() {
		return eqlocDesc;
	}
	public void setEqlocDesc(String eqlocDesc) {
		this.eqlocDesc = eqlocDesc;
	}
	public String getEqctgId() {
		return eqctgId;
	}
	public void setEqctgId(String eqctgId) {
		this.eqctgId = eqctgId;
	}
	public String getEqctgDesc() {
		return eqctgDesc;
	}
	public void setEqctgDesc(String eqctgDesc) {
		this.eqctgDesc = eqctgDesc;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
    
}
