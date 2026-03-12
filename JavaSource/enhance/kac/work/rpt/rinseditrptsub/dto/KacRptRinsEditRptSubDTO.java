package enhance.kac.work.rpt.rinseditrptsub.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 * 
 */
public class KacRptRinsEditRptSubDTO extends BaseDTO
{
	/* Key Id */
    private String zinsupdrptId           = "";
    
    private String zinsupdrptpmId		  = "";
    private String zpmlinslistId		  = "";
	
	private String pmKindDesc             = "";
	private String equipDesc              = "";
	private String description            = "";
	private String remark                 = "";
	private String contents                = "";
	private String updBy                  = "";
	private String updDate                = "";
	public String getZinsupdrptId() {
		return zinsupdrptId;
	}
	public void setZinsupdrptId(String zinsupdrptId) {
		this.zinsupdrptId = zinsupdrptId;
	}
	public String getZinsupdrptpmId() {
		return zinsupdrptpmId;
	}
	public void setZinsupdrptpmId(String zinsupdrptpmId) {
		this.zinsupdrptpmId = zinsupdrptpmId;
	}
	public String getZpmlinslistId() {
		return zpmlinslistId;
	}
	public void setZpmlinslistId(String zpmlinslistId) {
		this.zpmlinslistId = zpmlinslistId;
	}
	public String getPmKindDesc() {
		return pmKindDesc;
	}
	public void setPmKindDesc(String pmKindDesc) {
		this.pmKindDesc = pmKindDesc;
	}
	public String getEquipDesc() {
		return equipDesc;
	}
	public void setEquipDesc(String equipDesc) {
		this.equipDesc = equipDesc;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getContents() {
		return contents;
	}
	public void setContents(String contents) {
		this.contents = contents;
	}
	public String getUpdBy() {
		return updBy;
	}
	public void setUpdBy(String updBy) {
		this.updBy = updBy;
	}
	public String getUpdDate() {
		return updDate;
	}
	public void setUpdDate(String updDate) {
		this.updDate = updDate;
	}
	
	
	
}
