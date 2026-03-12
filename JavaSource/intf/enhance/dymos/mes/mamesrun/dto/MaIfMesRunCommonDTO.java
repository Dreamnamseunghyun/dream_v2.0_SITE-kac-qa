package intf.enhance.dymos.mes.mamesrun.dto;

import common.bean.BaseDTO;

/**
 * MES가동시간 Interface DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaIfMesRunCommonDTO extends BaseDTO
{
    
    /** EAI 처리일자 */
    private String filterStartEaiDate = "";
    private String filterEndEaiDate   = "";
    
    
	public String getFilterStartEaiDate() {
		return filterStartEaiDate;
	}
	public void setFilterStartEaiDate(String filterStartEaiDate) {
		this.filterStartEaiDate = filterStartEaiDate;
	}
	public String getFilterEndEaiDate() {
		return filterEndEaiDate;
	}
	public void setFilterEndEaiDate(String filterEndEaiDate) {
		this.filterEndEaiDate = filterEndEaiDate;
	}
}
