package dream.pers.priv.info.dto;

import java.util.List;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 내정보 공통 DTO
 * @author  kim21017
 * @version $Id: MaMyInfoCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class MaMyInfoCommonDTO extends BaseDTO
{
	/** 사원번호 */
	private String userNo 		= "";
	/** 로그인 계정 */
	private String loginNo 		= "";
	/** 사원Id */
	private String userId 		= "";
	/** 계정명 */
	private String userName 	= "";
	/** 권한 */
	private String userGroup 	= "";
	/** 등록일 */
	private String regDate 		= "";
	/** 최근접속일 */
	private String loginDate 	= "";
	/** 연락처 */
	private String phone 		= "";
	/** 이메일 */
	private String email 		= "";
	/** 초기화면 */
	private String menuId 		= "";
	/** 초기화면명 */
	private String menuDesc 	= "";
	
	private String usrMenuId    = "";
	/** 연결 메뉴 ID*/
	private String linkMenuId   = "";
	/**보안등급*/
	private String securGradeId   = "";
	
	private String securGradeDesc   = "";
	/**화면Font크기*/
	private String scrnFontSizeId   	= "";
	
	private String scrnFontSizeDesc   	= "";
	/**본인교대조*/
	private String shiftTypeId   	= "";
	
	private String shiftTypeDesc   	= "";
    /** 위치ID */
    private String eqLocId		= "";
    /** 위치명 */
    private String eqLocDesc	= "";
    /** 공장코드 */
    private String plant		= "";
    /** 공장명 */
    private String plantDesc	= "";
    /** Dashboard View */
    private String alarmViewYn  = "";
    /** 작업그룹 id */
    private String wkCtrId		= "";
    /** 작업그룹 명 */
    private String wkCtrDesc	= "";
    /** 설비유형id */
	private String eqCtgTypeId	= "";
	/** 설비유형명 */
	private String eqCtgTypeDesc = "";
	/** Filter용부서Id */
	private String filterDeptId  = "";
	/** Filter용 부서명 */
	private String filterDeptDesc = "";
	/** Menu Display? */
	private String menuDisplay 	  = "";
	/** Menu Display Desc */
	private String menuDisplayDesc = "";
	
	/** 창고 */
	private String wcodeId		   = "";
	
	private String wcodeDesc	   = "";

    /** 참조ID[각테이블에 KEY] */
    private String objectId 	   = "";
    
    /** 사진구분[예:설비마스:EQMSTR] */
    private String objectType 		= "";
    private String objectTypeCode   = "";
    private String objectTypeDesc   = "";
    /** 사진파일등록ID */
    private String imageId = "";
	/** 사진파일Lists*/
	private List slideFileList      = null;
	private String description 		= "";
	
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public List getSlideFileList() {
		return slideFileList;
	}
	public void setSlideFileList(List slideFileList) {
		this.slideFileList = slideFileList;
	}
	public String getImageId() {
		return imageId;
	}
	public void setImageId(String imageId) {
		this.imageId = imageId;
	}
	public String getObjectId() {
		return objectId;
	}
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	public String getObjectType() {
		return objectType;
	}
	public void setObjectType(String objectType) {
		this.objectType = objectType;
	}
	public String getObjectTypeCode() {
		return objectTypeCode;
	}
	public void setObjectTypeCode(String objectTypeCode) {
		this.objectTypeCode = objectTypeCode;
	}
	public String getObjectTypeDesc() {
		return objectTypeDesc;
	}
	public void setObjectTypeDesc(String objectTypeDesc) {
		this.objectTypeDesc = objectTypeDesc;
	}
	public String getMenuDisplayDesc()
    {
        return menuDisplayDesc;
    }
    public void setMenuDisplayDesc(String menuDisplayDesc)
    {
        this.menuDisplayDesc = menuDisplayDesc;
    }
    public String getMenuDisplay()
    {
        return menuDisplay;
    }
    public void setMenuDisplay(String menuDisplay)
    {
        this.menuDisplay = menuDisplay;
    }
    public String getWkCtrId() {
		return wkCtrId;
	}
	public void setWkCtrId(String wkCtrId) {
		this.wkCtrId = wkCtrId;
	}
	public String getWkCtrDesc() {
		return wkCtrDesc;
	}
	public void setWkCtrDesc(String wkCtrDesc) {
		this.wkCtrDesc = wkCtrDesc;
	}
	public String getAlarmViewYn()
    {
        return alarmViewYn;
    }
    public void setAlarmViewYn(String alarmViewYn)
    {
        this.alarmViewYn = alarmViewYn;
    }
    public String getEqLocId() {
		return eqLocId;
	}
	public void setEqLocId(String eqLocId) {
		this.eqLocId = eqLocId;
	}
	public String getEqLocDesc() {
		return eqLocDesc;
	}
	public void setEqLocDesc(String eqLocDesc) {
		this.eqLocDesc = eqLocDesc;
	}
	public String getPlant() {
		return plant;
	}
	public void setPlant(String plant) {
		this.plant = plant;
	}
	public String getPlantDesc() {
		return plantDesc;
	}
	public void setPlantDesc(String plantDesc) {
		this.plantDesc = plantDesc;
	}
	public String getLinkMenuId()
    {
        return linkMenuId;
    }
    public String getSecurGradeId() {
		return securGradeId;
	}
	public void setSecurGradeId(String securGradeId) {
		this.securGradeId = securGradeId;
	}
	public String getSecurGradeDesc() {
		return securGradeDesc;
	}
	public void setSecurGradeDesc(String securGradeDesc) {
		this.securGradeDesc = securGradeDesc;
	}
	public String getScrnFontSizeId() {
		return scrnFontSizeId;
	}
	public void setScrnFontSizeId(String scrnFontSizeId) {
		this.scrnFontSizeId = scrnFontSizeId;
	}
	public String getScrnFontSizeDesc() {
		return scrnFontSizeDesc;
	}
	public void setScrnFontSizeDesc(String scrnFontSizeDesc) {
		this.scrnFontSizeDesc = scrnFontSizeDesc;
	}
	public void setLinkMenuId(String linkMenuId)
    {
        this.linkMenuId = linkMenuId;
    }
    public String getUsrMenuId()
    {
        return usrMenuId;
    }
    public void setUsrMenuId(String usrMenuId)
    {
        this.usrMenuId = usrMenuId;
    }
    public String getLoginNo() {
		return loginNo;
	}
	public void setLoginNo(String loginNo) {
		this.loginNo = loginNo;
	}
	public String getUserNo() {
		return userNo;
	}
	public void setUserNo(String userNo) {
		this.userNo = userNo;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserGroup() {
		return userGroup;
	}
	public void setUserGroup(String userGroup) {
		this.userGroup = userGroup;
	}
	public String getRegDate() {
		return regDate;
	}
	public void setRegDate(String regDate) {
		this.regDate = CommonUtil.convertDate(regDate);
	}
	public String getLoginDate() {
		return loginDate;
	}
	public void setLoginDate(String loginDate) {
		this.loginDate = CommonUtil.convertDate(loginDate);
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMenuId() {
		return menuId;
	}
	public void setMenuId(String menuId) {
		this.menuId = menuId;
	}
	public String getMenuDesc() {
		return menuDesc;
	}
	public void setMenuDesc(String menuDesc) {
		this.menuDesc = menuDesc;
	}
	public String getShiftTypeId() {
		return shiftTypeId;
	}
	public void setShiftTypeId(String shiftTypeId) {
		this.shiftTypeId = shiftTypeId;
	}
	public String getShiftTypeDesc() {
		return shiftTypeDesc;
	}
	public void setShiftTypeDesc(String shiftTypeDesc) {
		this.shiftTypeDesc = shiftTypeDesc;
	}
	public String getEqCtgTypeId() {
		return eqCtgTypeId;
	}
	public void setEqCtgTypeId(String eqCtgTypeId) {
		this.eqCtgTypeId = eqCtgTypeId;
	}
	public String getEqCtgTypeDesc() {
		return eqCtgTypeDesc;
	}
	public void setEqCtgTypeDesc(String eqCtgTypeDesc) {
		this.eqCtgTypeDesc = eqCtgTypeDesc;
	}
	public String getFilterDeptId() {
		return filterDeptId;
	}
	public void setFilterDeptId(String filterDeptId) {
		this.filterDeptId = filterDeptId;
	}
	public String getFilterDeptDesc() {
		return filterDeptDesc;
	}
	public void setFilterDeptDesc(String filterDeptDesc) {
		this.filterDeptDesc = filterDeptDesc;
	}
    public String getWcodeId()
    {
        return wcodeId;
    }
    public void setWcodeId(String wcodeId)
    {
        this.wcodeId = wcodeId;
    }
    public String getWcodeDesc()
    {
        return wcodeDesc;
    }
    public void setWcodeDesc(String wcodeDesc)
    {
        this.wcodeDesc = wcodeDesc;
    }
}
