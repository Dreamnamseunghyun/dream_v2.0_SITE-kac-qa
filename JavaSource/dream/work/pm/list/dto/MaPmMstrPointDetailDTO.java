package dream.work.pm.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 검사항목 상세 DTO
 * @author  jung7126
 * @version $Id: MaPmMstrPointDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class MaPmMstrPointDetailDTO extends BaseDTO
{
	/** 점검항목ID */
	private String pmPointId				= "";
	/** 점검순서 */
	private String stepNum 					= "";
	/** 점검부위 */
	private String eqAsmbDesc 				= "";
	/** 점검부위 */
	private String eqAsmbId                 = "";
	/** 점검항목 */
	private String checkPoint 				= "";
	/** 점검방법 */
	private String checkMethod 				= "";
	/** 적정기준 */
	private String fitBasis 				= "";
    /** 최초 적정기준 */
    private String firstFitBasis 			= "";
	/** 수치판정구분명 */
	private String checkTypeDesc            = "";
	/** 수치판정구분 */
	private String checkType                = "";
	/** 비고 */
	private String remark 					= "";
	/** 단위 */
	private String uom                      = "";
	/** 사용여부 */
	private String isActive                 = "";
	/** PM ID */
	private String pmId                     = "";
	/** 회사코드 */
	private String compNo                   = "";
	
	private String checkMin                 = "";
	private String checkMinDp               = "";

	private String checkMax                 = "";
	private String checkMaxDp               = "";

	private String checkBasisVal            = "";
	private String checkBasisValDp          = "";

	private String equipId                  = "";
	/** 측정치 */
	private String initBasisVal             = "";
	/** 수정값 */
	private String modVal                  	= "";
	/** 수정사유 */
	private String modReason                = "";
	/** 수정사유명 */
	private String modReasonDesc            = "";
	/** 수정일자 */
	private String modDate	                = "";
    /** 수정자 */
    private String modBy                    = "";
	/** 성능확인점검결과여부 */
	private String isFuncInsRslt			= "";
	/** 레포트 출력어부 */
	private String isPrint					= "";
	
	private String pmPointNo				= "";
	/** 점검그룹번호 */
	private String pmGroupNo				= "";
	/** 점검그룹번호 */
	private String firstStdValue			= "";
	
    /** 최종점검값 */                                    
    private String lastResultValue  = "";	
    private String lastResultValueDp= "";

    public String getCheckMinDp() {
        return checkMinDp;
    }

    public void setCheckMinDp(String checkMinDp) {
        this.checkMinDp = checkMinDp;
    }

    public String getCheckMaxDp() {
        return checkMaxDp;
    }

    public void setCheckMaxDp(String checkMaxDp) {
        this.checkMaxDp = checkMaxDp;
    }

    public String getCheckBasisValDp() {
        return checkBasisValDp;
    }

    public void setCheckBasisValDp(String checkBasisValDp) {
        this.checkBasisValDp = checkBasisValDp;
    }

    public String getLastResultValueDp() {
        return lastResultValueDp;
    }

    public void setLastResultValueDp(String lastResultValueDp) {
        this.lastResultValueDp = lastResultValueDp;
    }

    public String getLastResultValue() {
		return lastResultValue;
	}
	public void setLastResultValue(String lastResultValue) {
		this.lastResultValue = lastResultValue;
	}
	public String getFirstStdValue() {
		return firstStdValue;
	}
	public void setFirstStdValue(String firstStdValue) {
		this.firstStdValue = CommonUtil.convertMoney(firstStdValue);
	}
	public String getPmGroupNo() {
		return pmGroupNo;
	}
	public void setPmGroupNo(String pmGroupNo) {
		this.pmGroupNo = CommonUtil.convertMoney(pmGroupNo);
	}
	public String getPmPointNo() {
		return pmPointNo;
	}
	public void setPmPointNo(String pmPointNo) {
		this.pmPointNo = pmPointNo;
	}
	public String getIsPrint() {
		return isPrint;
	}
	public void setIsPrint(String isPrint) {
		this.isPrint = isPrint;
	}
	public String getIsFuncInsRslt() {
		return isFuncInsRslt;
	}
	public void setIsFuncInsRslt(String isFuncInsRslt) {
		this.isFuncInsRslt = isFuncInsRslt;
	}
	public String getModReasonDesc() {
		return modReasonDesc;
	}
	public void setModReasonDesc(String modReasonDesc) {
		this.modReasonDesc = modReasonDesc;
	}
	public String getInitBasisVal() {
		return initBasisVal;
	}
	public void setInitBasisVal(String initBasisVal) {
		this.initBasisVal = initBasisVal;
	}
	public String getModVal() {
		return modVal;
	}
	public void setModVal(String modVal) {
		this.modVal = CommonUtil.convertMoney(modVal);
	}
	public String getModReason() {
		return modReason;
	}
	public void setModReason(String modReason) {
		this.modReason = modReason;
	}
	public String getModDate() {
		return modDate;
	}
	public void setModDate(String modDate) { this.modDate = CommonUtil.convertDate(modDate); }
    public String getModBy() { return modBy; }
    public void setModBy(String modBy) { this.modBy = modBy; }
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getCheckMin()
    {
        return checkMin;
    }
    public void setCheckMin(String checkMin)
    {
        this.checkMin = CommonUtil.convertMoney(checkMin);
    }
    public String getCheckMax()
    {
        return checkMax;
    }
    public void setCheckMax(String checkMax)
    {
        this.checkMax = CommonUtil.convertMoney(checkMax);
    }
    public String getCheckBasisVal()
    {
        return checkBasisVal;
    }
    public void setCheckBasisVal(String checkBasisVal)
    {
        this.checkBasisVal = CommonUtil.convertMoney(checkBasisVal);
    }
    public String getEqAsmbId()
    {
        return eqAsmbId;
    }
    public void setEqAsmbId(String eqAsmbId)
    {
        this.eqAsmbId = eqAsmbId;
    }
    public String getPmPointId()
    {
        return pmPointId;
    }
    public void setPmPointId(String pmPointId)
    {
        this.pmPointId = pmPointId;
    }
    public String getStepNum()
    {
        return stepNum;
    }
    public void setStepNum(String stepNum)
    {
        this.stepNum = CommonUtil.convertMoney(stepNum);
    }
    public String getEqAsmbDesc()
    {
        return eqAsmbDesc;
    }
    public void setEqAsmbDesc(String eqAsmbDesc)
    {
        this.eqAsmbDesc = eqAsmbDesc;
    }
    public String getCheckPoint()
    {
        return checkPoint;
    }
    public void setCheckPoint(String checkPoint)
    {
        this.checkPoint = checkPoint;
    }
    public String getCheckMethod()
    {
        return checkMethod;
    }
    public void setCheckMethod(String checkMethod)
    {
        this.checkMethod = checkMethod;
    }
    public String getFitBasis()
    {
        return fitBasis;
    }
    public void setFitBasis(String fitBasis)
    {
        this.fitBasis = fitBasis;
    }
    public String getCheckTypeDesc()
    {
        return checkTypeDesc;
    }
    public void setCheckTypeDesc(String checkTypeDesc)
    {
        this.checkTypeDesc = checkTypeDesc;
    }
    public String getCheckType()
    {
        return checkType;
    }
    public void setCheckType(String checkType)
    {
        this.checkType = checkType;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getUom()
    {
        return uom;
    }
    public void setUom(String uom)
    {
        this.uom = uom;
    }
    public String getIsActive()
    {
        return isActive;
    }
    public void setIsActive(String isActive)
    {
        this.isActive = isActive;
    }
    public String getPmId()
    {
        return pmId;
    }
    public void setPmId(String pmId)
    {
        this.pmId = pmId;
    }
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }

    public String getFirstFitBasis() {
        return firstFitBasis;
    }

    public void setFirstFitBasis(String firstFitBasis) {
        this.firstFitBasis = firstFitBasis;
    }
}