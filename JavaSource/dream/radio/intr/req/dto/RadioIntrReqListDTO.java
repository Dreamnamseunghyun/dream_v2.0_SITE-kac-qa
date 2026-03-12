package dream.radio.intr.req.dto;

import common.bean.BaseDTO;

/**
 * 전파혼신관리-긴급출동 목록 dto
 * @author  kim21017
 * @version $Id: RadioIntrReqListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class RadioIntrReqListDTO extends BaseDTO
{
	/** 회사*/
	private String compNo				="";
	/** 전파혼신긴급출동id*/
	private String radiointrreqId		="";
	/** 전파혼신점검 COMMON KEY*/
	private String radiointrmngId		="";
	/** 요청Id*/
	private String woreqId				="";
	
	private String objectType			="";
	
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	
	public String getRadiointrreqId() {
		return radiointrreqId;
	}
	public void setRadiointrreqId(String radiointrreqId) {
		this.radiointrreqId = radiointrreqId;
	}
	public String getRadiointrmngId() {
		return radiointrmngId;
	}
	public void setRadiointrmngId(String radiointrmngId) {
		this.radiointrmngId = radiointrmngId;
	}
	public String getWoreqId() {
		return woreqId;
	}
	public void setWoreqId(String woreqId) {
		this.woreqId = woreqId;
	}
	public String getObjectType() {
		return objectType;
	}
	public void setObjectType(String objectType) {
		this.objectType = objectType;
	}
}