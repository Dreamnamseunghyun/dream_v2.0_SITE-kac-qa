package intf.enhance.dymos.mes.mamesstop.dto;

import common.bean.BaseDTO;

/**
 * MES정지시간 Interface DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaIfMesStopCommonDTO extends BaseDTO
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
