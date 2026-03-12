package dream.mgr.user.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 사용자 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class MaUserDetailDTO extends BaseDTO
{
	/** 회사코드 */
	private String compNo 			= "";
	/** 사용자 ID */
	private String userId 			= "";
	/** 사용자 번호 */
	private String userNo 			= "";
	/** 비밀번호 */
	private String password 		= "";
	/** 사용자명 */
	private String userName 		= "";
	/** 사용자그룹Id */
	private String usrGrpId         = "";
	/** 사용자그룹명 */
	private String usrGrpName       = "";
	/** 초기화면 Id */
	private String initMenuId		= "";
	/** 초기화면명  */
	private String initMenuDesc     = "";
	/** 사원 ID */
	private String empId            = "";
	/** 사원 번호 */
	private String empNo            = "";
	/** 사원명 */
	private String empName          = "";
	/** 핸드폰 */
	private String mphone           = "";
	/** 이메일 */
	private String email            = "";
	/** 사용여부  */
	private String isUse            = "";
	/** 사용여부명 */
	private String isUseDesc        = "";
	/** 등록일 */
	private String regDate	        = "";
	/** 최근접근일 */
	private String loginDate		= "";
	/** 모니터링 대상여부 */
	private String isMonitor		= "";
	/** 교대조id */
	private String shiftTypeId		= "";
	/** 교대조명 */
	private String shiftTypeDesc	= "";
	/** 설비유형id */
	private String eqCtgTypeId		= "";
	/** 설비유형명 */
	private String eqCtgTypeDesc	= "";
	/** 메뉴표시id */
	private String menuDisplayId	= "";
	/** 메뉴표시명 */
	private String menuDisplayDesc	= "";
	/** 성능검사 책임자 */
	private String isFunc			= "";
	/** 기술등급ID */
	private String facilGradeId		= "";
	/** 기술등급명 */
	private String facilGradeDesc	= "";
	/** 유지보수일지 검토책임자 */
	private String isWoRpt			= "";
	/** 성능점검일지 검토책임자 */
	private String isFnInsRpt		= "";
	
	private String isLockedDesc     = "";
	
	private String isLocked         = "";
	
	/** 문서권한 Id */
	private String securGrade		= "";
	/** 문서권한명 */
	private String securGradeDesc	= "";
	
	
	public String getSecurGrade() {
		return securGrade;
	}
	public void setSecurGrade(String securGrade) {
		this.securGrade = securGrade;
	}
	public String getSecurGradeDesc() {
		return securGradeDesc;
	}
	public void setSecurGradeDesc(String securGradeDesc) {
		this.securGradeDesc = securGradeDesc;
	}
	public String getIsLockedDesc()
    {
        return isLockedDesc;
    }
    public void setIsLockedDesc(String isLockedDesc)
    {
        this.isLockedDesc = isLockedDesc;
    }
    public String getIsLocked()
    {
        return isLocked;
    }
    public void setIsLocked(String isLocked)
    {
        this.isLocked = isLocked;
    }
    public String getFacilGradeId() {
		return facilGradeId;
	}
	public void setFacilGradeId(String facilGradeId) {
		this.facilGradeId = facilGradeId;
	}
	public String getFacilGradeDesc() {
		return facilGradeDesc;
	}
	public void setFacilGradeDesc(String facilGradeDesc) {
		this.facilGradeDesc = facilGradeDesc;
	}
	public String getIsWoRpt() {
		return isWoRpt;
	}
	public void setIsWoRpt(String isWoRpt) {
		this.isWoRpt = isWoRpt;
	}
	public String getIsFnInsRpt() {
		return isFnInsRpt;
	}
	public void setIsFnInsRpt(String isFnInsRpt) {
		this.isFnInsRpt = isFnInsRpt;
	}
	public String getIsFunc() {
		return isFunc;
	}
	public void setIsFunc(String isFunc) {
		this.isFunc = isFunc;
	}
	public String getMenuDisplayId() {
		return menuDisplayId;
	}
	public void setMenuDisplayId(String menuDisplayId) {
		this.menuDisplayId = menuDisplayId;
	}
	public String getMenuDisplayDesc() {
		return menuDisplayDesc;
	}
	public void setMenuDisplayDesc(String menuDisplayDesc) {
		this.menuDisplayDesc = menuDisplayDesc;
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
	public String getIsMonitor() {
		return isMonitor;
	}
	public void setIsMonitor(String isMonitor) {
		this.isMonitor = isMonitor;
	}
	public String getIsUseDesc()
    {
        return isUseDesc;
    }
    public void setIsUseDesc(String isUseDesc)
    {
        this.isUseDesc = isUseDesc;
    }
    public String getEmpNo()
    {
        return empNo;
    }
    public void setEmpNo(String empNo)
    {
        this.empNo = empNo;
    }
    public String getUserNo()
    {
        return userNo;
    }
    public void setUserNo(String userNo)
    {
        this.userNo = userNo;
    }
    public String getUsrGrpId()
    {
        return usrGrpId;
    }
    public void setUsrGrpId(String usrGrpId)
    {
        this.usrGrpId = usrGrpId;
    }
    public String getUsrGrpName()
    {
        return usrGrpName;
    }
    public void setUsrGrpName(String usrGrpName)
    {
        this.usrGrpName = usrGrpName;
    }
    public String getInitMenuId()
    {
        return initMenuId;
    }
    public void setInitMenuId(String initMenuId)
    {
        this.initMenuId = initMenuId;
    }
    public String getInitMenuDesc()
    {
        return initMenuDesc;
    }
    public void setInitMenuDesc(String initMenuDesc)
    {
        this.initMenuDesc = initMenuDesc;
    }
    public String getEmpName() 
	{
		return empName;
	}
	public void setEmpName(String empName) 
	{
		this.empName = empName;
	}
	public String getCompNo() 
	{
		return compNo;
	}
	public void setCompNo(String compNo) 
	{
		this.compNo = compNo;
	}
	public String getUserId() 
	{
		return userId;
	}
	public void setUserId(String userId) 
	{
		this.userId = userId;
	}
	public String getPassword() 
	{
		return password;
	}
	public void setPassword(String password) 
	{
		this.password = password;
	}

	public String getUserName() 
	{
		return userName;
	}
	public void setUserName(String userName) 
	{
		this.userName = userName;
	}
	public String getEmpId() 
	{
		return empId;
	}
	public void setEmpId(String empId) 
	{
		this.empId = empId;
	}
	public String getMphone() 
	{
		return mphone;
	}
	public void setMphone(String mphone) 
	{
		this.mphone = mphone;
	}
	public String getEmail() 
	{
		return email;
	}
	public void setEmail(String email) 
	{
		this.email = email;
	}
	public String getIsUse() 
	{
		return isUse;
	}
	public void setIsUse(String isUse) 
	{
		this.isUse = isUse;
	}
	public String getRegDate() 
	{
		return regDate;
	}
	public void setRegDate(String regDate) 
	{
		this.regDate = CommonUtil.convertDate(regDate);
	}
	public String getLoginDate() 
	{
		return loginDate;
	}
	public void setLoginDate(String loginDate) 
	{System.out.println("테스트"+loginDate);
		this.loginDate = CommonUtil.convertDate(loginDate);
	}
	
}
