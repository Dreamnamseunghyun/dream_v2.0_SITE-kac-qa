package dream.consult.comp.list.dto;

import common.bean.BaseDTO;

/**
 * 회사설정 - 상세 DTO
 * @author  kim21017
 * @version $Id: MaCompMngDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class MaCompMngDetailDTO extends BaseDTO
{
	
	/** 회사설정ID */
	private String compNo 			= "";
	/** 설정명 */
	private String compDesc 		= "";
	/** 스킨(레이아웃)설정값 */
	private String ctPath 			= "";
	private String ctPathDesc		= "";
	/** default 회사여부 */
	private String initCtPathYn		= "";
	/**사용여부*/
	private String isUse 			= "";
	
	
	
	
	public String getIsUse() {
		return isUse;
	}
	public void setIsUse(String isUse) {
		this.isUse = isUse;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getCompDesc() {
		return compDesc;
	}
	public void setCompDesc(String compDesc) {
		this.compDesc = compDesc;
	}
	public String getCtPath() {
		return ctPath;
	}
	public void setCtPath(String ctPath) {
		this.ctPath = ctPath;
	}
	public String getInitCtPathYn() {
		return initCtPathYn;
	}
	public void setInitCtPathYn(String initCtPathYn) {
		this.initCtPathYn = initCtPathYn;
	}
	public String getCtPathDesc() {
		return ctPathDesc;
	}
	public void setCtPathDesc(String ctPathDesc) {
		this.ctPathDesc = ctPathDesc;
	}
	
	
	
}
