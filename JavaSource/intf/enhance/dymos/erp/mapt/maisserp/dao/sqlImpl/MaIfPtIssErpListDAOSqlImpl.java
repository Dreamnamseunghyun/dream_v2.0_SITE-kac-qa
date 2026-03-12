package intf.enhance.dymos.erp.mapt.maisserp.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.erp.mapt.maisserp.dao.MaIfPtIssErpListDAO;
import intf.enhance.dymos.erp.mapt.maisserp.dto.MaIfPtIssErpCommonDTO;

/**
 * 자재출고처리내역 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maIfPtIssErpListDAOTarget"
 * @spring.txbn id="maIfPtIssErpListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaIfPtIssErpListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaIfPtIssErpListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtIssErpCommonDTO
     * @return List
     */
    public List findList(MaIfPtIssErpCommonDTO maIfPtIssErpCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append("SELECT ''				AS	seqNo			");
        query.append("		,ERPISSUE_ID 	AS	ERPISSUE_ID		");
        query.append("		,REC_DATE 		AS	REC_DATE		");
        query.append("		,BUKRS 			AS	BUKRS			");
        query.append("		,WERKS 			AS	WERKS			");
        query.append("		,BWART 			AS	BWART			");
        query.append("		,MJAHR 			AS	MJAHR			");
        query.append("		,MBLNR 			AS	MBLNR			");
        query.append("		,ZEILE 			AS	ZEILE			");
        query.append("		,BUDAT 			AS	BUDAT			");
        query.append("		,MATNR 			AS	MATNR			");
        query.append("		,MENGE 			AS	MENGE			");
        query.append("		,VERPR 			AS	VERPR			");
        query.append("		,DMBTR 			AS	DMBTR			");
        query.append("		,MEINS 			AS	MEINS			");
        query.append("		,MAKTX 			AS	MAKTX			");
        query.append("FROM   TXERPISSUE x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maIfPtIssErpCommonDTO));
    	query.append("ORDER  BY x.REC_DATE DESC					");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtIssErpCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaIfPtIssErpCommonDTO maIfPtIssErpCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndDateQuery("rec_date", maIfPtIssErpCommonDTO.getFilterStartRecDate(), maIfPtIssErpCommonDTO.getFilterEndRecDate());
        
        return query.toString();
    }
}