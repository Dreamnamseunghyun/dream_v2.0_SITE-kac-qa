package dream.work.pmi.func.dto;

import common.bean.BaseDTO;
/**
 * WorkPmiFuncUser Page - 공통 DTO
 * @author hyosung
 * @version $Id: WorkPmiFuncUserCommonDTO.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 *
 */
public class WorkPmiFuncUserCommonDTO extends BaseDTO
{
    /**회사 */
	private String compNo					="";
	/** 성능확인점검담당자ID*/
	private String pmifuncuserId			="";
	
	/**filter- 현장id*/
	private String filterEqlocId			="";
	/** filter -현장명*/
	private String filterEqlocDesc			="";
	/** filter -설비종류*/
	private String filterEqctgId			="";
	/** filter-설비종류명*/
	private String filterEqctgDesc			="";
	/** filter-담장자id*/
	private String filterEmpId				="";
	/** filter-담당자명*/
	private String filterEmpName			="";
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
	public String getFilterEqlocId() {
		return filterEqlocId;
	}
	public void setFilterEqlocId(String filterEqlocId) {
		this.filterEqlocId = filterEqlocId;
	}
	public String getFilterEqlocDesc() {
		return filterEqlocDesc;
	}
	public void setFilterEqlocDesc(String filterEqlocDesc) {
		this.filterEqlocDesc = filterEqlocDesc;
	}
	public String getFilterEqctgId() {
		return filterEqctgId;
	}
	public void setFilterEqctgId(String filterEqctgId) {
		this.filterEqctgId = filterEqctgId;
	}
	public String getFilterEqctgDesc() {
		return filterEqctgDesc;
	}
	public void setFilterEqctgDesc(String filterEqctgDesc) {
		this.filterEqctgDesc = filterEqctgDesc;
	}
	public String getFilterEmpId() {
		return filterEmpId;
	}
	public void setFilterEmpId(String filterEmpId) {
		this.filterEmpId = filterEmpId;
	}
	public String getFilterEmpName() {
		return filterEmpName;
	}
	public void setFilterEmpName(String filterEmpName) {
		this.filterEmpName = filterEmpName;
	}
	
}
