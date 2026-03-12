package dream.radio.intr.ins.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 전파혼신관리-점검일자 상세 dto
 * @author  kim21017
 * @version $Id: RadioIntrInsDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class RadioIntrInsDetailDTO extends BaseDTO
{
   /**회사 */
	private String compNo					="";
	/**전파혼신관리id */
	private String radiointrinsId			="";
	/** 전파혼선점검id*/
	private String radiointrmngId			="";
	/** 점검일자*/
	private String insDate					="";
	/** 점검내용*/
	private String insRemark				="";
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
	public String getInsDate() {
		return insDate;
	}
	public void setInsDate(String insDate) {
		this.insDate = CommonUtil.convertDate(insDate);
	}
	public String getInsRemark() {
		return insRemark;
	}
	public void setInsRemark(String insRemark) {
		this.insRemark = insRemark;
	}
}