package dream.consult.program.page.dto;

import common.bean.BaseDTO;

/**
 * 화면별 필드 상세 dto
 * @author  kim21017
 * @version $Id: MaPgMngFieldDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaPgMngFieldDetailDTO extends BaseDTO
{
	/** PGFIELD_ID */
	private String pgFieldId			= "";
	/** 페이지 아이디 */
	private String pageId				= "";
	/** 필드 아이디 */
	private String fieldId				= "";
	/** 라벨 keyType */
	private String keyType				= "";
	/** 라벨 keyNo */
	private String keyNo				= "";
	/** Label 명 */
	private String keyName				= "";
	/** 시스템 숨김여부 */
	private String hiddenYn				= "";
	/** 조회순서 */
	private String ordNo				= "";
	/** 화면 Display 여부 */
	private String displayYn			= "";
	/** 필드설명 */
	private String fieldDesc			= "";
	/** 필수여부 */
	private String checkYn				= "";
	/** 필드옵션 */
	private String fieldOption			= "";
	/** 필드옵션명 */
	private String fieldOptionDesc		= "";
	/** 읽기전용 */
	private String readonlyYn           = "";
	
	
	public String getReadonlyYn()
    {
        return readonlyYn;
    }
    public void setReadonlyYn(String readonlyYn)
    {
        this.readonlyYn = readonlyYn;
    }
    public String getFieldOption() {
		return fieldOption;
	}
	public void setFieldOption(String fieldOption) {
		this.fieldOption = fieldOption;
	}
	public String getFieldOptionDesc() {
		return fieldOptionDesc;
	}
	public void setFieldOptionDesc(String fieldOptionDesc) {
		this.fieldOptionDesc = fieldOptionDesc;
	}
	public String getCheckYn() {
		return checkYn;
	}
	public void setCheckYn(String checkYn) {
		this.checkYn = checkYn;
	}
	public String getPgFieldId() {
		return pgFieldId;
	}
	public void setPgFieldId(String pgFieldId) {
		this.pgFieldId = pgFieldId;
	}
	public String getPageId() {
		return pageId;
	}
	public void setPageId(String pageId) {
		this.pageId = pageId;
	}
	public String getFieldId() {
		return fieldId;
	}
	public void setFieldId(String fieldId) {
		this.fieldId = fieldId;
	}
	public String getKeyType() {
		return keyType;
	}
	public void setKeyType(String keyType) {
		this.keyType = keyType;
	}
	public String getKeyNo() {
		return keyNo;
	}
	public void setKeyNo(String keyNo) {
		this.keyNo = keyNo;
	}
	public String getKeyName() {
		return keyName;
	}
	public void setKeyName(String keyName) {
		this.keyName = keyName;
	}
	public String getHiddenYn() {
		return hiddenYn;
	}
	public void setHiddenYn(String hiddenYn) {
		this.hiddenYn = hiddenYn;
	}
	public String getOrdNo() {
		return ordNo;
	}
	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}
	public String getDisplayYn() {
		return displayYn;
	}
	public void setDisplayYn(String displayYn) {
		this.displayYn = displayYn;
	}
	public String getFieldDesc() {
		return fieldDesc;
	}
	public void setFieldDesc(String fieldDesc) {
		this.fieldDesc = fieldDesc;
	}
	
}