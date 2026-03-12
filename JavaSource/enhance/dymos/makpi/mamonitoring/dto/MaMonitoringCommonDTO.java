package enhance.dymos.makpi.mamonitoring.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 체코 레포트 DTO
 * @author  kim21017
 * @version $Id: MaMonitoringCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaMonitoringCommonDTO extends BaseDTO
{
	/** 필터-검색일자 */
	private String filterWrkDate			= "";
	/** 필터-공장*/
	private String filterPlantId			= "";
	
	private String[][] popupGrid   ;
	
	public String[][] getPopupGrid() {
		return popupGrid;
	}

	public void setPopupGrid(String[][] popupGrid) {
		this.popupGrid = popupGrid;
	}

	public String getFilterWrkDate() {
		return filterWrkDate;
	}

	public void setFilterWrkDate(String filterWrkDate) {
		this.filterWrkDate = CommonUtil.convertDate(filterWrkDate);
	}

	public String getFilterPlantId() {
		return filterPlantId;
	}

	public void setFilterPlantId(String filterPlantId) {
		this.filterPlantId = filterPlantId;
	}
	
	
}
