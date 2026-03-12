package intf.dream.android.online.iss.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.dream.android.online.iss.dao.AnOnIssListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnIssListDAOTarget"
 * @spring.txbn id="anOnIssListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnIssListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnOnIssListDAO
{
	public List findIssList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String lang = String.valueOf(map.get("lang"));
    	String startDate = String.valueOf(map.get("startDate"));
    	String endDate = String.valueOf(map.get("endDate"));
    	String deptId = String.valueOf(map.get("deptId"));
    	String wcodeId = String.valueOf(map.get("wcodeId"));
    	String ptEmgIssListId = String.valueOf(map.get("ptEmgIssListId"));
    	String partDesc = String.valueOf(map.get("partDesc"));
    	String empId = String.valueOf(map.get("empId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT a.comp_no														AS COMP_NO			");
    	query.append("		,a.PTEMGISSLIST_ID												AS PTEMGISSLIST_ID	");
    	query.append("		,a.PTEMGISS_STATUS												AS PTEMGISS_STATUS	");
    	query.append("		,a.PTISS_TYPE													AS PTISS_TYPE		");
    	query.append("		,a.PTEMG_TASK_STATUS											AS PTEMG_TASK_STATUS");
    	query.append("		,a.WOPART_ID													AS WOPART_ID		");
    	query.append("		,a.WKOR_ID														AS WKOR_ID			");
    	query.append("		,a.WCODE_ID														AS WCODE_ID			");
        query.append("		,(SELECT x.wname																	");
        query.append("			FROM TAWAREHOUSE x																");
        query.append("			WHERE x.comp_no = a.comp_no														");
        query.append("			AND x.wcode_id = a.wcode_id) 								AS WCODE_DESC		");
    	query.append("		,a.ISSUE_DATE													AS ISSUE_DATE		");
    	query.append("		,a.ISSUE_DEPT													AS ISSUE_DEPT		");
    	query.append("		,a.ISSUE_BY														AS ISSUE_BY			");
    	query.append("		,a.REC_BY														AS REC_BY			");
        query.append("		,(SELECT x.emp_name																	");
        query.append("			FROM TAEMP x																	");
        query.append("			WHERE x.comp_no = a.comp_no														");
        query.append("			AND x.emp_id = a.REC_BY) 									AS REC_DESC			");
    	query.append("		,a.PART_ID														AS PART_ID			");
    	query.append("		,b.PART_NO														AS PART_NO			");
    	query.append("		,b.DESCRIPTION													AS PART_DESC		");
    	query.append("		,b.FULL_DESC													AS FULL_DESC		");
    	query.append("		,a.PART_GRADE													AS PART_GRADE		");
        query.append("		,dbo.SFACODE_TO_DESC(a.PART_GRADE,'PART_GRADE','SYS','','"+lang+"')	AS PART_GRADE_DESC	");
    	query.append("		,b.UOM															AS UOM				");
    	query.append("		,a.ISSUE_QTY													AS ISSUE_QTY		");
        query.append("		,(SELECT x.stock_qty																");
        query.append("			FROM TAPTSTOCK x																");
        query.append("			WHERE x.comp_no = a.comp_no														");
        query.append("			AND x.part_id = a.part_id														");
        query.append("			AND x.wcode_id = a.wcode_id														");
        query.append("			AND x.part_grade = a.part_grade ) 							AS STOCK_QTY		");
    	query.append("		,a.REMARK														AS REMARK			");
    	query.append("FROM TAPTEMGISSLIST a INNER JOIN TAPARTS b												");
    	query.append("ON a.comp_no = b.comp_no																	");
    	query.append("AND a.part_id = b.part_id																	");
    	query.append("WHERE 1=1																					");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.ptemg_task_status", "W");
    	query.getLikeQuery("b.full_desc", partDesc);
    	query.getAndQuery("a.wcode_id", wcodeId);
    	query.getAndQuery("a.ptemgisslist_id", ptEmgIssListId);
    	query.append("  and a.issue_date >= '"+startDate+"'														");
    	query.append("  and a.issue_date <=  '"+endDate+"'														");

    	query.getAndQuery("a.issue_by", empId);
    	
    	query.getDeptLevelQuery("a.issue_dept", deptId, "", compNo);
    	return getJdbcTemplate().queryForList(query.toString());
    } 
	
	
	public int deleteIss(Map map) throws Exception
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("DELETE FROM TAPTEMGISSLIST				");
        query.append("WHERE comp_no 		  = ?				");
        query.append("AND ptemgisslist_id     = ?				");
        query.append("AND ptemg_task_status   = ?				");
        
        objects = new Object[] {
        		convertString(map.get("compNo"))
        		,convertString(map.get("ptEmgIssListId"))
        		,"W"
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	
	public int insertIss(Map map) throws Exception
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("INSERT INTO TAPTEMGISSLIST (                                      ");
        query.append("       COMP_NO, PTEMGISSLIST_ID, PTEMGISS_STATUS, PTISS_TYPE      ");
        query.append("       ,PTEMG_TASK_STATUS, ISSUE_DATE, ISSUE_DEPT, ISSUE_BY       ");
        query.append("       ,REC_BY, PART_ID, PART_GRADE, ISSUE_QTY                    ");
        query.append("       ,REMARK, WCODE_ID                                          ");
        query.append("       )                                                          ");
        query.append("VALUES(                                                           ");
        query.append("      ?,?,?,?,                                                    ");
        query.append("      ?,?,?,?,                                                    ");
        query.append("      ?,?,?,?,                                                    ");
        query.append("      ?,?                                                         ");
        query.append("      )                                                           ");
        
        objects = new Object[] {
        		convertString(map.get("compNo"))
        		,convertString(map.get("ptEmgIssListId"))
        		,"W"
        		,"WOISS"
        		,"W"
        		,convertString(map.get("issDate"))
        		,convertString(map.get("deptId"))
        		,convertString(map.get("empId"))
        		,convertString(map.get("recBy"))
        		,convertString(map.get("partId"))
        		,convertString(map.get("partGrade"))
        		,convertString(map.get("issueQty"))
        		,convertString(map.get("remark"))
        		,convertString(map.get("wcodeId"))
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	public int insertIssLog(Map map) {
		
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
	            ,convertString(map.get("deptId"))
	            ,convertString(map.get("empId"))
	            ,convertString(map.get("recBy"))
	            ,convertString(map.get("compNo"))
	            ,convertString(map.get("partId"))
	            ,convertString(map.get("partGrade"))
	            ,convertString(map.get("issueQty"))
	            ,convertString(map.get("remark"))
        		,convertString(map.get("ptEmgIssListId"))
	            ,convertString(map.get("userNo"))
	    };
	
	    return getJdbcTemplate().update(query.toString(), getObject(objects));

	}
	public int updateIss(Map map) throws Exception
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAPTEMGISSLIST SET                   ");
        query.append("       PART_ID            = ?               ");
        query.append("       ,PART_GRADE        = ?               ");
        query.append("       ,REC_BY            = ?               ");
        query.append("       ,ISSUE_QTY         = ?               ");
        query.append("       ,REMARK            = ?               ");
        query.append("WHERE COMP_NO             = ?               ");
        query.append("  AND PTEMGISSLIST_ID     = ?               ");
        
        objects = new Object[] {
        		convertString(map.get("partId"))
        		,convertString(map.get("partGrade"))
        		,convertString(map.get("recBy"))
        		,convertString(map.get("issueQty"))
        		,convertString(map.get("remark"))
        		,convertString(map.get("compNo"))
        		,convertString(map.get("ptEmgIssListId"))
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	
}