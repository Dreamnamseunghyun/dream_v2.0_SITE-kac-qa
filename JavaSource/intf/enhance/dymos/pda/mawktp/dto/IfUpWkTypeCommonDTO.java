package intf.enhance.dymos.pda.mawktp.dto;

import common.bean.BaseDTO;

/**
 * 보전부서 공통 DTO
 * @author
 * @version $Id: $
 * @since   1.0
 *
 */
public class IfUpWkTypeCommonDTO extends BaseDTO
{

	/** 회사코드 */
	private String compNo                   = "";
	/** work center Id */
	private String wkCtrId                   = "";

	/** Filter-회사코드 */
	private String filterCompNo 		    = "";
	/** 필터 work center코드 */
	private String filterWkCtrNo            	= "";
	/** 필터 work center명 */
	private String filterDescription 		= "";
	/** 사용여부 */
	private String filterIsUse              = "";
	private String filterIsUseDesc          = "";
	/** 상위work center코드 */
	private String filterPWkCtrId            = "";
	private String filterPWkCtrDesc          = "";
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getWkCtrId() {
		return wkCtrId;
	}
	public void setWkCtrId(String wkCtrId) {
		this.wkCtrId = wkCtrId;
	}
	public String getFilterCompNo() {
		return filterCompNo;
	}
	public void setFilterCompNo(String filterCompNo) {
		this.filterCompNo = filterCompNo;
	}
	public String getFilterWkCtrNo() {
		return filterWkCtrNo;
	}
	public void setFilterWkCtrNo(String filterWkCtrNo) {
		this.filterWkCtrNo = filterWkCtrNo;
	}
	public String getFilterDescription() {
		return filterDescription;
	}
	public void setFilterDescription(String filterDescription) {
		this.filterDescription = filterDescription;
	}
	public String getFilterIsUse() {
		return filterIsUse;
	}
	public void setFilterIsUse(String filterIsUse) {
		this.filterIsUse = filterIsUse;
	}
	public String getFilterIsUseDesc() {
		return filterIsUseDesc;
	}
	public void setFilterIsUseDesc(String filterIsUseDesc) {
		this.filterIsUseDesc = filterIsUseDesc;
	}
	public String getFilterPWkCtrId() {
		return filterPWkCtrId;
	}
	public void setFilterPWkCtrId(String filterPWkCtrId) {
		this.filterPWkCtrId = filterPWkCtrId;
	}
	public String getFilterPWkCtrDesc() {
		return filterPWkCtrDesc;
	}
	public void setFilterPWkCtrDesc(String filterPWkCtrDesc) {
		this.filterPWkCtrDesc = filterPWkCtrDesc;
	}
	
	
	
	
}
