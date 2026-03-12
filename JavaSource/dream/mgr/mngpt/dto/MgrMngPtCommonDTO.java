package dream.mgr.mngpt.dto;

import common.bean.BaseDTO;

public class MgrMngPtCommonDTO extends BaseDTO
{
    /** 업무명 */
    private String filterOriTableDesc       = "";
    /** 연도 */
    private String filterYear               = "";
    /** 갯수 */
    private String filterDataCnt            = "";
    /** 업무종류 */
    private String filterOriTableType       = "";
    /** 업무종류명 */
    private String filterOriTableTypeDesc   = "";
    /** ori ID */
    private String oriTableId               = "";
    /** copy ID */
    private String copyTableId              = "";
    /** select ori type */
    private String selectOriTableType       = "";
    /** check ori type */
    private String checkOriTableType        = "";
    /** check ori yyyy */
    private String checkOriYyyy             = "";
    /** check copy version */
    private String checkCopyTableVersion    = "";
    /** check copy type */
    private String checkCopyTableType       = "";
    
    public String getFilterOriTableDesc()
    {
        return filterOriTableDesc;
    }
    public void setFilterOriTableDesc(String filterOriTableDesc)
    {
        this.filterOriTableDesc = filterOriTableDesc;
    }
    public String getFilterYear()
    {
        return filterYear;
    }
    public void setFilterYear(String filterYear)
    {
        this.filterYear = filterYear;
    }
    public String getFilterDataCnt()
    {
        return filterDataCnt;
    }
    public void setFilterDataCnt(String filterDataCnt)
    {
        this.filterDataCnt = filterDataCnt;
    }
    public String getFilterOriTableType()
    {
        return filterOriTableType;
    }
    public void setFilterOriTableType(String filterOriTableType)
    {
        this.filterOriTableType = filterOriTableType;
    }
    public String getFilterOriTableTypeDesc()
    {
        return filterOriTableTypeDesc;
    }
    public void setFilterOriTableTypeDesc(String filterOriTableTypeDesc)
    {
        this.filterOriTableTypeDesc = filterOriTableTypeDesc;
    }
    public String getOriTableId()
    {
        return oriTableId;
    }
    public void setOriTableId(String oriTableId)
    {
        this.oriTableId = oriTableId;
    }
    public String getCopyTableId()
    {
        return copyTableId;
    }
    public void setCopyTableId(String copyTableId)
    {
        this.copyTableId = copyTableId;
    }
    public String getSelectOriTableType()
    {
        return selectOriTableType;
    }
    public void setSelectOriTableType(String selectOriTableType)
    {
        this.selectOriTableType = selectOriTableType;
    }
    public String getCheckOriTableType()
    {
        return checkOriTableType;
    }
    public void setCheckOriTableType(String checkOriTableType)
    {
        this.checkOriTableType = checkOriTableType;
    }
    public String getCheckOriYyyy()
    {
        return checkOriYyyy;
    }
    public void setCheckOriYyyy(String checkOriYyyy)
    {
        this.checkOriYyyy = checkOriYyyy;
    }
    public String getCheckCopyTableVersion()
    {
        return checkCopyTableVersion;
    }
    public void setCheckCopyTableVersion(String checkCopyTableVersion)
    {
        this.checkCopyTableVersion = checkCopyTableVersion;
    }
    public String getCheckCopyTableType()
    {
        return checkCopyTableType;
    }
    public void setCheckCopyTableType(String checkCopyTableType)
    {
        this.checkCopyTableType = checkCopyTableType;
    }
}
