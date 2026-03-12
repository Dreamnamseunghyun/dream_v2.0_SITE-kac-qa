package enhance.dymos.magkpi.mamt.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 글로벌 월간보전지표 DTO
 * @author  kim21017
 * @version $Id: MaGlMonthlyMtChartDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */


public class MaGlMonthlyMtChartDTO extends BaseDTO
{
	/** 필터-년월 */
	private String filterYyyymm 		= "";
	
	/** 필터 - 회사 */
	private String filterCompNo			= "";
	
	/**필터 -회사명  */
	private String filterCompDesc		= "";
	
	
	public String getFilterCompNo() {
		return filterCompNo;
	}

	public void setFilterCompNo(String filterCompNo) {
		this.filterCompNo = filterCompNo;
	}

	public String getFilterCompDesc() {
		return filterCompDesc;
	}

	public void setFilterCompDesc(String filterCompDesc) {
		this.filterCompDesc = filterCompDesc;
	}

	public String getFilterYyyymm() {
		return filterYyyymm;
	}

	public void setFilterYyyymm(String filterYyyymm) {
		this.filterYyyymm = CommonUtil.convertDate(filterYyyymm);
	}
	
}
