package dream.mgr.dtchange.dto;

import common.bean.BaseDTO;

/**
 * MgrDtChangeHist Page - DTO
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 *
 */
public class MgrDtChangeHistListDTO extends BaseDTO
{
	/** tracelog ID */
	private String datachangelogId 		= "";
	/** tracelog Detail ID */
	private String datachangelogDtlId 	= "";
	
	/** object ID */
	private String objectId 		= "";
	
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
}
