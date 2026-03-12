package enhance.ottogi.makpi.maptbg.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 *  DTO
 * @author  kim21017
 * @version $Id: MaPtBgListDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaPtBgListDTO extends BaseDTO
{
	/** 년월 From */
	private String yyyymmFrom 		= "";
	/** 년월 To */
	private String yyyymmTo 		= "";
	/** 예산계정코드 */
	private String accountNo 		= "";
	/** 예산계정명 */
	private String accountDesc 		= "";
	/** 부서 ID */
	private String deptId 			= "";
	/** 부서명 */
	private String deptDesc 		= "";
	
	public String getYyyymmFrom() {
		return yyyymmFrom;
	}
	public void setYyyymmFrom(String yyyymmFrom) {
		this.yyyymmFrom = CommonUtil.convertDate(yyyymmFrom);
	}
	public String getYyyymmTo() {
		return yyyymmTo;
	}
	public void setYyyymmTo(String yyyymmTo) {
		this.yyyymmTo =CommonUtil.convertDate(yyyymmTo);
	}
	public String getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	public String getAccountDesc() {
		return accountDesc;
	}
	public void setAccountDesc(String accountDesc) {
		this.accountDesc = accountDesc;
	}
	public String getDeptId() {
		return deptId;
	}
	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	public String getDeptDesc() {
		return deptDesc;
	}
	public void setDeptDesc(String deptDesc) {
		this.deptDesc = deptDesc;
	}
}
