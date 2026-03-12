package dream.note.dayrpt.dto;

import common.bean.BaseDTO;

/**
 * 점검결과추가 팝업 DTO
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 */
public class LovPmiRstListDTO extends BaseDTO
{
    /** 작업형태 ID */
    private String filterPmTypeId      	= "";
    /** 부서 ID */
    private String filterDeptId      	= "";
    /** 예방작업번호 */
    private String filterPmNo       	= "";
    /** 시작일자 */
    private String filterStartDate      = "";
    /** 종료일자 */
    private String filterEndDate       	= "";
    /** 부서명 */
    private String filterDeptDesc       = "";
    /** 작업형태DESC */
    private String filterPmTypeDesc     = "";
    /** 예방작업상태 */
    private String filterPmStatus		= "";
    /** 예방작업상태명 */
    private String filterPmStatusDesc	= "";
    /** 작업분류ID */
    private String filterWorkKindId		= "";
    /** 작업분류명 */
    private String filterWorkKindDesc	= "";
    /** 작업분류그룹 */
    private String filterParam1			= "";
    
    private String filterEqLocDesc		= "";
    
    private String filterEqLocId		= "";
    
    private String isEqStop				= "";
    

	public String getIsEqStop() {
		return isEqStop;
	}
	public void setIsEqStop(String isEqStop) {
		this.isEqStop = isEqStop;
	}
	public String getFilterEqLocDesc() {
		return filterEqLocDesc;
	}
	public void setFilterEqLocDesc(String filterEqLocDesc) {
		this.filterEqLocDesc = filterEqLocDesc;
	}
	public String getFilterEqLocId() {
		return filterEqLocId;
	}
	public void setFilterEqLocId(String filterEqLocId) {
		this.filterEqLocId = filterEqLocId;
	}
	public String getFilterParam1() {
		return filterParam1;
	}
	public void setFilterParam1(String filterParam1) {
		this.filterParam1 = filterParam1;
	}
	public String getFilterWorkKindId() {
		return filterWorkKindId;
	}
	public void setFilterWorkKindId(String filterWorkKindId) {
		this.filterWorkKindId = filterWorkKindId;
	}
	public String getFilterWorkKindDesc() {
		return filterWorkKindDesc;
	}
	public void setFilterWorkKindDesc(String filterWorkKindDesc) {
		this.filterWorkKindDesc = filterWorkKindDesc;
	}
	public String getFilterPmStatus() {
		return filterPmStatus;
	}
	public void setFilterPmStatus(String filterPmStatus) {
		this.filterPmStatus = filterPmStatus;
	}
	public String getFilterPmStatusDesc() {
		return filterPmStatusDesc;
	}
	public void setFilterPmStatusDesc(String filterPmStatusDesc) {
		this.filterPmStatusDesc = filterPmStatusDesc;
	}
	public String getFilterPmTypeId() {
		return filterPmTypeId;
	}
	public void setFilterPmTypeId(String filterPmTypeId) {
		this.filterPmTypeId = filterPmTypeId;
	}
	public String getFilterDeptId() {
		return filterDeptId;
	}
	public void setFilterDeptId(String filterDeptId) {
		this.filterDeptId = filterDeptId;
	}
	public String getFilterPmNo() {
		return filterPmNo;
	}
	public void setFilterPmNo(String filterPmNo) {
		this.filterPmNo = filterPmNo;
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
	public String getFilterDeptDesc() {
		return filterDeptDesc;
	}
	public void setFilterDeptDesc(String filterDeptDesc) {
		this.filterDeptDesc = filterDeptDesc;
	}
	public String getFilterPmTypeDesc() {
		return filterPmTypeDesc;
	}
	public void setFilterPmTypeDesc(String filterPmTypeDesc) {
		this.filterPmTypeDesc = filterPmTypeDesc;
	}
    
    
}
