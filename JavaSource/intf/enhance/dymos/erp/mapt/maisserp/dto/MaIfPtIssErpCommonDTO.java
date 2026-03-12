package intf.enhance.dymos.erp.mapt.maisserp.dto;

import common.bean.BaseDTO;

/**
 * 자재출고처리내역 Interface DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaIfPtIssErpCommonDTO extends BaseDTO
{
    
    /** 일자 */
    private String filterStartRecDate = "";
    private String filterEndRecDate   = "";
    
    
	public String getFilterStartRecDate() {
		return filterStartRecDate;
	}
	public void setFilterStartRecDate(String filterStartRecDate) {
		this.filterStartRecDate = filterStartRecDate;
	}
	public String getFilterEndRecDate() {
		return filterEndRecDate;
	}
	public void setFilterEndRecDate(String filterEndRecDate) {
		this.filterEndRecDate = filterEndRecDate;
	}
}
