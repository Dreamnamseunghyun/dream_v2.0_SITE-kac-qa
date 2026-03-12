package enhance.kac.rpt.rins.edit.dto;

import common.bean.BaseDTO;

/**
 * 점검결과추가 팝업 DTO
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 */
public class LovKacRptRinsEditListDTO extends BaseDTO
{
    /** 점검형태 */
    private String filterPmTypeDesc			= "";
    /** 점검형태 Code */
    private String filterPmTypeId			= "";
    /** 점검일자 From */
    private String filterFromInspectDate	= "";
    /** 점검일자 To */
    private String filterToInspectDate	= "";
    /** 작업번호 */
    private String filterPminsListId		= "";    
    /** 점검명 */
    private String filterPmDesc				= "";
    /** 시설명 */
    private String filterEquipDesc			= "";
    /** 시설Id */
    private String filterEquipId			= "";
    /** 담당자 */
    private String filterManager			= "";
    /** 담당자 Id */
    private String filterManagerId			= "";
    
    /** 점검종류 */
    private String pmKind			= "";
    /** 상태 Id*/
    private String insupdStatus			= "";
    /** 시설 Id */
    private String equipId			= "";
    /** 예방점검 Id*/
    private String pmId			= "";
    /** 결과서 Id */
    private String pmInsListId		= "";
    /** 담당자 Id */
    private String empId			= "";
    /** 부서 Id */
    private String deptId			= "";
    /** 점검명 */
    private String description			= "";
    
    /** 점검일자 */
    private String wkorDate			= "";
    /** 점검시간(분) */
    private String workTime			= "";
    /** 점검종료시간(일) */
    private String endDate			= "";
    /** 점검종료시간(시) */
    private String endTime			= "";
    /** 점검시작시간(일) */
    private String startDate			= "";
    /** 점검시작시간(시) */
    private String startTime			= "";    
        
    
    /** 점검항목*/
    private String checkPoint			= "";
    /** 수치/판정구분 */
    private String checkType			= "";
    /** 점검결과 Id */
    private String pmPointRsltStatus			= "";
    /** 최소값 */
    private String checkMin		= "";
    /** 최대값 */
    private String checkMax		= "";
    /** 표준치 */
    private String checkBasisVal			= "";
    /** 단위 */
    private String uom			= "";    
    /** 점검결과항목 Id */
    private String pminspointId			= "";
    /** 점검항목 Id */
    private String pmPointId			= "";
    
    /** 점검항목 Id */
    private String zpminslistId			= "";
    /** 점검항목 Id */
    private String zpminsPointId			= "";
    
	public String getFilterPmTypeDesc() {
		return filterPmTypeDesc;
	}
	public void setFilterPmTypeDesc(String filterPmTypeDesc) {
		this.filterPmTypeDesc = filterPmTypeDesc;
	}
	public String getFilterFromInspectDate() {
		return filterFromInspectDate;
	}
	public void setFilterFromInspectDate(String filterFromInspectDate) {
		this.filterFromInspectDate = filterFromInspectDate;
	}
	public String getFilterToInspectDate() {
		return filterToInspectDate;
	}
	public void setFilterToInspectDate(String filterToInspectDate) {
		this.filterToInspectDate = filterToInspectDate;
	}
	public String getFilterPminsListId() {
		return filterPminsListId;
	}
	public void setFilterPminsListId(String filterPminsListId) {
		this.filterPminsListId = filterPminsListId;
	}
	public String getFilterPmDesc() {
		return filterPmDesc;
	}
	public void setFilterPmDesc(String filterPmDesc) {
		this.filterPmDesc = filterPmDesc;
	}
	public String getFilterEquipDesc() {
		return filterEquipDesc;
	}
	public void setFilterEquipDesc(String filterEquipDesc) {
		this.filterEquipDesc = filterEquipDesc;
	}
	public String getFilterManager() {
		return filterManager;
	}
	public void setFilterManager(String filterManager) {
		this.filterManager = filterManager;
	}
	public String getFilterPmTypeId() {
		return filterPmTypeId;
	}
	public void setFilterPmTypeId(String filterPmTypeId) {
		this.filterPmTypeId = filterPmTypeId;
	}
	public String getFilterEquipId() {
		return filterEquipId;
	}
	public void setFilterEquipId(String filterEquipId) {
		this.filterEquipId = filterEquipId;
	}
	public String getFilterManagerId() {
		return filterManagerId;
	}
	public void setFilterManagerId(String filterManagerId) {
		this.filterManagerId = filterManagerId;
	}
	public String getPmKind() {
		return pmKind;
	}
	public void setPmKind(String pmKind) {
		this.pmKind = pmKind;
	}
	public String getInsupdStatus() {
		return insupdStatus;
	}
	public void setInsupdStatus(String insupdStatus) {
		this.insupdStatus = insupdStatus;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getPmId() {
		return pmId;
	}
	public void setPmId(String pmId) {
		this.pmId = pmId;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getDeptId() {
		return deptId;
	}
	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	public String getPmInsListId() {
		return pmInsListId;
	}
	public void setPmInsListId(String pmInsListId) {
		this.pmInsListId = pmInsListId;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCheckPoint() {
		return checkPoint;
	}
	public void setCheckPoint(String checkPoint) {
		this.checkPoint = checkPoint;
	}
	public String getCheckType() {
		return checkType;
	}
	public void setCheckType(String checkType) {
		this.checkType = checkType;
	}
	public String getPmPointRsltStatus() {
		return pmPointRsltStatus;
	}
	public void setPmPointRsltStatus(String pmPointRsltStatus) {
		this.pmPointRsltStatus = pmPointRsltStatus;
	}
	public String getCheckMin() {
		return checkMin;
	}
	public void setCheckMin(String checkMin) {
		this.checkMin = checkMin;
	}
	public String getCheckMax() {
		return checkMax;
	}
	public void setCheckMax(String checkMax) {
		this.checkMax = checkMax;
	}
	public String getCheckBasisVal() {
		return checkBasisVal;
	}
	public void setCheckBasisVal(String checkBasisVal) {
		this.checkBasisVal = checkBasisVal;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getPminspointId() {
		return pminspointId;
	}
	public void setPminspointId(String pminspointId) {
		this.pminspointId = pminspointId;
	}
	public String getPmPointId() {
		return pmPointId;
	}
	public void setPmPointId(String pmPointId) {
		this.pmPointId = pmPointId;
	}
	public String getZpminslistId() {
		return zpminslistId;
	}
	public void setZpminslistId(String zpminslistId) {
		this.zpminslistId = zpminslistId;
	}
	public String getZpminsPointId() {
		return zpminsPointId;
	}
	public void setZpminsPointId(String zpminsPointId) {
		this.zpminsPointId = zpminsPointId;
	}
	public String getWkorDate() {
		return wkorDate;
	}
	public void setWkorDate(String wkorDate) {
		this.wkorDate = wkorDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
	public String getWorkTime() {
		return workTime;
	}
	public void setWorkTime(String workTime) {
		this.workTime = workTime;
	}
}
