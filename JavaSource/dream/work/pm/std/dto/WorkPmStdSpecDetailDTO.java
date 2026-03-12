package dream.work.pm.std.dto;

import common.bean.BaseDTO;

/**
 * 설비제원(스펙) 상세 dto
 * @author  kim21017
 * @version $Id: MaEqMstrSpecDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkPmStdSpecDetailDTO extends BaseDTO
{
	/** 설비제원 id */
	private String stdeqSpecId			= "";
	/** */
	private String stwrkId			= "";
	/** */
	private String eqctgId			= "";
	/** 분류*/
	private String categ			= "";
	/** 항목 */
	private String prompt			= "";
	/** 값 */
	private String response			= "";
	/** 단위 */
	private String uom				= "";
	/** 순서 */
	private String ordNo			= "";
	
	
	public String getStwrkId() {
		return stwrkId;
	}
	public void setStwrkId(String stwrkId) {
		this.stwrkId = stwrkId;
	}
	public String getStdeqSpecId() {
		return stdeqSpecId;
	}
	public void setStdeqSpecId(String stdeqSpecId) {
		this.stdeqSpecId = stdeqSpecId;
	}
	public String getEqctgId() {
		return eqctgId;
	}
	public void setEqctgId(String eqctgId) {
		this.eqctgId = eqctgId;
	}
	public String getCateg() {
		return categ;
	}
	public void setCateg(String categ) {
		this.categ = categ;
	}
	public String getPrompt() {
		return prompt;
	}
	public void setPrompt(String prompt) {
		this.prompt = prompt;
	}
	public String getResponse() {
		return response;
	}
	public void setResponse(String response) {
		this.response = response;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getOrdNo() {
		return ordNo;
	}
	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}
}