package dream.mgr.ptt.dto;

import common.bean.BaseDTO;

/**
 * 파티션관리 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MgrPttCommonDTO extends BaseDTO
{
	/** 테이블ID */
	private String tableId              = "";
	/** 테이블파티션 ID */
	private String tablePttId           = "";
	/** Filter-파티션종류 */
	private String filterPttType		= "";
	/** Filter-파티션적용 */
	private String filterPttApply 		= "";
	/** Filter-테이블명 */
	private String filterTableName		= "";
	/** Filter-테이블설명 */
	private String filterDesc			= "";
	/** Filter-파티션종류명 */
	private String filterPttTypeDesc	= "";
	
	public String getTableId() {
		return tableId;
	}
	public void setTableId(String tableId) {
		this.tableId = tableId;
	}
	public String getTablePttId() {
		return tablePttId;
	}
	public void setTablePttId(String tablePttId) {
		this.tablePttId = tablePttId;
	}
	public String getFilterPttType() {
		return filterPttType;
	}
	public void setFilterPttType(String filterPttType) {
		this.filterPttType = filterPttType;
	}
	public String getFilterPttApply() {
		return filterPttApply;
	}
	public void setFilterPttApply(String filterPttApply) {
		this.filterPttApply = filterPttApply;
	}
	public String getFilterTableName() {
		return filterTableName;
	}
	public void setFilterTableName(String filterTableName) {
		this.filterTableName = filterTableName;
	}
	public String getFilterDesc() {
		return filterDesc;
	}
	public void setFilterDesc(String filterDesc) {
		this.filterDesc = filterDesc;
	}
	public String getFilterPttTypeDesc() {
		return filterPttTypeDesc;
	}
	public void setFilterPttTypeDesc(String filterPttTypeDesc) {
		this.filterPttTypeDesc = filterPttTypeDesc;
	}
	
}
