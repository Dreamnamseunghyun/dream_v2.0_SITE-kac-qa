package enhance.kac.edu.hist.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 교육훈련기록 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class EduHistDetailDTO extends BaseDTO
{
	/** 성명ID */
	private String empId		= "";
	/** 성명 */
	private String empName 		= "";
	/** 부서명*/
	private String deptDesc	    = "";
	/** 직급 */
	private String empPosiDesc  = "";
	/** 직위  */
	private String empGradeDesc	= "";
	/** 임용일자 */
	private String hireDate 	= "";
	/** 재직여부 */
	private String isJoin       = "";
	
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
	public String getDeptDesc() {
		return deptDesc;
	}
	public void setDeptDesc(String deptDesc) {
		this.deptDesc = deptDesc;
	}
	public String getEmpPosiDesc() {
		return empPosiDesc;
	}
	public void setEmpPosiDesc(String empPosiDesc) {
		this.empPosiDesc = empPosiDesc;
	}
	public String getEmpGradeDesc() {
		return empGradeDesc;
	}
	public void setEmpGradeDesc(String empGradeDesc) {
		this.empGradeDesc = empGradeDesc;
	}
	public String getHireDate() {
		return hireDate;
	}
	public void setHireDate(String hireDate) {
		this.hireDate = hireDate;
	}
	public String getIsJoin() {
		return isJoin;
	}
	public void setIsJoin(String isJoin) {
		this.isJoin = isJoin;
	}
	
	
}
