package common.bean;

import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/**
 * T4Config 테이블 혹은 기타 필요한 설정
 * 변수들은 모두 이곳에 넣고 사용한다.
 * @author  javaworker
 * @version $Id: MwareConfig.java,v 1.2 2015/01/09 00:16:44 pochul2423 Exp $
 * @since   1.0
 *
 */
public class MwareConfig
{
	/** taconfig 데이타 추가 추가해 됨. */
	private static String mailSenderId  = "";
	private static String systemAdminGroup  = "";
	private static String fileDir  = "";
	private static String gridMaxLoadCount  = "";
	private static String batchExecUserId  = "";
	private static String loginkeyvalue	= ""; //로그인 화면 없이 포탈접속 확인값
	
	private static String isUseWorkCalendar	= "";
	private static String isManagePmiWithOrder	= "";
	
	private static String imgFileType = "";
	private static String fileType = "";
	private static String maxFileSize = "";
	private static String workCloseTermDay = "";
	private static String ifauthseed = "";
	private static String aesKey	= "";   //암호/복호화 키
	
	private static String bdMonthlyTvalue  = "";
	private static String bdnMonthlyTvalue  = "";
	private static String bdhMonthlyTvalue  = "";
	private static String mttrMonthlyTvalue  = "";
	private static String mtbfMonthlyTvalue  = "";
	private static String stockMonthlyTvalue  = "";
	private static String isPartsRecycleType  = "";
	private static String closingDay	= "";   
	private static String lastClosedDate	= "";  
	private static String dayWorkingTime	= "";  
	private static String nightWorkingTime	= "";  
	
	/** SLP 지표 (설비정지시간 포함됐을 때 목표값.) */
	private static String bdMonthlyTvalueEq  = "";
	private static String bdnMonthlyTvalueEq  = "";
	private static String bdhMonthlyTvalueEq  = "";
	private static String mttrMonthlyTvalueEq  = "";
	private static String mtbfMonthlyTvalueEq  = "";
	
	
	/** ERP(SAP) Interface Info */
	private static String ifErpUrl         = "";
	private static String ifErpUserName    = "";
	private static String ifErpPassword    = "";
    
	private static String popupNextTime 	= "";   //모니터링페이지 팝업 넘김시간
	
	private static String globalUrl 	= "";
	
	private static String globalUserName	= "";
	
	private static String globalPassword	= "";
	
	private static String globalDriveName	= "";
	
	/** AutoComplete result length */
	private static String acLength  = "";
	
	/** Mail Server Info */
	private static String mailSenderPwd  = "";
	private static String mailSenderServer  = "";
	
	/** Company & Language in System */
	private static List<Map> companies	= null;
	private static List<Map> languages	= null;

	/** Decorator Map List */
	private static List<Map> decoMapList= null;
	
	private static String isPwSafetyLength  = "";
	private static String isChangePwNeeded  = "";
	private static String pwChangeCycleDay  = "";
	
	public static String osName = System.getProperty("os.name").toString().toUpperCase();
	
	/** KAC Sap Connect Info */
	private static String jcoAshost	= "";
	
	private static String jcoSysnr	= "";
	
	private static String jcoClient	= "";
	
	private static String jcoLang	= "";
	
	private static String jcoUser	= "";
	
	private static String jcoPasswd	= "";
	

	   /** KAC App Connect Info */
	private static String appProtid    = "";
	
	private static String appJobid    = "";
	
	private static String appAsurl    = "";
	
	private static String appAsopenurl    = "";
	
    private static String reportJrffiledir    = "";
    
    private static String appCreateserver    = "";
    
    private static String appAttachurl    = "";
	//private static String appProcID    = "";
    
    /** KAC Mail Connect Info */
    private static String mailAsurl    = "";
    
    /** 안드로이드 버전, apk url */
    private static String androidVersionCode = "";
    private static String androidApkUrl = "";
    
    /** Audit Trail */
    private static String isUseAuditTrail = "";
    private static String isUseAuditTrailRead    = "";
    
    /** OTP URL */
    private static String otpUrl = "";
    
    private static String isUsePageAccessLogging = "";
    
    /** System Code Table */
    private static String sysCodeJson = null;

    private static int defaultOffset = TimeZone.getDefault().getRawOffset()/1000/60/60;

    private static String dateFormat ="yyyyMMdd";
    private static String dateTimeFormat = "yyyyMMddHH24MISS";
    
    private static String pwFailLimitCnt       = "";
    
    
	public static String getPwFailLimitCnt()
    {
        return pwFailLimitCnt;
    }

    public static void setPwFailLimitCnt(String pwFailLimitCnt)
    {
        MwareConfig.pwFailLimitCnt = pwFailLimitCnt;
    }

    public static String getSysCodeJson() {
		return sysCodeJson;
	}

	public static int getDefaultOffset()
    {
        return defaultOffset;
    }

    public static void setDefaultOffset(int defaultOffset)
    {
        MwareConfig.defaultOffset = defaultOffset;
    }

    public static String getDateFormat()
    {
        return dateFormat;
    }

    public static void setDateFormat(String dateFormat)
    {
        MwareConfig.dateFormat = dateFormat;
    }

    public static String getDateTimeFormat()
    {
        return dateTimeFormat;
    }

    public static void setDateTimeFormat(String dateTimeFormat)
    {
        MwareConfig.dateTimeFormat = dateTimeFormat;
    }

    public static void setSysCodeJson(String sysCodeJson) {
		MwareConfig.sysCodeJson = sysCodeJson;
	}

	public static String getIsUsePageAccessLogging() {
		return isUsePageAccessLogging;
	}

	public static void setIsUsePageAccessLogging(String isUsePageAccessLogging) {
		MwareConfig.isUsePageAccessLogging = isUsePageAccessLogging;
	}

	public static String getIsUseAuditTrail() {
		return isUseAuditTrail;
	}

	public static void setIsUseAuditTrail(String isUseAuditTrail) {
		MwareConfig.isUseAuditTrail = isUseAuditTrail;
	}

	public static String getIsUseAuditTrailRead() {
		return isUseAuditTrailRead;
	}

	public static void setIsUseAuditTrailRead(String isUseAuditTrailRead) {
		MwareConfig.isUseAuditTrailRead = isUseAuditTrailRead;
	}

	public static String getOtpUrl() {
		return otpUrl;
	}

	public static void setOtpUrl(String otpUrl) {
		MwareConfig.otpUrl = otpUrl;
	}

	public static String getAndroidVersionCode() {
		return androidVersionCode;
	}

	public static void setAndroidVersionCode(String androidVersionCode) {
		MwareConfig.androidVersionCode = androidVersionCode;
	}

	public static String getAndroidApkUrl() {
		return androidApkUrl;
	}

	public static void setAndroidApkUrl(String androidApkUrl) {
		MwareConfig.androidApkUrl = androidApkUrl;
	}

	public static String getAppAttachurl()
    {
        return appAttachurl;
    }

    public static void setAppAttachurl(String appAttachurl)
    {
        MwareConfig.appAttachurl = appAttachurl;
    }

    public static String getMailAsurl()
    {
        return mailAsurl;
    }

    public static void setMailAsurl(String mailAsurl)
    {
        MwareConfig.mailAsurl = mailAsurl;
    }

    public static String getOsName() {
		return osName;
	}

	public static String getAppCreateserver()
    {
        return appCreateserver;
    }

    public static void setAppCreateserver(String appCreateserver)
    {
        MwareConfig.appCreateserver = appCreateserver;
    }

    public static void setOsName(String osName) {
		MwareConfig.osName = osName;
	}

	public static String getJcoAshost() {
		return jcoAshost;
	}

	public static void setJcoAshost(String jcoAshost) {
		MwareConfig.jcoAshost = jcoAshost;
	}

	public static String getJcoSysnr() {
		return jcoSysnr;
	}

	public static void setJcoSysnr(String jcoSysnr) {
		MwareConfig.jcoSysnr = jcoSysnr;
	}

	public static String getJcoClient() {
		return jcoClient;
	}

	public static void setJcoClient(String jcoClient) {
		MwareConfig.jcoClient = jcoClient;
	}

	public static String getJcoLang() {
		return jcoLang;
	}

	public static void setJcoLang(String jcoLang) {
		MwareConfig.jcoLang = jcoLang;
	}

	public static String getJcoUser() {
		return jcoUser;
	}

	public static void setJcoUser(String jcoUser) {
		MwareConfig.jcoUser = jcoUser;
	}

	public static String getJcoPasswd() {
		return jcoPasswd;
	}

	public static void setJcoPasswd(String jcoPasswd) {
		MwareConfig.jcoPasswd = jcoPasswd;
	}

	public static List<Map> getDecoMapList() {
		return decoMapList;
	}

	public static void setDecoMapList(List<Map> decoMapList) {
		MwareConfig.decoMapList = decoMapList;
	}

	public static String getFileType() {
		return fileType;
	}

	public static void setFileType(String fileType) {
		MwareConfig.fileType = fileType;
	}

	public static String getIsManagePmiWithOrder() {
		return isManagePmiWithOrder;
	}

	public static void setIsManagePmiWithOrder(String isManagePmiWithOrder) {
		MwareConfig.isManagePmiWithOrder = isManagePmiWithOrder;
	}

	public static String getPwChangeCycleDay() {
		return pwChangeCycleDay;
	}

	public static void setPwChangeCycleDay(String pwChangeCycleDay) {
		MwareConfig.pwChangeCycleDay = pwChangeCycleDay;
	}

	public static String getIsChangePwNeeded() {
		return isChangePwNeeded;
	}

	public static void setIsChangePwNeeded(String isChangePwNeeded) {
		MwareConfig.isChangePwNeeded = isChangePwNeeded;
	}

	public static String getIsPwSafetyLength() {
		return isPwSafetyLength;
	}

	public static void setIsPwSafetyLength(String isPwSafetyLength) {
		MwareConfig.isPwSafetyLength = isPwSafetyLength;
	}

	public static List<Map> getCompanies() {
		return companies;
	}

	public static void setCompanies(List<Map> companies) {
		MwareConfig.companies = companies;
	}

	public static List<Map> getLanguages() {
		return languages;
	}

	public static void setLanguages(List<Map> languages) {
		MwareConfig.languages = languages;
	}

	public static String getDayWorkingTime() {
		return dayWorkingTime;
	}

	public static void setDayWorkingTime(String dayWorkingTime) {
		MwareConfig.dayWorkingTime = dayWorkingTime;
	}

	public static String getNightWorkingTime() {
		return nightWorkingTime;
	}

	public static void setNightWorkingTime(String nightWorkingTime) {
		MwareConfig.nightWorkingTime = nightWorkingTime;
	}

	public static String getIfauthseed() {
		return ifauthseed;
	}

	public static void setIfauthseed(String ifauthseed) {
		MwareConfig.ifauthseed = ifauthseed;
	}

	public static String getLastClosedDate() {
		return lastClosedDate;
	}

	public static void setLastClosedDate(String lastClosedDate) {
		MwareConfig.lastClosedDate = lastClosedDate;
	}

	public static String getClosingDay() {
		return closingDay;
	}

	public static void setClosingDay(String closingDay) {
		MwareConfig.closingDay = closingDay;
	}

	public static String getMailSenderPwd() {
		return mailSenderPwd;
	}

	public static void setMailSenderPwd(String mailSenderPwd) {
		MwareConfig.mailSenderPwd = mailSenderPwd;
	}

	public static String getMailSenderServer() {
		return mailSenderServer;
	}

	public static void setMailSenderServer(String mailSenderServer) {
		MwareConfig.mailSenderServer = mailSenderServer;
	}

	public static String getBdhMonthlyTvalue() {
		return bdhMonthlyTvalue;
	}

	public static void setBdhMonthlyTvalue(String bdhMonthlyTvalue) {
		MwareConfig.bdhMonthlyTvalue = bdhMonthlyTvalue;
	}

	public static String getBdhMonthlyTvalueEq() {
		return bdhMonthlyTvalueEq;
	}

	public static void setBdhMonthlyTvalueEq(String bdhMonthlyTvalueEq) {
		MwareConfig.bdhMonthlyTvalueEq = bdhMonthlyTvalueEq;
	}

	public static String getBdnMonthlyTvalue() {
		return bdnMonthlyTvalue;
	}

	public static void setBdnMonthlyTvalue(String bdnMonthlyTvalue) {
		MwareConfig.bdnMonthlyTvalue = bdnMonthlyTvalue;
	}

	public static String getBdnMonthlyTvalueEq() {
		return bdnMonthlyTvalueEq;
	}

	public static void setBdnMonthlyTvalueEq(String bdnMonthlyTvalueEq) {
		MwareConfig.bdnMonthlyTvalueEq = bdnMonthlyTvalueEq;
	}

	public static String getBdMonthlyTvalueEq() {
		return bdMonthlyTvalueEq;
	}

	public static String getAcLength()
    {
        return acLength;
    }

    public static void setAcLength(String acLength)
    {
        MwareConfig.acLength = acLength;
    }

    public static void setBdMonthlyTvalueEq(String bdMonthlyTvalueEq) {
		MwareConfig.bdMonthlyTvalueEq = bdMonthlyTvalueEq;
	}

	public static String getMttrMonthlyTvalueEq() {
		return mttrMonthlyTvalueEq;
	}

	public static void setMttrMonthlyTvalueEq(String mttrMonthlyTvalueEq) {
		MwareConfig.mttrMonthlyTvalueEq = mttrMonthlyTvalueEq;
	}

	public static String getMtbfMonthlyTvalueEq() {
		return mtbfMonthlyTvalueEq;
	}

	public static void setMtbfMonthlyTvalueEq(String mtbfMonthlyTvalueEq) {
		MwareConfig.mtbfMonthlyTvalueEq = mtbfMonthlyTvalueEq;
	}

	public static String getGlobalUrl() {
		return globalUrl;
	}

	public static void setGlobalUrl(String globalUrl) {
		MwareConfig.globalUrl = globalUrl;
	}

	public static String getGlobalUserName() {
		return globalUserName;
	}

	public static void setGlobalUserName(String globalUserName) {
		MwareConfig.globalUserName = globalUserName;
	}

	public static String getGlobalPassword() {
		return globalPassword;
	}

	public static void setGlobalPassword(String globalPassword) {
		MwareConfig.globalPassword = globalPassword;
	}

	public static String getGlobalDriveName() {
		return globalDriveName;
	}

	public static void setGlobalDriveName(String globalDriveName) {
		MwareConfig.globalDriveName = globalDriveName;
	}

	public static String getPopupNextTime() {
		return popupNextTime;
	}

	public static void setPopupNextTime(String popupNextTime) {
		MwareConfig.popupNextTime = popupNextTime;
	}

	public static String getIsUseWorkCalendar() {
		return isUseWorkCalendar;
	}

	public static void setIsUseWorkCalendar(String isUseWorkCalendar) {
		MwareConfig.isUseWorkCalendar = isUseWorkCalendar;
	}

	public static String getIfErpUrl()
    {
        return ifErpUrl;
    }

    public static void setIfErpUrl(String ifErpUrl)
    {
        MwareConfig.ifErpUrl = ifErpUrl;
    }

    public static String getIfErpUserName()
    {
        return ifErpUserName;
    }

    public static void setIfErpUserName(String ifErpUserName)
    {
        MwareConfig.ifErpUserName = ifErpUserName;
    }

    public static String getIfErpPassword()
    {
        return ifErpPassword;
    }

    public static void setIfErpPassword(String ifErpPassword)
    {
        MwareConfig.ifErpPassword = ifErpPassword;
    }

	public static String getBdMonthlyTvalue() {
		return bdMonthlyTvalue;
	}
	public static void setBdMonthlyTvalue(String bdMonthlyTvalue) {
		MwareConfig.bdMonthlyTvalue = bdMonthlyTvalue;
	}
	public static String getMttrMonthlyTvalue() {
		return mttrMonthlyTvalue;
	}
	public static void setMttrMonthlyTvalue(String mttrMonthlyTvalue) {
		MwareConfig.mttrMonthlyTvalue = mttrMonthlyTvalue;
	}
	public static String getMtbfMonthlyTvalue() {
		return mtbfMonthlyTvalue;
	}
	public static void setMtbfMonthlyTvalue(String mtbfMonthlyTvalue) {
		MwareConfig.mtbfMonthlyTvalue = mtbfMonthlyTvalue;
	}
	public static String getStockMonthlyTvalue() {
		return stockMonthlyTvalue;
	}
	public static void setStockMonthlyTvalue(String stockMonthlyTvalue) {
		MwareConfig.stockMonthlyTvalue = stockMonthlyTvalue;
	}
	// Named User
    /** Named User License 여부 */
    private static boolean isNamedUser = true;
    /** Named User License 일때 접속자 가능 수 */
    private static int namedUserCount = 10;
    
    //==========================================================
    
    //==========================================================
    /** 해당 PAGE의 BUTTON */
    private static Hashtable buttonTable = null;
    /** SECURITY */
    private static Hashtable securityTable = null;
    /** Tab page */
    private static Hashtable tabPagesTable = null;
    /** Page */
    private static Hashtable pagesTable = null;
    /** MENU PATH */
    private static Hashtable menuPathTable = null;
    /** Page Field Setting */
    private static Hashtable pageFieldTable = null;
    //==========================================================
    
    /** Wep App Path */
    private static String webAppPath = "";
    /** Conetext Path */
    private static String contextPath = "";
    /** Server Name */
    private static String serverName = "";
    /** Server Port */
    private static int serverPort = 8080;
    /** 절대 password */
    private static String superMan = "";
    /** 로그인 화면 ctpath */
    private static String initCtPath = "";
    /** PR확정시 PO자동생성여부 */
    private static String pocreateAfterPrcomp = "";
    /** 로그인 화면 compNo */
    private static String compNo 		= "";
    /** 부품등급 기본 값 */
    private static String partGrade 	 = "";
    
    public static String getPartGrade() {
		return partGrade;
	}

	public static void setPartGrade(String partGrade) {
		MwareConfig.partGrade = partGrade;
	}

	public static String getPocreateAfterPrcomp() {
		return pocreateAfterPrcomp;
	}

	public static void setPocreateAfterPrcomp(String pocreateAfterPrcomp) {
		MwareConfig.pocreateAfterPrcomp = pocreateAfterPrcomp;
	}

	public static String getCompNo() {
		return compNo;
	}

	public static void setCompNo(String compNo) {
		MwareConfig.compNo = compNo;
	}

	public static Hashtable getPageFieldTable()
    {
        return pageFieldTable;
    }
    public static void setPageFieldTable(Hashtable pageFieldTable)
    {
        MwareConfig.pageFieldTable = pageFieldTable;
    }
    public static String getAesKey() {
		return aesKey;
	}
	public static void setAesKey(String aesKey) {
		MwareConfig.aesKey = aesKey;
	}
	public static String getImgFileType()
    {
        return imgFileType;
    }
    public static void setImgFileType(String imgFileType)
    {
        MwareConfig.imgFileType = imgFileType;
    }
    public static String getMaxFileSize()
    {
        return maxFileSize;
    }
    public static void setMaxFileSize(String maxFileSize)
    {
        MwareConfig.maxFileSize = maxFileSize;
    }
    public static String getInitCtPath() {
		return initCtPath;
	}
	public static void setInitCtPath(String initCtPath) {
		MwareConfig.initCtPath = initCtPath;
	}
	public static String getLoginkeyvalue() {
		return loginkeyvalue;
	}
	public static void setLoginkeyvalue(String loginkeyvalue) {
		MwareConfig.loginkeyvalue = loginkeyvalue;
	}
	public static String getSuperMan() {
		return superMan;
	}
	public static void setSuperMan(String superMan) {
		MwareConfig.superMan = superMan;
	}
	public static String getContextPath() {
		return contextPath;
	}
	public static void setContextPath(String contextPath) {
		MwareConfig.contextPath = contextPath;
	}
	public static String getServerName() {
		return serverName;
	}
	public static void setServerName(String serverName) {
		MwareConfig.serverName = serverName;
	}
	public static int getServerPort() {
		return serverPort;
	}
	public static void setServerPort(int serverPort) {
		MwareConfig.serverPort = serverPort;
	}
	public static String getWebAppPath() {
		return webAppPath;
	}
	public static void setWebAppPath(String webAppPath) {
		MwareConfig.webAppPath = webAppPath;
	}
	public static String getMailSenderId() {
		return mailSenderId;
	}
	public static void setMailSenderId(String mailSenderId) {
		MwareConfig.mailSenderId = mailSenderId;
	}
	public static String getSystemAdminGroup() {
		return systemAdminGroup;
	}
	public static void setSystemAdminGroup(String systemAdminGroup) {
		MwareConfig.systemAdminGroup = systemAdminGroup;
	}
	public static String getFileDir() {
		return fileDir;
	}
	public static void setFileDir(String fileDir) {
		MwareConfig.fileDir = fileDir;
	}
	public static String getGridMaxLoadCount() {
		return gridMaxLoadCount;
	}
	public static void setGridMaxLoadCount(String gridMaxLoadCount) {
		MwareConfig.gridMaxLoadCount = gridMaxLoadCount;
	}
	public static String getBatchExecUserId() {
		return batchExecUserId;
	}
	public static void setBatchExecUserId(String batchExecUserId) {
		MwareConfig.batchExecUserId = batchExecUserId;
	}
	public static boolean isNamedUser() {
		return isNamedUser;
	}
	public static void setNamedUser(boolean isNamedUser) {
		MwareConfig.isNamedUser = isNamedUser;
	}
	public static int getNamedUserCount() {
		return namedUserCount;
	}
	public static void setNamedUserCount(int namedUserCount) {
		MwareConfig.namedUserCount = namedUserCount;
	}
	public static Hashtable getButtonTable() {
		return buttonTable;
	}
	public static void setButtonTable(Hashtable buttonTable) {
		MwareConfig.buttonTable = buttonTable;
	}
	public static Hashtable getSecurityTable() {
		return securityTable;
	}
	public static void setSecurityTable(Hashtable securityTable) {
		MwareConfig.securityTable = securityTable;
	}
	public static Hashtable getTabPagesTable() {
		return tabPagesTable;
	}
	public static void setTabPagesTable(Hashtable tabPagesTable) {
		MwareConfig.tabPagesTable = tabPagesTable;
	}
	public static Hashtable getPagesTable() {
		return pagesTable;
	}
	public static void setPagesTable(Hashtable pagesTable) {
		MwareConfig.pagesTable = pagesTable;
	}
	public static Hashtable getMenuPathTable() {
		return menuPathTable;
	}
	public static void setMenuPathTable(Hashtable menuPathTable) {
		MwareConfig.menuPathTable = menuPathTable;
	}
	
	public static String getWorkCloseTermDay() {
		return workCloseTermDay;
	}
	public static void setWorkCloseTermDay(String workCloseTermDay) {
		MwareConfig.workCloseTermDay = workCloseTermDay;
	}

	public static String getIsPartsRecycleType() {
		return isPartsRecycleType;
	}

	public static void setIsPartsRecycleType(String isPartsRecycleType) {
		MwareConfig.isPartsRecycleType = isPartsRecycleType;
	}

    public static String getAppProtid()
    {
        return appProtid;
    }

    public static void setAppProtid(String appProtid)
    {
        MwareConfig.appProtid = appProtid;
    }

    public static String getAppJobid()
    {
        return appJobid;
    }

    public static void setAppJobid(String appJobid)
    {
        MwareConfig.appJobid = appJobid;
    }

    public static String getAppAsurl()
    {
        return appAsurl;
    }

    public static void setAppAsurl(String appAsurl)
    {
        MwareConfig.appAsurl = appAsurl;
    }

    public static String getAppAsopenurl()
    {
        return appAsopenurl;
    }

    public static void setAppAsopenurl(String appAsopenurl)
    {
        MwareConfig.appAsopenurl = appAsopenurl;
    }

    public static String getReportJrffiledir()
    {
        return reportJrffiledir;
    }

    public static void setReportJrffiledir(String reportJrffiledir)
    {
        MwareConfig.reportJrffiledir = reportJrffiledir;
    }


	
}