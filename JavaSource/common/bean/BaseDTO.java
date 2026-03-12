package common.bean;

import java.io.Serializable;

/**
 * 모든 DTO 의 상의 DTO 공통으로 사용되는 field는 이곳에 추가한다.
 * @author javaworker
 * @version $Id: BaseDTO.java,v 1.1 2013/08/30 09:13:54 javaworker Exp $
 * @since 1.0
 */
public class BaseDTO implements Serializable
{
    /** Grid 상태컬럼 */
    protected char dtStatus;
    /** ENTER BY */
    protected String enterBy;
    
    /** 사용자 언어 */
    private String userLang = "";
    /** 회사코드 */
    private String compNo = "";
    /** IF DATA */
    private String data      = "";
    /** dhtmlx grid paging */
    private String firstRow = "";
    
    /** 조회시 Max DB Count 만큼 조회 */
    private boolean isLoadMaxCount = false;
    
    private String orderBy  = "";
    
    private String direction    = "";
    /** Login User Info */
    private User loginUser	= null;
    /** Mobile Common Search Text Field */
    private String searchText = "";
    
    /** MultiSelect ID */
	private String multiKey 	= "";
	/** MultiSelect DESC */
	private String multiDesc 	= "";
	
	private String auditKey    = "";
	/** Grid Status Update */
	//순서변경
	private String nativeeditor       = "";
	
	/** AC Key Search Value */
	private String keySearchVal    = "";
	/** AC 조회 길이 설정값 */
	private String acLength        = "";
	/** AC Language 설정 */
	private String lang            = "";
    /** AC 조건 Setting Map */
	private String conditionMap    = "";
	/** AC 결과 Setting Map */
	private String columnMap       = "";

	public String getAuditKey() {
		return auditKey;
	}

	public void setAuditKey(String auditKey) {
		this.auditKey = auditKey;
	}

	public String getMultiKey() {
		return multiKey;
	}

	public void setMultiKey(String multiKey) {
		this.multiKey = multiKey;
	}

	public String getMultiDesc() {
		return multiDesc;
	}

	public void setMultiDesc(String multiDesc) {
		this.multiDesc = multiDesc;
	}

	public User getLoginUser() {
		return loginUser;
	}

	public void setLoginUser(User loginUser) {
		this.loginUser = loginUser;
	}

	
	public String getSearchText() {
		return searchText;
	}

	public void setSearchText(String searchText) {
		this.searchText = searchText;
	}

	public String getOrderBy()
    {
        return orderBy;
    }

    public void setOrderBy(String orderBy)
    {
        this.orderBy = orderBy;
    }

    public String getDirection()
    {
        return direction;
    }

    public void setDirection(String direction)
    {
        this.direction = direction;
    }

    public String getFirstRow()
    {
        return firstRow;
    }

    public void setFirstRow(String firstRow)
    {
        this.firstRow = firstRow;
    }

    public boolean getIsLoadMaxCount()
    {
        return isLoadMaxCount;
    }

    public void setIsLoadMaxCount(boolean isLoadMaxCount)
    {
        this.isLoadMaxCount = isLoadMaxCount;
    }
    public char getDtStatus()
    {
        return dtStatus;
    }

    public void setDtStatus(char dtStatus)
    {
        this.dtStatus = dtStatus;
    }

    public String getEnterBy()
    {
        return enterBy;
    }

    public void setEnterBy(String enterBy)
    {
        this.enterBy = enterBy;
    }

    public String getUserLang()
    {
        return userLang;
    }

    public void setUserLang(String userLang)
    {
        this.userLang = userLang;
    }

	public String getCompNo() 
	{
		return compNo;
	}

	public void setCompNo(String compNo) 
	{
		this.compNo = compNo;
	}

    public String getNativeeditor()
    {
        return nativeeditor;
    }

    public void setNativeeditor(String nativeeditor)
    {
        this.nativeeditor = nativeeditor;
    }

	public String getKeySearchVal() {
		return keySearchVal;
	}

	public void setKeySearchVal(String keySearchVal) {
		this.keySearchVal = keySearchVal;
	}

	public String getAcLength() {
		return acLength;
	}

	public void setAcLength(String acLength) {
		this.acLength = acLength;
	}

	public String getLang() {
		return lang;
	}

	public void setLang(String lang) {
		this.lang = lang;
	}

	public String getConditionMap() {
		return conditionMap;
	}

	public void setConditionMap(String conditionMap) {
		this.conditionMap = conditionMap;
	}

	public String getColumnMap() {
		return columnMap;
	}

	public void setColumnMap(String columnMap) {
		this.columnMap = columnMap;
	}
    
}
