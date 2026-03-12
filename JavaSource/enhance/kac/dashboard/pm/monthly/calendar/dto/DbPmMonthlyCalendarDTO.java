package enhance.kac.dashboard.pm.monthly.calendar.dto;

import common.bean.BaseDTO;

/**
 * 대시보드 - 검사 일정
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 * 
 */
public class DbPmMonthlyCalendarDTO extends BaseDTO
{
	/** 조회조건 */
	private String searchType	= "";

	public String getSearchType() {
		return searchType;
	}

	public void setSearchType(String searchType) {
		this.searchType = searchType;
	}
}
