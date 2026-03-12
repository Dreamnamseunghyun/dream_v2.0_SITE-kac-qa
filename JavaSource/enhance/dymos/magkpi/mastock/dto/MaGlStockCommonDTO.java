package enhance.dymos.magkpi.mastock.dto;

import common.bean.BaseDTO;

/**
 * 공장별 현재고 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaGlStockCommonDTO extends BaseDTO
{
	/** Filter-법인코드 */
	private String filterCompId 		   = "";
	/** Filter-법인명 */
	private String filterCompDesc 		   = "";
	/** Filter-부품명규격 */
	private String filterPartNameSize	   = "";
	
	
	public String getFilterCompId() {
		return filterCompId;
	}
	public void setFilterCompId(String filterCompId) {
		this.filterCompId = filterCompId;
	}
	public String getFilterCompDesc() {
		return filterCompDesc;
	}
	public void setFilterCompDesc(String filterCompDesc) {
		this.filterCompDesc = filterCompDesc;
	}
	public String getFilterPartNameSize() {
		return filterPartNameSize;
	}
	public void setFilterPartNameSize(String filterPartNameSize) {
		this.filterPartNameSize = filterPartNameSize;
	}
}
