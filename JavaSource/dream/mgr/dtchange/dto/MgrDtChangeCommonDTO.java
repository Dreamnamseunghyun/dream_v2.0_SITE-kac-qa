package dream.mgr.dtchange.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * Audit Trail DTO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * 
 */
public class MgrDtChangeCommonDTO extends BaseDTO
{
	/** datachangelog ID */
	private String datachangelogId 			= "";
	/** datachangelog Detail ID */
	private String datachangelogDtlId 		= "";
	/** object ID */
	private String objectId 				= "";

	/** FILTER 변경일자 from */
	private String filterFromDate	 		= "";
	/** FILTER 변경일자 to */
	private String filterToDate 			= "";
	/** FILTER 시설 ID */
	private String filterEquipId	 		= "";
	/** FILTER 시설명 */
	private String filterEquipDesc	 		= "";
	/** FILTER 시설위치 ID */
	private String filterEqlocId 			= "";
	/** FILTER 시설위치명 */
	private String filterEqlocDesc 			= "";
	/** FILTER 점검종류ID */
	private String filterProcSubTypeId	 	= "";
	/** FILTER 점검종류명 */
	private String filterProcSubTypeDesc	= "";
	/** FILTER PM DESC */
	private String filterPmDesc 			= "";

	public String getDatachangelogId() {
		return datachangelogId;
	}
	public void setDatachangelogId(String datachangelogId) {
		this.datachangelogId = datachangelogId;
	}
	public String getDatachangelogDtlId() {
		return datachangelogDtlId;
	}
	public void setDatachangelogDtlId(String datachangelogDtlId) {
		this.datachangelogDtlId = datachangelogDtlId;
	}
	public String getObjectId() {
		return objectId;
	}
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	public String getFilterFromDate() {
		return filterFromDate;
	}
	public void setFilterFromDate(String filterFromDate) {
		this.filterFromDate = CommonUtil.convertDate(filterFromDate);
	}
	public String getFilterToDate() {
		return filterToDate;
	}
	public void setFilterToDate(String filterToDate) {
		this.filterToDate = CommonUtil.convertDate(filterToDate);
	}
	public String getFilterEquipId() {
		return filterEquipId;
	}
	public void setFilterEquipId(String filterEquipId) {
		this.filterEquipId = filterEquipId;
	}
	public String getFilterEquipDesc() {
		return filterEquipDesc;
	}
	public void setFilterEquipDesc(String filterEquipDesc) {
		this.filterEquipDesc = filterEquipDesc;
	}
	public String getFilterEqlocId() {
		return filterEqlocId;
	}
	public void setFilterEqlocId(String filterEqlocId) {
		this.filterEqlocId = filterEqlocId;
	}
	public String getFilterEqlocDesc() {
		return filterEqlocDesc;
	}
	public void setFilterEqlocDesc(String filterEqlocDesc) {
		this.filterEqlocDesc = filterEqlocDesc;
	}
	public String getFilterProcSubTypeId() {
		return filterProcSubTypeId;
	}
	public void setFilterProcSubTypeId(String filterProcSubTypeId) {
		this.filterProcSubTypeId = filterProcSubTypeId;
	}
	public String getFilterProcSubTypeDesc() {
		return filterProcSubTypeDesc;
	}
	public void setFilterProcSubTypeDesc(String filterProcSubTypeDesc) {
		this.filterProcSubTypeDesc = filterProcSubTypeDesc;
	}
	public String getFilterPmDesc() {
		return filterPmDesc;
	}
	public void setFilterPmDesc(String filterPmDesc) {
		this.filterPmDesc = filterPmDesc;
	}
}
