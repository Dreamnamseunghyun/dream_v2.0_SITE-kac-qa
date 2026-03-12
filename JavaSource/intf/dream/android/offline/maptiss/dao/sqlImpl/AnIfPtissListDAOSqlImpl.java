package intf.dream.android.offline.maptiss.dao.sqlImpl;

import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.dream.android.offline.maptiss.dao.AnIfPtissListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anIfPtissListDAOTarget"
 * @spring.txbn id="anIfPtissListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnIfPtissListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnIfPtissListDAO
{
    public int savePtiss(Map map, String ptEmgIssListId) {
		
		QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("INSERT INTO TAPTEMGISSLIST ( 												");
    	query.append("		COMP_NO, 			PTEMGISSLIST_ID,PTEMGISS_STATUS, PTISS_TYPE,	");
    	query.append("		PTEMG_TASK_STATUS, 	ISSUE_DATE, 	ISSUE_DEPT, 	 ISSUE_BY,		");
    	query.append("		REC_BY, 			PART_ID, 		PART_GRADE, 	 ISSUE_QTY,		");
    	query.append("		REMARK,				WCODE_ID)										");
    	query.append("VALUES (  ?,?,?,?,														");
    	query.append("			?,?,?,?,														");
    	query.append("			?,?,?,?,														");
    	query.append("			?,? )															");
    	
    	Object[] objects = new Object[] {
    			convertString(map.get("compNo")),
    			ptEmgIssListId,
    			convertString(map.get("ptEmgIssStatus")),
    			convertString(map.get("ptIssType")),
    			convertString(map.get("ptEmgTaskStatus")),
    			convertString(map.get("issDate")),
    			convertString(map.get("issDept")),
    			convertString(map.get("issBy")),
    			convertString(map.get("recBy")),
    			convertString(map.get("partId")),
    			convertString(map.get("partGrade")),
    			convertString(map.get("issQty")),
    			convertString(map.get("remark")),
    			convertString(map.get("wcodeId"))
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));

	}
	public int savePtissLog(Map map, String ptEmgIssListId) {
			
		QuerySqlBuffer query = new QuerySqlBuffer();
	    Object[] objects = null;
	
	    query.append("insert into TXPTEMGISSLIST(                ");
	    query.append("     COMP_NO                               ");
	    query.append("    ,PTEMGISSLIST_NO                       ");
	    query.append("    ,WCODE                                 ");
	    query.append("    ,ISSUE_DATE                            ");
	    query.append("    ,ISSUE_DEPT                            ");
	    query.append("    ,ISSUE_BY                              ");
	    query.append("    ,REC_BY                                ");
	    query.append("    ,PART_NO                               ");
	    query.append("    ,PART_GRADE                            ");
	    query.append("    ,ISSUE_QTY                             ");
	    query.append("    ,REMARK                                ");
	    query.append("    ,ptemgisslist_id                       ");
	    query.append("    ,user_no                               ");
	    query.append(") values(                                  ");
	    query.append("    ?                                      ");
	    query.append("    ,?                                     ");
	    query.append("    ,?                                     ");
	    query.append("    ,?                                     ");
	    query.append("    ,?                                     ");
	    query.append("    ,?                                     ");
	    query.append("    ,?                                     ");
        query.append("    ,(SELECT part_no FROM TAPARTS WHERE comp_no = ? AND part_id = ?) ");
	    query.append("    ,?                                     ");
	    query.append("    ,?                                     ");
	    query.append("    ,?                                     ");
	    query.append("    ,?                                     ");
	    query.append("    ,?                                     ");
	    query.append(")                                          ");
	
	
	    objects = new Object[] {
	             convertString(map.get("compNo"))
	            ,System.currentTimeMillis()+""
	            ,convertString(map.get("wcodeId"))
	            ,convertString(map.get("issDate"))
	            ,convertString(map.get("issDept"))
	            ,convertString(map.get("issBy"))
	            ,convertString(map.get("recBy"))
	            ,convertString(map.get("compNo"))
	            ,convertString(map.get("partId"))
	            ,convertString(map.get("partGrade"))
	            ,convertString(map.get("issQty"))
	            ,convertString(map.get("remark"))
	            ,ptEmgIssListId
	            ,convertString(map.get("userNo"))
	    };
	
	    return getJdbcTemplate().update(query.toString(), getObject(objects));

	}
}