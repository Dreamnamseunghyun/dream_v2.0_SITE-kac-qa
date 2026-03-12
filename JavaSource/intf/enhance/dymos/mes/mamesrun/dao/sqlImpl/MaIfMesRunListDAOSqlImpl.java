package intf.enhance.dymos.mes.mamesrun.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.mes.mamesrun.dao.MaIfMesRunListDAO;
import intf.enhance.dymos.mes.mamesrun.dto.MaIfMesRunCommonDTO;

/**
 * MES가동시간 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maIfMesRunListDAOTarget"
 * @spring.txbn id="maIfMesRunListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaIfMesRunListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaIfMesRunListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfMesRunCommonDTO
     * @return List
     */
    public List findList(MaIfMesRunCommonDTO maIfMesRunCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append("SELECT ''				AS	seqNo			");
        query.append("		,MANDT 			AS	MANDT			");
        query.append("		,SITECD 		AS	SITECD			");
        query.append("		,SITENM 		AS	SITENM			");
        query.append("		,PLANTCD 		AS	PLANTCD			");
        query.append("		,PLANTNM 		AS	PLANTNM			");
        query.append("		,WCCD 			AS	WCCD			");
        query.append("		,WCNM 			AS	WCNM			");
        query.append("		,JUYACD 		AS	JUYACD			");
        query.append("		,JUYANM 		AS	JUYANM			");
        query.append("		,WORKDT 		AS	WORKDT			");
        query.append("		,TOTALTIME 		AS	TOTALTIME		");
        query.append("		,WORKTIME 		AS	WORKTIME		");
        query.append("		,EAI_FLAG 		AS	EAI_FLAG		");
        query.append("		,EAI_DATE 		AS	EAI_DATE		");
        query.append("		,EAI_TIME 		AS	EAI_TIME		");
        query.append("		,EAI_MSG 		AS	EAI_MSG			");
        query.append("FROM   TXLNWRKTIME x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maIfMesRunCommonDTO));
    	query.append("ORDER  BY x.EAI_DATE						");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfMesRunCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaIfMesRunCommonDTO maIfMesRunCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndDateQuery("eai_date", maIfMesRunCommonDTO.getFilterStartEaiDate(), maIfMesRunCommonDTO.getFilterEndEaiDate());
        
        return query.toString();
    }
}