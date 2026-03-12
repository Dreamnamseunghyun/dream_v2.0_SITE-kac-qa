package dream.work.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 작업결과 투입자재 상세 DTO
 * @author  kim21017
 * @version $Id: MaWoResultPartDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaWoResultPartDetailDTO extends BaseDTO
{
	/** 작업결과 투입자재 id */
	private String woPartId			= "";
	/** 투입자재id*/
	private String partId			= "";
	/** 투입자재No*/
	private String partNo			= "";
	/** 투입자재명 */
	private String partDesc			= "";
	/** 사용수량 */
	private String useQty 			= "";
	/** 사용창고id */
	private String wcodeId 			= "";
	/** 사용창고CODE */
	private String wcode			="";
	/** 사용창고명 */
	private String wcodeDesc		= "";
	/** 비고 */
	private String remark 			= "";
	/** 부품등급코드 */
	private String partGrade 		= "";
	/** 부품등급명 */
	private String partGradeDesc 	= "";
	/** 현재고 */
	private String stockQty			= "";
	/** Serial Part */
	private String isSerialPart		= "";
	/** 배치번호*/
	private String charg			= "";
	/** 배치번호명*/
	private String chargDesc		= "";
	/** 이동유형CODE*/
	private String bwartCode		= "";
	/** 이동유형CODEDESC*/
	private String bwartCodeDesc	= "";
	/** 대표부품 */
	private String parentPart       = "";
	
	public String getIsSerialPart() {
		return isSerialPart;
	}
	public void setIsSerialPart(String isSerialPart) {
		this.isSerialPart = isSerialPart;
	}
	public String getStockQty() {
		return stockQty;
	}
	public void setStockQty(String stockQty) {
		this.stockQty = CommonUtil.convertMoney(stockQty);
	}
	public String getPartGrade() {
		return partGrade;
	}
	public void setPartGrade(String partGrade) {
		this.partGrade = partGrade;
	}
	public String getPartGradeDesc() {
		return partGradeDesc;
	}
	public void setPartGradeDesc(String partGradeDesc) {
		this.partGradeDesc = partGradeDesc;
	}
	public String getWoPartId() {
		return woPartId;
	}
	public void setWoPartId(String woPartId) {
		this.woPartId = woPartId;
	}
	public String getPartId() {
		return partId;
	}
	public void setPartId(String partId) {
		this.partId = partId;
	}
	public String getPartNo() {
		return partNo;
	}
	public void setPartNo(String partNo) {
		this.partNo = partNo;
	}
	public String getPartDesc() {
		return partDesc;
	}
	public void setPartDesc(String partDesc) {
		this.partDesc = partDesc;
	}
	public String getUseQty() {
		return useQty;
	}
	public void setUseQty(String useQty) {
		this.useQty = CommonUtil.convertMoney(useQty);
	}
	public String getWcodeId() {
		return wcodeId;
	}
	public void setWcodeId(String wcodeId) {
		this.wcodeId = wcodeId;
	}
	public String getWcodeDesc() {
		return wcodeDesc;
	}
	public void setWcodeDesc(String wcodeDesc) {
		this.wcodeDesc = wcodeDesc;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getCharg() {
		return charg;
	}
	public void setCharg(String charg) {
		this.charg = charg;
	}
	public String getChargDesc() {
		return chargDesc;
	}
	public void setChargDesc(String chargDesc) {
		this.chargDesc = chargDesc;
	}
	public String getBwartCode() {
		return bwartCode;
	}
	public void setBwartCode(String bwartCode) {
		this.bwartCode = bwartCode;
	}
	public String getBwartCodeDesc() {
		return bwartCodeDesc;
	}
	public void setBwartCodeDesc(String bwartCodeDesc) {
		this.bwartCodeDesc = bwartCodeDesc;
	}
	public String getWcode() {
		return wcode;
	}
	public void setWcode(String wcode) {
		this.wcode = wcode;
	}
    public String getParentPart()
    {
        return parentPart;
    }
    public void setParentPart(String parentPart)
    {
        this.parentPart = parentPart;
    }
}