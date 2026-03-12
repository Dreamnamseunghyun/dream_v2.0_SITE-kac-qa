package dream.mgr.lang.dto;

import common.bean.BaseDTO;

/**
 * 언어 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class MaResDetailDTO extends BaseDTO
{
	/** ID */
	private String keyTypeNo		= "";
	
	/** 구분 Id */
	private String keyTypeId		= "";
	/** 구분 명 */
	private String keyTypeDesc		= "";
	/** key No */
	private String keyNo			= "";
	/** 언어 Id */
	private String langId			= "";
	/** 언어 명 */
	private String langDesc			= "";
	/** 표시명 */
	private String keyName			= "";
	/** 한글 표시명 */
	private String keyNameKo		= "";
	/** 영어 표시명 */
	private String keyNameEn		= "";
	
	
	public String getKeyTypeNo() {
		return keyTypeNo;
	}
	public void setKeyTypeNo(String keyTypeNo) {
		this.keyTypeNo = keyTypeNo;
	}
	public String getKeyTypeId() {
		return keyTypeId;
	}
	public void setKeyTypeId(String keyTypeId) {
		this.keyTypeId = keyTypeId;
	}
	public String getKeyTypeDesc() {
		return keyTypeDesc;
	}
	public void setKeyTypeDesc(String keyTypeDesc) {
		this.keyTypeDesc = keyTypeDesc;
	}
	public String getKeyNo() {
		return keyNo;
	}
	public void setKeyNo(String keyNo) {
		this.keyNo = keyNo;
	}
	public String getLangId() {
		return langId;
	}
	public void setLangId(String langId) {
		this.langId = langId;
	}
	public String getLangDesc() {
		return langDesc;
	}
	public void setLangDesc(String langDesc) {
		this.langDesc = langDesc;
	}
	public String getKeyName() {
		return keyName;
	}
	public void setKeyName(String keyName) {
		this.keyName = keyName;
	}
	public String getKeyNameKo() {
		return keyNameKo;
	}
	public void setKeyNameKo(String keyNameKo) {
		this.keyNameKo = keyNameKo;
	}
	public String getKeyNameEn() {
		return keyNameEn;
	}
	public void setKeyNameEn(String keyNameEn) {
		this.keyNameEn = keyNameEn;
	}
	
}
