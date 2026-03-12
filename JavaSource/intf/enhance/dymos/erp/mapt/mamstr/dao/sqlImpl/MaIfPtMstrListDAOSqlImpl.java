package intf.enhance.dymos.erp.mapt.mamstr.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.erp.mapt.mamstr.dao.MaIfPtMstrListDAO;
import intf.enhance.dymos.erp.mapt.mamstr.dto.MaIfPtMstrCommonDTO;

/**
 * 자재마스터 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maIfPtMstrListDAOTarget"
 * @spring.txbn id="maIfPtMstrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaIfPtMstrListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaIfPtMstrListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtMstrCommonDTO
     * @return List
     */
    public List findList(MaIfPtMstrCommonDTO maIfPtMstrCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append("SELECT ''				AS	seqNo			");
        query.append("		,BUKRS 			AS	BUKRS			");
        query.append("		,WERKS 			AS	WERKS			");
        query.append("		,MATNR 			AS	MATNR			");
        query.append("		,MAKTX 			AS	MAKTX			");
        query.append("		,GROES 			AS	GROES			");
        query.append("		,MTART 			AS	MTART			");
        query.append("		,MTBEZ 			AS	MTBEZ			");
        query.append("		,MATKL 			AS	MATKL			");
        query.append("		,WGBEZ 			AS	WGBEZ			");
        query.append("		,LGFSB 			AS	LGFSB			");
        query.append("		,MEINS 			AS	MEINS			");
        query.append("		,BKLAS 			AS	BKLAS			");
        query.append("		,BKBEZ 			AS	BKBEZ			");
        query.append("		,ERDAT 			AS	ERDAT			");
        query.append("		,LVORM 			AS	LVORM			");
        query.append("		,WLVORM 		AS	WLVORM			");
        query.append("		,IFRESULT 		AS	IFRESULT		");
        query.append("		,IFDATE 		AS	IFDATE			");
        query.append("		,RECEIVED_DATE 	AS	RECEIVED_DATE	");
        query.append("FROM   TXERPPARTS x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maIfPtMstrCommonDTO));
    	query.append("ORDER  BY x.MATNR							");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtMstrCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaIfPtMstrCommonDTO maIfPtMstrCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndDateQuery("to_char(to_date(received_date,'yyyy-mm-dd hh24:mi:ss'),'yyyymmdd')", maIfPtMstrCommonDTO.getFilterStartReceviedDate(), maIfPtMstrCommonDTO.getFilterEndReceviedDate());
        
        return query.toString();
    }
}