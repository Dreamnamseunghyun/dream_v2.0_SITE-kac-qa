package dream.mgr.dtchange.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 상세 DTO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 *
 */
public class MgrDtChangeDetailDTO extends BaseDTO
{
	/** tracelog ID */
	private String datachangelogId 		= "";
	/** tracelog Detail ID */
	private String datachangelogDtlId 	= "";
	/** 시설위치 id */
	private String eqlocId		 		= "";
	/** 시설위치명  */
	private String eqlocDesc			= "";
	/** 시설 id */
	private String equipId		 		= "";
	/** 시설명  */
	private String eqDesc				= "";
	/** 점검종류ID */
	private String procSubTypeId		= "";
	/** 점검종류명  */
	private String procSubTypeDesc		= "";
	/** 변경자 id */
	private String updBy		 		= "";
	/** 변경자명  */
	private String updByDesc			= "";
	/** object ID */
	private String objectId 			= "";
	/** 점검항목명 */
	private String pmDesc				= "";
	/** 변경항목 */
	private String changePointDesc		= "";
	/** 변경일자  */
	private String updTime 				= "";
	/** 변경사유 */
	private String changeReason			= "";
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
	public String getEqlocId() {
		return eqlocId;
	}
	public void setEqlocId(String eqlocId) {
		this.eqlocId = eqlocId;
	}
	public String getEqlocDesc() {
		return eqlocDesc;
	}
	public void setEqlocDesc(String eqlocDesc) {
		this.eqlocDesc = eqlocDesc;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getEqDesc() {
		return eqDesc;
	}
	public void setEqDesc(String eqDesc) {
		this.eqDesc = eqDesc;
	}
	public String getProcSubTypeId() {
		return procSubTypeId;
	}
	public void setProcSubTypeId(String procSubTypeId) {
		this.procSubTypeId = procSubTypeId;
	}
	public String getProcSubTypeDesc() {
		return procSubTypeDesc;
	}
	public void setProcSubTypeDesc(String procSubTypeDesc) {
		this.procSubTypeDesc = procSubTypeDesc;
	}
	public String getUpdBy() {
		return updBy;
	}
	public void setUpdBy(String updBy) {
		this.updBy = updBy;
	}
	public String getUpdByDesc() {
		return updByDesc;
	}
	public void setUpdByDesc(String updByDesc) {
		this.updByDesc = updByDesc;
	}
	public String getObjectId() {
		return objectId;
	}
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	public String getPmDesc() {
		return pmDesc;
	}
	public void setPmDesc(String pmDesc) {
		this.pmDesc = pmDesc;
	}
	public String getChangePointDesc() {
		return changePointDesc;
	}
	public void setChangePointDesc(String changePointDesc) {
		this.changePointDesc = changePointDesc;
	}
	public String getUpdTime() {
		return updTime;
	}
	public void setUpdTime(String updTime) {
		this.updTime = updTime;
	}
	public String getChangeReason() {
		return changeReason;
	}
	public void setChangeReason(String changeReason) {
		this.changeReason = changeReason;
	}
}
