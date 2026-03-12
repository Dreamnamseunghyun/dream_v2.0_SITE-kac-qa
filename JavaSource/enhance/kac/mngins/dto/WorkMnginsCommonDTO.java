package enhance.kac.mngins.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 관리검사 공통 DTO
 * @author  kim21017
 * @version $Id: WorkMnginsCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class WorkMnginsCommonDTO extends BaseDTO
{
	/** 자재요청 id */
	private String filterEquipId 				= "";
	/** 자재요청 id */
	private String filterDeptId 				= "";
	/** 자재요청 id */
	private String filterEqLocId 				= "";
	/** 자재요청 id */
	private String filterMngInsStatusId 				= "";
	/** 자재요청 id */
	private String filterMngInsLstStatusId 				= "";
	/** 자재요청 id */
	private String filterMnginsDesc 				= "";
	/** 자재요청 id */
	private String filterRegulation 				= "";
	/** 자재요청 id */
	private String filterEquipDesc 				= "";
	/** 자재요청 id */
	private String filterDeptDesc 				= "";
	/** 자재요청 id */
	private String filterEqLocDesc 				= "";
	/** 자재요청 id */
	private String filterMngInsStatus 				= "";
	/** 자재요청 id */
	private String filterMngInsLstStatus 				= "";
	/** 자재요청 id */
	private String mngInsLstId 				= "";
	
	private String eqlocId 				= "";
	
	public String getEqlocId() {
		return eqlocId;
	}
	public void setEqlocId(String eqlocId) {
		this.eqlocId = eqlocId;
	}
	public String getFilterEquipId() {
		return filterEquipId;
	}
	public void setFilterEquipId(String filterEquipId) {
		this.filterEquipId = filterEquipId;
	}
	public String getFilterDeptId() {
		return filterDeptId;
	}
	public void setFilterDeptId(String filterDeptId) {
		this.filterDeptId = filterDeptId;
	}
	public String getFilterEqLocId() {
		return filterEqLocId;
	}
	public void setFilterEqLocId(String filterEqLocId) {
		this.filterEqLocId = filterEqLocId;
	}
	public String getFilterMngInsStatusId() {
		return filterMngInsStatusId;
	}
	public void setFilterMngInsStatusId(String filterMngInsStatusId) {
		this.filterMngInsStatusId = filterMngInsStatusId;
	}
	public String getFilterMngInsLstStatusId() {
		return filterMngInsLstStatusId;
	}
	public void setFilterMngInsLstStatusId(String filterMngInsLstStatusId) {
		this.filterMngInsLstStatusId = filterMngInsLstStatusId;
	}
	public String getFilterMnginsDesc() {
		return filterMnginsDesc;
	}
	public void setFilterMnginsDesc(String filterMnginsDesc) {
		this.filterMnginsDesc = filterMnginsDesc;
	}
	public String getFilterRegulation() {
		return filterRegulation;
	}
	public void setFilterRegulation(String filterRegulation) {
		this.filterRegulation = filterRegulation;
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
	public String getFilterMngInsStatus() {
		return filterMngInsStatus;
	}
	public void setFilterMngInsStatus(String filterMngInsStatus) {
		this.filterMngInsStatus = filterMngInsStatus;
	}
	public String getFilterMngInsLstStatus() {
		return filterMngInsLstStatus;
	}
	public void setFilterMngInsLstStatus(String filterMngInsLstStatus) {
		this.filterMngInsLstStatus = filterMngInsLstStatus;
	}
	public String getMngInsLstId() {
		return mngInsLstId;
	}
	public void setMngInsLstId(String mngInsLstId) {
		this.mngInsLstId = mngInsLstId;
	}
	
	
	
}
