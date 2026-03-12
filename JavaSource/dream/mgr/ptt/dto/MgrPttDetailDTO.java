package dream.mgr.ptt.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 파티션관리 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class MgrPttDetailDTO extends BaseDTO
{
	/** 테이블ID */
	private String tableId		= "";
	/** 테이블파티션ID */
	private String tablePttId		= "";
	/** 파티션종류ID */
	private String tablePttType 	= "";
	/** 테이블명 */
	private String tableName	    = "";
	/** 테이블설명 */
	private String description  	= "";
	/** 파티션종류명  */
	private String tablePttTypeDesc	= "";
	/** 전체수량 */
	private String rowCount			= "";
	/** 비고 */
	private String remark 			= "";
	
	public String getRowCount() {
		return rowCount;
	}
	public void setRowCount(String rowCount) {
		this.rowCount = rowCount;
	}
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
	public String getTablePttType() {
		return tablePttType;
	}
	public void setTablePttType(String tablePttType) {
		this.tablePttType = tablePttType;
	}
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getTablePttTypeDesc() {
		return tablePttTypeDesc;
	}
	public void setTablePttTypeDesc(String tablePttTypeDesc) {
		this.tablePttTypeDesc = tablePttTypeDesc;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
}
