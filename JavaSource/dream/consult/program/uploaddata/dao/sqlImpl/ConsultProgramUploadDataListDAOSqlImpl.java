package dream.consult.program.uploaddata.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.consult.program.uploaddata.dao.ConsultProgramUploadDataListDAO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;

/**
 * 업로드데이타 - 목록 dao
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="consultProgramUploadDataListDAOTarget"
 * @spring.txbn id="consultProgramUploadDataListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class ConsultProgramUploadDataListDAOSqlImpl extends BaseJdbcDaoSupportSql implements ConsultProgramUploadDataListDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataCommonDTO
     * @return List
     */
    public List findList(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT                                        ");
        query.append("   ''                     AS ISDELCHECK       ");
        query.append("  ,''                     AS SEQNO            ");
        query.append("  , x.exceltab_id         AS EXCELTABID       ");
        query.append("  , x.exceltab_id         AS EXCELTYPEID      ");
        query.append("  , x.exceltab_no         AS EXCELTABNO       ");
        query.append("  , x.description         AS EXCELTABNAME     ");
        query.append("  , x.table_name          AS TABLENAME        ");
        query.append("  , x.upload_pgm_name     AS UPLOADPGMNAME    ");
        query.append("  , x.is_use              AS ISUSE            ");
        query.append("  , x.excellist_status    AS EXCELLISTSTATUSID");
        query.append("  , dbo.SFACODE_TO_DESC(x.excellist_status,'EXCELLIST_STATUS','SYS','','"+user.getLangId()+"') AS EXCELLISTSTATUS        ");
        query.append("  , x.remark              AS REMARK           ");
        query.append("FROM TAEXCELTAB x                             ");
        query.append("WHERE 1=1                                     ");
        query.append(this.getWhere(consultProgramUploadDataCommonDTO, user));
        query.getOrderByQuery("x.exceltab_no", consultProgramUploadDataCommonDTO.getOrderBy(), consultProgramUploadDataCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(consultProgramUploadDataCommonDTO.getIsLoadMaxCount(), consultProgramUploadDataCommonDTO.getFirstRow()));
    }
    
    /**
     * delete
     * @author youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataDTOList
     * @return
     */
    public int delete(String id)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
        query.append("DELETE FROM TAEXCELCOL       ");
        query.append("WHERE exceltab_id = '"+id+"' ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        query.setClear();
    	query.append("DELETE FROM TAEXCELTAB       ");
        query.append("WHERE exceltab_id = '"+id+"' ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;
    }
    
    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        if (!"".equals(consultProgramUploadDataCommonDTO.getExcelTabId()))
        {
            query.getAndQuery("x.exceltab_id", consultProgramUploadDataCommonDTO.getExcelTabId());
            return query.toString();
        }
        
        // Excel 유형 No
        query.getLikeQuery("x.exceltab_no", consultProgramUploadDataCommonDTO.getFilterExcelTabNo());
        // Excel 유형명
        query.getLikeQuery("x.description", consultProgramUploadDataCommonDTO.getFilterExcelTabName());
        // 테이블명
        query.getLikeQuery("x.table_name", consultProgramUploadDataCommonDTO.getFilterTableName());
        // 프로그램명
        query.getLikeQuery("x.upload_pgm_name", consultProgramUploadDataCommonDTO.getFilterUploadPgmName());
        
        return query.toString();
    }
    
    public String findTotalCount(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, User user) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT            ");
        query.append("      COUNT(1)    ");
        query.append("FROM TAEXCELTAB x ");
        query.append("WHERE  1=1        ");
        query.append(this.getWhere(consultProgramUploadDataCommonDTO, user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.listToString(resultList);
    }
}