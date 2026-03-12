package enhance.kac.fins.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 비행검사 공통 DTO
 * @author  kim21017
 * @version $Id: WorkFinsCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class WorkFinsCommonDTO extends BaseDTO
{
	/** 자재요청 id */
	private String filterDeptId 				= "";
	/** 자재요청 id */
	private String filterEquipId 				= "";
	/** 자재요청 id */
	private String filterEqLocId 				= "";
	/** 자재요청 id */
	private String filterExamBy 				= "";
	/** 자재요청 id */
	private String filterFinsDesc 				= "";
	/** 자재요청 id */
	private String filterFinsType 				= "";
	/** 자재요청 id */
	private String filterEquipDesc 				= "";
	/** 자재요청 id */
	private String filterDeptDesc 				= "";
	/** 자재요청 id */
	private String filterEqLocDesc 				= "";
	/** 자재요청 id */
	private String filterExamByDesc 				= "";
	/** 자재요청 id */
	private String filterStartDate 				= "";
	/** 자재요청 id */
	private String filterEndDate 				= "";
	/** 자재요청 id */
	private String finslstId 				= "";
	/** 자재요청 id */
	private String eqlocId 				= "";
	/** 비행검사상태 */
	private String filterFinsStatus 				= "";
	/** 비행검사상태명 */
	private String filterFinsStatusDesc				= "";
	/** 검사예정일 변경 3일 이내 */
	private String isPlanDateModified				= "";
	
	
	public String getIsPlanDateModified() {
		return isPlanDateModified;
	}
	public void setIsPlanDateModified(String isPlanDateModified) {
		this.isPlanDateModified = isPlanDateModified;
	}
	public String getFilterFinsStatus() {
		return filterFinsStatus;
	}
	public void setFilterFinsStatus(String filterFinsStatus) {
		this.filterFinsStatus = filterFinsStatus;
	}
	public String getFilterFinsStatusDesc() {
		return filterFinsStatusDesc;
	}
	public void setFilterFinsStatusDesc(String filterFinsStatusDesc) {
		this.filterFinsStatusDesc = filterFinsStatusDesc;
	}
	public String getEqlocId() {
		return eqlocId;
	}
	public void setEqlocId(String eqlocId) {
		this.eqlocId = eqlocId;
	}
	public String getFinslstId() {
		return finslstId;
	}
	public void setFinslstId(String finslstId) {
		this.finslstId = finslstId;
	}
	public String getFilterDeptId() {
		return filterDeptId;
	}
	public void setFilterDeptId(String filterDeptId) {
		this.filterDeptId = filterDeptId;
	}
	public String getFilterEquipId() {
		return filterEquipId;
	}
	public void setFilterEquipId(String filterEquipId) {
		this.filterEquipId = filterEquipId;
	}
	public String getFilterEqLocId() {
		return filterEqLocId;
	}
	public void setFilterEqLocId(String filterEqLocId) {
		this.filterEqLocId = filterEqLocId;
	}
	public String getFilterExamBy() {
		return filterExamBy;
	}
	public void setFilterExamBy(String filterExamBy) {
		this.filterExamBy = filterExamBy;
	}
	public String getFilterFinsDesc() {
		return filterFinsDesc;
	}
	public void setFilterFinsDesc(String filterFinsDesc) {
		this.filterFinsDesc = filterFinsDesc;
	}
	public String getFilterFinsType() {
		return filterFinsType;
	}
	public void setFilterFinsType(String filterFinsType) {
		this.filterFinsType = filterFinsType;
	}
	public String getFilterEquipDesc() {
		return filterEquipDesc;
	}
	public void setFilterEquipDesc(String filterEquipDesc) {
		this.filterEquipDesc = filterEquipDesc;
	}
	public String getFilterDeptDesc() {
		return filterDeptDesc;
	}
	public void setFilterDeptDesc(String filterDeptDesc) {
		this.filterDeptDesc = filterDeptDesc;
	}
	public String getFilterEqLocDesc() {
		return filterEqLocDesc;
	}
	public void setFilterEqLocDesc(String filterEqLocDesc) {
		this.filterEqLocDesc = filterEqLocDesc;
	}
	public String getFilterExamByDesc() {
		return filterExamByDesc;
	}
	public void setFilterExamByDesc(String filterExamByDesc) {
		this.filterExamByDesc = filterExamByDesc;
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
	
	
}
