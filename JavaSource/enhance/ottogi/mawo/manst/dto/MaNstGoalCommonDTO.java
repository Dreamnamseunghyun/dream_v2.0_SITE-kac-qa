package enhance.ottogi.mawo.manst.dto;

import common.bean.BaseDTO;

/**
 * 무정지목표율 공통
 * @author  kim21017
 * @version $Id: MaNstGoalCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaNstGoalCommonDTO extends BaseDTO
{
	/** 공장 No */
	private String popPlantNo 				= "";
	/** 과 No */
	private String popDeptNo 				= "";
	/** 라인 No */
	private String popLineNo 				= "";
	/** 메인라인 No */
	private String mainLineNo 				= "";
	/** 필터 년도 */
	private String filterYyyy	 			= "";
	/** 클릭했을 때 년도 */
	private String year						= "";
	
	
	public String getPopPlantNo() {
		return popPlantNo;
	}
	public void setPopPlantNo(String popPlantNo) {
		this.popPlantNo = popPlantNo;
	}
	public String getPopDeptNo() {
		return popDeptNo;
	}
	public void setPopDeptNo(String popDeptNo) {
		this.popDeptNo = popDeptNo;
	}
	public String getPopLineNo() {
		return popLineNo;
	}
	public void setPopLineNo(String popLineNo) {
		this.popLineNo = popLineNo;
	}
	public String getMainLineNo() {
		return mainLineNo;
	}
	public void setMainLineNo(String mainLineNo) {
		this.mainLineNo = mainLineNo;
	}
	public String getFilterYyyy() {
		return filterYyyy;
	}
	public void setFilterYyyy(String filterYyyy) {
		this.filterYyyy = filterYyyy;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
}
