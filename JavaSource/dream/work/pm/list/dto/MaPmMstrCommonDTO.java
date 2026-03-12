package dream.work.pm.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 예방작업기준 공통 DTO
 * 
 * @author jung7126
 * @version $Id: MaPmMstrCommonDTO.java,v 1.0 2015/12/02 09:13:08 jung7126 Exp $
 * @since 1.0
 */
public class MaPmMstrCommonDTO
        extends
        BaseDTO
{
    private String wkcntStart         = "";
    private String wkcntEnd           = "";
    /** PM ID */
    private String pmId               = "";
    /** PM번호 */
    private String pmNo               = "";
    /** PM명 */
    private String pmDesc             = "";
    /** 작업형태 */
    private String pmType             = "";
    /** 작업형태명 */
    private String pmTypeDesc         = "";
    /** 작업종류 */
    private String woType             = "";
    /** 작업종류명 */
    private String woTypeDesc         = "";
    /** 설비 */
    private String equipId            = "";
    /** 설비명 */
    private String equipDesc          = "";
    /** 위치 */
    private String eqLocId            = "";
    /** 위치명 */
    private String eqLocDesc          = "";
    /** 종류 */
    private String eqCtgId            = "";
    /** 종류명 */
    private String eqCtgDesc          = "";
    /** 설비유형 */
    private String eqCtgTypeId        = "";
    /** 설비유형명 */
    private String eqCtgTypeDesc      = "";
    /** 내/외자 */
    private String plfType            = "";
    /** 내/외자 명 */
    private String plfTypeDesc        = "";
    /** 법정설비여부 */
    private String isLawEq            = "";
    /** 관리자(정) */
    private String mainMngId          = "";
    /** 관리자명(정) */
    private String mainMngName        = "";
    /** 관리자(부) */
    private String subMngId           = "";
    /** 관리자명(부) */
    private String subMngName         = "";
    /** 부서 */
    private String deptId             = "";
    /** 부서명 */
    private String deptDesc           = "";
    private String pmPartId           = "";
    private String pmPointId          = "";
    private String selectedPmType     = "";
    private String selectedWoType     = "";
    private String empId              = "";
    private String empName            = "";
    private String periodType         = "";
    private String periodTypeDesc     = "";
    private String cycle              = "";
    private String pmWrkShiftId       = "";
    private String param              = "";
    private String isLastVersion      = "";
    private String revisionStatus     = "";
    private String revisionStatusDesc = "";
    private String revNo              = "";
    private String workNumber         = "";
    private String zworkNumber        = "";
    /** 표준점검항목ID */
    private String stwrkPointId       = "";
    /** 표준점검항목명 */
    private String stwrkPointDesc     = "";
    // =============특별점검 일 때
    /** 작업분류 */
    private String workKind           = "";
    /** 작업분류명 */
    private String workKindDesc       = "";
    /** 작업대분류 */
    private String workPKind          = "";
    /** 작업대분류명 */
    private String workPKindDesc      = "";
    /** 점검기준시간 From */
    private String startTime          = "";
    /** 점검기준시간 To */
    private String endTime            = "";
    /** 작업분류그룹 */
    private String workKindGrp        = "";
    /** 처리사항 타입 */
    private String objectType         = "";
    /** 처리사항 id */
    private String objectId           = "";
    /** 평상점검여부 */
    private String filterOrdinaryInsp = "";
    /** 운용중지작업대상 */
    private String filterIsStopEq     = "";
    /** 복사할 시설 ID */
    private String copyEquipId        = "";
    /** 복사된 시설위치 ID */
    private String copyEqLocId        = "";
    
    public String getFilterOrdinaryInsp()
    {
        return filterOrdinaryInsp;
    }

    public void setFilterOrdinaryInsp(String filterOrdinaryInsp)
    {
        this.filterOrdinaryInsp = filterOrdinaryInsp;
    }

    public String getWorkKindGrp()
    {
        return workKindGrp;
    }

    public void setWorkKindGrp(String workKindGrp)
    {
        this.workKindGrp = workKindGrp;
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

    public String getWorkPKind()
    {
        return workPKind;
    }

    public void setWorkPKind(String workPKind)
    {
        this.workPKind = workPKind;
    }

    public String getWorkPKindDesc()
    {
        return workPKindDesc;
    }

    public void setWorkPKindDesc(String workPKindDesc)
    {
        this.workPKindDesc = workPKindDesc;
    }

    public String getStartTime()
    {
        return startTime;
    }

    public void setStartTime(String startTime)
    {
        this.startTime = CommonUtil.convertTime(startTime);
    }

    public String getEndTime()
    {
        return endTime;
    }

    public void setEndTime(String endTime)
    {
        this.endTime = CommonUtil.convertTime(endTime);
    }

    public String getIsLastVersion()
    {
        return isLastVersion;
    }

    public void setIsLastVersion(String isLastVersion)
    {
        this.isLastVersion = isLastVersion;
    }

    public String getRevisionStatus()
    {
        return revisionStatus;
    }

    public void setRevisionStatus(String revisionStatus)
    {
        this.revisionStatus = revisionStatus;
    }

    public String getRevisionStatusDesc()
    {
        return revisionStatusDesc;
    }

    public void setRevisionStatusDesc(String revisionStatusDesc)
    {
        this.revisionStatusDesc = revisionStatusDesc;
    }

    public String getRevNo()
    {
        return revNo;
    }

    public void setRevNo(String revNo)
    {
        this.revNo = revNo;
    }

    public String getParam()
    {
        return param;
    }

    public void setParam(String param)
    {
        this.param = param;
    }

    public String getPmWrkShiftId()
    {
        return pmWrkShiftId;
    }

    public void setPmWrkShiftId(String pmWrkShiftId)
    {
        this.pmWrkShiftId = pmWrkShiftId;
    }

    public String getEqCtgTypeId()
    {
        return eqCtgTypeId;
    }

    public void setEqCtgTypeId(String eqCtgTypeId)
    {
        this.eqCtgTypeId = eqCtgTypeId;
    }

    public String getEqCtgTypeDesc()
    {
        return eqCtgTypeDesc;
    }

    public void setEqCtgTypeDesc(String eqCtgTypeDesc)
    {
        this.eqCtgTypeDesc = eqCtgTypeDesc;
    }

    /** 청소,윤활 설비id */
    private String pmEquipId      = "";
    /** 작업그룹 Id */
    private String wkCtrId        = "";
    /** 작업그룹 명 */
    private String wkCtrDesc      = "";
    /** 일자 id */
    private String pmEventSchedId = "";

    public String getPmEventSchedId()
    {
        return pmEventSchedId;
    }

    public void setPmEventSchedId(String pmEventSchedId)
    {
        this.pmEventSchedId = pmEventSchedId;
    }

    public String getWkCtrId()
    {
        return wkCtrId;
    }

    public void setWkCtrId(String wkCtrId)
    {
        this.wkCtrId = wkCtrId;
    }

    public String getWkCtrDesc()
    {
        return wkCtrDesc;
    }

    public void setWkCtrDesc(String wkCtrDesc)
    {
        this.wkCtrDesc = wkCtrDesc;
    }

    public String getWkcntStart()
    {
        return wkcntStart;
    }

    public void setWkcntStart(String wkcntStart)
    {
        this.wkcntStart = wkcntStart;
    }

    public String getWkcntEnd()
    {
        return wkcntEnd;
    }

    public void setWkcntEnd(String wkcntEnd)
    {
        this.wkcntEnd = wkcntEnd;
    }

    public String getCycle()
    {
        return cycle;
    }

    public void setCycle(String cycle)
    {
        this.cycle = CommonUtil.convertMoney(cycle);
    }

    public String getPeriodType()
    {
        return periodType;
    }

    public void setPeriodType(String periodType)
    {
        this.periodType = periodType;
    }

    public String getPeriodTypeDesc()
    {
        return periodTypeDesc;
    }

    public void setPeriodTypeDesc(String periodTypeDesc)
    {
        this.periodTypeDesc = periodTypeDesc;
    }

    public String getWoType()
    {
        return woType;
    }

    public void setWoType(String woType)
    {
        this.woType = woType;
    }

    public String getWoTypeDesc()
    {
        return woTypeDesc;
    }

    public void setWoTypeDesc(String woTypeDesc)
    {
        this.woTypeDesc = woTypeDesc;
    }

    public String getEmpId()
    {
        return empId;
    }

    public void setEmpId(String empId)
    {
        this.empId = empId;
    }

    public String getEmpName()
    {
        return empName;
    }

    public void setEmpName(String empName)
    {
        this.empName = empName;
    }

    public String getSelectedWoType()
    {
        return selectedWoType;
    }

    public void setSelectedWoType(String selectedWoType)
    {
        this.selectedWoType = selectedWoType;
    }

    public String getPmEquipId()
    {
        return pmEquipId;
    }

    public void setPmEquipId(String pmEquipId)
    {
        this.pmEquipId = pmEquipId;
    }

    public String getSelectedPmType()
    {
        return selectedPmType;
    }

    public void setSelectedPmType(String selectedPmType)
    {
        this.selectedPmType = selectedPmType;
    }

    public String getPlfType()
    {
        return plfType;
    }

    public void setPlfType(String plfType)
    {
        this.plfType = plfType;
    }

    public String getPlfTypeDesc()
    {
        return plfTypeDesc;
    }

    public void setPlfTypeDesc(String plfTypeDesc)
    {
        this.plfTypeDesc = plfTypeDesc;
    }

    public String getEqLocId()
    {
        return eqLocId;
    }

    public void setEqLocId(String eqLocId)
    {
        this.eqLocId = eqLocId;
    }

    public String getEqLocDesc()
    {
        return eqLocDesc;
    }

    public void setEqLocDesc(String eqLocDesc)
    {
        this.eqLocDesc = eqLocDesc;
    }

    public String getEqCtgId()
    {
        return eqCtgId;
    }

    public void setEqCtgId(String eqCtgId)
    {
        this.eqCtgId = eqCtgId;
    }

    public String getEqCtgDesc()
    {
        return eqCtgDesc;
    }

    public void setEqCtgDesc(String eqCtgDesc)
    {
        this.eqCtgDesc = eqCtgDesc;
    }

    public String getIsLawEq()
    {
        return isLawEq;
    }

    public void setIsLawEq(String isLawEq)
    {
        this.isLawEq = isLawEq;
    }

    public String getMainMngId()
    {
        return mainMngId;
    }

    public void setMainMngId(String mainMngId)
    {
        this.mainMngId = mainMngId;
    }

    public String getMainMngName()
    {
        return mainMngName;
    }

    public void setMainMngName(String mainMngName)
    {
        this.mainMngName = mainMngName;
    }

    public String getSubMngId()
    {
        return subMngId;
    }

    public void setSubMngId(String subMngId)
    {
        this.subMngId = subMngId;
    }

    public String getSubMngName()
    {
        return subMngName;
    }

    public void setSubMngName(String subMngName)
    {
        this.subMngName = subMngName;
    }

    public String getPmPointId()
    {
        return pmPointId;
    }

    public void setPmPointId(String pmPointId)
    {
        this.pmPointId = pmPointId;
    }

    public String getPmPartId()
    {
        return pmPartId;
    }

    public void setPmPartId(String pmPartId)
    {
        this.pmPartId = pmPartId;
    }

    public String getPmId()
    {
        return pmId;
    }

    public void setPmId(String pmId)
    {
        this.pmId = pmId;
    }

    public String getPmNo()
    {
        return pmNo;
    }

    public void setPmNo(String pmNo)
    {
        this.pmNo = pmNo;
    }

    public String getPmDesc()
    {
        return pmDesc;
    }

    public void setPmDesc(String pmDesc)
    {
        this.pmDesc = pmDesc;
    }

    public String getPmType()
    {
        return pmType;
    }

    public void setPmType(String pmType)
    {
        this.pmType = pmType;
    }

    public String getPmTypeDesc()
    {
        return pmTypeDesc;
    }

    public void setPmTypeDesc(String pmTypeDesc)
    {
        this.pmTypeDesc = pmTypeDesc;
    }

    public String getEquipId()
    {
        return equipId;
    }

    public void setEquipId(String equipId)
    {
        this.equipId = equipId;
    }

    public String getEquipDesc()
    {
        return equipDesc;
    }

    public void setEquipDesc(String equipDesc)
    {
        this.equipDesc = equipDesc;
    }

    public String getDeptId()
    {
        return deptId;
    }

    public void setDeptId(String deptId)
    {
        this.deptId = deptId;
    }

    public String getDeptDesc()
    {
        return deptDesc;
    }

    public void setDeptDesc(String deptDesc)
    {
        this.deptDesc = deptDesc;
    }

    public String getWorkKind()
    {
        return workKind;
    }

    public void setWorkKind(String workKind)
    {
        this.workKind = workKind;
    }

    public String getWorkKindDesc()
    {
        return workKindDesc;
    }

    public void setWorkKindDesc(String workKindDesc)
    {
        this.workKindDesc = workKindDesc;
    }

    public String getObjectType()
    {
        return objectType;
    }

    public void setObjectType(String objectType)
    {
        this.objectType = objectType;
    }

    public String getObjectId()
    {
        return objectId;
    }

    public void setObjectId(String objectId)
    {
        this.objectId = objectId;
    }

    public String getFilterIsStopEq()
    {
        return filterIsStopEq;
    }

    public void setFilterIsStopEq(String filterIsStopEq)
    {
        this.filterIsStopEq = filterIsStopEq;
    }

    public String getZworkNumber()
    {
        return zworkNumber;
    }

    public void setZworkNumber(String zworkNumber)
    {
        this.zworkNumber = zworkNumber;
    }

    public String getWorkNumber()
    {
        return workNumber;
    }

    public void setWorkNumber(String workNumber)
    {
        this.workNumber = workNumber;
    }

    public String getCopyEquipId()
    {
        return copyEquipId;
    }

    public void setCopyEquipId(String copyEquipId)
    {
        this.copyEquipId = copyEquipId;
    }

    public String getCopyEqLocId() {
        return copyEqLocId;
    }

    public void setCopyEqLocId(String copyEqLocId) {
        this.copyEqLocId = copyEqLocId;
    }
}
