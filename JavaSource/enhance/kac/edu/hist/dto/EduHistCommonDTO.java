package enhance.kac.edu.hist.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련기록 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class EduHistCommonDTO extends BaseDTO
{
	/** 회사코드 */
	private String compNo              	= "";
	/** 성명 Id */
	private String empId               	= "";
	/** Filter-성명ID */
	private String filterEmpId		   	= "";
	/** Filter-직위ID */
	private String filterEmpGradeId 	= "";
	/** Filter-부서ID */
	private String filterDeptId		   	= "";
	/** Filter-직무ID */
	private String filterEmpJobId		= "";
	/** Filter-직급ID */
	private String filterEmpPosiId		= "";
	/** Filter-성명 */
	private String filterEmpName		= "";
	/** Filter-직위명 */
	private String filterEmpGradeDesc 	= "";
	/** Filter-부서명 */
	private String filterDeptDesc		= "";
	/** Filter-직무명 */
	private String filterEmpJobDesc		= "";
	/** Filter-직급명 */
	private String filterEmpPosiDesc	= "";
	
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getFilterEmpId() {
		return filterEmpId;
	}
	public void setFilterEmpId(String filterEmpId) {
		this.filterEmpId = filterEmpId;
	}
	public String getFilterEmpGradeId() {
		return filterEmpGradeId;
	}
	public void setFilterEmpGradeId(String filterEmpGradeId) {
		this.filterEmpGradeId = filterEmpGradeId;
	}
	public String getFilterDeptId() {
		return filterDeptId;
	}
	public void setFilterDeptId(String filterDeptId) {
		this.filterDeptId = filterDeptId;
	}
	public String getFilterEmpJobId() {
		return filterEmpJobId;
	}
	public void setFilterEmpJobId(String filterEmpJobId) {
		this.filterEmpJobId = filterEmpJobId;
	}
	public String getFilterEmpPosiId() {
		return filterEmpPosiId;
	}
	public void setFilterEmpPosiId(String filterEmpPosiId) {
		this.filterEmpPosiId = filterEmpPosiId;
	}
	public String getFilterEmpName() {
		return filterEmpName;
	}
	public void setFilterEmpName(String filterEmpName) {
		this.filterEmpName = filterEmpName;
	}
	public String getFilterEmpGradeDesc() {
		return filterEmpGradeDesc;
	}
	public void setFilterEmpGradeDesc(String filterEmpGradeDesc) {
		this.filterEmpGradeDesc = filterEmpGradeDesc;
	}
	public String getFilterDeptDesc() {
		return filterDeptDesc;
	}
	public void setFilterDeptDesc(String filterDeptDesc) {
		this.filterDeptDesc = filterDeptDesc;
	}
	public String getFilterEmpJobDesc() {
		return filterEmpJobDesc;
	}
	public void setFilterEmpJobDesc(String filterEmpJobDesc) {
		this.filterEmpJobDesc = filterEmpJobDesc;
	}
	public String getFilterEmpPosiDesc() {
		return filterEmpPosiDesc;
	}
	public void setFilterEmpPosiDesc(String filterEmpPosiDesc) {
		this.filterEmpPosiDesc = filterEmpPosiDesc;
	}
	
	
}
