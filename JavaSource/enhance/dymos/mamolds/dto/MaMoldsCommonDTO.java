package enhance.dymos.mamolds.dto;

import common.bean.BaseDTO;

/**
 * 금형관리 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaMoldsCommonDTO extends BaseDTO
{
    /** 금형설비Id */
    private String equipId             = "";
    
    /** Filter - 금형설비No */
    private String filterItemNo          = "";
    /** Filter - 금형설비명 */
    private String filterEquipDesc       = "";
    /** Filter - 금형위치번호 */
    private String filterMoldsNo         = "";
    /** Filter - 금형위치명 */
    private String filterMoldsDesc       = "";
    /** Filter - 차종구분 */
    private String filterEqMoldAtype     = "";
    /** Filter - 차종구분명 */
    private String filterEqMoldAtypeDesc = "";
    /** Filter - Door 타입 */
    private String filterEqMoldBtype     = "";
    /** Filter - Door 타입 명 */
    private String filterEqMoldBtypeDesc = "";
    
	public String getFilterEqMoldAtype() {
		return filterEqMoldAtype;
	}
	public void setFilterEqMoldAtype(String filterEqMoldAtype) {
		this.filterEqMoldAtype = filterEqMoldAtype;
	}
	public String getFilterEqMoldAtypeDesc() {
		return filterEqMoldAtypeDesc;
	}
	public void setFilterEqMoldAtypeDesc(String filterEqMoldAtypeDesc) {
		this.filterEqMoldAtypeDesc = filterEqMoldAtypeDesc;
	}
	public String getFilterEqMoldBtype() {
		return filterEqMoldBtype;
	}
	public void setFilterEqMoldBtype(String filterEqMoldBtype) {
		this.filterEqMoldBtype = filterEqMoldBtype;
	}
	public String getFilterEqMoldBtypeDesc() {
		return filterEqMoldBtypeDesc;
	}
	public void setFilterEqMoldBtypeDesc(String filterEqMoldBtypeDesc) {
		this.filterEqMoldBtypeDesc = filterEqMoldBtypeDesc;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getFilterItemNo() {
		return filterItemNo;
	}
	public void setFilterItemNo(String filterItemNo) {
		this.filterItemNo = filterItemNo;
	}
	public String getFilterEquipDesc() {
		return filterEquipDesc;
	}
	public void setFilterEquipDesc(String filterEquipDesc) {
		this.filterEquipDesc = filterEquipDesc;
	}
	public String getFilterMoldsNo() {
		return filterMoldsNo;
	}
	public void setFilterMoldsNo(String filterMoldsNo) {
		this.filterMoldsNo = filterMoldsNo;
	}
	public String getFilterMoldsDesc() {
		return filterMoldsDesc;
	}
	public void setFilterMoldsDesc(String filterMoldsDesc) {
		this.filterMoldsDesc = filterMoldsDesc;
	}
}
