package enhance.kac.bd.mng.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 장애보고 목록 dto
 * @author  hyosung
 * @version $Id: KacBdCommonDTO.java,v 1.1 2015/12/04 09:10:45 hyosung Exp $
 * @since   1.0
 */
public class KacBdCommonDTO extends BaseDTO
{
	/** 회사번호 */
    private String compNo                  ="";
    /** 장애Id */
    private String bdlstId           ="";
    /** 장애번호 */
    private String bdlstNo           ="";
    /** 설비ID */
    private String filterEquipId           ="";
    /** 설비명 */
    private String filterEquipDesc         ="";
    /** 설비위치 ID*/
    private String filterEqLocId           ="";
    /** 설비위치 */
    private String filterEqLocDesc         ="";
    /** 부서Id */
    private String filterDeptId            ="";
    /**부서명 */
    private String filterDeptName          ="";
    /** 모델명*/
    private String filterModel             ="";
    /** 제작사*/
    private String filterMaker            ="";
    
    /** 설치일자Start */
	private String filterSetSDate         ="";
	/** 설치일자End */
    private String filterSetEDate         ="";
	
    /** 운용개시일자start*/
	private String filterEqSDate          ="";
	/** 운용개시일자 end*/
    private String filterEqEDate          ="";
	
    /** 장애일자 start*/
	private String filterBdSDate         ="";
	/** 장애일자 end */
	private String filterBdEDate         ="";
	
	/** 장애내용&원인*/
	private String filterCause           ="";
	
	/** 장애복구일자start */
	private String filterBdEndSDate         ="";
	/** 장애복구일자end */
    private String filterBdEndEDate         ="";
	
    /**운용중지기간start*/
    private String filterEqStopSDate        ="";
    /**운용중지기간end*/
    private String filterEqStopEDate        ="";
    /** 장애발생종류 */
    private String filterBdlstType          ="";
    /** 장애발생종류명 */
    private String filterBdlstTypeDesc      ="";
    /** 장애상태ID */
    private String bdStatus					= "";
    /** 장애상태명 */
    private String bdStatusDesc				= "";
    
    /** 장애설비ID */
    private String bdEquipId				= "";
    
    
    public String getBdEquipId() {
		return bdEquipId;
	}
	public void setBdEquipId(String bdEquipId) {
		this.bdEquipId = bdEquipId;
	}
	public String getBdStatusDesc() {
		return bdStatusDesc;
	}
	public void setBdStatusDesc(String bdStatusDesc) {
		this.bdStatusDesc = bdStatusDesc;
	}
	public String getBdStatus() {
		return bdStatus;
	}
	public void setBdStatus(String bdStatus) {
		this.bdStatus = bdStatus;
	}
	public String getFilterBdlstType() {
		return filterBdlstType;
	}
	public void setFilterBdlstType(String filterBdlstType) {
		this.filterBdlstType = filterBdlstType;
	}
	public String getFilterBdlstTypeDesc() {
		return filterBdlstTypeDesc;
	}
	public void setFilterBdlstTypeDesc(String filterBdlstTypeDesc) {
		this.filterBdlstTypeDesc = filterBdlstTypeDesc;
	}
	public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
   
    public String getBdlstId()
    {
        return bdlstId;
    }
    public void setBdlstId(String bdlstId)
    {
        this.bdlstId = bdlstId;
    }
    public String getBdlstNo()
    {
        return bdlstNo;
    }
    public void setBdlstNo(String bdlstNo)
    {
        this.bdlstNo = bdlstNo;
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
    
    
    public String getFilterDeptName()
    {
        return filterDeptName;
    }
    public void setFilterDeptName(String filterDeptName)
    {
        this.filterDeptName = filterDeptName;
    }
    public String getFilterModel()
    {
        return filterModel;
    }
    public void setFilterModel(String filterModel)
    {
        this.filterModel = filterModel;
    }
    public String getFilterMaker()
    {
        return filterMaker;
    }
    public void setFilterMaker(String filterMaker)
    {
        this.filterMaker = filterMaker;
    }
    public String getFilterSetSDate()
    {
        return filterSetSDate;
    }
    public void setFilterSetSDate(String filterSetSDate)
    {
        this.filterSetSDate = CommonUtil.convertDate(filterSetSDate);
    }
    public String getFilterSetEDate()
    {
        return filterSetEDate;
    }
    public void setFilterSetEDate(String filterSetEDate)
    {
        this.filterSetEDate = CommonUtil.convertDate(filterSetEDate);
    }
    public String getFilterEqSDate()
    {
        return filterEqSDate;
    }
    public void setFilterEqSDate(String filterEqSDate)
    {
        this.filterEqSDate = CommonUtil.convertDate(filterEqSDate);
    }
    public String getFilterEqEDate()
    {
        return filterEqEDate;
    }
    public void setFilterEqEDate(String filterEqEDate)
    {
        this.filterEqEDate = CommonUtil.convertDate(filterEqEDate);
    }
    public String getFilterBdSDate()
    {
        return filterBdSDate;
    }
    public void setFilterBdSDate(String filterBdSDate)
    {
        this.filterBdSDate = CommonUtil.convertDate(filterBdSDate);
    }
    public String getFilterBdEDate()
    {
        return filterBdEDate;
    }
    public void setFilterBdEDate(String filterBdEDate)
    {
        this.filterBdEDate = CommonUtil.convertDate(filterBdEDate);
    }
    public String getFilterCause()
    {
        return filterCause;
    }
    public void setFilterCause(String filterCause)
    {
        this.filterCause = filterCause;
    }
    public String getFilterBdEndSDate()
    {
        return filterBdEndSDate;
    }
    public void setFilterBdEndSDate(String filterBdEndSDate)
    {
        this.filterBdEndSDate = CommonUtil.convertDate(filterBdEndSDate);
    }
    public String getFilterBdEndEDate()
    {
        return filterBdEndEDate;
    }
    public void setFilterBdEndEDate(String filterBdEndEDate)
    {
        this.filterBdEndEDate = CommonUtil.convertDate(filterBdEndEDate);
    }
    public String getFilterEqStopSDate()
    {
        return filterEqStopSDate;
    }
    public void setFilterEqStopSDate(String filterEqStopSDate)
    {
        this.filterEqStopSDate = CommonUtil.convertDate(filterEqStopSDate);
    }
    public String getFilterEqStopEDate()
    {
        return filterEqStopEDate;
    }
    public void setFilterEqStopEDate(String filterEqStopEDate)
    {
        this.filterEqStopEDate = CommonUtil.convertDate(filterEqStopEDate);
    }
	
}