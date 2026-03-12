package intf.dream.android.online.pmi.daycomb.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import intf.dream.android.online.pmi.daycomb.dao.AnOnPmiDayCombListDAO;
/**
 *  dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnPmiDayCombListDAOTarget"
 * @spring.txbn id="anOnPmiDayCombListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnPmiDayCombListDAOOraImpl extends BaseJdbcDaoSupportOra implements AnOnPmiDayCombListDAO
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
    	
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT        ");
        query.append("			c.comp_no                                   	AS COMPNO                        	");
        query.append("			,b.pminsdlist_id                             	AS PMINSDLISTID                    	");
        query.append("        	,b.pminsdpoint_id                             	AS PMINSDPOINTID                	");
        query.append("        	,c.pm_point_id                                	AS PMPOINTID                    	");
        query.append("        	,b.pm_point_rslt_status                     	AS PMPOINTRSLTSTATUS        		");
        query.append("        	,SFACODE_TO_DESC(b.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','ko')	AS PMPOINTRSLTSTATUSDESC	");
        query.append("          ,b.result_value			                		AS rsltResultValue	                ");
        query.append("          ,c.last_result_value		                	AS lastResultValue	                ");
        query.append("          ,CASE WHEN b.pmsched_status = 'C' THEN b.result_value ELSE NVL(b.result_value, c.last_result_value) END     RESULTVALUE	");
        query.append("        	,c.step_num                                    	AS STEPNUM                        	");
        query.append("        	,c.check_point                                 	AS CHECK_POINT                    	");
        query.append("        	,c.check_method                             	AS CHECKMETHOD            			");
        query.append("        	,'['||                                                                               "); 
        query.append("           (SELECT aa.key_name FROM TALANG aa WHERE 1 = 1                                           ");
        query.getAndQuery("aa.key_no","fitBasis");
        query.getAndQuery("aa.lang",lang);
        query.append(")");
        query.append("|| ': ' || c.fit_basis    || ']'         AS FITBASIS           				");
        query.append("        	,c.check_type        																");
        query.append("  		,''                                 			AS LASTCHECKVAL            			");
        query.append("        	,c.check_type                                  	AS CHECKTYPE                    	");
        query.append("        	,c.check_min                                 	AS CHECKMIN                        	");
        query.append("        	,c.check_basis_val                             	AS CHECKBASISVAL                	");
        query.append("        	,c.check_max                                 	AS CHECKMAX                        	");
        query.append("        	,c.uom                                         	AS UOM                            	");
        query.append("        	,a.pmsched_status        						AS STATUS                        	");
        query.append("        	,SFACODE_TO_DESC(a.pmsched_status,'PMSCHED_STATUS','SYS','','ko')    AS STATUSDESC	");
        query.append("        	,b.remark                                     	AS REMARK                        	");
        query.append("		  	,f.pm_id                                        AS PMID                    			");
        query.append("        	,(SELECT count(1)                                                                   ");
        query.append("              FROM TADOCDATA aa INNER JOIN TADOCUMENT bb                                      ");
        query.append("          		ON aa.comp_no = bb.comp_no                                                  ");
        query.append("                	AND aa.doc_id = bb.doc_id                									");
        query.append("                	INNER JOIN taobjdoc cc ON cc.object_type =  'PM_DAY_POINT'                  ");
        query.append("             WHERE 1=1                                                                        ");
        query.append("               AND aa.file_ext IN ((SELECT TRIM(REGEXP_SUBSTR(value$, '[^,]+', 1, LEVEL))     ");
        query.append("                       				FROM (SELECT value$ FROM TACONFIG WHERE comp_no = '"+compNo+"' AND NAME='IMG_FILE_TYPE')	");
        query.append("                        				CONNECT BY  INSTR(value$, ',', 1, LEVEL - 1) > 0))      ");
        query.getStringEqualQuery("aa.comp_no", compNo);
        query.append("               AND aa.doc_id = cc.doc_id          											");
        query.append("               AND object_id = b.pminsdpoint_id              									");
        query.append("           )												AS PHOTOCNT                        	");
        query.append("			,f.description 									AS pmDesc							");
//        query.append("				,(SELECT '['||aa.item_no||'] '||aa.description FROM TAEQUIPMENT aa WHERE aa.comp_no = a.comp_no AND aa.equip_id=a.equip_id) equipDesc		");
//        query.append("			,(SELECT aa.description FROM TAEQUIPMENT aa WHERE aa.comp_no = a.comp_no AND aa.equip_id=a.equip_id) equipDesc		");
        query.append("			,g.description 									AS equipDesc						");
        query.append("			,SUBSTR(a.wkor_date,0,4)||'-'||SUBSTR(a.wkor_date,5,2)||'-'||SUBSTR(a.wkor_date,7,2) wkordate					");
        query.append("			,a.is_started ISSTARTED					");
        query.append(" FROM TAPMINSDLIST a																			");
        query.append(" 	INNER JOIN TAPMINSDPOINT b																	");
        query.append("		ON a.comp_no = b.comp_no AND a.pminsdlist_id = b.pminsdlist_id       					");
        query.append("	INNER JOIN TAPMPOINT c       																");
        query.append("		ON b.comp_no = c.comp_no AND b.pm_point_id = c.pm_point_id        						");
        query.append("	LEFT OUTER JOIN TAPMLST f        															");
        query.append("		ON a.comp_no = f.comp_no AND a.pm_id = f.pm_id               							");
        query.append("	INNER JOIN TAEQUIPMENT g        															");
        query.append("		ON a.comp_no = g.comp_no AND a.equip_id = g.equip_id        							");
        query.append("WHERE 1=1                                                                            			");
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
	        query.append("  ORDER BY f.step_num, g.description, a.work_number, c.step_num        ");
	        
        return getJdbcTemplate().queryForList(query.toString());
    } 
	public List findPreviousPointList(Map map) throws Exception
	{
		String compNo = String.valueOf(map.get("compNo"));
		String lang = String.valueOf(map.get("lang"));
		String pmInsdPointId = String.valueOf(map.get("pmInsdPointId"));
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT        ");
		query.append(" ' ['||");
		query.append("(SELECT aa.key_name FROM TALANG aa WHERE 1 = 1                                           ");
		query.getAndQuery("aa.key_no","beforeResultVal");
		query.getAndQuery("aa.lang",lang);
		query.append(")");
		query.append("|| ': ' ||                                                                                      ");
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
		query.append("       END || ']'                                 AS VAL            ");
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
    	String startDate = String.valueOf(map.get("startDate"));
    	String endDate = String.valueOf(map.get("endDate"));
    	String deptId = String.valueOf(map.get("deptId"));
    	String wkctrId = String.valueOf(map.get("wkctrId"));
    	String eqctgType = String.valueOf(map.get("eqctgType"));
    	String eqlocId = String.valueOf(map.get("eqlocId"));
    	String empId = String.valueOf(map.get("empId"));
    	String plant = String.valueOf(map.get("plant"));
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT 																					");
		query.append("		sum(CASE WHEN b.work_number = 1 THEN 1 ELSE 0 END) 																									AS etcTotalCnt 		");
		query.append("    	,sum(CASE WHEN b.work_number = 1 THEN CASE WHEN A.pmsched_status ='C' THEN 1 ELSE 0 END ELSE 0 END) 												AS etcCompCnt 		");
		query.append("    	,sum(CASE WHEN b.work_number <> 1 THEN CASE WHEN A.work_number = 1 THEN 1 ELSE 0 END ELSE 0 END) 													AS firstTotalCnt 	");
		query.append("    	,sum(CASE WHEN b.work_number <> 1 THEN CASE WHEN A.work_number = 1 THEN CASE WHEN A.pmsched_status ='C' THEN 1 ELSE 0 END ELSE 0 END ELSE 0 END) 	AS firstCompCnt		");
		query.append("    	,sum(CASE WHEN b.work_number <> 1 THEN CASE WHEN A.work_number = 2 THEN 1 ELSE 0 END ELSE 0 END) 													AS secondTotalCnt	");
		query.append("    	,sum(CASE WHEN b.work_number <> 1 THEN CASE WHEN A.work_number = 2 THEN CASE WHEN A.pmsched_status ='C' THEN 1 ELSE 0 END ELSE 0 END ELSE 0 END) 	AS secondCompCnt	");
		query.append("    	,sum(CASE WHEN b.work_number <> 1 THEN CASE WHEN A.work_number = 3 THEN 1 ELSE 0 END ELSE 0 END) 													AS thirdTotalCnt 	");
		query.append("    	,sum(CASE WHEN b.work_number <> 1 THEN CASE WHEN A.work_number = 3 THEN CASE WHEN A.pmsched_status ='C' THEN 1 ELSE 0 END ELSE 0 END ELSE 0 END) 	AS thirdCompCnt		");
    	query.append("FROM TAPMINSDLIST a																		");
    	query.append("		INNER JOIN TAPMLST b ON a.comp_no = b.comp_no AND a.pm_id = b.pm_id					");
    	query.append("  	INNER JOIN TAPMINSDPOINT c ON a.pminsdlist_id = c.pminsdlist_id						");
    	query.append("WHERE a.comp_no = b.comp_no																");
    	query.append("AND a.pm_id = b.pm_id																		");
//    	query.append("AND b.is_last_version='Y'			");
    	query.getStringEqualQuery("a.comp_no", compNo);
//    	query.getStringEqualQuery("a.PMSCHED_STATUS", "S");
    	query.getStringEqualQuery("a.IS_DELETED", "N");
//    	query.getStringEqualQuery("b.is_active", "Y");
    	query.getStringEqualQuery("b.wo_type", "PMI");
    	query.getStringEqualQuery("b.pm_type", "DINS");
    	query.append("  and a.WKOR_DATE >=  '"+startDate+"'														");
    	query.append("  and a.WKOR_DATE <=  '"+endDate+"'														");
    	
    	if (!"".equals(eqlocId) && !"null".equals(eqlocId) && eqlocId != null)
        {
	        query.append("  AND b.pm_id IN (SELECT A.pm_id                   									");
	        query.append("                  FROM  (SELECT * FROM TAPMEQUIP WHERE 1=1 AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE NVL(work_kind, '9999') != 'FUNCINS')) A	");
	        query.append("                        ,TAEQUIPMENT b            									");
	        query.append("                  WHERE 1=1                       									");
	        query.append("                  AND   A.comp_no = b.comp_no     									");
	        query.append("                  AND   A.equip_id = b.equip_id   									");
	        
	        if (!"".equals(eqctgType) && !"null".equals(eqctgType) && eqctgType != null)
	        {
	        	query.getStringEqualQuery("b.eqctg_type", eqctgType);
	        }
        
	        query.append("              AND   b.eqloc_id IN (SELECT eqloc_id 									");
	        query.append("                                   FROM 	TAEQLOC 									");
	        query.append("                                   WHERE 	1=1	 										");
	        query.append("                                   AND	comp_no = '"+compNo+"' 						");
	        query.append("                                   START WITH eqloc_id= '"+eqlocId+"' 				");
	        query.append("                                   CONNECT BY PRIOR eqloc_id = p_eqloc_id 			");
	        query.append("                                  ) 													");
	        query.append("              UNION ALL 																");
	        query.append("              SELECT A.pm_id 															");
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
	        query.append("              AND   b.eqloc_id IN (SELECT eqloc_id 										");
	        query.append("                                   FROM 	TAEQLOC 										");
	        query.append("                                   WHERE 	1=1	 											");
	        query.append("                                   AND	comp_no = '"+compNo+"' 							");
	        query.append("                                   START WITH eqloc_id= '"+eqlocId+"' 					");
	        query.append("                                   CONNECT BY PRIOR eqloc_id = p_eqloc_id 				");
	        query.append("                                  ) 														");
	        query.append("             ) 																			");
        }
		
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
    	
    	
        QueryBuffer query = new QueryBuffer();
        
        
        query.append("SELECT 																	");
        query.append("		x.comp_no 									AS COMPNO				");
        query.append("		,y.pminsdlist_id 							AS PMINSDLISTID			");
        query.append("		,y.pminsdpoint_id 							AS PMINSDPOINTID		");
        query.append("		,x.pm_point_id								AS PMPOINTID			");
        query.append("		,y.pm_point_rslt_status 					AS PMPOINTRSLTSTATUS	");
        query.append("		,(SELECT SFACODE_TO_DESC(y.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','"+lang+"') FROM DUAL)	AS PMPOINTRSLTSTATUSDESC	");
        query.append("      , y.result_value			                AS rsltResultValue	    ");
        query.append("      , x.last_result_value		                AS lastResultValue	    ");
        query.append("      , CASE WHEN y.pmsched_status = 'C' THEN y.result_value ELSE NVL(y.result_value, x.last_result_value) END     RESULTVALUE	");
        query.append("		,x.step_num									AS STEPNUM				");
        query.append("		,x.check_point 								AS CHECK_POINT			");
        query.append("		,x.check_method 							AS CHECKMETHOD			");
        query.append("		,' ['||");
        query.append("(SELECT aa.key_name FROM TALANG aa WHERE 1 = 1                                           ");
        query.getAndQuery("aa.key_no","fitBasis");
        query.getAndQuery("aa.lang",lang);
        query.append(")");
        query.append("|| ': ' || x.fit_basis	|| ']'		AS FITBASIS				");
        query.append("       ,' ['||");
        query.append("(SELECT aa.key_name FROM TALANG aa WHERE 1 = 1                                           ");
        query.getAndQuery("aa.key_no","fitBasis");
        query.getAndQuery("aa.lang",lang);
        query.append(")");
        query.append("|| ': ' ||																	");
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
        query.append("             	 AND    A.comp_no = b.comp_no								");
        query.append("             	 AND    b.comp_no = c.comp_no								");
        query.append("             	 AND    A.pminsdlist_id = b.pminsdlist_id					");
        query.append("             	 AND    A.pm_point_id = y.pm_point_id 						");
        query.append("				 AND    b.emp_id = c.emp_id 								");
        query.append("             	 AND    b.pmsched_status = 'C'  							");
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
        query.append("             	 AND    A.comp_no = b.comp_no								");
        query.append("             	 AND    b.comp_no = c.comp_no								");
        query.append("             	 AND    A.pminsdlist_id = b.pminsdlist_id					");
        query.append("             	 AND    A.pm_point_id = y.pm_point_id 						");
        query.append("				 AND    b.emp_id = c.emp_id 								");
        query.append("            	 AND    b.pmsched_status = 'C'  							");
        query.append("             	)  															");
        query.append("       END || ']' 								AS LASTCHECKVAL			");
        query.append("		,x.check_type  								AS CHECKTYPE			");
        query.append("		,x.check_min 								AS CHECKMIN				");
        query.append("		,x.check_basis_val 							AS CHECKBASISVAL		");
        query.append("		,x.check_max 								AS CHECKMAX				");
        query.append("		,x.uom 										AS UOM					");
        query.append("		,CASE WHEN y.pminsdpoint_id is null THEN 'P' ELSE 'C' END AS STATUS				");
        query.append("		,(SELECT SFACODE_TO_DESC(DECODE(y.pminsdpoint_id,null,'P','C'),'WO_STATUS','SYS','','"+lang+"')	FROM DUAL) AS STATUSDESC	");
        query.append("		,y.remark 									AS REMARK				");
    	query.append("		,(SELECT count(1)																							");
    	query.append("				FROM TADOCDATA aa INNER JOIN TADOCUMENT bb															");
    	query.append("				ON aa.comp_no = bb.comp_no																			");
    	query.append("				AND aa.doc_id = bb.doc_id																			");
    	query.append("				WHERE 1=1																							");
    	query.append("				AND aa.file_ext IN ((SELECT TRIM(REGEXP_SUBSTR(value$, '[^,]+', 1, LEVEL))							");
    	query.append("						FROM (SELECT value$ FROM TACONFIG WHERE comp_no = '"+compNo+"' AND NAME='IMG_FILE_TYPE')	");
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
    	
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT 																	");
        query.append("		x.comp_no 									AS COMPNO				");
        query.append("		,x.pminsdlist_id 							AS PMINSDLISTID			");
        query.append("		,x.pminsdpoint_id 							AS PMINSDPOINTID		");
        query.append("		,y.pm_point_id								AS PMPOINTID			");
        query.append("		,x.pm_point_rslt_status 					AS PMPOINTRSLTSTATUS	");
        query.append("		,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','"+lang+"')	AS PMPOINTRSLTSTATUSDESC	");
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
        query.append("		,DECODE(x.pminsdpoint_id,null,'P','C')		AS STATUS				");
        query.append("		,SFACODE_TO_DESC(DECODE(x.pminsdpoint_id,null,'P','C'),'WO_STATUS','SYS','','"+lang+"')	AS STATUSDESC	");
        query.append("		,x.remark 									AS REMARK				");
        query.append("		,z.dept_id									AS DEPTID				");
        query.append("		,(SELECT b.description 												");
        query.append("		  FROM 	 TADEPT b													");
        query.append("		  WHERE  b.comp_no = z.comp_no										");
        query.append("		  AND 	 b.dept_id = z.dept_id) 			AS DEPTDESC				");
        query.append("		,z.emp_id									AS EMPID				");
        query.append("		,(SELECT b.emp_name 												");
        query.append("		  FROM 	 TAEMP b													");
        query.append("		  WHERE  b.comp_no = z.comp_no										");
        query.append("		  AND 	 b.emp_id = z.emp_id) 				AS EMPDESC				");
        query.append("		,z.wkor_date								AS WKORDATE				");
        query.append("FROM TAPMINSDPOINT x			 											");
        query.append("	INNER JOIN TAPMPOINT y ON x.comp_no = y.comp_no	AND x.pm_point_id = y.pm_point_id			");
        query.append("	INNER JOIN TAPMINSDLIST z ON x.comp_no = z.comp_no	AND x.pminsdlist_id = z.pminsdlist_id	");
        query.append("WHERE 1=1																	");
        query.getAndQuery("x.comp_no",compNo);
        query.getAndQuery("y.pm_point_id",pmPointId);
        query.getAndQuery("x.pminsdlist_id",pminsdlistId);
        query.getStringEqualQuery("z.pmsched_status", "C");
        query.append("AND ROWNUM <= 20														    ");
        query.append("ORDER BY z.wkor_date desc, y.step_num	desc									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
	public List findWoPointCount(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String pminsdlistId = String.valueOf(map.get("pminsdlistId"));
    	
        QueryBuffer query = new QueryBuffer();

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
    	
        QueryBuffer query = new QueryBuffer();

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
		QueryBuffer query = new QueryBuffer();
        Object[] objects;

        query.append("INSERT INTO TAPMINSDPOINT (                                                 ");
        query.append("       COMP_NO, PMINSDPOINT_ID, PMINSDLIST_ID,PMINSDSCHED_ID, PM_POINT_ID,  ");
        query.append("       PM_POINT_RSLT_STATUS, RESULT_VALUE, REMARK,is_saved                  ");
        query.append("       )                                                                    ");
        query.append("VALUES                                                                      ");
        query.append("(                                                                           ");
        query.append("      ?,?,?,?,?                                                             ");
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
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
	public int updatePoint(Map map) throws Exception
    {
		QueryBuffer query = new QueryBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSDPOINT SET                                   ");
        query.append("       PM_POINT_RSLT_STATUS = ?                            ");
        query.append("       ,RESULT_VALUE        = ?                            ");
        query.append("       ,REMARK              = ?                            ");
        query.append("       ,IS_SAVED            = ?                            ");
        query.append("WHERE COMP_NO    = ?                                       ");
        query.append("  AND PMINSDLIST_ID    = ?                                 ");
        query.append("  AND PMINSDPOINT_ID = ?                                   ");
        query.append("  AND PM_ID = ?                                  			 ");
        query.append("  AND PM_POINT_ID = ?                                      ");
        
        objects = new Object[] {
        		convertString(map.get("resultStatus"))
        		,convertString(map.get("resultVal"))
        		,convertString(map.get("remark"))
        		,"Y"
        		,convertString(map.get("compNo"))
        		,convertString(map.get("pminsdlistId"))
        		,convertString(map.get("pminsdpointId"))
        		,convertString(map.get("pmId"))
        		,convertString(map.get("pmPointId"))
        };

        return getJdbcTemplate().update(query.toString(), objects);
    }
public int mergeAbnormalRslt(Map map) {
		
		QueryBuffer query = new QueryBuffer();
		query.append("MERGE INTO TAWONGPOINT a																						");
    	query.append("USING(	SELECT 	? COMP_NO,																					");
    	query.append("					? PMINSDLIST_ID,																			");
    	query.append("					? PM_POINT_ID,																				");
    	query.append("					? PM_POINT_RSLT_STATUS,																		");
    	query.append("					? RESULT_VALUE,																				");
    	query.append("					? REMARK																					");
    	query.append("			FROM DUAL) b																						");
    	query.append("ON(	a.COMP_NO = b.COMP_NO																					");
    	query.append("	AND a.PMINSDLIST_ID = b.PMINSDLIST_ID																		");
    	query.append("	AND a.PM_POINT_ID = b.PM_POINT_ID	)																		");
    	query.append("WHEN MATCHED THEN																								");
    	query.append("	UPDATE SET 	a.pm_point_rslt_status = b.PM_POINT_RSLT_STATUS,												");
    	query.append("				a.pm_point_rep_status = b.PM_POINT_RSLT_STATUS,													");
    	query.append("				a.result_value = b.RESULT_VALUE,																");
    	query.append("				a.remark = b.REMARK																				");
    	query.append("WHEN NOT MATCHED THEN																							");
    	query.append("	INSERT (a.comp_no,	a.wongpoint_id,			a.pm_point_id,	a.pmi_type,		a.pminsdpoint_id,				");
    	query.append("			a.pminsdlist_id,	a.pm_point_rslt_status,	a.pm_point_rep_status,	a.actual_date,	a.result_value,	a.remark			)	");
    	query.append("	VALUES (b.comp_no,	sqawongpoint_id.nextval,b.pm_point_id,	?,				?,								");
    	query.append("			b.pminsdlist_id,	b.pm_point_rslt_status,	b.pm_point_rslt_status,	to_char(sysdate,'yyyymmdd'),b.result_value, b.remark)	");
    	
        Object[] objects = new Object[] {
                convertString(map.get("compNo"))
                ,convertString(map.get("pminsdlistId"))
                ,convertString(map.get("pmPointId"))
                ,convertString(map.get("resultStatus"))
                ,convertString(map.get("resultVal"))
                ,convertString(map.get("remark"))
                ,"DINS"
                ,convertString(map.get("pminsdpointId"))
        };
    	
    	return getJdbcTemplate().update(query.toString(), objects);

	}
	public int updateStartDate(Map map) throws Exception
    {
		
		QueryBuffer query = new QueryBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSDLIST SET									");
        query.append("       start_date		= to_char(sysdate,'YYYYMMDD')		");
        query.append("       ,start_time	= to_char(sysdate,'HH24MI')			");
        query.append("WHERE COMP_NO	= ?											");
        query.append("  AND pminsdlist_id	= ?									");
        
        objects = new Object[] {
        		convertString(map.get("compNo"))
        		,convertString(map.get("pminsdlistId"))
        };

        return getJdbcTemplate().update(query.toString(), objects);
    }
	public int updateEndDate(Map map) throws Exception
    {
		
		QueryBuffer query = new QueryBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSDLIST SET									");
        query.append("       end_date		= to_char(sysdate,'YYYYMMDD')		");
        query.append("       ,end_time		= to_char(sysdate,'HH24MI')			");
        query.append("       ,work_time		= CASE length(start_date||start_time) WHEN 12 THEN TO_CHAR(CEIL((sysdate - TO_DATE(start_date||start_time,'YYYYMMDDHH24MISS') ) *24*60))		");
        query.append("       					ELSE ''  END					");
        query.append("WHERE COMP_NO	= ?											");
        query.append("  AND pminsdlist_id	= ?									");
        
        objects = new Object[] {
        		convertString(map.get("compNo"))
        		,convertString(map.get("pminsdlistId"))
        };

        return getJdbcTemplate().update(query.toString(), objects);
    }
	public String getWopointCount(Map map ) throws Exception
    {
		String compNo = convertString(map.get("compNo"));
		String pminsdlistId = convertString(map.get("pminsdlistId"));
		String pmId   = convertString(map.get("pmId"));
		
		QueryBuffer query = new QueryBuffer();
        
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
		
		QueryBuffer query = new QueryBuffer();

        query.append("SELECT COUNT(*)				");
        query.append("FROM TAPMPOINT x				");
        query.append("WHERE 1=1						");
        query.getAndQuery("x.comp_no",compNo);
        query.getAndQuery("x.pm_id",pmId);
        
        return getJdbcTemplate().queryForInt(query.toString())+""; 
    }
	
	public int findRsltValueCnt(String compNo, String pminsdlistId) throws Exception
    {
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT  															");
		query.append("    	count(1)												    ");
		query.append("FROM 	TAPMINSDPOINT x 											");
		query.append("    INNER JOIN TAPMPOINT y ON x.comp_no = y.comp_no AND x.pm_point_id = y.pm_point_id ");
		query.append("WHERE 1=1 														");
		query.append("AND   x.comp_no = '"+compNo+"' 									");
		query.append("AND 	x.pminsdlist_id = "+pminsdlistId+" 							");
		query.append("AND   y.check_type = 'VAL' 										");
		query.append("AND 	(x.result_value IS NULL OR x.pm_point_rslt_status IS NULL)	");

        return getJdbcTemplate().queryForInt(query.toString()); 
    }
	
	public String findPmSchedData(String compNo, String pminsdlistId) throws Exception
    {
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT  															");
		query.append("    	pminsdsched_id												");
		query.append("FROM 	TAPMINSDPOINT x 											");
		query.append("WHERE 1=1 														");
		query.append("AND   x.comp_no = '"+compNo+"' 									");
		query.append("AND 	x.pminsdlist_id = '"+pminsdlistId+"' 						");
        

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
	
	public void updatePmSched(Map map) 
	{
		QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSDSCHED	 SET							");
        query.append("  pmsched_status    	= 'C'                  			");	
    	query.append("	,actual_date		= ?								");
    	query.append("	,actual_time		= ?								");
    	query.append("	,check_by			= (SELECT emp_id FROM TAUSER WHERE user_id = ?)	");
    	query.append("WHERE pminsdsched_id	= ?								");
    	query.append("  AND comp_no			= ?								");
    	
    	Object[] objects = new Object[] {
    			convertString(map.get("endDate")),
                convertString(map.get("endTime")),
                convertString(map.get("userId")),
                convertString(map.get("pminsdschedId")),
                convertString(map.get("compNo"))
    	};
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
	}
	public void updatePmPointSchedStatus(Map map) 
	{
		QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSDPOINT	 SET							");
        query.append("  pmsched_status    	= 'C'                  			");	
    	query.append("	,is_saved			= 'Y'							");
    	query.append("WHERE pminsdsched_id	= ?								");
    	query.append("  AND comp_no			= ?								");
    	
    	Object[] objects = new Object[] {
                convertString(map.get("pminsdschedId")),
                convertString(map.get("compNo"))
    	};
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
	}

    public int updatePminsList(Map map)
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSDLIST SET                     ");
        query.append("  pmsched_status    = 'C',                  ");	
        query.append("  end_date          = ?,                    ");
        query.append("  end_time          = ?,                    ");
        query.append("  work_time         = ?,                    ");
        query.append("  shift_type        = ?,                    ");
        query.append("  emp_id            = (SELECT emp_id FROM TAUSER WHERE user_id = ?),	");
        query.append("  close_id          = (SELECT emp_id FROM TAUSER WHERE user_id = ?),	");
        query.append("  close_date        = TO_CHAR(SYSDATE,'YYYYMMDD')	");
        query.append(" , pm_point_rslt_status = ?                 ");
        query.append("WHERE pminsdlist_id = ?                     ");
        query.append("  AND comp_no       = ?                     ");

        
        objects = new Object[] {
        		convertString(map.get("endDate")),
        		convertString(map.get("endTime")),
        		convertString(map.get("workTime")),
                convertString(map.get("shiftType")),
                convertString(map.get("userId")),
                convertString(map.get("userId")),
                convertString(map.get("listPmPointRsltStatus")),
                convertString(map.get("pminsdlistId")),
                convertString(map.get("compNo"))
        };

        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    

	public int executePmUpdate(Map map)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = convertString(map.get("compNo"));
        String pmId = convertString(map.get("pmId"));
        String pminsdschedId = convertString(map.get("pminsdschedId"));

        query.append("begin																			");
        query.append("SP_PM_UPDATE_LASTCPLT_DATE('"+compNo+"', '"+pmId+"','"+pminsdschedId+"' );		");
        query.append("end;																			");
      
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
	
	public void updateOnlySavePmSched(Map map) 
	{
		QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSDSCHED	 SET							");
    	query.append("	actual_date		 	= ?								");
    	query.append("	,actual_time		= ?								");
    	query.append("	,check_by			= (SELECT emp_id FROM TAUSER WHERE user_id = ?)	");
    	query.append("WHERE pminsdsched_id	= ?								");
    	query.append("  AND comp_no			= ?								");
    	
    	Object[] objects = new Object[] {
    			convertString(map.get("endDate")),
                convertString(map.get("endTime")),
                convertString(map.get("userId")),
                convertString(map.get("pminsdschedId")),
                convertString(map.get("compNo"))
    	};
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
	}
	public void updateOnlySavePmPointSchedStatus(Map map) 
	{
		QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSDPOINT	 SET							");
    	query.append("	is_saved			= 'Y'							");
    	query.append("WHERE pminsdsched_id	= ?								");
    	query.append("  AND comp_no			= ?								");
    	
    	Object[] objects = new Object[] {
                convertString(map.get("pminsdschedId")),
                convertString(map.get("compNo"))
    	};
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
	}

    public int updateOnlySavePminsList(Map map)
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSDLIST SET                     ");
        query.append("  end_date          = ?,                    ");
        query.append("  end_time          = ?,                    ");
        query.append("  work_time		  = ?,                    ");
        query.append("  shift_type        = ?,                    ");
        query.append("  emp_id            = (SELECT emp_id FROM TAUSER WHERE user_id = ?)	");
        query.append("WHERE pminsdlist_id = ?                     ");
        query.append("  AND comp_no       = ?                     ");

        
        objects = new Object[] {
        		convertString(map.get("endDate")),
        		convertString(map.get("endTime")),
        		convertString(map.get("workTime")),
                convertString(map.get("shiftType")),
                convertString(map.get("userId")),
                convertString(map.get("pminsdlistId")),
                convertString(map.get("compNo"))
        };

        
        return getJdbcTemplate().update(query.toString(), objects);
    }
	@Override
	public int updateIsStarted(Map map) throws Exception {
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
    	String filterStartDate = String.valueOf(map.get("filterStartDate"));
    	String filterEndDate = String.valueOf(map.get("filterEndDate"));
    	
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
    	
        QueryBuffer query = new QueryBuffer();
        
        query.append("	UPDATE TAPMINSDLIST	");
        query.append("	SET start_date = ?	");
        query.append("	   ,start_time = ?	");
        query.append("	   ,is_started = ?	");
        query.append("	WHERE 1=1 			");
        query.getStringEqualQuery("comp_no", compNo);
        query.append("	AND pminsdlist_id IN ( 			");
        
        query.append("SELECT        ");
        query.append("			distinct a.pminsdlist_id																		");
        query.append(" FROM TAPMINSDLIST a																			");
        query.append(" 	INNER JOIN TAPMINSDPOINT b																	");
        query.append("		ON a.comp_no = b.comp_no AND a.pminsdlist_id = b.pminsdlist_id       					");
        query.append("	INNER JOIN TAPMPOINT c       																");
        query.append("		ON b.comp_no = c.comp_no AND b.pm_point_id = c.pm_point_id        						");
        query.append("	LEFT OUTER JOIN TAPMLST f        															");
        query.append("		ON a.comp_no = f.comp_no AND a.pm_id = f.pm_id               							");
        query.append("	INNER JOIN TAEQUIPMENT g        															");
        query.append("		ON a.comp_no = g.comp_no AND a.equip_id = g.equip_id        							");
        query.append("WHERE 1=1                                                                            			");
        query.append("AND   NVL(a.is_started,'N') <> 'Y'                                                   			");
        query.getStringEqualQuery("a.comp_no", compNo);
    	if("Y".equals(String.valueOf(map.get("workNumber0")))){
    		query.append("AND NVL(f.work_number,'1')='1' ");
    	}else{
    		if(!"".equals(sbWorkNumber.toString())){
    			query.append("AND NVL(f.work_number,'1') <> '1' ");
        		query.append("AND a.work_number IN ("+sbWorkNumber.toString()+") ");
        	}
    	}
        query.append("  and a.wkor_date >=  '"+filterStartDate+"'																										");
    	query.append("  and a.wkor_date <=  '"+filterEndDate+"'																										");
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
        
        query.append("	) 			");
        
        Object[] objects;
        objects = new Object[] {
        		convertString(map.get("startDate")),
        		convertString(map.get("startTime")),
        		"Y"
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
	}
	@Override
	public String getListStatus(Map map) throws Exception {
		String compNo = convertString(map.get("compNo"));
		String pminsdlistId = convertString(map.get("pminsdlistId"));
		
		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT x.pmsched_status		");
        query.append("FROM TAPMINSDLIST x			");
        query.append("WHERE 1=1						");
        query.append("AND x.comp_no = '"+compNo+"'				");
        query.append("AND x.pminsdlist_id = '"+pminsdlistId+"'	");

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}