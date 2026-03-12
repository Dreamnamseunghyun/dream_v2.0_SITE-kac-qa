package enhance.kac.rpt.rins.edit.rpt.dto;

import common.bean.BaseDTO;

/**
 * 점검결과추가 팝업 DTO
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 */
public class LovKacRptRinsEditRptListDTO extends BaseDTO
{
	/** filter 점검형태 */
    private String filterPmTypeDesc= "";
    /** filter 점검형태 Id */
    private String filterPmTypeId= "";
    /** filter 점검일자 From */
    private String filterFromInspectDate= "";
    /** filter 점검일자 To */
    private String filterToInspectDate= "";
    /** filter 점검번호 */
    private String filterPminslistId= "";
    /** filter 점검명 */
    private String filterPmDesc= "";
    /** filter 시설명 */
    private String filterEquipDesc= "";
    /** filter 시설 Id*/
    private String filterEquipId= "";
    /** filter 수정자 명*/
    private String filterUpdByDesc= "";
    /** filter수정자 id */
    private String filterUpdById= "";
    /** 점검결과수정결재 ID */
    private String zinsUpdRptId= "";
    /** 점검결과수정 ID */
    private String zpminsListId= "";
    /** 점검결과결재 Pmlist ID */
    private String zinsUpdRptPmId= "";
    
	public String getFilterPmTypeDesc() {
		return filterPmTypeDesc;
	}
	public void setFilterPmTypeDesc(String filterPmTypeDesc) {
		this.filterPmTypeDesc = filterPmTypeDesc;
	}
	public String getFilterFromInspectDate() {
		return filterFromInspectDate;
	}
	public void setFilterFromInspectDate(String filterFromInspectDate) {
		this.filterFromInspectDate = filterFromInspectDate;
	}
	public String getFilterPminslistId() {
		return filterPminslistId;
	}
	public void setFilterPminslistId(String filterPminslistId) {
		this.filterPminslistId = filterPminslistId;
	}
	public String getFilterPmDesc() {
		return filterPmDesc;
	}
	public void setFilterPmDesc(String filterPmDesc) {
		this.filterPmDesc = filterPmDesc;
	}
	public String getFilterEquipDesc() {
		return filterEquipDesc;
	}
	public void setFilterEquipDesc(String filterEquipDesc) {
		this.filterEquipDesc = filterEquipDesc;
	}
	public String getFilterUpdByDesc() {
		return filterUpdByDesc;
	}
	public void setFilterUpdByDesc(String filterUpdByDesc) {
		this.filterUpdByDesc = filterUpdByDesc;
	}
	public String getFilterPmTypeId() {
		return filterPmTypeId;
	}
	public void setFilterPmTypeId(String filterPmTypeId) {
		this.filterPmTypeId = filterPmTypeId;
	}
	public String getFilterToInspectDate() {
		return filterToInspectDate;
	}
	public void setFilterToInspectDate(String filterToInspectDate) {
		this.filterToInspectDate = filterToInspectDate;
	}
	public String getFilterEquipId() {
		return filterEquipId;
	}
	public void setFilterEquipId(String filterEquipId) {
		this.filterEquipId = filterEquipId;
	}
	public String getFilterUpdById() {
		return filterUpdById;
	}
	public void setFilterUpdById(String filterUpdById) {
		this.filterUpdById = filterUpdById;
	}
	public String getZinsUpdRptId() {
		return zinsUpdRptId;
	}
	public void setZinsUpdRptId(String zinsUpdRptId) {
		this.zinsUpdRptId = zinsUpdRptId;
	}
	public String getZpminsListId() {
		return zpminsListId;
	}
	public void setZpminsListId(String zpminsListId) {
		this.zpminsListId = zpminsListId;
	}
	public String getZinsUpdRptPmId() {
		return zinsUpdRptPmId;
	}
	public void setZinsUpdRptPmId(String zinsUpdRptPmId) {
		this.zinsUpdRptPmId = zinsUpdRptPmId;
	}
}
