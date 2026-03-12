package intf.enhance.dymos.pda.maissemg.dao.sqlImpl;

import intf.enhance.dymos.pda.maissemg.dao.IfPtIssEmgListDAO;

import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;

/**
 * 작업결과 - 목록 dao
 * @author  kim21017
 * @version $Id: IfPtIssEmgListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="ifPtIssEmgListDAOTarget"
 * @spring.txbn id="ifPtIssEmgListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfPtIssEmgListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfPtIssEmgListDAO
{
    
    /**
     * Work Order 입력
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     *
     * @param map
     * @param wkorId
     * @return
     */
    public int insertPtEmgIssList(Map map, String ptEmgIssListId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("insert into TAPTEMGISSLIST(                                                  ");
        query.append("    comp_no, ptemgisslist_id, ptemgiss_status, ptiss_type, ptemg_task_status ");
        query.append("    ,wcode_id                                                                ");
        query.append("    ,issue_date                                                              ");
        query.append("    ,issue_by                                                                ");
        query.append("    ,issue_dept                                                              ");
        query.append("    ,rec_by                                                                  ");
        query.append("    ,part_id                                                                 ");
        query.append("    ,part_grade                                                              ");
        query.append("    ,issue_qty                                                               ");
        query.append("    ,remark                                                                  ");
        query.append(")values(                                                                     ");
        query.append("   ?,?,?,?,?                                                                 ");
        query.append("   ,(select wcode_id from tawarehouse where comp_no = ? and wcode = ?)       ");
        query.append("   ,?                                                                        ");
        query.append("   ,(select emp_id from taemp where comp_no = ? and emp_no = ?)              ");
        query.append("   ,(select dept_id from taemp where comp_no = ? and emp_no = ?)             ");
        query.append("   ,(select emp_id from taemp where comp_no = ? and emp_no = ?)              ");
        query.append("   ,(select part_id from taparts where comp_no = ? and part_no = ?)          ");
        query.append("   ,?                                                                        ");
        query.append("   ,?                                                                        ");
        query.append("   ,?                                                                        ");
        query.append(")                                                                            ");


        Object[] objects = new Object[] {
                 convertString(map.get("compNo"))
                ,ptEmgIssListId
                ,"C"                                     //W:미출고, C:출고완료.
                ,"WOISS"                                 //WOISS:작업출고, COST:일반출고, 
                ,"W"                                     //W:연결대기,C:연결완료
                ,convertString(map.get("compNo"))
                ,convertString(map.get("wCode"))         //wcode
                ,convertString(map.get("issueDate"))     //issueDate
                ,convertString(map.get("compNo"))
                ,convertString(map.get("issueBy"))       //issueBy
                ,convertString(map.get("compNo"))
                ,convertString(map.get("issueBy"))       //issueDept
                ,convertString(map.get("compNo"))
                ,convertString(map.get("recBy"))         //recBy
                ,convertString(map.get("compNo"))
                ,convertString(map.get("partNo"))        //partNo
                ,convertString(map.get("partGrade"))     //partGrade
                ,convertString(map.get("issueQty"))      //issueQty
                ,convertString(map.get("remark"))        //remark
                
        };

        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    
    /**
     * Work Order LOG
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     *
     * @param map
     * @param wkorId
     * @return
     */
    public int insertTxPtEmgIssList(Map map, String ptEmgIssListId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;

        query.append("insert into TXPTEMGISSLIST(                     ");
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
        query.append("    ,?+to_char(systimestamp, '-FF6')      ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append(")                                          ");


        objects = new Object[] {
                 convertString(map.get("compNo"))
                ,convertString(map.get("ptEmgIssListNo"))
                ,convertString(map.get("wCode"))
                ,convertString(map.get("issueDate"))
                ,convertString(map.get("issueDept"))
                ,convertString(map.get("issueBy"))
                ,convertString(map.get("recBy"))
                ,convertString(map.get("partNo"))
                ,convertString(map.get("partGrade"))
                ,convertString(map.get("issueQty"))
                ,convertString(map.get("remark"))
                ,ptEmgIssListId
                ,convertString(map.get("userNo"))        //remark
        };

        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    
    public String convertString(Object obj)
    {
        String result = String.valueOf(obj);
        if(result == "null") result = "";

        return result;
    }

    

    


}