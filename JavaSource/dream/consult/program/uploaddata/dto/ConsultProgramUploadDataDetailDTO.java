package dream.consult.program.uploaddata.dto;

import common.bean.BaseDTO;

/**
 * 업로드데이타 - 상세 DTO
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 */
public class ConsultProgramUploadDataDetailDTO extends BaseDTO
{
    /** 엑셀유형 ID */
    private String excelTabId      = "";
    /** 엑셀유형 NO */
    private String excelTabNo      = "";
    /** 엑셀유형명 */
    private String excelTabName    = "";
    /** 테이블명 */
    private String tableName        = "";
    /** 프로그램명 */
    private String uploadPgmName    = "";
    /** 상태 ID */
    private String excelListStatusId  = "";
    /** 상태 */
    private String excelListStatus  = "";
    /** 사용여부 ID */
    private String isUseId            = "";
    /** 사용여부 */
    private String isUse            = "";
    /** 비고 */
    private String remark            = "";
    
    
    public String getIsUseId()
    {
        return isUseId;
    }
    public void setIsUseId(String isUseId)
    {
        this.isUseId = isUseId;
    }
    public String getExcelListStatusId()
    {
        return excelListStatusId;
    }
    public void setExcelListStatusId(String excelListStatusId)
    {
        this.excelListStatusId = excelListStatusId;
    }
    public String getExcelTabId()
    {
        return excelTabId;
    }
    public void setExcelTabId(String excelTabId)
    {
        this.excelTabId = excelTabId;
    }
    public String getExcelTabNo()
    {
        return excelTabNo;
    }
    public void setExcelTabNo(String excelTabNo)
    {
        this.excelTabNo = excelTabNo;
    }
    public String getExcelTabName()
    {
        return excelTabName;
    }
    public void setExcelTabName(String excelTabName)
    {
        this.excelTabName = excelTabName;
    }
    public String getTableName()
    {
        return tableName;
    }
    public void setTableName(String tableName)
    {
        this.tableName = tableName;
    }
    public String getUploadPgmName()
    {
        return uploadPgmName;
    }
    public void setUploadPgmName(String uploadPgmName)
    {
        this.uploadPgmName = uploadPgmName;
    }
    public String getExcelListStatus()
    {
        return excelListStatus;
    }
    public void setExcelListStatus(String excelListStatus)
    {
        this.excelListStatus = excelListStatus;
    }
    public String getIsUse()
    {
        return isUse;
    }
    public void setIsUse(String isUse)
    {
        this.isUse = isUse;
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
