package intf.enhance.dymos.mes.mamesstop.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.mes.mamesstop.dao.MaIfMesStopListDAO;
import intf.enhance.dymos.mes.mamesstop.dto.MaIfMesStopCommonDTO;

/**
 * MES정지시간 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maIfMesStopListDAOTarget"
 * @spring.txbn id="maIfMesStopListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaIfMesStopListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaIfMesStopListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfMesStopCommonDTO
     * @return List
     */
    public List findList(MaIfMesStopCommonDTO maIfMesStopCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append("SELECT ''				AS	seqNo			");
        query.append("		,MANDT 			AS	MANDT			");
        query.append("		,SITECD 		AS	SITECD			");
        query.append("		,PLANTCD 		AS	PLANTCD			");
        query.append("		,WCCD 			AS	WCCD			");
        query.append("		,JUYACD 		AS	JUYACD			");
        query.append("		,WORKDT 		AS	WORKDT			");
        query.append("		,WORKGPNM 		AS	WORKGPNM		");
        query.append("		,TYPENM 		AS	TYPENM			");
        query.append("		,WORKSAYU 		AS	WORKSAYU		");
        query.append("		,STDTIME 		AS	STDTIME			");
        query.append("		,ENDTIME 		AS	ENDTIME			");
        query.append("		,TOTALTIME 		AS	TOTALTIME		");
        query.append("		,NOPLANTEXT 	AS	NOPLANTEXT		");
        query.append("		,EAI_FLAG 		AS	EAI_FLAG		");
        query.append("		,EAI_DATE 		AS	EAI_DATE		");
        query.append("		,EAI_TIME 		AS	EAI_TIME		");
        query.append("		,EAI_MSG 		AS	EAI_MSG			");
        query.append("FROM   TXLNNTWRKTIME x					");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maIfMesStopCommonDTO));
    	query.append("ORDER  BY x.EAI_DATE						");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfMesStopCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaIfMesStopCommonDTO maIfMesStopCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndDateQuery("eai_date", maIfMesStopCommonDTO.getFilterStartEaiDate(), maIfMesStopCommonDTO.getFilterEndEaiDate());
        
        return query.toString();
    }
}