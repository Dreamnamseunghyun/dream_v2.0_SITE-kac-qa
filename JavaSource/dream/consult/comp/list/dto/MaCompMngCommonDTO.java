package dream.consult.comp.list.dto;

import common.bean.BaseDTO;

/**
 * 회사설정 공통 DTO
 * @author  kim21017
 * @version $Id: MaCompMngCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaCompMngCommonDTO extends BaseDTO
{
	/** 회사설정 ID */
	private String compNo 				= "";
	/** 필터 회사설정 No */
	private String filterCompNo 		= "";
	
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getFilterCompNo() {
		return filterCompNo;
	}
	public void setFilterCompNo(String filterCompNo) {
		this.filterCompNo = filterCompNo;
	}
}
