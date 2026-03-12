package dream.work.pm.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * WorkPmListDInsPoint Page - Detail DTO
 * @author youngjoo38
 * @version $Id: WorkPmListDInsPointDetailDTO.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 *
 */
public class WorkPmListDInsPointDetailDTO extends BaseDTO
{
    /**Key 일상점검항목 ID */                                
    private String pmInsDPointId        = "";  

    /** 점검항목 ID */                                
    private String pmPointId        = "";  
    /**  점검항목 NO */                                
    private String pmPointNo        = "";  
    
    /** 표준점검항목 ID */                                
    private String checkPointId     = "";  
    /** PM ID */
    private String pmId             = "";
    
    /** 점검항목 DESC */
    private String checkPoint       = "";    
    
    /** 표준점검항목 ID */
    private String stwrkPointId     = "";    
    /** 표준점검항목 DESC */
    private String stwrkPointDesc   = "";    
    /** 점검순서 */
    private String stepNum          = "";    
    /** 점검부위 ID */
    private String eqAsmbId         = "";    
    /** 점검부위 DESC */
    private String eqAsmbDesc       = "";    
    /** 측정내용*/                                   
    private String checkValue       = "";  
    /** 단위*/                                     
    private String uom              = "";  
    /** 시행여부 ID */                                  
    private String isActiveId       = "";  
    /** 시행여부 */                                  
    private String isActive         = "";  
    /** 점검방법 ID */
    private String checkMethodId    = "";    
    /** 점검방법 DESC */
    private String checkMethod      = "";    
    /** 적정기준 */
    private String fitBasis         = "";    
    /** 수치/판정 구분 ID*/
    private String checkTypeId      = "";    
    /** 수치/판정 구분 DESC*/
    private String checkType        = "";    
    /** 하한값 */
    private String checkMin         = "";
    private String checkMinDp         = "";
    /** 기준값 */
    private String checkBasisVal    = "";
    private String checkBasisValDp    = "";
    /** 상한값 */
    private String checkMax         = "";
    private String checkMaxDp         = "";
    /** 작업회차*/
    private String zworkNumber      = "";
    
    /** 조간작업여부*/
    private String zisMorningId       = "";
    private String zisMorning       = "";
    /** 주간작업여부*/
    private String zisDayId           = "";
    private String zisDay           = "";
    /** 야간작업여부*/
    private String zisNightId         = "";
    private String zisNight         = "";
    
    /** 비고 */                                    
    private String remark           = "";
    
    /** 최종점검값 */                                    
    private String lastResultValue  = "";
    private String lastResultValueDp  = "";

    private String firstStdValueDp   = "";

    public String getFirstStdValueDp() {
        return firstStdValueDp;
    }

    public void setFirstStdValueDp(String firstStdValueDp) {
        this.firstStdValueDp = firstStdValueDp;
    }

    public String getCheckMinDp() {
        return checkMinDp;
    }

    public void setCheckMinDp(String checkMinDp) {
        this.checkMinDp = checkMinDp;
    }

    public String getCheckBasisValDp() {
        return checkBasisValDp;
    }

    public void setCheckBasisValDp(String checkBasisValDp) {
        this.checkBasisValDp = checkBasisValDp;
    }

    public String getCheckMaxDp() {
        return checkMaxDp;
    }

    public void setCheckMaxDp(String checkMaxDp) {
        this.checkMaxDp = checkMaxDp;
    }

    public String getLastResultValueDp() {
        return lastResultValueDp;
    }

    public void setLastResultValueDp(String lastResultValueDp) {
        this.lastResultValueDp = lastResultValueDp;
    }

    public String getPmInsDPointId()
    {
        return pmInsDPointId;
    }

    public void setPmInsDPointId(String pmInsDPointId)
    {
        this.pmInsDPointId = pmInsDPointId;
    }

    public String getPmPointId()
    {
        return pmPointId;
    }

    public void setPmPointId(String pmPointId)
    {
        this.pmPointId = pmPointId;
    }

    public String getPmPointNo()
    {
        return pmPointNo;
    }

    public void setPmPointNo(String pmPointNo)
    {
        this.pmPointNo = pmPointNo;
    }

    public String getCheckPointId()
    {
        return checkPointId;
    }

    public void setCheckPointId(String checkPointId)
    {
        this.checkPointId = checkPointId;
    }

    public String getPmId()
    {
        return pmId;
    }

    public void setPmId(String pmId)
    {
        this.pmId = pmId;
    }

    public String getCheckPoint()
    {
        return checkPoint;
    }

    public void setCheckPoint(String checkPoint)
    {
        this.checkPoint = checkPoint;
    }

    public String getStwrkPointId()
    {
        return stwrkPointId;
    }

    public void setStwrkPointId(String stwrkPointId)
    {
        this.stwrkPointId = stwrkPointId;
    }

    public String getStwrkPointDesc()
    {
        return stwrkPointDesc;
    }

    public void setStwrkPointDesc(String stwrkPointDesc)
    {
        this.stwrkPointDesc = stwrkPointDesc;
    }

    public String getStepNum()
    {
        return stepNum;
    }

    public void setStepNum(String stepNum)
    {
        this.stepNum = stepNum;
    }

    public String getEqAsmbId()
    {
        return eqAsmbId;
    }

    public void setEqAsmbId(String eqAsmbId)
    {
        this.eqAsmbId = eqAsmbId;
    }

    public String getEqAsmbDesc()
    {
        return eqAsmbDesc;
    }

    public void setEqAsmbDesc(String eqAsmbDesc)
    {
        this.eqAsmbDesc = eqAsmbDesc;
    }

    public String getCheckValue()
    {
        return checkValue;
    }

    public void setCheckValue(String checkValue)
    {
        this.checkValue = checkValue;
    }

    public String getUom()
    {
        return uom;
    }

    public void setUom(String uom)
    {
        this.uom = uom;
    }

    public String getIsActiveId()
    {
        return isActiveId;
    }

    public void setIsActiveId(String isActiveId)
    {
        this.isActiveId = isActiveId;
    }

    public String getIsActive()
    {
        return isActive;
    }

    public void setIsActive(String isActive)
    {
        this.isActive = isActive;
    }

    public String getCheckMethodId()
    {
        return checkMethodId;
    }

    public void setCheckMethodId(String checkMethodId)
    {
        this.checkMethodId = checkMethodId;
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

    public String getCheckTypeId()
    {
        return checkTypeId;
    }

    public void setCheckTypeId(String checkTypeId)
    {
        this.checkTypeId = checkTypeId;
    }

    public String getCheckType()
    {
        return checkType;
    }

    public void setCheckType(String checkType)
    {
        this.checkType = checkType;
    }

    public String getCheckMin()
    {
        return checkMin;
    }

    public void setCheckMin(String checkMin)
    {
        this.checkMin = checkMin;
    }

    public String getCheckBasisVal()
    {
        return checkBasisVal;
    }

    public void setCheckBasisVal(String checkBasisVal)
    {
        this.checkBasisVal = checkBasisVal;
    }

    public String getCheckMax()
    {
        return checkMax;
    }

    public void setCheckMax(String checkMax)
    {
        this.checkMax = checkMax;
    }

    public String getZworkNumber()
    {
        return zworkNumber;
    }

    public void setZworkNumber(String zworkNumber)
    {
        this.zworkNumber = zworkNumber;
    }

    public String getZisMorningId()
    {
        return zisMorningId;
    }

    public void setZisMorningId(String zisMorningId)
    {
        this.zisMorningId = zisMorningId;
    }

    public String getZisMorning()
    {
        return zisMorning;
    }

    public void setZisMorning(String zisMorning)
    {
        this.zisMorning = zisMorning;
    }

    public String getZisDayId()
    {
        return zisDayId;
    }

    public void setZisDayId(String zisDayId)
    {
        this.zisDayId = zisDayId;
    }

    public String getZisDay()
    {
        return zisDay;
    }

    public void setZisDay(String zisDay)
    {
        this.zisDay = zisDay;
    }

    public String getZisNightId()
    {
        return zisNightId;
    }

    public void setZisNightId(String zisNightId)
    {
        this.zisNightId = zisNightId;
    }

    public String getZisNight()
    {
        return zisNight;
    }

    public void setZisNight(String zisNight)
    {
        this.zisNight = zisNight;
    }

    public String getRemark()
    {
        return remark;
    }

    public void setRemark(String remark)
    {
        this.remark = remark;
    }

    public String getLastResultValue()
    {
        return lastResultValue;
    }

    public void setLastResultValue(String lastResultValue)
    {
        this.lastResultValue = lastResultValue;
    }

    
   
}
