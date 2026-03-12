package enhance.kac.rpt.rins.edit.kacrptrinsedit.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

public class RptRinsEditDTO extends BaseDTO
{
    private String zpminslistId         = "";
    
    private String pmId                 = "";
    
    private String updDate              = "";
    
    private String filterPminslistId    = "";
    
    private String filterInsId          = "";
    private String filterInsDesc        = "";
    
    private String filterEqLocId        = "";
    private String filterEqLocDesc      = "";
    
    private String filterDeptId         = "";
    private String filterDeptDesc       = "";
    
    private String filterEqCtgId        = "";
    private String filterEqCtgDesc      = "";
    
    private String filterEquipId        = "";
    private String filterEquipDesc      = "";
    
    private String pmKind               = "";
    
    private String status               = "";
    private String statusId               = "";
    
    private String equipId              = "";
    private String equipDesc            = "";
    
    private String insId                = "";
    private String insDesc              = "";
    
    private String wkorDate             = "";
    
    private String startDate            = "";
    private String startTime            = "";
    
    private String endDate              = "";
    private String endTime              = "";
    
    private String workTime             = "";
    
    private String empId                = "";
    private String empName              = "";
    
    private String deptId               = "";
    private String deptDesc               = "";
    
    private String modifierId           = "";
    private String modifierName         = "";
    
    private String modifierDeptId       = "";
    private String modifierDeptDesc     = "";
    
    private String modifyReason         = "";
    
    private String modifyContent        = "";   
    
    private String pminslistId          = "";
    
    private String apprReqDate          = "";
    
    private String apprBy               = "";
    
    private String apprDate             = "";
    
    private String apprStatus           = "";
    
    private String param                = "";
    
    private String pmPointRsltStatus    = "";

    private String filterPmKind         = "";

    public String getFilterPmKind() {
        return filterPmKind;
    }

    public void setFilterPmKind(String filterPmKind) {
        this.filterPmKind = filterPmKind;
    }

    public String getZpminslistId()
    {
        return zpminslistId;
    }

    public void setZpminslistId(String zpminslistId)
    {
        this.zpminslistId = zpminslistId;
    }

    public String getPmId()
    {
        return pmId;
    }

    public void setPmId(String pmId)
    {
        this.pmId = pmId;
    }

    public String getUpdDate()
    {
        return updDate;
    }

    public void setUpdDate(String updDate)
    {
        this.updDate = CommonUtil.convertDate(updDate);
    }

    public String getFilterPminslistId()
    {
        return filterPminslistId;
    }

    public void setFilterPminslistId(String filterPminslistId)
    {
        this.filterPminslistId = filterPminslistId;
    }

    public String getFilterInsId()
    {
        return filterInsId;
    }

    public void setFilterInsId(String filterInsId)
    {
        this.filterInsId = filterInsId;
    }

    public String getFilterInsDesc()
    {
        return filterInsDesc;
    }

    public void setFilterInsDesc(String filterInsDesc)
    {
        this.filterInsDesc = filterInsDesc;
    }

    public String getFilterEqLocId()
    {
        return filterEqLocId;
    }

    public void setFilterEqLocId(String filterEqLocId)
    {
        this.filterEqLocId = filterEqLocId;
    }

    public String getFilterEqLocDesc()
    {
        return filterEqLocDesc;
    }

    public void setFilterEqLocDesc(String filterEqLocDesc)
    {
        this.filterEqLocDesc = filterEqLocDesc;
    }

    public String getFilterDeptId()
    {
        return filterDeptId;
    }

    public void setFilterDeptId(String filterDeptId)
    {
        this.filterDeptId = filterDeptId;
    }

    public String getFilterDeptDesc()
    {
        return filterDeptDesc;
    }

    public void setFilterDeptDesc(String filterDeptDesc)
    {
        this.filterDeptDesc = filterDeptDesc;
    }

    public String getFilterEqCtgId()
    {
        return filterEqCtgId;
    }

    public void setFilterEqCtgId(String filterEqCtgId)
    {
        this.filterEqCtgId = filterEqCtgId;
    }

    public String getFilterEqCtgDesc()
    {
        return filterEqCtgDesc;
    }

    public void setFilterEqCtgDesc(String filterEqCtgDesc)
    {
        this.filterEqCtgDesc = filterEqCtgDesc;
    }

    public String getFilterEquipId()
    {
        return filterEquipId;
    }

    public void setFilterEquipId(String filterEquipId)
    {
        this.filterEquipId = filterEquipId;
    }

    public String getFilterEquipDesc()
    {
        return filterEquipDesc;
    }

    public void setFilterEquipDesc(String filterEquipDesc)
    {
        this.filterEquipDesc = filterEquipDesc;
    }

    public String getPmKind()
    {
        return pmKind;
    }

    public void setPmKind(String pmKind)
    {
        this.pmKind = pmKind;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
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

    public String getInsId()
    {
        return insId;
    }

    public void setInsId(String insId)
    {
        this.insId = insId;
    }

    public String getInsDesc()
    {
        return insDesc;
    }

    public void setInsDesc(String insDesc)
    {
        this.insDesc = insDesc;
    }

    public String getWkorDate()
    {
        return wkorDate;
    }

    public void setWkorDate(String wkorDate)
    {
        this.wkorDate = CommonUtil.convertDate(wkorDate);
    }

    public String getStartDate()
    {
        return startDate;
    }

    public void setStartDate(String startDate)
    {
        this.startDate = CommonUtil.convertDate(startDate);
    }

    public String getStartTime()
    {
        return startTime;
    }

    public void setStartTime(String startTime)
    {
        this.startTime = CommonUtil.convertTime(startTime);
    }

    public String getEndDate()
    {
        return endDate;
    }

    public void setEndDate(String endDate)
    {
        this.endDate = CommonUtil.convertDate(endDate);
    }

    public String getEndTime()
    {
        return endTime;
    }

    public void setEndTime(String endTime)
    {
        this.endTime = CommonUtil.convertTime(endTime);
    }

    public String getWorkTime()
    {
        return workTime;
    }

    public void setWorkTime(String workTime)
    {
        this.workTime = CommonUtil.convertMoney(workTime);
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

    public String getModifierId()
    {
        return modifierId;
    }

    public void setModifierId(String modifierId)
    {
        this.modifierId = modifierId;
    }

    public String getModifierName()
    {
        return modifierName;
    }

    public void setModifierName(String modifierName)
    {
        this.modifierName = modifierName;
    }

    public String getModifierDeptId()
    {
        return modifierDeptId;
    }

    public void setModifierDeptId(String modifierDeptId)
    {
        this.modifierDeptId = modifierDeptId;
    }

    public String getModifierDeptDesc()
    {
        return modifierDeptDesc;
    }

    public void setModifierDeptDesc(String modifierDeptDesc)
    {
        this.modifierDeptDesc = modifierDeptDesc;
    }

    public String getModifyReason()
    {
        return modifyReason;
    }

    public void setModifyReason(String modifyReason)
    {
        this.modifyReason = modifyReason;
    }

    public String getModifyContent()
    {
        return modifyContent;
    }

    public void setModifyContent(String modifyContent)
    {
        this.modifyContent = modifyContent;
    }

    public String getPminslistId()
    {
        return pminslistId;
    }

    public void setPminslistId(String pminslistId)
    {
        this.pminslistId = pminslistId;
    }

    public String getApprReqDate()
    {
        return apprReqDate;
    }

    public void setApprReqDate(String apprReqDate)
    {
        this.apprReqDate = CommonUtil.convertDate(apprReqDate);
    }

    public String getApprBy()
    {
        return apprBy;
    }

    public void setApprBy(String apprBy)
    {
        this.apprBy = apprBy;
    }

    public String getApprDate()
    {
        return apprDate;
    }

    public void setApprDate(String apprDate)
    {
        this.apprDate = CommonUtil.convertDate(apprDate);
    }

    public String getApprStatus()
    {
        return apprStatus;
    }

    public void setApprStatus(String apprStatus)
    {
        this.apprStatus = apprStatus;
    }

    public String getParam()
    {
        return param;
    }

    public void setParam(String param)
    {
        this.param = param;
    }

	public String getStatusId() {
		return statusId;
	}

	public void setStatusId(String statusId) {
		this.statusId = statusId;
	}

    
    public String getPmPointRsltStatus() { return pmPointRsltStatus; }
    
    public void setPmPointRsltStatus(String pmPointRsltStatus) { this.pmPointRsltStatus = pmPointRsltStatus; }

}
