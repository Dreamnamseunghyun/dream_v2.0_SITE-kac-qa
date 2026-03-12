package enhance.dymos.makpi.mabmyear.dto;

import common.bean.BaseDTO;

/**
 * 예방점검경향분석 DTO
 * @author  kim21017
 * @version $Id: MaBmYearChartDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaBmYearChartDTO extends BaseDTO
{
	/** 필터-년 */
	private String filterYyyy			= "";
	/** 필터-공장아이디 */
	private String filterPlantDesc 		= "";
	/** 필터-공장명 */
	private String filterPlantId 		= "";

	public String getFilterYyyy() {
		return filterYyyy;
	}

	public void setFilterYyyy(String filterYyyy) {
		this.filterYyyy = filterYyyy;
	}

	public String getFilterPlantDesc() {
		return filterPlantDesc;
	}

	public void setFilterPlantDesc(String filterPlantDesc) {
		this.filterPlantDesc = filterPlantDesc;
	}

	public String getFilterPlantId() {
		return filterPlantId;
	}

	public void setFilterPlantId(String filterPlantId) {
		this.filterPlantId = filterPlantId;
	}

	
}
