package intf.enhance.dymos.pda.mapmschedlist.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 월간예방일정 공통 DTO
 * @author  kim21017
 * @version $Id: IfPmSchedCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class IfPmSchedCommonDTO extends BaseDTO
{
	
	/** 계획일자 From  */
	private String planFromDate            = "";
	/** 계획일자 To */
	private String planToDate              = "";
	/** 부서코드 */
	private String deptNo                  = "";
	/** Work Group No */
	private String wkctrNo				   = "";
	/** Eq Ctg Type */
	private String eqCtgType				   = "";
	/** Eq Ctg Type */
	private String eqLocNo				   = "";
	
	
	public String getPlanFromDate() {
		return planFromDate;
	}
	public void setPlanFromDate(String planFromDate) {
		this.planFromDate = planFromDate;
	}
	public String getPlanToDate() {
		return planToDate;
	}
	public void setPlanToDate(String planToDate) {
		this.planToDate = planToDate;
	}
	public String getDeptNo() {
		return deptNo;
	}
	public void setDeptNo(String deptNo) {
		this.deptNo = deptNo;
	}
	public String getWkctrNo() {
		return wkctrNo;
	}
	public void setWkctrNo(String wkctrNo) {
		this.wkctrNo = wkctrNo;
	}
	public String getEqCtgType() {
		return eqCtgType;
	}
	public void setEqCtgType(String eqCtgType) {
		this.eqCtgType = eqCtgType;
	}
	public String getEqLocNo() {
		return eqLocNo;
	}
	public void setEqLocNo(String eqLocNo) {
		this.eqLocNo = eqLocNo;
	}
	
	
	
}
