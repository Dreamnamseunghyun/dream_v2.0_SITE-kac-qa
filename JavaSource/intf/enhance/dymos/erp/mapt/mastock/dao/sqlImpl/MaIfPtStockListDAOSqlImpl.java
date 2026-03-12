package intf.enhance.dymos.erp.mapt.mastock.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.erp.mapt.mastock.dao.MaIfPtStockListDAO;
import intf.enhance.dymos.erp.mapt.mastock.dto.MaIfPtStockCommonDTO;

/**
 * 재고 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maIfPtStockListDAOTarget"
 * @spring.txbn id="maIfPtStockListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaIfPtStockListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaIfPtStockListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtStockCommonDTO
     * @return List
     */
    public List findList(MaIfPtStockCommonDTO maIfPtStockCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append("SELECT ''					AS	seqNo			");
        query.append("		,ERPSTKDAYLOG_ID 	AS	ERPSTKDAYLOG_ID	");
        query.append("		,CRE_DATE 			AS	CRE_DATE		");
        query.append("		,CRE_TIME 			AS	CRE_TIME		");
        query.append("		,SEND_BY 			AS	SEND_BY			");
        query.append("		,I_BUKRS 			AS	I_BUKRS			");
        query.append("		,I_WERKS 			AS	I_WERKS			");
        query.append("		,I_LGORT 			AS	I_LGORT			");
        query.append("		,I_MATNR 			AS	I_MATNR			");
        query.append("		,O_RTNTYP 			AS	O_RTNTYP		");
        query.append("		,O_RTNMSG 			AS	O_RTNMSG		");
        query.append("FROM   TXERPSTKDAYLOG x						");
        query.append("WHERE 1=1										");
        query.append(this.getWhere(maIfPtStockCommonDTO));
    	query.append("ORDER  BY x.CRE_DATE DESC						");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtStockCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaIfPtStockCommonDTO maIfPtStockCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndDateQuery("cre_date", maIfPtStockCommonDTO.getFilterStartCreDate(), maIfPtStockCommonDTO.getFilterEndCreDate());
        
        return query.toString();
    }
}