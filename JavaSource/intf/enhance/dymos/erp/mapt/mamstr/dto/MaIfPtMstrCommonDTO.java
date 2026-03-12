package intf.enhance.dymos.erp.mapt.mamstr.dto;

import common.bean.BaseDTO;

/**
 * 자재마스터 Interface DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaIfPtMstrCommonDTO extends BaseDTO
{
    
    /** 수신 후 생성일자 */
    private String filterStartReceviedDate = "";
    private String filterEndReceviedDate   = "";
    
	public String getFilterStartReceviedDate() {
		return filterStartReceviedDate;
	}
	public void setFilterStartReceviedDate(String filterStartReceviedDate) {
		this.filterStartReceviedDate = filterStartReceviedDate;
	}
	public String getFilterEndReceviedDate() {
		return filterEndReceviedDate;
	}
	public void setFilterEndReceviedDate(String filterEndReceviedDate) {
		this.filterEndReceviedDate = filterEndReceviedDate;
	}
}
