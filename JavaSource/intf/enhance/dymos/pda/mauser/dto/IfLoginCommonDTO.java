package intf.enhance.dymos.pda.mauser.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 작업결과 공통 DTO
 * @author  kim21017
 * @version $Id: IfLoginCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class IfLoginCommonDTO extends BaseDTO
{
	
	/** 회사코드 */
	private String compNo				= "";
	/** 로그인계정 */
	private String userNo				= "";
	/** 터미털 타입 */
	private String terminalType			= "";
	/** 터미털 ID*/
	private String terminalNo			= "";
	
	
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getUserNo() {
		return userNo;
	}
	public void setUserNo(String userNo) {
		this.userNo = userNo;
	}
	public String getTerminalType() {
		return terminalType;
	}
	public void setTerminalType(String terminalType) {
		this.terminalType = terminalType;
	}
	public String getTerminalNo() {
		return terminalNo;
	}
	public void setTerminalNo(String terminalNo) {
		this.terminalNo = terminalNo;
	}
	
	
	
}
