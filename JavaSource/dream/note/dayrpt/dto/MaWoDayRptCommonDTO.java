package dream.note.dayrpt.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 공통 DTO
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * 
 */
public class MaWoDayRptCommonDTO extends BaseDTO
{
	/** 필터-작업일자 From */
	private String filterStartDate		= "";
	/** 필터-작업일지 To */
    private String filterEndDate        = "";
    /** 필터-부서ID */
    private String filterDeptId         = "";
    /** 필터-부서명 */
    private String filterDeptDesc       = "";
    /** 필터-작성자ID */
    private String filterEmpId          = "";
    /** 필터-작성자명 */
    private String filterEmpDesc        = "";
    /** ID */
    private String wrkDayRptId          = "";
    /** 필터-결재요청번호 */
    private String filterAppReqNo = "";
    /** 필터-결재번호 */
    private String filterApprNo = "";
    /** 필터-결재요청번호(성능점검결과결재) */
    private String filterWrkDayRptNo = "";
    /** 설비위치*/
    private String filterEqLocId		= "";
    /** 설비위치명*/
    private String filterEqLocDesc  	= "";
    /** 종류id*/
    private String filterEqCtgId    	= "";
    /** 종류명*/
    private String filterEqCtgDesc  	= "";
    /** 작업분류ID */
    private String filterWorkKindId     = "";
    /** 작업분류명 */
    private String filterWorkKindDesc   = "";
    /** 필터-작업종류 */
    private String filterWoTypeId       = "";
    /** 필터-작업종류 명 */
    private String filterWoTypeDesc     = "";
    /** 필터-작업형태 */
    private String filterPmTypeId       = "";
    /** 필터-작업형태 명 */
    private String filterPmTypeDesc     = "";
    /** 작업분류그룹 */
    private String workKindGrp		    = "";
    /** Key Id  */
    private String pmInsId			    = "";
    
    private String wrkDateFrom			= "";
    
    private String wrkDateTo			= "";
    
    /** 결재구분ID */
    private String filterWrkdayrptTypeId     = "";
    /** 결재구분명 */
    private String filterWrkdayrptTypeDesc   = "";
    
    /** 구분ID */
    private String filterWrkdayrptStatusId     = "";
    /** 구분명 */
    private String filterWrkdayrptStatusDesc   = "";

	
	public String getFilterWrkdayrptStatusId() {
		return filterWrkdayrptStatusId;
	}
	public void setFilterWrkdayrptStatusId(String filterWrkdayrptStatusId) {
		this.filterWrkdayrptStatusId = filterWrkdayrptStatusId;
	}
	public String getFilterWrkdayrptStatusDesc() {
		return filterWrkdayrptStatusDesc;
	}
	public void setFilterWrkdayrptStatusDesc(String filterWrkdayrptStatusDesc) {
		this.filterWrkdayrptStatusDesc = filterWrkdayrptStatusDesc;
	}
	public String getFilterWrkdayrptTypeId() {
		return filterWrkdayrptTypeId;
	}
	public void setFilterWrkdayrptTypeId(String filterWrkdayrptTypeId) {
		this.filterWrkdayrptTypeId = filterWrkdayrptTypeId;
	}
	public String getFilterWrkdayrptTypeDesc() {
		return filterWrkdayrptTypeDesc;
	}
	public void setFilterWrkdayrptTypeDesc(String filterWrkdayrptTypeDesc) {
		this.filterWrkdayrptTypeDesc = filterWrkdayrptTypeDesc;
	}
	public String getWrkDateFrom() {
		return wrkDateFrom;
	}
	public void setWrkDateFrom(String wrkDateFrom) {
		this.wrkDateFrom = CommonUtil.convertDate(wrkDateFrom);
	}
	public String getWrkDateTo() {
		return wrkDateTo;
	}
	public void setWrkDateTo(String wrkDateTo) {
		this.wrkDateTo = CommonUtil.convertDate(wrkDateTo);
	}
	public String getPmInsId() {
		return pmInsId;
	}
	public void setPmInsId(String pmInsId) {
		this.pmInsId = pmInsId;
	}
	public String getWorkKindGrp() {
		return workKindGrp;
	}
	public void setWorkKindGrp(String workKindGrp) {
		this.workKindGrp = workKindGrp;
	}
	public String getFilterWorkKindId() {
		return filterWorkKindId;
	}
	public void setFilterWorkKindId(String filterWorkKindId) {
		this.filterWorkKindId = filterWorkKindId;
	}
	public String getFilterWorkKindDesc() {
		return filterWorkKindDesc;
	}
	public void setFilterWorkKindDesc(String filterWorkKindDesc) {
		this.filterWorkKindDesc = filterWorkKindDesc;
	}
	public String getWrkDayRptId() {
		return wrkDayRptId;
	}
	public void setWrkDayRptId(String wrkDayRptId) {
		this.wrkDayRptId = wrkDayRptId;
	}
	public String getFilterStartDate() {
		return filterStartDate;
	}
	public void setFilterStartDate(String filterStartDate) {
		this.filterStartDate = CommonUtil.convertDate(filterStartDate);
	}
	public String getFilterEndDate() {
		return filterEndDate;
	}
	public void setFilterEndDate(String filterEndDate) {
		this.filterEndDate = CommonUtil.convertDate(filterEndDate);
	}
	public String getFilterDeptId() {
		return filterDeptId;
	}
	public void setFilterDeptId(String filterDeptId) {
		this.filterDeptId = filterDeptId;
	}
	public String getFilterDeptDesc() {
		return filterDeptDesc;
	}
	public void setFilterDeptDesc(String filterDeptDesc) {
		this.filterDeptDesc = filterDeptDesc;
	}
	public String getFilterEmpId() {
		return filterEmpId;
	}
	public void setFilterEmpId(String filterEmpId) {
		this.filterEmpId = filterEmpId;
	}
	public String getFilterEmpDesc() {
		return filterEmpDesc;
	}
	public void setFilterEmpDesc(String filterEmpDesc) {
		this.filterEmpDesc = filterEmpDesc;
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
    public String getFilterWoTypeId()
    {
        return filterWoTypeId;
    }
    public void setFilterWoTypeId(String filterWoTypeId)
    {
        this.filterWoTypeId = filterWoTypeId;
    }
    public String getFilterWoTypeDesc()
    {
        return filterWoTypeDesc;
    }
    public void setFilterWoTypeDesc(String filterWoTypeDesc)
    {
        this.filterWoTypeDesc = filterWoTypeDesc;
    }
    public String getFilterPmTypeId()
    {
        return filterPmTypeId;
    }
    public void setFilterPmTypeId(String filterPmTypeId)
    {
        this.filterPmTypeId = filterPmTypeId;
    }
    public String getFilterPmTypeDesc()
    {
        return filterPmTypeDesc;
    }
    public String getFilterApprNo()
    {
        return filterApprNo;
    }
    public void setFilterApprNo(String filterApprNo)
    {
        this.filterApprNo = filterApprNo;
    }
    public String getFilterAppReqNo()
    {
        return filterAppReqNo;
    }
    public void setFilterAppReqNo(String filterAppReqNo)
    {
        this.filterAppReqNo = filterAppReqNo;
    }
    public String getFilterWrkDayRptNo()
    {
        return filterWrkDayRptNo;
    }
    public void setFilterWrkDayRptNo(String filterWrkDayRptNo)
    {
        this.filterWrkDayRptNo = filterWrkDayRptNo;
    }

    public void setFilterPmTypeDesc(String filterPmTypeDesc)
    {
        this.filterPmTypeDesc = filterPmTypeDesc;
    }
    
}
