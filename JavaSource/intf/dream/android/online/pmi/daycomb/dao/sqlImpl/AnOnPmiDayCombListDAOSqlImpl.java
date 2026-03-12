package intf.dream.android.online.pmi.daycomb.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.DateUtil;
import common.util.QuerySqlBuffer;
import intf.dream.android.online.pmi.daycomb.dao.AnOnPmiDayCombListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnPmiDayCombListDAOTarget"
 * @spring.txbn id="anOnPmiDayCombListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnPmiDayCombListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnOnPmiDayCombListDAO
{
	public List findPmiDayCombList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String lang = String.valueOf(map.get("lang"));
    	String startDate = String.valueOf(map.get("startDate"));
    	String endDate = String.valueOf(map.get("endDate"));
    	String deptId = String.valueOf(map.get("deptId"));
    	String wkctrId = String.valueOf(map.get("wkctrId"));
    	String eqctgType = String.valueOf(map.get("eqctgType"));
    	String eqlocId = String.valueOf(map.get("eqlocId"));
    	String pmId = String.valueOf(map.get("pmId"));
    	String pminsdlistId = String.valueOf(map.get("pminsdlistId"));
    	String equipDesc = String.valueOf(map.get("equipDesc"));
    	String empId = String.valueOf(map.get("empId"));
    	
    	StringBuffer sbWorkNumber = new StringBuffer();
    	
    	if("Y".equals(String.valueOf(map.get("workNumber1")))){
    		sbWorkNumber.append("1");
    	}
    	if("Y".equals(String.valueOf(map.get("workNumber2")))){
    		if("".equals(sbWorkNumber.toString())) sbWorkNumber.append("2");
    		else sbWorkNumber.append(",2");
    	}
    	if("Y".equals(String.valueOf(map.get("workNumber3")))){
    		if("".equals(sbWorkNumber.toString())) sbWorkNumber.append("3");
    		else sbWorkNumber.append(",3");
    	}
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT        ");
        query.append("c.comp_no                                     AS COMPNO                        ");
        query.append("        ,b.pminsdlist_id                             AS PMINSDLISTID                    ");
        query.append("        ,b.pminsdpoint_id                             AS PMINSDPOINTID                ");
        query.append("        ,c.pm_point_id                                AS PMPOINTID                    ");
        query.append("        ,b.pm_point_rslt_status                     AS PMPOINTRSLTSTATUS        ");
        query.append("        ,SFACODE_TO_DESC(b.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','ko')    AS PMPOINTRSLTSTATUSDESC        ");
        query.append("        ,b.result_value                             AS RESULTVALUE                    ");
        query.append("        ,c.step_num                                    AS STEPNUM                        ");
        query.append("        ,c.check_point                                 AS CHECK_POINT                    ");
        query.append("        ,c.check_method                             AS CHECKMETHOD            ");
        query.append("        ,' [적정값 : ' || c.fit_basis    || ']'            AS FITBASIS           ");
        query.append("        ,c.check_type        ");
        query.append("  ,' [이전점검값 : ' ||                                                            ");
        query.append("       CASE c.check_type                                                          ");
        query.append("            WHEN 'SEN' THEN                                                       ");
        query.append("                (SELECT                                                              ");
        query.append("                      MAX(b.close_date) KEEP(DENSE_RANK FIRST ORDER BY A.pminsdpoint_id DESC)            ");
        query.append("                       || ' ' ||                                                 ");
        query.append("                      SFACODE_TO_DESC(MAX(A.pm_point_rslt_status) KEEP(DENSE_RANK FIRST ORDER BY A.pminsdpoint_id DESC),'PM_POINT_RSLT_STATUS','SYS','','ko')          ");
        query.append("                       || ' ' ||                                                 ");
        query.append("                      max(c.emp_name) KEEP(dense_rank first ORDER BY A.pminsdpoint_id desc)          ");
        query.append("                  FROM   TAPMINSDPOINT A, TAPMINSDLIST b, TAEMP c                    ");
        query.append("                  WHERE  1=1                                                         ");
        query.append("                  AND    A.pminsdlist_id = b.pminsdlist_id                            ");
        query.append("                 AND    b.emp_id = c.emp_id                                         ");
        query.append("                  AND    b.pmsched_status = 'C'                                      ");
        query.append("                  AND    A.pm_point_id = b.pm_point_id                                 ");
        query.append("                 )                                                                     ");
        query.append("            WHEN 'VAL' THEN                                                         ");
        query.append("                (SELECT                                                              ");
        query.append("                      MAX(b.close_date) KEEP(DENSE_RANK FIRST ORDER BY A.pminsdpoint_id DESC)            ");
        query.append("                       || ' ' ||                                                     ");
        query.append("                      TO_CHAR(MAX(A.result_value) KEEP(DENSE_RANK FIRST ORDER BY A.pminsdpoint_id DESC))         ");
        query.append("                       || ' ' ||                                                     ");
        query.append("                      max(c.emp_name) KEEP(dense_rank first ORDER BY A.pminsdpoint_id desc)          ");
        query.append("                  FROM   TAPMINSDPOINT A, TAPMINSDLIST b, TAEMP c                    ");
        query.append("                  WHERE     1=1                                                         ");
        query.append("                  AND    A.pminsdlist_id = b.pminsdlist_id                            ");
        query.append("                 AND    b.emp_id = c.emp_id                                         ");
        query.append("                 AND    b.pmsched_status = 'C'                                      ");
        query.append("                  AND    A.pm_point_id = b.pm_point_id                                 ");
        query.append("                 )                                                                      ");
        query.append("       END || ']'                                 AS LASTCHECKVAL            ");
        query.append("        ,c.check_type                                  AS CHECKTYPE                    ");
        query.append("        ,c.check_min                                 AS CHECKMIN                        ");
        query.append("        ,c.check_basis_val                             AS CHECKBASISVAL                ");
        query.append("        ,c.check_max                                 AS CHECKMAX                        ");
        query.append("        ,c.uom                                         AS UOM                            ");
        query.append("        ,DECODE(b.pminsdpoint_id,NULL,'P','C')        AS STATUS                        ");
        query.append("        ,SFACODE_TO_DESC(DECODE(b.pminsdpoint_id,NULL,'P','C'),'WO_STATUS','SYS','','ko')    AS STATUSDESC            ");
        query.append("        ,b.remark                                     AS REMARK                        ");
        query.append("		  ,f.pm_id                                        AS PMID                    ");
        query.append("        ,(SELECT count(1)                                                                                                    ");
        query.append("                FROM TADOCDATA aa INNER JOIN TADOCUMENT bb                                                                    ");
        query.append("                ON aa.comp_no = bb.comp_no                                                                                    ");
        query.append("                AND aa.doc_id = bb.doc_id                ");
        query.append("                INNER JOIN taobjdoc cc ON cc.object_type =  'PM_DAY_POINT'                                                                            ");
        query.append("                WHERE 1=1                                                                                                    ");
        query.append("                AND aa.file_ext IN ((SELECT TRIM(REGEXP_SUBSTR(value$, '[^,]+', 1, LEVEL))                                    ");
        query.append("                        FROM (SELECT value$ FROM TACONFIG WHERE comp_no = '100' AND NAME='IMG_FILE_TYPE')                    ");
        query.append("                        CONNECT BY  INSTR(value$, ',', 1, LEVEL - 1) > 0))                                                    ");
        query.getStringEqualQuery("aa.comp_no", compNo);
        query.append("                AND aa.doc_id = cc.doc_id          ");
        query.append("              AND object_id = b.pminsdpoint_id              ");
        query.append("                 )AS PHOTOCNT                        ");
        query.append(" FROM TAPMINSDLIST a INNER JOIN TAPMINSDPOINT b        ");
        query.append("ON a.comp_no = b.comp_no        ");
        query.append("AND a.pminsdlist_id = b.pminsdlist_id        ");
        query.append("INNER JOIN TAPMPOINT c        ");
        query.append("ON b.comp_no = c.comp_no        ");
        query.append("AND b.pm_point_id = c.pm_point_id        ");
        query.append("LEFT OUTER JOIN TAPMLST f        ");
        query.append("ON a.comp_no = f.comp_no        ");
        query.append("AND a.pm_id = f.pm_id               ");
        query.append("WHERE 1=1                                                                            ");
        query.getStringEqualQuery("a.comp_no", compNo);
    	if("Y".equals(String.valueOf(map.get("workNumber0")))){
    		query.append("AND NVL(f.work_number,'1')='1' ");
    	}else{
    		if(!"".equals(sbWorkNumber.toString())){
    			query.append("AND NVL(f.work_number,'1') <> '1' ");
        		query.append("AND a.work_number IN ("+sbWorkNumber.toString()+") ");
        	}
    	}
        query.append("  and a.wkor_date >=  '"+startDate+"'																										");
    	query.append("  and a.wkor_date <=  '"+endDate+"'																										");
    	if (!"".equals(eqlocId) && !"null".equals(eqlocId) && eqlocId != null)
        {
	        query.append("  AND b.pm_id IN (SELECT A.pm_id                   ");
	        query.append("                  FROM  (SELECT * FROM TAPMEQUIP WHERE 1=1 AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE NVL(work_kind, '9999') != 'FUNCINS')) A	");
	        query.append("                        ,TAEQUIPMENT b            ");
	        query.append("                  WHERE 1=1                       ");
	        query.append("                  AND   A.comp_no = b.comp_no     ");
	        query.append("                  AND   A.equip_id = b.equip_id   ");
	        
	        if (!"".equals(eqctgType) && !"null".equals(eqctgType) && eqctgType != null)
	        {
	        	query.getStringEqualQuery("b.eqctg_type", eqctgType);
	        }
        
	        query.append("              AND   b.eqloc_id IN (SELECT eqloc_id 										");
	        query.append("                                   FROM 	TAEQLOC 										");
	        query.append("                                   WHERE 	1=1	 											");
	        query.append("                                   AND	comp_no = '"+compNo+"' 							");
	        query.append("                                   START WITH eqloc_id= '"+eqlocId+"' 					");
	        query.append("                                   CONNECT BY PRIOR eqloc_id = p_eqloc_id 				");
	        query.append("                                  ) 														");
	        query.append("              UNION ALL 																	");
	        query.append("              SELECT A.pm_id 																");
	        query.append("              FROM   (SELECT * FROM TAPMEQUIP WHERE 1=1 AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE work_kind = 'FUNCINS')) A ");
	        query.append("                     ,TAEQUIPMENT b 														");
	        query.append("              WHERE  A.comp_no = b.comp_no 												");
	        query.append("              AND    A.equip_id = b.equip_id 												");
	        query.append("              AND    b.eqctg_id IN (SELECT eqctg_id  										");
	        query.append("                                    FROM 	 TAEQCTG 										");
	        query.append("                                    WHERE  1=1 											");
	        query.append("                                    START WITH eqctg_id IN (SELECT eqctg_id 				");
	        query.append("                                                            FROM   TAPMIFUNCUSER  		");
	        query.append("                                                            WHERE  1=1 					");
	        query.append("                                                            AND 	 comp_no = '"+compNo+"'	");
	        query.append("                                                            AND 	 emp_id = '"+empId+"' 	");
	        query.append("                                                           ) 								");
	        query.append("                                    CONNECT BY PRIOR eqctg_id = p_eqctg_id 				");
	        query.append("                                   )                                                   	");
	        query.append("             ) 																			");
        }
	        query.append("  ORDER BY c.step_num        ");
        return getJdbcTemplate().queryForList(query.toString());
    } 
	
	public List findPreviousPointList(Map map) throws Exception
	{
		String compNo = String.valueOf(map.get("compNo"));
		String lang = String.valueOf(map.get("lang"));
		String pmInsdPointId = String.valueOf(map.get("pmInsdPointId"));
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT        ");
		query.append(" ' [이전점검값 : ' ||                                                            ");
		query.append("       CASE c.check_type                                                          ");
		query.append("            WHEN 'SEN' THEN                                                       ");
		query.append("                (SELECT                                                              ");
		query.append("                      MAX(b.close_date) KEEP(DENSE_RANK FIRST ORDER BY A.pminsdpoint_id DESC)            ");
		query.append("                       || ' ' ||                                                 ");
		query.append("                      SFACODE_TO_DESC(MAX(A.pm_point_rslt_status) KEEP(DENSE_RANK FIRST ORDER BY A.pminsdpoint_id DESC),'PM_POINT_RSLT_STATUS','SYS','','ko')          ");
		query.append("                       || ' ' ||                                                 ");
		query.append("                      max(c.emp_name) KEEP(dense_rank first ORDER BY A.pminsdpoint_id desc)          ");
		query.append("                  FROM   TAPMINSDPOINT A, TAPMINSDLIST b, TAEMP c                    ");
		query.append("                  WHERE  1=1                                                         ");
		query.append("                  AND    A.pminsdlist_id = b.pminsdlist_id                            ");
		query.append("                 AND    b.emp_id = c.emp_id                                         ");
		query.append("                  AND    b.pmsched_status = 'C'                                      ");
		query.append("                  AND    A.pm_point_id = b.pm_point_id                                 ");
		query.append("                 )                                                                     ");
		query.append("            WHEN 'VAL' THEN                                                         ");
		query.append("                (SELECT                                                              ");
		query.append("                      MAX(b.close_date) KEEP(DENSE_RANK FIRST ORDER BY A.pminsdpoint_id DESC)            ");
		query.append("                       || ' ' ||                                                     ");
		query.append("                      TO_CHAR(MAX(A.result_value) KEEP(DENSE_RANK FIRST ORDER BY A.pminsdpoint_id DESC))         ");
		query.append("                       || ' ' ||                                                     ");
		query.append("                      max(c.emp_name) KEEP(dense_rank first ORDER BY A.pminsdpoint_id desc)          ");
		query.append("                  FROM   TAPMINSDPOINT A, TAPMINSDLIST b, TAEMP c                    ");
		query.append("                  WHERE     1=1                                                         ");
		query.append("                  AND    A.pminsdlist_id = b.pminsdlist_id                            ");
		query.append("                 AND    b.emp_id = c.emp_id                                         ");
		query.append("                 AND    b.pmsched_status = 'C'                                      ");
		query.append("                  AND    A.pm_point_id = b.pm_point_id                                 ");
		query.append("                 )                                                                      ");
		query.append("       END || ']'                                 AS VALUES            ");
		query.append(" FROM TAPMINSDLIST a INNER JOIN TAPMINSDPOINT b        ");
		query.append("ON a.comp_no = b.comp_no        ");
		query.append("AND a.pminsdlist_id = b.pminsdlist_id        ");
		query.append("INNER JOIN TAPMPOINT c        ");
		query.append("ON b.comp_no = c.comp_no        ");
		query.append("AND b.pm_point_id = c.pm_point_id        ");
		query.append("LEFT OUTER JOIN TAPMLST f        ");
		query.append("ON a.comp_no = f.comp_no        ");
		query.append("AND a.pm_id = f.pm_id               ");
		query.append("WHERE 1=1                                                                            ");
		query.getStringEqualQuery("a.comp_no", compNo);
		query.append("AND b.pminsdpoint_id = '"+pmInsdPointId+"'                                                                            ");
		
		return getJdbcTemplate().queryForList(query.toString());
	} 
	public List findRotationCount(Map map) throws Exception
	{
		String compNo = String.valueOf(map.get("compNo"));
		String lang = String.valueOf(map.get("lang"));
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT  '5' as firstCompCnt      ");
		query.append("       ,'30' as firstTotalCnt    ");
		query.append("       ,'7' as secondCompCnt     ");
		query.append("       ,'20' as secondTotalCnt   ");
		query.append("       ,'13' as thirdCompCnt     ");
		query.append("       ,'20' as thirdTotalCnt    ");
		query.append("       ,'5' as etcCompCnt        ");
		query.append("       ,'5' as etcTotalCnt       ");
		
		return getJdbcTemplate().queryForList(query.toString());
	} 
	public List findPointList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String lang = String.valueOf(map.get("lang"));
    	String startDate = String.valueOf(map.get("startDate"));
    	String endDate = String.valueOf(map.get("endDate"));
    	String deptId = String.valueOf(map.get("deptId"));
    	String wkctrId = String.valueOf(map.get("wkctrId"));
    	String eqctgType = String.valueOf(map.get("eqctgType"));
    	String eqlocId = String.valueOf(map.get("eqlocId"));
		String pminsdlistId = String.valueOf(map.get("pminsdlistId"));
		String pmId = String.valueOf(map.get("pmId"));
    	String equipDesc = String.valueOf(map.get("equipDesc"));
    	String empId = String.valueOf(map.get("empId"));
    	String closeDate = String.valueOf(map.get("closeDate"));
		
		StringBuffer sbWorkNumber = new StringBuffer();
    	
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT 																	");
        query.append("		x.comp_no 									AS COMPNO				");
        query.append("		,y.pminsdlist_id 							AS PMINSDLISTID			");
        query.append("		,y.pminsdpoint_id 							AS PMINSDPOINTID		");
        query.append("		,x.pm_point_id								AS PMPOINTID			");
        query.append("		,y.pm_point_rslt_status 					AS PMPOINTRSLTSTATUS	");
        query.append("		,SFACODE_TO_DESC(y.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','"+lang+"')	AS PMPOINTRSLTSTATUSDESC	");
        query.append("		,y.result_value 							AS RESULTVALUE			");
        query.append("		,x.step_num									AS STEPNUM				");
        query.append("		,x.check_point 								AS CHECK_POINT			");
        query.append("		,x.check_method 							AS CHECKMETHOD			");
        query.append("		,' [적정값 : ' || x.fit_basis	|| ']'			AS FITBASIS				");
        query.append("       ,' [이전점검값 : ' ||													");
        query.append("       CASE x.check_type  												");
        query.append("            WHEN 'SEN' THEN   											");
        query.append("            	(SELECT  													");
        query.append("              	    MAX(b.close_date) KEEP(DENSE_RANK FIRST ORDER BY A.pminsdpoint_id DESC)	");
        query.append("       				|| ' ' || 										");
        query.append("              	    SFACODE_TO_DESC(MAX(A.pm_point_rslt_status) KEEP(DENSE_RANK FIRST ORDER BY A.pminsdpoint_id DESC),'PM_POINT_RSLT_STATUS','SYS','','ko')  ");
        query.append("       				|| ' ' || 										");
        query.append("              	    max(c.emp_name) KEEP(dense_rank first ORDER BY A.pminsdpoint_id desc)  ");
        query.append("             	 FROM   TAPMINSDPOINT A, TAPMINSDLIST b, TAEMP c			");
        query.append("             	 WHERE  1=1 												");
        query.append("             	 AND    A.pminsdlist_id = b.pminsdlist_id					");
        query.append("				 AND    b.emp_id = c.emp_id 								");
        query.append("             	 AND    b.pmsched_status = 'C'  							");
        query.append("             	 AND    A.pm_point_id = y.pm_point_id 						");
        query.append("             	) 															");
        query.append("            WHEN 'VAL' THEN 												");
        query.append("            	(SELECT  													");
        query.append("              	    MAX(b.close_date) KEEP(DENSE_RANK FIRST ORDER BY A.pminsdpoint_id DESC)	");
        query.append("       				|| ' ' || 											");
        query.append("                      TO_CHAR(MAX(A.result_value) KEEP(DENSE_RANK FIRST ORDER BY A.pminsdpoint_id DESC)) ");
        query.append("       				|| ' ' || 											");
        query.append("              	    max(c.emp_name) KEEP(dense_rank first ORDER BY A.pminsdpoint_id desc)  ");
        query.append("             	 FROM   TAPMINSDPOINT A, TAPMINSDLIST b, TAEMP c			");
        query.append("             	 WHERE 	1=1 												");
        query.append("             	 AND    A.pminsdlist_id = b.pminsdlist_id					");
        query.append("				 AND    b.emp_id = c.emp_id 								");
        query.append("            	 AND    b.pmsched_status = 'C'  							");
        query.append("             	 AND    A.pm_point_id = y.pm_point_id 						");
        query.append("             	)  															");
        query.append("       END || ']' 								AS LASTCHECKVAL			");
        query.append("		,x.check_type  								AS CHECKTYPE			");
        query.append("		,x.check_min 								AS CHECKMIN				");
        query.append("		,x.check_basis_val 							AS CHECKBASISVAL		");
        query.append("		,x.check_max 								AS CHECKMAX				");
        query.append("		,x.uom 										AS UOM					");
        query.append("		,DECODE(y.pminsdpoint_id,null,'P','C')		AS STATUS				");
        query.append("		,SFACODE_TO_DESC(DECODE(y.pminsdpoint_id,null,'P','C'),'WO_STATUS','SYS','','"+lang+"')	AS STATUSDESC	");
        query.append("		,y.remark 									AS REMARK				");
    	query.append("		,(SELECT count(1)																							");
    	query.append("				FROM TADOCDATA aa INNER JOIN TADOCUMENT bb															");
    	query.append("				ON aa.comp_no = bb.comp_no																			");
    	query.append("				AND aa.doc_id = bb.doc_id																			");
    	query.append("				WHERE 1=1																							");
    	query.append("				AND aa.file_ext IN ((SELECT TRIM(REGEXP_SUBSTR(value$, '[^,]+', 1, LEVEL))							");
    	query.append("						FROM (SELECT value$ FROM TACONFIG WHERE comp_no = '100' AND NAME='IMG_FILE_TYPE')			");
    	query.append("						CONNECT BY  INSTR(value$, ',', 1, LEVEL - 1) > 0))											");
    	query.getStringEqualQuery("aa.comp_no", compNo);
    	query.append("				AND aa.doc_id IN (																					");
    	query.append("						SELECT doc_id																				");
    	query.append("						FROM TAOBJDOC																				");
    	query.append("						WHERE 1=1																					");
    	query.getStringEqualQuery("comp_no", compNo);
    	query.getStringEqualQuery("object_type", "PM_DAY_POINT");
    	query.append("						AND object_id = y.pminsdpoint_id															");
    	query.append("			))										AS PHOTOCNT				");
        query.append("FROM TAPMPOINT x LEFT OUTER JOIN 											");
        query.append("(SELECT * FROM TAPMINSDPOINT WHERE 1=1									");
        query.getAndQuery("pminsdlist_id",pminsdlistId);
        query.append(") y																		");
        query.append("ON x.comp_no = y.comp_no													");
        query.append("AND x.pm_point_id = y.pm_point_id											");
        query.append("WHERE 1=1																	");
        query.getAndQuery("x.comp_no",compNo);
        query.getAndQuery("x.pm_id",pmId);
        query.append("ORDER BY x.step_num														");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
	
	public List findPointHistList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String lang = String.valueOf(map.get("lang"));
		String pmPointId = String.valueOf(map.get("pmPointId"));
		String pminsdlistId = String.valueOf(map.get("pminsdlistId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT 																	");
        query.append("		x.comp_no 									AS COMPNO				");
        query.append("		,x.pminsdlist_id 							AS PMINSDLISTID			");
        query.append("		,x.pminsdpoint_id 							AS PMINSDPOINTID		");
        query.append("		,y.pm_point_id								AS PMPOINTID			");
        query.append("		,x.pm_point_rslt_status 					AS PMPOINTRSLTSTATUS	");
        query.append("		,dbo.SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','"+lang+"')	AS PMPOINTRSLTSTATUSDESC	");
        query.append("		,x.result_value 							AS RESULTVALUE			");
        query.append("		,y.step_num									AS STEPNUM				");
        query.append("		,y.check_point 								AS CHECK_POINT			");
        query.append("		,y.check_method 							AS CHECKMETHOD			");
        query.append("		,y.fit_basis 								AS FITBASIS				");
        query.append("		,y.check_type 								AS CHECKTYPE			");
        query.append("		,y.check_min 								AS CHECKMIN				");
        query.append("		,y.check_basis_val 							AS CHECKBASISVAL		");
        query.append("		,y.check_max 								AS CHECKMAX				");
        query.append("		,y.uom 										AS UOM					");
        query.append("		,CASE WHEN x.pminsdpoint_id is null THEN 'P' ELSE 'C' END 	AS STATUS				");
        query.append("		,dbo.SFACODE_TO_DESC(CASE WHEN x.pminsdpoint_id is null THEN 'P' ELSE 'C' END,'WO_STATUS','SYS','','"+lang+"')	AS STATUSDESC	");
        query.append("		,x.remark 									AS REMARK				");
        query.append("		,(SELECT a.dept_id													");
        query.append("			FROM TAPMINSDLIST a												");
        query.append("			WHERE a.comp_no = x.comp_no										");
        query.append("			AND a.pminsdlist_id = x.pminsdlist_id) AS DEPTID				");
        query.append("		,(SELECT (SELECT b.description 										");
        query.append("					FROM TADEPT b											");
        query.append("					WHERE b.comp_no = a.comp_no								");
        query.append("					AND b.dept_id = a.dept_id) DEPTDESC						");
        query.append("			FROM TAPMINSDLIST a												");
        query.append("			WHERE a.comp_no = x.comp_no										");
        query.append("			AND a.pminsdlist_id = x.pminsdlist_id) AS DEPTDESC				");
        query.append("		,(SELECT a.emp_id													");
        query.append("			FROM TAPMINSDLIST a												");
        query.append("			WHERE a.comp_no = x.comp_no										");
        query.append("			AND a.pminsdlist_id = x.pminsdlist_id) AS EMPID					");
        query.append("		,(SELECT (SELECT b.emp_name 										");
        query.append("					FROM TAEMP b											");
        query.append("					WHERE b.comp_no = a.comp_no								");
        query.append("					AND b.emp_id = a.emp_id) EMPDESC						");
        query.append("			FROM TAPMINSDLIST a												");
        query.append("			WHERE a.comp_no = x.comp_no										");
        query.append("			AND a.pminsdlist_id = x.pminsdlist_id) AS EMPDESC				");
        query.append("		,(SELECT a.wkor_date												");
        query.append("			FROM TAPMINSDLIST a												");
        query.append("			WHERE a.comp_no = x.comp_no										");
        query.append("			AND a.pminsdlist_id = x.pminsdlist_id) AS WKORDATE				");
        query.append("FROM TAPMINSDPOINT x INNER JOIN 											");
        query.append("	TAPMPOINT y																");
        query.append("ON x.comp_no = y.comp_no													");
        query.append("AND x.pm_point_id = y.pm_point_id											");
        query.append("WHERE 1=1																	");
        query.getAndQuery("x.comp_no",compNo);
        query.getAndQuery("y.pm_point_id",pmPointId);
        query.getAndQuery("x.pminsdlist_id",pminsdlistId);
        query.append("AND x.pminsdlist_id IN (SELECT a.pminsdlist_id 							");
        query.append("							FROM TAPMINSDLIST a								");
        query.append("							WHERE 1=1										");
        query.getAndQuery("a.comp_no",compNo);
        query.getStringEqualQuery("a.pmsched_status", "C");
        query.append("							)												");
        query.append("ORDER BY y.step_num														");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
	public List findWoPointCount(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String pminsdlistId = String.valueOf(map.get("pminsdlistId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT 																	");
        query.append("		count(*) AS count													");
        query.append("FROM TAPMINSDPOINT														");
        query.append("WHERE 1=1																	");
        query.getAndQuery("x.comp_no",compNo);
        query.getAndQuery("x.pminsdlist_id",pminsdlistId);
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
	public List findStatus(Map map) throws Exception
    {
		String compNo = convertString(map.get("compNo"));
		String pminsdlistId = convertString(map.get("pminsdlistId"));
		String pmId   = convertString(map.get("pmId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT 												");
        query.append("		CASE	(SELECT count(1)  						");
        query.append("				FROM TAPMPOINT							");
        query.append("				WHERE 1=1								");
        query.append("				AND comp_no = '"+compNo+"'				");
        query.append("				AND pm_id = "+pmId+")					");
        query.append("			WHEN	(SELECT count(1)  					");
        query.append("				FROM TAPMINSDPOINT						");
        query.append("				WHERE 1=1								");
        query.append("				AND comp_no = '"+compNo+"'				");
        query.append("				AND pminsdlist_id = "+pminsdlistId+"	");
        query.append("				AND is_saved = 'Y'						");
        query.append("				AND pm_point_rslt_status is not null)	");
        query.append("			THEN 'C'									");
        query.append("			ELSE 'P'									");
        query.append("			END STATUS									");
        query.append("FROM DUAL												");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
	public int insertPoint(Map map) throws Exception
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("INSERT INTO TAPMINSDPOINT (                                                 ");
        query.append("       COMP_NO, PMINSDPOINT_ID, PMINSDLIST_ID,PMINSDSCHED_ID PM_POINT_ID,   ");
        query.append("       PM_POINT_RSLT_STATUS, RESULT_VALUE, REMARK,is_saved                  ");
        query.append("       )                                                                    ");
        query.append("VALUES                                                                      ");
        query.append("(                                                                           ");
        query.append("      ?,?,?,?,                                                              ");
        query.append("      ?,?,?,?                                                               ");
        query.append(")                                                                           ");
        
        objects = new Object[] {
        		convertString(map.get("compNo"))
        		,convertString(map.get("pminsdpointId"))
        		,convertString(map.get("pminsdlistId"))
        		,convertString(map.get("pminsdschedId"))
        		,convertString(map.get("pmPointId"))
        		,convertString(map.get("resultStatus"))
        		,convertString(map.get("resultVal"))
        		,convertString(map.get("remark"))
        		,"Y"
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	public int updatePoint(Map map) throws Exception
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSDPOINT SET                                   ");
        query.append("       PM_POINT_RSLT_STATUS = ?                            ");
        query.append("       ,RESULT_VALUE        = ?                            ");
        query.append("       ,REMARK              = ?                            ");
        query.append("       ,IS_SAVED            = ?                            ");
        query.append("WHERE COMP_NO    = ?                                       ");
        query.append("  AND PMINSDLIST_ID    = ?                                 ");
        query.append("  AND PMINSDPOINT_ID = ?                                   ");
        query.append("  AND PM_POINT_ID = ?                                      ");
        
        objects = new Object[] {
        		convertString(map.get("resultStatus"))
        		,convertString(map.get("resultVal"))
        		,convertString(map.get("remark"))
        		,"Y"
        		,convertString(map.get("compNo"))
        		,convertString(map.get("pminsdlistId"))
        		,convertString(map.get("pminsdpointId"))
        		,convertString(map.get("pmPointId"))
        };

        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
public int mergeAbnormalRslt(Map map) {
		
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("DECLARE @t1 TABLE(												");
		query.append("	COMP_NO NVARCHAR(1000)											");
		query.append("	,PMINSDLIST_ID NVARCHAR(1000)									");
		query.append("	,PM_POINT_ID NVARCHAR(1000)										");
		query.append("	,PM_POINT_RSLT_STATUS NVARCHAR(1000)							");
		query.append("	,RESULT_VALUE NVARCHAR(1000)									");
		query.append("	,REMARK NVARCHAR(1000)											");
		query.append("	)																");
		query.append("INSERT INTO @t1 VALUES(?,?,?,?,?,?)										");
		query.append("IF EXISTS(														");
		query.append("		SELECT 1													");
		query.append("		FROM TAWONGPOINT a, @t1 b									");
		query.append("		WHERE 	a.COMP_NO = b.COMP_NO								");
    	query.append("		AND 	a.PMINSDLIST_ID = b.PMINSDLIST_ID					");
    	query.append("		AND 	a.PM_POINT_ID = b.PM_POINT_ID						");
		query.append("	)																");
		query.append("	BEGIN															");
		query.append("		UPDATE TAWONGPOINT SET										");
		query.append("			pm_point_rslt_status = b.PM_POINT_RSLT_STATUS,			");
    	query.append("			pm_point_rep_status = b.PM_POINT_RSLT_STATUS,			");
    	query.append("			result_value = CAST(b.RESULT_VALUE AS bigint),			");
    	query.append("			remark = b.REMARK										");
		query.append("		FROM TAWONGPOINT a, @t1 b									");
		query.append("		WHERE 	a.COMP_NO = b.COMP_NO								");
    	query.append("		AND 	a.PMINSDLIST_ID = b.PMINSDLIST_ID					");
    	query.append("		AND 	a.PM_POINT_ID = b.PM_POINT_ID						");
		query.append("	END																");
		query.append("ELSE																");
		query.append("	BEGIN															");
		query.append("		INSERT INTO TAWONGPOINT										");
		query.append("			(comp_no,	wongpoint_id,			pm_point_id,	pmi_type,		pminsdpoint_id,								");
    	query.append("			pminsdlist_id,	pm_point_rslt_status,	pm_point_rep_status,	actual_date,	result_value,	remark	)		");
		query.append("		SELECT b.comp_no, 	next value for sqawongpoint_id,b.pm_point_id,	?,				?,								");
    	query.append("			b.pminsdlist_id,	b.pm_point_rslt_status,	b.pm_point_rslt_status,	?,b.result_value, b.remark					");
		query.append("		FROM @t1 b													");
		query.append("END																");
		
        Object[] objects = new Object[] {
                convertString(map.get("compNo"))
                ,convertString(map.get("pminsdlistId"))
                ,convertString(map.get("pmPointId"))
                ,convertString(map.get("resultStatus"))
                ,convertString(map.get("resultVal"))
                ,convertString(map.get("remark"))
                ,"DINS"
                ,convertString(map.get("pminsdpointId"))
                ,DateUtil.getDateTime("yyyyMMdd")
        };
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));

	}
	public int updateStartDate(Map map) throws Exception
    {
		
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSDLIST SET		");
        query.append("       start_date		= ?		");
        query.append("       ,start_time	= ?		");
        query.append("WHERE COMP_NO			= ?		");
        query.append("  AND pminsdlist_id	= ?		");
        
        objects = new Object[] {
        		DateUtil.getDate()
        		,DateUtil.getDateTime("HH")+""+DateUtil.getDateTime("mm")
        		,convertString(map.get("compNo"))
        		,convertString(map.get("pminsdlistId"))
        };

        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	public int updateEndDate(Map map) throws Exception
    {
		
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSDLIST SET									");
        query.append("       end_date		= ?									");
        query.append("       ,end_time		= ?									");
        query.append("       ,work_time		= CASE len(start_date+start_time) WHEN 12 THEN datediff(MI, CONVERT(DATETIME,STUFF(STUFF(STUFF(start_date+start_time+'00',13,0,':'),11,0,':'),9,0,' ')), getDate())	");
        query.append("       					ELSE ''  END					");
        query.append("WHERE COMP_NO	= ?											");
        query.append("  AND pminsdlist_id	= ?									");
        
        objects = new Object[] {
        		DateUtil.getDate()
        		,DateUtil.getDateTime("HH")+""+DateUtil.getDateTime("mm")
        		,convertString(map.get("compNo"))
        		,convertString(map.get("pminsdlistId"))
        };

        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	public String getWopointCount(Map map ) throws Exception
    {
		String compNo = convertString(map.get("compNo"));
		String pminsdlistId = convertString(map.get("pminsdlistId"));
		String pmId   = convertString(map.get("pmId"));
		
		QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(*)				");
        query.append("FROM TAPMINSDPOINT x			");
        query.append("WHERE 1=1						");
        query.getAndQuery("x.comp_no",compNo);
        query.getAndQuery("x.is_saved","Y");
        query.getAndQuery("x.pminsdlist_id",pminsdlistId);
        
        return getJdbcTemplate().queryForInt(query.toString())+""; 
    }
	public String getPmpointCount(Map map ) throws Exception
    {
		String compNo = convertString(map.get("compNo"));
		String pminsdlistId = convertString(map.get("pminsdlistId"));
		String pmId   = convertString(map.get("pmId"));
		
		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT COUNT(*)				");
        query.append("FROM TAPMPOINT x				");
        query.append("WHERE 1=1						");
        query.getAndQuery("x.comp_no",compNo);
        query.getAndQuery("x.pm_id",pmId);
        
        return getJdbcTemplate().queryForInt(query.toString())+""; 
    }
	
	public void updatePmSched(Map map) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSDSCHED	 SET							");
    	query.append("	pmsched_status		= 'C'							");
    	query.append("	,actual_date		= ?								");
    	query.append("	,actual_time		= ?								");
    	query.append("	,check_by			= ?								");
    	query.append("WHERE pminsdsched_id	= ?								");
    	query.append("  AND comp_no			= ?								");
    	
    	Object[] objects = new Object[] {
    			convertString(map.get("actualDate")),
                convertString(map.get("actualTime")),
                convertString(map.get("userId")),
                convertString(map.get("pminsdschedId")),
                convertString(map.get("compNo"))
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), getObject(objects));
	}
	public void updatePmPointSchedStatus(Map map) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSDPOINT	 SET							");
    	query.append("	pmsched_status		= 'C'							");
    	query.append("	,is_saved			= 'Y'							");
    	query.append("WHERE pminsdsched_id	= ?								");
    	query.append("  AND comp_no			= ?								");
    	
    	Object[] objects = new Object[] {
                convertString(map.get("pminsdschedId")),
                convertString(map.get("compNo"))
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), getObject(objects));
	}

    public int updatePminsList(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSDLIST SET                     ");
        query.append("  pmsched_status    = 'C',                  ");
        query.append("  start_date        = ?,                    ");
        query.append("  start_time        = ?,                    ");
        query.append("  end_date          = ?,                    ");
        query.append("  end_time          = ?,                    ");
        query.append("  work_time         = ?,                    ");
        query.append("  shift_type        = ?,                    ");
        query.append("  emp_id            = ?,                    ");
        query.append("  close_id          = ?,                    ");
        query.append("  close_date        = ?                     ");
        query.append("WHERE pminsdlist_id = ?                     ");
        query.append("  AND comp_no       = ?                     ");

        
        objects = new Object[] {
        		convertString(map.get("startDate")),
        		convertString(map.get("startTime")),
        		convertString(map.get("endDate")),
        		convertString(map.get("endTime")),
        		convertString(map.get("workTime")),
                convertString(map.get("shiftType")),
                convertString(map.get("empId")),
                convertString(map.get("empId")),
                convertString(map.get("closeDate")),
                convertString(map.get("pminsdlistId")),
                convertString(map.get("compNo"))
        };

        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    

	public int executePmUpdate(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = convertString(map.get("compNo"));
        String pmId = convertString(map.get("pmId"));
        String pminsdschedId = convertString(map.get("pminsdschedId"));

        query.append("exec SP_PM_UPDATE_LASTCPLT_DATE '"+compNo+"', '"+pmId+"','"+pminsdschedId+"' ;		");
      
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }

	@Override
	public int findRsltValueCnt(String compNo, String pminsdlistId) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}
	
	public void updateOnlySavePmSched(Map map) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSDSCHED	 SET							");
    	query.append("	actual_date		= ?								");
    	query.append("	,actual_time		= ?								");
    	query.append("	,check_by			= ?								");
    	query.append("WHERE pminsdsched_id	= ?								");
    	query.append("  AND comp_no			= ?								");
    	
    	Object[] objects = new Object[] {
    			convertString(map.get("actualDate")),
                convertString(map.get("actualTime")),
                convertString(map.get("userId")),
                convertString(map.get("pminsdschedId")),
                convertString(map.get("compNo"))
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), getObject(objects));
	}
	public void updateOnlySavePmPointSchedStatus(Map map) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSDPOINT	 SET							");
    	query.append("	is_saved			= 'Y'							");
    	query.append("WHERE pminsdsched_id	= ?								");
    	query.append("  AND comp_no			= ?								");
    	
    	Object[] objects = new Object[] {
                convertString(map.get("pminsdschedId")),
                convertString(map.get("compNo"))
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), getObject(objects));
	}

    public int updateOnlySavePminsList(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSDLIST SET                     ");
        query.append("  start_date        = ?,                    ");
        query.append("  start_time        = ?,                    ");
        query.append("  end_date          = ?,                    ");
        query.append("  end_time          = ?,                    ");
        query.append("  work_time         = ?,                    ");
        query.append("  shift_type        = ?,                    ");
        query.append("  emp_id            = ?                    ");
        query.append("WHERE pminsdlist_id = ?                     ");
        query.append("  AND comp_no       = ?                     ");

        
        objects = new Object[] {
        		convertString(map.get("startDate")),
        		convertString(map.get("startTime")),
        		convertString(map.get("endDate")),
        		convertString(map.get("endTime")),
        		convertString(map.get("workTime")),
                convertString(map.get("shiftType")),
                convertString(map.get("empId")),
                convertString(map.get("pminsdlistId")),
                convertString(map.get("compNo"))
        };

        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

	@Override
	public int updateIsStarted(Map map) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String findPmSchedData(String compNo, String pminsdlistId) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getListStatus(Map map) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
}