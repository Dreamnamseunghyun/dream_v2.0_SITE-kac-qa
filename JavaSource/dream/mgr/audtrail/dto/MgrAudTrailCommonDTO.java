package dream.mgr.audtrail.dto;

import common.bean.BaseDTO;

/**
 * Audit Trail DTO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * 
 */
public class MgrAudTrailCommonDTO extends BaseDTO
{
	/** tracelog ID */
	private String tracelogId		= "";
	/** object ID */
	private String objectId 		= "";
	/** file_name */
	private String fileName		 	= "";
	/** PROC_TYPE */
	private String procType		 	= "";
	/** PROC_SUB_TYPE */
	private String procSubType	 	= "";
	
	public String getTracelogId() {
		return tracelogId;
	}
	public void setTracelogId(String tracelogId) {
		this.tracelogId = tracelogId;
	}
	public String getProcType() {
		return procType;
	}
	public void setProcType(String procType) {
		this.procType = procType;
	}
	public String getProcSubType() {
		return procSubType;
	}
	public void setProcSubType(String procSubType) {
		this.procSubType = procSubType;
	}
	public String getObjectId() {
		return objectId;
	}
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	
}
