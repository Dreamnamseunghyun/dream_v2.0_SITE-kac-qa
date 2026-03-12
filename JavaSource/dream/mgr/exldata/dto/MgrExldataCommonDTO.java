package dream.mgr.exldata.dto;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.BaseDTO;
/**
 * Excel Data Upload - 공통 DTO
 * @author ghlee
 * @version $Id:$
 * @since 1.0
 *
 */
public class MgrExldataCommonDTO extends BaseDTO
{
	/**skey ID*/
	private String skeyId 			= "";
	/**key컬럼명*/
	private String keyColName        = "";
	/**Filter Excel Tab ID*/
	private String filterExcelTabId 	= "";
	/**Filter Excel Tab DESC*/
	private String filterExcelTabDesc 		= "";
	/**Filter 테이블명 */
	private String filterTableName 		= "";
	/**Filter 프로그램명*/
	private String filterUploadPgmName 		= "";
	/**Filter 시작일 */
	private String filterStartDate 		= "";
	/**Filter 종료일*/
	private String filterEndDate 		= "";
	/**Filter 성공여부 */
	private String filterIsSuccess 		= "";
	/**Excel Column List */
	private List excelColList = new ArrayList<Map>();
	
    public String getKeyColName()
    {
        return keyColName;
    }
    public void setKeyColName(String keyColName)
    {
        this.keyColName = keyColName;
    }
    public List getExcelColList()
    {
        return excelColList;
    }
    public void setExcelColList(List excelColList)
    {
        this.excelColList = excelColList;
    }
    public String getSkeyId()
    {
        return skeyId;
    }
    public void setSkeyId(String skeyId)
    {
        this.skeyId = skeyId;
    }
    public String getFilterExcelTabId()
    {
        return filterExcelTabId;
    }
    public void setFilterExcelTabId(String filterExcelTabId)
    {
        this.filterExcelTabId = filterExcelTabId;
    }
    public String getFilterExcelTabDesc()
    {
        return filterExcelTabDesc;
    }
    public void setFilterExcelTabDesc(String filterExcelTabDesc)
    {
        this.filterExcelTabDesc = filterExcelTabDesc;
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
    public String getFilterStartDate()
    {
        return filterStartDate;
    }
    public void setFilterStartDate(String filterStartDate)
    {
        this.filterStartDate = filterStartDate;
    }
    public String getFilterEndDate()
    {
        return filterEndDate;
    }
    public void setFilterEndDate(String filterEndDate)
    {
        this.filterEndDate = filterEndDate;
    }
    public String getFilterIsSuccess()
    {
        return filterIsSuccess;
    }
    public void setFilterIsSuccess(String filterIsSuccess)
    {
        this.filterIsSuccess = filterIsSuccess;
    }
	
}
