package intf.dream.android.online.unplan.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.DateUtil;
import common.util.QuerySqlBuffer;
import intf.dream.android.online.unplan.dao.AnOnUnPlanListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnUnPlanListDAOTarget"
 * @spring.txbn id="anOnUnPlanListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnUnPlanListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnOnUnPlanListDAO
{
	public List findUnPlanList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String lang = String.valueOf(map.get("lang"));
    	String startDate = String.valueOf(map.get("startDate"));
    	String endDate = String.valueOf(map.get("endDate"));
    	String deptId = String.valueOf(map.get("deptId"));
    	String wkctrId = String.valueOf(map.get("wkctrId"));
    	String eqctgType = String.valueOf(map.get("eqctgType"));
    	String eqlocId = String.valueOf(map.get("eqlocId"));
    	String wkorId = String.valueOf(map.get("wkorId"));
    	String equipDesc = String.valueOf(map.get("equipDesc"));
    	String empId = String.valueOf(map.get("empId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("WITH eqipInfo AS (				");
        query.append("    SELECT a.equip_id,			");
        query.append("           a.wkor_id,				");
        query.append("           b.item_no,				");
        query.append("           a.comp_no,				");
        query.append("           b.sub_mng_id,			");
        query.append("           b.eqctg_id,			");
        query.append("           b.eqloc_id,			");
        query.append("           (SELECT x.full_desc FROM TAEQLOC x WHERE x.comp_no = b.comp_no AND x.eqloc_id = b.eqloc_id) eqloc_desc,	");
        query.append("           b.old_eq_no,			");
        query.append("           b.description ,		");
        query.append("           b.eqctg_type			");
        query.append("FROM  TAWOEQUIP a, TAEQUIPMENT b	");
        query.append("     WHERE a.comp_no = b.comp_no	");
        query.append("     AND a.equip_id = b.equip_id	");
        query.append("		AND b.is_last_version='Y')	");
        query.append("SELECT a.comp_no																					AS COMPNO		");
    	query.append("		,a.wkor_id																					AS WKORID		");
    	query.append("		,a.description																				AS WODESC		");
    	query.append("		,a.wo_no																					AS WONO			");
    	query.append("		,a.wo_type																					AS WOTYPE		");
        query.append("		,dbo.SFACODE_TO_DESC(a.wo_type,'WO_TYPE','SYS','','"+lang+"')									AS WOTYPEDESC	");
    	query.append("		,a.pm_type																					AS PMTYPE		");
        query.append("		,dbo.SFACODE_TO_DESC(a.pm_type,'PM_TYPE','SYS','','"+lang+"')									AS PMTYPEDESC	");
    	query.append("		,a.wkor_date																				AS WKORDATE		");
    	query.append("		,a.wo_status																				AS WO_STATUS	");
        query.append("		,dbo.SFACODE_TO_DESC(a.wo_status,'WO_STATUS','SYS','','"+lang+"')								AS WOSTATUSDESC	");
    	query.append("		,(SELECT top 1 x.equip_id FROM eqipInfo x WHERE x.wkor_id = a.wkor_id) 				AS EQUIPID		");
    	query.append("		,(SELECT top 1 x.item_no FROM eqipInfo x WHERE x.wkor_id = a.wkor_id) 				AS EQUIPNO		");
    	query.append("		,(SELECT top 1 x.description FROM eqipInfo x WHERE x.wkor_id = a.wkor_id) 			AS EQUIPDESC	");
    	query.append("		,a.start_date 																				AS STARTDATE	");
        query.append("		,a.start_time 																				AS STARTTIME	");
        query.append("		,a.end_date 																				AS ENDDATE		");
        query.append(" 		,a.end_time 																				AS ENDTIME		");
        query.append(" 		,a.dept_id 																					AS DEPTID		");
        query.append(" 		,(SELECT x.description FROM TADEPT x WHERE x.comp_no = a.comp_no AND x.dept_id = a.dept_id) AS DEPTDESC		");
        query.append(" 		,a.emp_id 																					AS EMPID		");
        query.append(" 		,(SELECT x.emp_name FROM TAEMP x WHERE x.comp_no = a.comp_no AND x.emp_id = a.emp_id) 		AS EMPDESC		");
        query.append(" 		,a.perform 																					AS PERFORM		");
    	query.append("		,(SELECT count(1) FROM TAWOCRAFT x WHERE x.comp_no = a.comp_no AND x.wkor_id = a.wkor_id) 	AS WOCRAFTCNT	");
    	query.append("		,(SELECT count(1) FROM TAWOPARTS x WHERE x.comp_no = a.comp_no AND x.wkor_id = a.wkor_id) 	AS WOPARTSCNT	");
    	query.append("		,(SELECT count(*) FROM tadocdata WHERE doc_id IN (SELECT x.doc_id FROM TAOBJDOC x WHERE x.comp_no = a.comp_no 												");
    	query.append("											AND x.object_id = a.wkor_id AND object_type='WORESULT'))	AS WOPHOTOCNT	");
    	query.append("		,(SELECT top 1 x.eqloc_id FROM eqipInfo x WHERE x.wkor_id = a.wkor_id) 				AS EQLOCID		");
    	query.append("		,(SELECT top 1 x.eqloc_desc FROM eqipInfo x WHERE x.wkor_id = a.wkor_id) 			AS EQLOCDESC	");
    	query.append("FROM TAWORKORDER a																								");
    	query.append("WHERE 1=1																											");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.IS_DELETED", "N");
    	query.getAndQuery("a.emp_id", empId);
		query.append("AND a.wo_status IN ('P','PPWDA','PPWRA','PPWOA','PRW','PRWDA','PRWRA','PRWOA')	");
    	query.append("  and a.wo_type NOT IN ('PMW','PMI','PMC')																		");
    	query.getAndQuery("a.wkor_id", wkorId);
    	query.getAndDateQuery("a.wkor_date", startDate, endDate);
    	query.append("  and a.wkor_id IN (SELECT wkor_id FROM eqipInfo)									");
    	
    	query.getDeptLevelQuery("a.dept_id", deptId, "", compNo);
    	query.getWkCtrLevelQuery("a.wkctr_id", wkctrId, "", compNo);
    	
    	if (!eqctgType.equals("null") && !"".equals(eqctgType))
        {
    		query.append("AND a.wkor_id IN (						");
    		query.append("					SELECT x.wkor_id		");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.getStringEqualQuery("x.eqctg_type", eqctgType);
    		query.append("			)								");
        }
    	if (!eqlocId.equals("null") && !"".equals(eqlocId))
        {
    		query.append("AND a.wkor_id IN (						");
    		query.append("					SELECT x.wkor_id		");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
        	query.getEqLocLevelQuery("x.eqloc_id", eqlocId, "", compNo);
    		query.append("			)								");
    	}
    	if (!equipDesc.equals("null") && !"".equals(equipDesc))
        {
    		query.append("AND a.wkor_id IN (						");
    		query.append("					SELECT x.wkor_id		");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getLikeQuery("x.description+x.item_no", equipDesc);
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.append("			)								");
        }
    	return getJdbcTemplate().queryForList(query.toString());
    } 
	
	public int deleteWoFail(Map map) throws Exception
    {
		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TAWOFAIL			");
        query.append("WHERE 1=1						");
        query.getAndQuery("comp_no", convertString(map.get("compNo")));
        query.getAndQuery("wkor_id", convertString(map.get("wkorId")));
        query.getAndQuery("wofail_id", convertString(map.get("woFailId")));
        
        return getJdbcTemplate().update(query.toString());
    }
	
	public int deleteUnPlan(Map map) throws Exception
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("DELETE FROM TAWORKORDER		");
        query.append("WHERE comp_no = ?				");
        query.append("AND wkor_id   = ?				");
        
        objects = new Object[] {
        		convertString(map.get("compNo"))
        		,convertString(map.get("wkorId"))
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	
	public int insertUnPlan(Map map) throws Exception
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("INSERT INTO TAWORKORDER(                                      ");
        query.append("     COMP_NO, WKOR_ID, WO_NO,                                 ");
        query.append("     DESCRIPTION, WO_STATUS, WO_TYPE, PM_TYPE,                ");
        query.append("     START_DATE, START_TIME, END_DATE, END_TIME,              ");
        query.append("     WORK_TIME,                                               ");
        query.append("     DEPT_ID, EMP_ID, PERFORM,                                ");
        query.append("     PM_ID, PMSCHED_ID, WO_GEN_TYPE, WOPOINT_ID,              ");
        query.append("     UPD_DATE, UPD_BY, SELF_VENDOR_TYPE, VENDOR_ID,           ");
        query.append("     P_WKOR_ID, WKOR_DATE, SHIFT_TYPE, TOT_AMT,               ");
        query.append("     PMACTION, EQLOC_ID, WKCTR_ID, CLOSE_ID,                  ");
        query.append("     CLOSE_DATE,IS_DELETED                                    ");
        query.append("      )                                                       ");
        query.append("VALUES (                                                      ");
        query.append("     ?,?,?,                                                   ");
        query.append("     ?,?,?,?,                                                 ");
        query.append("     ?,?,?,?,                                                 ");
        query.append("     datediff(MI, CONVERT(DATETIME,STUFF(STUFF(STUFF(?+?+''+'00',13,0,':'),11,0,':'),9,0,' ')),CONVERT(DATETIME,STUFF(STUFF(STUFF(?+?+''+'00',13,0,':'),11,0,':'),9,0,' '))),	");
        query.append("     ?,?,?,                                                   ");
        query.append("     ?,?,?,?,                                                 ");
        query.append("     ?,?,?,?,                                                 ");
        query.append("     ?,?,?,?,                                                 ");
        query.append("     ?,?,?,?,                                                 ");
        query.append("     ?,?                                                      ");
        query.append("     )                                                        ");
        
        objects = new Object[] {
        		convertString(map.get("compNo"))
        		,convertString(map.get("wkorId"))
        		,convertString(map.get("wkorId"))
        		,convertString(map.get("woDesc"))
        		,"P"
        		,convertString(map.get("woType"))
        		,convertString(map.get("pmType"))
        		,convertString(map.get("startDate"))
        		,convertString(map.get("startTime"))
        		,convertString(map.get("endDate"))
        		,convertString(map.get("endTime"))
        		,convertString(map.get("startDate"))
        		,convertString(map.get("startTime"))
        		,convertString(map.get("endDate"))
        		,convertString(map.get("endTime"))
        		,convertString(map.get("deptId"))
        		,convertString(map.get("empId"))
        		,convertString(map.get("perform"))
        		,""
        		,""
                ,"WORSLT"
        		,""
        		,DateUtil.getDate()
        		,convertString(map.get("userId"))
        		,""
        		,""
        		,""
        		,convertString(map.get("wkorDate"))
        		,convertString(map.get("shiftType"))
        		,""
        		,""
        		,""
        		,convertString(map.get("wkCtrId"))
        		,""
        		,""
        		,"N"
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	public int updateUnPlan(Map map) throws Exception
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAWORKORDER SET                                       ");
        query.append("       DESCRIPTION            = ?                            ");
        query.append("       ,WO_TYPE               = ?                            ");
        query.append("       ,PM_TYPE               = ?                            ");
        query.append("       ,WKOR_DATE             = ?                            ");
        query.append("       ,START_DATE            = ?                            ");
        query.append("       ,START_TIME            = ?                            ");
        query.append("       ,END_DATE              = ?                            ");
        query.append("       ,END_TIME              = ?                            ");
        query.append("       ,WORK_TIME = datediff(MI, CONVERT(DATETIME,STUFF(STUFF(STUFF(?+?+''+'00',13,0,':'),11,0,':'),9,0,' ')),CONVERT(DATETIME,STUFF(STUFF(STUFF(?+?+''+'00',13,0,':'),11,0,':'),9,0,' '))) ");
        query.append("       ,PERFORM               = ?                            ");
        query.append("       ,EMP_ID                = ?                            ");
        query.append("WHERE COMP_NO    = ?                                         ");
        query.append("  AND WKOR_ID    = ?                                         ");
        
        objects = new Object[] {
        		convertString(map.get("woDesc"))
        		,convertString(map.get("woType"))
        		,convertString(map.get("pmType"))
        		,convertString(map.get("wkorDate"))
        		,convertString(map.get("startDate"))
        		,convertString(map.get("startTime"))
        		,convertString(map.get("endDate"))
        		,convertString(map.get("endTime"))
        		,convertString(map.get("startDate"))
        		,convertString(map.get("startTime"))
        		,convertString(map.get("endDate"))
        		,convertString(map.get("endTime"))
        		,convertString(map.get("perform"))
        		,convertString(map.get("empId"))
        		,convertString(map.get("compNo"))
        		,convertString(map.get("wkorId"))
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	
	public List findWoFailList(Map map) throws Exception
    {
		String compNo 				= String.valueOf(map.get("compNo"));
		String lang 				= String.valueOf(map.get("lang"));
    	String wkorId 				= String.valueOf(map.get("wkorId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT													");
        query.append("         a.wofail_id	AS ID								");
        query.append("         ,a.comp_no 	AS COMP_NO							");
        query.append("         ,a.wofail_id AS WOFAILID							");
        query.append("         ,(SELECT											");
        query.append("				'['+x.failure_no+'] '+(SELECT y.key_name FROM TALANG y		");
        query.append("                  WHERE y.key_type = x.key_type			");
        query.append("                  AND   y.key_no = x.key_no				");
        query.append("                  AND   y.lang = '" + lang + "'			");
        query.append("                  )										");
        query.append("              FROM TAFAILURE x							");
        query.append("              WHERE x.fail_type='CA'						");
        query.append("              AND x.is_use = 'Y'							");
        query.append("              AND x.failure_id = a.ca_cd) AS CACDDESC		");
        query.append("         ,a.ca_desc AS CADESC                             ");
        query.append("         ,a.re_cd AS RECD                                 ");
        query.append("         ,(SELECT                                      	");
        query.append("                  '['+x.failure_no+'] '+(SELECT y.key_name FROM TALANG y     ");
        query.append("                  WHERE y.key_type = x.key_type        	");
        query.append("                  AND   y.key_no = x.key_no            	");
        query.append("                  AND   y.lang = '" + lang + "'           ");
        query.append("                  )                                    	");
        query.append("              FROM TAFAILURE x                         	");
        query.append("              WHERE x.fail_type='RE'                   	");
        query.append("              AND x.is_use = 'Y'                       	");
        query.append("              AND x.failure_id = a.re_cd) AS RECDDESC     ");
        query.append("         ,a.re_desc AS REDESC                             ");
        query.append("         ,a.mo_cd AS MOCD                                 ");
        query.append("         ,(SELECT                                      	");
        query.append("                  '['+x.failure_no+'] '+(SELECT y.key_name FROM TALANG y     ");
        query.append("                  WHERE y.key_type = x.key_type        	");
        query.append("                  AND   y.key_no = x.key_no            	");
        query.append("                  AND   y.lang = '" + lang + "'           ");
        query.append("                  )                                    	");
        query.append("              FROM TAFAILURE x                         	");
        query.append("              WHERE x.fail_type='MO'                   	");
        query.append("              AND x.is_use = 'Y'                       	");
        query.append("              AND x.failure_id = a.mo_cd) AS MOCDDESC     ");
        query.append("         ,a.mo_desc AS MODESC                             ");
        query.append("         ,a.eqdn_start_date AS EQDNSTARTDATE				");
        query.append("         ,a.eqdn_start_time AS EQDNSTARTTIME				");
        query.append("         ,a.eqdn_end_date AS EQDNENDDATE					");
        query.append("         ,a.eqdn_end_time AS EQDNENDTIME					");
        query.append("         ,a.eqdn_work_time AS EQDNWORKTIME				");
        query.append("         ,a.lndn_start_date AS LNDNSTARTDATE				");
        query.append("         ,a.lndn_start_time AS LNDNSTARTTIME				");
        query.append("         ,a.lndn_end_date AS LNDNENDDATE					");
        query.append("         ,a.lndn_end_time AS LNDNENDTIME					");
        query.append("         ,a.lndn_work_time AS LNDNWORKTIME				");
        query.append("         ,a.eqasmb_id AS EQASMBID							");
        query.append("         ,(SELECT aa.full_desc FROM TAEQASMB aa WHERE aa.comp_no = a.comp_no AND aa.eqasmb_id = a.eqasmb_id) AS EQASMBDESC	");
        query.append("FROM TAWOFAIL a											");
        query.append("WHERE 1=1													");
        query.getAndQuery("a.comp_no",compNo);
        query.getAndQuery("a.wkor_id",wkorId);
    	
    	
    	return getJdbcTemplate().queryForList(query.toString());
    } 
	public int insertWoFailList(Map map) throws Exception
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
		Object[] objects;
		
		query.append("INSERT INTO TAWOFAIL(                                                           ");
        query.append("     COMP_NO, WOFAIL_ID, WKOR_ID, CA_CD, RE_CD                                  ");
        query.append("     ,MO_CD, EQDN_START_DATE, EQDN_START_TIME, EQDN_END_DATE, EQDN_END_TIME     ");
        query.append("     ,EQASMB_ID                                                                 ");
        query.append("     )                                                                          ");
        query.append("VALUES (                                                                        ");
        query.append("     ?,next value for SQAWOFAIL_ID,?,?,?                                        ");
        query.append("    ,?,?,?,?,?                                                                  ");
        query.append("    ,?                                                                          ");
        query.append("         )                                                                      ");
        
        objects = new Object[] {
        		convertString(map.get("compNo"))
        		,convertString(map.get("wkorId"))
        		,convertString(map.get("caCd"))
        		,convertString(map.get("reCd"))
        		,convertString(map.get("moCd"))
        		,convertString(map.get("eqdnStartDate"))
        		,convertString(map.get("eqdnStartTime"))
        		,convertString(map.get("eqdnEndDate"))
        		,convertString(map.get("eqdnEndTime"))
        		,convertString(map.get("eqAsmbId"))
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	public int updateWoFailList(Map map) throws Exception
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
		Object[] objects;
		
		query.append("UPDATE TAWOFAIL SET                                      ");
        query.append("       CA_CD                  = ?                        ");
        query.append("       ,RE_CD                 = ?                        ");
        query.append("       ,MO_CD                 = ?                        ");
        query.append("       ,EQDN_START_DATE       = ?                        ");
        query.append("       ,EQDN_START_TIME       = ?                        ");
        query.append("       ,EQDN_END_DATE         = ?                        ");
        query.append("       ,EQDN_END_TIME         = ?                        ");
        query.append("       ,EQASMB_ID             = ?                        ");
        query.append("WHERE COMP_NO    = ?                                     ");
        query.append("  AND WKOR_ID    = ?                                     ");
        
        objects = new Object[] {
        		convertString(map.get("caCd"))
        		,convertString(map.get("reCd"))
        		,convertString(map.get("moCd"))
        		,convertString(map.get("eqdnStartDate"))
        		,convertString(map.get("eqdnStartTime"))
        		,convertString(map.get("eqdnEndDate"))
        		,convertString(map.get("eqdnEndTime"))
        		,convertString(map.get("eqAsmbId"))
        		,convertString(map.get("compNo"))
        		,convertString(map.get("wkorId"))
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}