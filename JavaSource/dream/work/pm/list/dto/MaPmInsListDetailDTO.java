package dream.work.pm.list.dto;

import common.bean.BaseDTO;

/**
 * 상세 DTO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 *
 */
public class MaPmInsListDetailDTO extends BaseDTO
{
	private String pmId  			= "";
	private String woType    		= "";
	private String pmType    		= "";
	private String pminsschedId  	= "";
	private String schedDate     	= "";
	private String pmequipId     	= "";
	private String equipId   		= "";
	private String workNumber    	= "";
	private String schedWorkNumber  = "";
	private String pminslistId   	= "";
	
	public String getPmId() {
		return pmId;
	}
	public void setPmId(String pmId) {
		this.pmId = pmId;
	}
	public String getWoType() {
		return woType;
	}
	public void setWoType(String woType) {
		this.woType = woType;
	}
	public String getPmType() {
		return pmType;
	}
	public void setPmType(String pmType) {
		this.pmType = pmType;
	}
	public String getPminsschedId() {
		return pminsschedId;
	}
	public void setPminsschedId(String pminsschedId) {
		this.pminsschedId = pminsschedId;
	}
	public String getSchedDate() {
		return schedDate;
	}
	public void setSchedDate(String schedDate) {
		this.schedDate = schedDate;
	}
	public String getPmequipId() {
		return pmequipId;
	}
	public void setPmequipId(String pmequipId) {
		this.pmequipId = pmequipId;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getWorkNumber() {
		return workNumber;
	}
	public void setWorkNumber(String workNumber) {
		this.workNumber = workNumber;
	}
	public String getSchedWorkNumber() {
		return schedWorkNumber;
	}
	public void setSchedWorkNumber(String schedWorkNumber) {
		this.schedWorkNumber = schedWorkNumber;
	}
	public String getPminslistId() {
		return pminslistId;
	}
	public void setPminslistId(String pminslistId) {
		this.pminslistId = pminslistId;
	}
}
