package dream.work.pm.std.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 표준항목 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class MaStdPartDetailDTO extends BaseDTO
{
	/** 점검Id */
	private String stWrkPartId			= "";
	/** 점검Id */
	private String partNo				= "";
	/** 점검Id */
	private String partDesc				= "";
	/** 점검Id */
	private String remark				= "";
	/** 점검Id */
	private String partId				= "";
	
	public String getStWrkPartId() {
		return stWrkPartId;
	}
	public void setStWrkPartId(String stWrkPartId) {
		this.stWrkPartId = stWrkPartId;
	}
	public String getPartNo() {
		return partNo;
	}
	public void setPartNo(String partNo) {
		this.partNo = partNo;
	}
	public String getPartDesc() {
		return partDesc;
	}
	public void setPartDesc(String partDesc) {
		this.partDesc = partDesc;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getPartId() {
		return partId;
	}
	public void setPartId(String partId) {
		this.partId = partId;
	}
	

}
