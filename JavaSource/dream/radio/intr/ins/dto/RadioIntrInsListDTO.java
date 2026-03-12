package dream.radio.intr.ins.dto;

import common.bean.BaseDTO;

/**
 * 전파혼신관리-점검일자 목록 dto
 * @author  kim21017
 * @version $Id: RadioIntrInsListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class RadioIntrInsListDTO extends BaseDTO
{
	/** 회사*/
	private String compNo				="";
	/** 전파혼신관리id*/
	private String radiointrinsId		="";
	/** 전파혼신점검 COMMON KEY*/
	private String radiointrmngId		="";
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getRadiointrinsId() {
		return radiointrinsId;
	}
	public void setRadiointrinsId(String radiointrinsId) {
		this.radiointrinsId = radiointrinsId;
	}
	public String getRadiointrmngId() {
		return radiointrmngId;
	}
	public void setRadiointrmngId(String radiointrmngId) {
		this.radiointrmngId = radiointrmngId;
	}
}