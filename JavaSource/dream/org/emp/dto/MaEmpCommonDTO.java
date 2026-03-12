package dream.org.emp.dto;

import common.bean.BaseDTO;

/**
 * 사원 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaEmpCommonDTO extends BaseDTO
{
	
	/** 회사코드 */
	private String compNo                  = "";
	/** 사원Id */
	private String empId                   = "";
	
	/** Filter-회사코드 */
	private String filterCompNo 		   = "";
	/** Filter-사원번호 */
	private String filterEmpNo 			   = "";
	/** Filter-사원명 */
	private String filterEmpName           = "";
	/** Filter-부서Id */
	private String filterDeptId 		   = "";
	/** Filter-부서Id */
	private String filterDeptDesc 		   = "";
	/** Filter-근무여부 */
	private String filterIsJoin            = "";
	private String filterIsJoinDesc        = "";
	/** Filter- 작업그룹 */
	private String filterWkCtrDesc        = "";
	private String filterWkCtrId          = "";
	
	/** Filter- 직렬 */
	private String filterOccAffil        = "";
	/** Filter- 작업그룹 */
	private String filterIsCreLoginUser   = "";
	
	/** Filter- 입사일자시작 */
	private String filterStartDate   = "";
	/** Filter- 입사일자끝 */
	private String filterEndDate   = "";
	/** Filter- 현장배치자여부 */
	private String filterIsDirect       = "";
	private String filterIsDirectDesc   = "";
	
    public String getFilterIsDirect()
    {
        return filterIsDirect;
    }
    public void setFilterIsDirect(String filterIsDirect)
    {
        this.filterIsDirect = filterIsDirect;
    }
    public String getFilterIsDirectDesc()
    {
        return filterIsDirectDesc;
    }
    public void setFilterIsDirectDesc(String filterIsDirectDesc)
    {
        this.filterIsDirectDesc = filterIsDirectDesc;
    }
    public String getFilterOccAffil() {
		return filterOccAffil;
	}
	public void setFilterOccAffil(String filterOccAffil) {
		this.filterOccAffil = filterOccAffil;
	}
	public String getFilterIsCreLoginUser() {
		return filterIsCreLoginUser;
	}
	public void setFilterIsCreLoginUser(String filterIsCreLoginUser) {
		this.filterIsCreLoginUser = filterIsCreLoginUser;
	}
	public String getFilterStartDate() {
		return filterStartDate;
	}
	public void setFilterStartDate(String filterStartDate) {
		this.filterStartDate = filterStartDate;
	}
	public String getFilterEndDate() {
		return filterEndDate;
	}
	public void setFilterEndDate(String filterEndDate) {
		this.filterEndDate = filterEndDate;
	}
	public String getFilterWkCtrDesc() {
		return filterWkCtrDesc;
	}
	public void setFilterWkCtrDesc(String filterWkCtrDesc) {
		this.filterWkCtrDesc = filterWkCtrDesc;
	}
	public String getFilterWkCtrId() {
		return filterWkCtrId;
	}
	public void setFilterWkCtrId(String filterWkCtrId) {
		this.filterWkCtrId = filterWkCtrId;
	}
	public String getFilterIsJoinDesc()
    {
        return filterIsJoinDesc;
    }
    public void setFilterIsJoinDesc(String filterIsJoinDesc)
    {
        this.filterIsJoinDesc = filterIsJoinDesc;
    }
    public String getFilterDeptDesc()
    {
        return filterDeptDesc;
    }
    public void setFilterDeptDesc(String filterDeptDesc)
    {
        this.filterDeptDesc = filterDeptDesc;
    }
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
    public String getFilterCompNo()
    {
        return filterCompNo;
    }
    public void setFilterCompNo(String filterCompNo)
    {
        this.filterCompNo = filterCompNo;
    }
    public String getFilterEmpNo()
    {
        return filterEmpNo;
    }
    public void setFilterEmpNo(String filterEmpNo)
    {
        this.filterEmpNo = filterEmpNo;
    }
    public String getFilterEmpName()
    {
        return filterEmpName;
    }
    public void setFilterEmpName(String filterEmpName)
    {
        this.filterEmpName = filterEmpName;
    }
    public String getFilterDeptId()
    {
        return filterDeptId;
    }
    public void setFilterDeptId(String filterDeptId)
    {
        this.filterDeptId = filterDeptId;
    }
    public String getFilterIsJoin()
    {
        return filterIsJoin;
    }
    public void setFilterIsJoin(String filterIsJoin)
    {
        this.filterIsJoin = filterIsJoin;
    }
}
