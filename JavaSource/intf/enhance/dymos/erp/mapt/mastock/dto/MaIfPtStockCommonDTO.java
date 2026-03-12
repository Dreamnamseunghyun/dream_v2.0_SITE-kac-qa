package intf.enhance.dymos.erp.mapt.mastock.dto;

import common.bean.BaseDTO;

/**
 * 재고 Interface DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaIfPtStockCommonDTO extends BaseDTO
{
    
    /** 실행일자 */
    private String filterStartCreDate = "";
    private String filterEndCreDate   = "";
    
	public String getFilterStartCreDate() {
		return filterStartCreDate;
	}
	public void setFilterStartCreDate(String filterStartCreDate) {
		this.filterStartCreDate = filterStartCreDate;
	}
	public String getFilterEndCreDate() {
		return filterEndCreDate;
	}
	public void setFilterEndCreDate(String filterEndCreDate) {
		this.filterEndCreDate = filterEndCreDate;
	}
}
