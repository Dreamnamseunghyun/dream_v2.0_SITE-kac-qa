package dream.mgr.ptt.dao.sqlImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.mgr.ptt.dao.MgrPttListDAO;
import dream.mgr.ptt.dto.MgrPttCommonDTO;

/**
 * 파티션관리 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="mgrPttListDAOTarget"
 * @spring.txbn id="mgrPttListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrPttListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MgrPttListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param mgrPttCommonDTO
     * @return List
     * @throws IOException 
     */
    public List findList(MgrPttCommonDTO mgrPttCommonDTO, User user) throws IOException
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("SELECT 														");
        query.append("		 ''                                     	isDelCheck	");
        query.append("       ,''                                     	seqNo		");
        query.append("       ,x.table_name                         		tableName  	");
        query.append("       ,x.description                         		  		");
        query.append("       ,SFACODE_TO_DESC(y.tableptt_type, 'TABLEPTT_TYPE', 'SYS', ?, ?)   tableType    ");
        query.append("       ,z.is_partitoned                      		isPartitoned");
        query.append("       ,y.reamrk                         		  				");
        query.append("       ,y.tableptt_id                         	tablePttId	");
        query.append("       ,y.table_id                         		tableId		");
        query.append("FROM   TATABLE x LEFT OUTER JOIN TATABLEPTT y                	");
        query.append("			ON x.table_id = y.table_id                        	");
        query.append("		LEFT OUTER JOIN TATABLEPTTSUB z 			            ");
        query.append("			ON y.comp_no = z.comp_no                        	");
        query.append("			AND y.tableptt_id = z.tableptt_id                 	");
        query.append("WHERE  1=1                                                	"); 
        query.append(this.getWhere(mgrPttCommonDTO, user));
        
        Object[] objects = new Object[] {   
        		user.getCompNo()
        		,user.getLangId()
                };
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param mgrPttCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MgrPttCommonDTO mgrPttCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        if (!"".equals(mgrPttCommonDTO.getTablePttId()))
        {
            query.getAndQuery("y.tableptt_id", mgrPttCommonDTO.getTablePttId());
            return query.toString();
        }
        
        // 테이블명 
        query.getLikeQuery("x.table_name", mgrPttCommonDTO.getFilterTableName());
        // 테이블설명
        query.getLikeQuery("x.description", mgrPttCommonDTO.getFilterDesc());
        // 파티션적용
        query.getLikeQuery("z.is_partitoned", mgrPttCommonDTO.getFilterPttApply());
        // 파티션종류
        query.getLikeQuery("y.tableptt_type", mgrPttCommonDTO.getFilterPttType());
        
        return query.toString();
    }
}