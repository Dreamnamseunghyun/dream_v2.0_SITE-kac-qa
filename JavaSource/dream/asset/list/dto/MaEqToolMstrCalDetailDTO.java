package dream.asset.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 검교정 이력등록 상세 dto
 * @author  euna0207
 * @version $Id: MaEqToolMstrCalDetailDTO.java,v 1.1 2015/12/04 09:10:45 euna0207 Exp $
 * @since   1.0
 */
public class MaEqToolMstrCalDetailDTO extends BaseDTO
{

	/** 설비ID */
	private String equipId			=	"";
	/** 계측기 이력정보 ID (key)*/
	private String eqToolHistId		=	"";
	/** 교정번호 */
	private String caliNo			=	"";
	/** 교정일자 */
	private String planCalDate		=	"";
	/** 내용 */
	private String contents			=	"";
	/** 교정업체명 */
	private String caliEnterprise	=	"";
	/** 비고 */
	private String remark			=	"";
	/** 합격여부 */
	private String isPass			=	"";
	/** 순번 */
	private String stepNum			=	"";
	
	public String getIsPass() {
		return isPass;
	}
	public void setIsPass(String isPass) {
		this.isPass = isPass;
	}
	public String getEqToolHistId() {
		return eqToolHistId;
	}
	public void setEqToolHistId(String eqToolHistId) {
		this.eqToolHistId = eqToolHistId;
	}
	public String getStepNum() {
		return stepNum;
	}
	public void setStepNum(String stepNum) {
		this.stepNum = stepNum;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getCaliNo() {
		return caliNo;
	}
	public void setCaliNo(String caliNo) {
		this.caliNo = caliNo;
	}
	public String getPlanCalDate() {
		return planCalDate;
	}
	public void setPlanCalDate(String planCalDate) {
		this.planCalDate = CommonUtil.convertDate(planCalDate);
	}
	public String getContents() {
		return contents;
	}
	public void setContents(String contents) {
		this.contents = contents;
	}
	public String getCaliEnterprise() {
		return caliEnterprise;
	}
	public void setCaliEnterprise(String caliEnterprise) {
		this.caliEnterprise = caliEnterprise;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}

	
}