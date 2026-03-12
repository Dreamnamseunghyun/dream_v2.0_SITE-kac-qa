package dream.consult.program.uploaddata.dto;

import common.bean.BaseDTO;

/**
 * 업로드데이타 공통 DTO
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * 
 */
public class ConsultProgramUploadDataCommonDTO extends BaseDTO
{
	/** 엑셀유형 ID */
	private String excelTabId 			= "";
	/** 필터 엑셀유형 NO */
    private String filterExcelTabNo       = "";
	/** 필터 엑셀유형 NAME */
	private String filterExcelTabName 	= "";
	/** 필터 테이블 NAME */
    private String filterTableName         = "";
	/** 필터 프로그램명 */
	private String filterUploadPgmName  		= "";
	
    public String getExcelTabId()
    {
        return excelTabId;
    }
    public void setExcelTabId(String excelTabId)
    {
        this.excelTabId = excelTabId;
    }
    public String getFilterExcelTabNo()
    {
        return filterExcelTabNo;
    }
    public void setFilterExcelTabNo(String filterExcelTabNo)
    {
        this.filterExcelTabNo = filterExcelTabNo;
    }
    public String getFilterExcelTabName()
    {
        return filterExcelTabName;
    }
    public void setFilterExcelTabName(String filterExcelTabName)
    {
        this.filterExcelTabName = filterExcelTabName;
    }
    public String getFilterTableName()
    {
        return filterTableName;
    }
    public void setFilterTableName(String filterTableName)
    {
        this.filterTableName = filterTableName;
    }
    public String getFilterUploadPgmName()
    {
        return filterUploadPgmName;
    }
    public void setFilterUploadPgmName(String filterUploadPgmName)
    {
        this.filterUploadPgmName = filterUploadPgmName;
    }
}
