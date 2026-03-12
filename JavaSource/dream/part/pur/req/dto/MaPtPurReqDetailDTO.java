package dream.part.pur.req.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 부품수리 - 상세 DTO
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 *
 */
public class MaPtPurReqDetailDTO extends BaseDTO
{
    /** 요청번호 -Key-*/
    private String reqId     = "";
    /** 요청번호 */
    private String reqNo     = "";
    /** 작성상태 */
    private String inputStatus     = "";
    /** 작성상태 */
    private String inputStatusDesc     = "";
    /** 품명id*/
    private String partId           = "";
    /** 품명No*/
    private String partNo           = "";
    /** 품명 */
    private String partDesc         = "";
    /** 규격 */
    private String ptSize         = "";
    /** 수량 */
    private String qty         = "";	
    /** 신청부서명 */
    private String entDeptDesc         = "";
    /** 신청부서 */
    private String entDept         = "";
    /** 신청자 */
    private String enterById         = "";
    /** 신청자명 */
    private String enterByName         = "";  
    /** 신청일자 */
    private String reDate         = "";
    /** 비고 */
    private String remark         = "";
    /** Detail Title */
    private String detailTitle         = "";
	/** 접수일자 */
	private String recDate		 				= "";
	/** 접수자id */
	private String recBy		 				= "";
	/** 접수자명 */
	private String recByName	 				= "";

	public String getRecDate() {
		return recDate;
	}
	public void setRecDate(String recDate) {
		this.recDate = CommonUtil.convertDate(recDate);
	}
	public String getRecBy() {
		return recBy;
	}
	public void setRecBy(String recBy) {
		this.recBy = recBy;
	}
	public String getRecByName() {
		return recByName;
	}
	public void setRecByName(String recByName) {
		this.recByName = recByName;
	}
    public String getDetailTitle()
    {
        return detailTitle;
    }
    public void setDetailTitle(String detailTitle)
    {
        this.detailTitle = detailTitle;
    }
    public String getInputStatus()
    {
        return inputStatus;
    }
    public void setInputStatus(String inputStatus)
    {
        this.inputStatus = inputStatus;
    }
    public String getInputStatusDesc()
    {
        return inputStatusDesc;
    }
    public void setInputStatusDesc(String inputStatusDesc)
    {
        this.inputStatusDesc = inputStatusDesc;
    }
    public String getReqId()
    {
        return reqId;
    }
    public void setReqId(String reqId)
    {
        this.reqId = reqId;
    }
    public String getReqNo()
    {
        return reqNo;
    }
    public void setReqNo(String reqNo)
    {
        this.reqNo = reqNo;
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
    public String getPartDesc()
    {
        return partDesc;
    }
    public void setPartDesc(String partDesc)
    {
        this.partDesc = partDesc;
    }
    public String getPtSize()
    {
        return ptSize;
    }
    public void setPtSize(String ptSize)
    {
        this.ptSize = ptSize;
    }
    public String getQty()
    {
        return qty;
    }
    public void setQty(String qty)
    {
        this.qty = CommonUtil.convertMoney(qty);
    }
    public String getEntDeptDesc()
    {
        return entDeptDesc;
    }
    public void setEntDeptDesc(String entDeptDesc)
    {
        this.entDeptDesc = entDeptDesc;
    }
    public String getEntDept()
    {
        return entDept;
    }
    public void setEntDept(String entDept)
    {
        this.entDept = entDept;
    }
    public String getEnterById()
    {
        return enterById;
    }
    public void setEnterById(String enterById)
    {
        this.enterById = enterById;
    }
    public String getEnterByName()
    {
        return enterByName;
    }
    public void setEnterByName(String enterByName)
    {
        this.enterByName = enterByName;
    }
    public String getReDate()
    {
        return reDate;
    }
    public void setReDate(String reDate)
    {
        this.reDate = CommonUtil.convertDate(reDate);
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
 
}
