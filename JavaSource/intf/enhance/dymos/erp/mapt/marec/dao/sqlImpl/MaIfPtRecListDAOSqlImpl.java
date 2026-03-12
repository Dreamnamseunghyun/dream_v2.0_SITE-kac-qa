package intf.enhance.dymos.erp.mapt.marec.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.erp.mapt.marec.dao.MaIfPtRecListDAO;
import intf.enhance.dymos.erp.mapt.marec.dto.MaIfPtRecCommonDTO;

/**
 * 구매청구 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maIfPtRecListDAOTarget"
 * @spring.txbn id="maIfPtRecListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaIfPtRecListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaIfPtRecListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtRecCommonDTO
     * @return List
     */
    public List findList(MaIfPtRecCommonDTO maIfPtRecCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append("SELECT		                        ");
        query.append("        '' seqNo,                     ");
        query.getDate("budat", "budat");
//        query.append("        ,budat                        ");
        query.append("        ,buzei                        ");
        query.append("        ,lgort                        ");
        query.append("        ,matnr                        ");
        query.append("        ,menge                        ");
        query.append("        ,netpr                        ");
        query.append("        ,bwart                        ");
        query.append("        ,name1,                       ");
//        query.append("        ,bedat                        ");
        query.getDate("bedat", "bedat");
        query.append("        ,ebeln,                       ");
//        query.append("        ,badat                        ");
        query.getDate("badat", "badat");
        query.append("        ,banfn                        ");
        query.append("        ,afnam                        ");
        query.append("        ,prreclist_id prreclistId     ");
        query.append("FROM  TXPTERPRECLIST     				");
        query.append("WHERE 1=1								");
        query.append(this.getWhere(maIfPtRecCommonDTO));
    	query.append("ORDER BY prreclist_id DESC    		");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtRecCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaIfPtRecCommonDTO maIfPtRecCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndDateQuery("budat", maIfPtRecCommonDTO.getBudatFrom(), maIfPtRecCommonDTO.getBudatTo());
        query.getLikeQuery("matnr", maIfPtRecCommonDTO.getMatnr());
        
        return query.toString();
    }
}