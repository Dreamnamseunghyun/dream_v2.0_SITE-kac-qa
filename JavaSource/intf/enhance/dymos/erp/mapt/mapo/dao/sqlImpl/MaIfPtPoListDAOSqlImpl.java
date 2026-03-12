package intf.enhance.dymos.erp.mapt.mapo.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.erp.mapt.mapo.dao.MaIfPtPoListDAO;
import intf.enhance.dymos.erp.mapt.mapo.dto.MaIfPtPoCommonDTO;

/**
 * 구매청구 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maIfPtPoListDAOTarget"
 * @spring.txbn id="maIfPtPoListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaIfPtPoListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaIfPtPoListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtPoCommonDTO
     * @return List
     */
    public List findList(MaIfPtPoCommonDTO maIfPtPoCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append("SELECT ''				AS	seqNo			");
        query.append("		,BUKRS 			AS	BUKRS			");
        query.append("		,WERKS 			AS	WERKS			");
        query.append("		,TPRNO 			AS	TPRNO			");
        query.append("		,PRSEQ 			AS	PRSEQ			");
        query.append("		,REQUDT 		AS	REQUDT			");
        query.append("		,MATNR 			AS	MATNR			");
        query.append("		,MAKTX 			AS	MAKTX			");
        query.append("		,GROES 			AS	GROES			");
        query.append("		,PREIS 			AS	PREIS			");
        query.append("		,MENGE 			AS	MENGE			");
        query.append("		,NETWR 			AS	NETWR			");
        query.append("		,WAERS 			AS	WAERS			");
        query.append("		,IFYN 			AS	IFYN			");
        query.append("		,EMPCD 			AS	EMPCD			");
        query.append("		,EMPNM 			AS	EMPNM			");
        query.append("		,RTNFG 			AS	RTNFG			");
        query.append("		,RSTAT 			AS	RSTAT			");
        query.append("		,PO_NO 			AS	PO_NO			");
        query.append("		,VEN_CODE 		AS	VEN_CODE		");
        query.append("		,VTEXT 			AS	VTEXT			");
        query.append("		,PTNFG 			AS	PTNFG			");
        query.append("		,PSDATE 		AS	PSDATE			");
        query.append("		,UNIT 			AS	UNIT			");
        query.append("		,CPRICE 		AS	CPRICE			");
        query.append("		,CITME_QTY 		AS	CITME_QTY		");
        query.append("		,CITEM_AMT 		AS	CITEM_AMT		");
        query.append("		,GRDAT 			AS	GRDAT			");
        query.append("		,MBLNR 			AS	MBLNR			");
        query.append("		,MEINS 			AS	MEINS			");
        query.append("		,CUR 			AS	CUR				");
        query.append("		,IFRESULT 		AS	IFRESULT		");
        query.append("		,IFDATE 		AS	IFDATE			");
        query.append("		,RECEIVED_DATE 	AS	RECEIVED_DATE	");
        query.append("FROM   TXERPPRPOLIST x					");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maIfPtPoCommonDTO));
    	query.append("ORDER  BY x.PRSEQ							");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtPoCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaIfPtPoCommonDTO maIfPtPoCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndDateQuery("to_char(to_date(received_date,'yyyy-mm-dd hh24:mi:ss'),'yyyymmdd')", maIfPtPoCommonDTO.getFilterStartReceviedDate(), maIfPtPoCommonDTO.getFilterEndReceviedDate());
        
        return query.toString();
    }
}