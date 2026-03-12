package dream.radio.intr.req.dto;

import common.bean.BaseDTO;

/**
 * 전파혼신관리-긴급출동 상세 dto
 * @author  kim21017
 * @version $Id: RadioIntrReqDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class RadioIntrReqDetailDTO extends BaseDTO
{
   /**회사 */
	private String compNo					="";
	/**전파혼신관리id */
	private String radiointrreqId			="";
	/** 전파혼선점검id*/
	private String radiointrmngId			="";
	/** 작업요청Id jsp페이지만 따로 만들어서 action에서 forwarding만 다르게 해준다.*/
	private String woreqId					="";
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
	
}