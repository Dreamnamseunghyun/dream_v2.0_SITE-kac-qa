package dream.part.stk.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 자재재고 - 상세 DTO
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 *
 */
public class MaPtStckDetailDTO extends BaseDTO
{
	/** 창고ID */
	private String wcodeId         = "";
	/** Wcode*/
	private String wcode		   ="";
	/** 창고명 */
	private String wname           = "";
	/** 자재Id */
	private String partId          = "";
	/** 자재번호 */
	private String partNo          = "";
	/** 자재 품명/규격 */
	private String partNameSize    = "";
	/** 자재상태 */
	private String partGrade       = "";
	
	/** 자재상태명 */
	private String partGradeDesc   = "";
	/** a재고수량 */
	private String astockQty        = "";
	/** b재고수량 */
	private String bstockQty        = "";
	
	private String cstockQty        = "";
	/** 안전재고 Max*/
	private String maxSaftyQty      = "";
	/** 안전재고 Min*/
	private String minSaftyQty      = "";
	/** a보관위치 */
	private String abinNo            = "";
	/** b보관위치 */
	private String bbinNo            = "";
	
	private String cbinNo            = "";
	/** 창고분류  */
	private String whType           = "";
	/** 시리얼  */
	private String isSerial           = "";
	/** 운용재고 */
	private String useQty			= "";
	/** 재활용품 수량 */
	private String recPtQty			= "";
	/** 장착수량  */
	private String attQty			= "";
	/** 재고수준  */
	private String gradeQty		    = "" ;
	/** 입고일자*/
	private String recDate     		= "";
	/** 대표부품 */
	private String parentPart       = "";
	
	public String getWcode() {
		return wcode;
	}
	public void setWcode(String wcode) {
		this.wcode = wcode;
	}
	public String getAttQty() {
		return attQty;
	}
	public void setAttQty(String attQty) {
		this.attQty = attQty;
	}
	public String getGradeQty() {
		return gradeQty;
	}
	public void setGradeQty(String gradeQty) {
		this.gradeQty = gradeQty;
	}
	public String getRecPtQty() {
		return recPtQty;
	}
	public void setRecPtQty(String recPtQty) {
		this.recPtQty = recPtQty;
	}
	public String getUseQty() {
		return useQty;
	}
	public void setUseQty(String useQty) {
		this.useQty = useQty;
	}
	public String getCstockQty() {
		return cstockQty;
	}
	public void setCstockQty(String cstockQty) {
		this.cstockQty = cstockQty;
	}
	public String getCbinNo() {
		return cbinNo;
	}
	public void setCbinNo(String cbinNo) {
		this.cbinNo = cbinNo;
	}
	public String getIsSerial() {
		return isSerial;
	}
	public void setIsSerial(String isSerial) {
		this.isSerial = isSerial;
	}
	public String getWhType() {
		return whType;
	}
	public void setWhType(String whType) {
		this.whType = whType;
	}
	public String getPartGradeDesc()
    {
        return partGradeDesc;
    }
    public void setPartGradeDesc(String partGradeDesc)
    {
        this.partGradeDesc = partGradeDesc;
    }
    public String getWcodeId()
    {
        return wcodeId;
    }
    public void setWcodeId(String wcodeId)
    {
        this.wcodeId = wcodeId;
    }
    public String getWname()
    {
        return wname;
    }
    public void setWname(String wname)
    {
        this.wname = wname;
    }
    public String getPartId()
    {
        return partId;
    }
    public void setPartId(String partId)
    {
        this.partId = partId;
    }
    public String getPartNo()
    {
        return partNo;
    }
    public void setPartNo(String partNo)
    {
        this.partNo = partNo;
    }
    public String getPartNameSize()
    {
        return partNameSize;
    }
    public void setPartNameSize(String partNameSize)
    {
        this.partNameSize = partNameSize;
    }
    public String getPartGrade()
    {
        return partGrade;
    }
    public void setPartGrade(String partGrade)
    {
        this.partGrade = partGrade;
    }
	public String getAbinNo() {
		return abinNo;
	}
	public void setAbinNo(String abinNo) {
		this.abinNo = abinNo;
	}
	public String getBbinNo() {
		return bbinNo;
	}
	public void setBbinNo(String bbinNo) {
		this.bbinNo = bbinNo;
	}
	public String getAstockQty() {
		return astockQty;
	}
	public void setAstockQty(String astockQty) {
		this.astockQty = CommonUtil.convertMoney(astockQty);
	}
	public String getBstockQty() {
		return bstockQty;
	}
	public void setBstockQty(String bstockQty) {
		this.bstockQty = CommonUtil.convertMoney(bstockQty);
	}
	public String getMaxSaftyQty() {
		return maxSaftyQty;
	}
	public void setMaxSaftyQty(String maxSaftyQty) {
		this.maxSaftyQty = CommonUtil.convertMoney(maxSaftyQty);
	}
	public String getMinSaftyQty() {
		return minSaftyQty;
	}
	public void setMinSaftyQty(String minSaftyQty) {
		this.minSaftyQty = CommonUtil.convertMoney(minSaftyQty);
	}
    public String getRecDate()
    {
        return recDate;
    }
    public void setRecDate(String recDate)
    {
        this.recDate = CommonUtil.convertDate(recDate);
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
