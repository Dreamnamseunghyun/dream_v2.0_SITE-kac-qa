package intf.dream.android.online.pmi.routine.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.DateUtil;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import intf.dream.android.online.pmi.routine.dao.AnOnPmiRoutineListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnPmiRoutineListDAOTarget"
 * @spring.txbn id="anOnPmiRoutineListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnPmiRoutineListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnOnPmiRoutineListDAO
{
	public List findPmiRoutineList(Map map) throws Exception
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
    	String pminslistId = String.valueOf(map.get("pminslistId"));
    	String equipDesc = String.valueOf(map.get("equipDesc"));
    	String empId = String.valueOf(map.get("empId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("WITH eqipInfo AS (																								");
        query.append("		SELECT a.equip_id																							");
        query.append("				,a.pm_id																							");
        query.append("				,b.item_no																							");
        query.append("				,a.comp_no																							");
        query.append("				,b.sub_mng_id																						");
        query.append("				,b.eqctg_id																							");
        query.append("				,b.eqloc_id																							");
        query.append("				,b.old_eq_no																						");
        query.append("				,b.description																						");
        query.append("				,b.eqctg_type																						");
        query.append("FROM  TAPMEQUIP a INNER JOIN TAEQUIPMENT b																		");
        query.append("ON a.comp_no = b.comp_no																							");
        query.append("AND a.equip_id = b.equip_id																						");
        query.append("AND b.is_last_version='Y')																						");
        query.append("SELECT a.comp_no																						AS COMPNO	");
    	query.append("		,a.pminssched_id																			AS PMINSSCHEDID	");
    	query.append("		,a.pminslist_id																				AS PMINSLISTID	");
    	query.append("		,b.description																					AS WODESC	");
    	query.append("		,a.pminslist_id																					AS WONO		");
    	query.append("		,b.wo_type																						AS WOTYPE	");
        query.append("		,dbo.SFACODE_TO_DESC(b.wo_type,'WO_TYPE','SYS','','"+lang+"')									AS WOTYPEDESC	");
    	query.append("		,b.pm_type																						AS PMTYPE	");
        query.append("		,dbo.SFACODE_TO_DESC(b.pm_type,'PM_TYPE','SYS','','"+lang+"')									AS PMTYPEDESC	");
    	query.append("		,a.wkor_date																				AS WKORDATE		");
    	query.append("		,a.pmsched_status																			AS WOSTATUS		");
        query.append("		,dbo.SFACODE_TO_DESC(a.pmsched_status,'PMSCHED_STATUS','SYS','','"+lang+"')						AS WOSTATUSDESC	");
    	query.append("		,b.schedule_type																			AS SCHEDULETYPE	");
        query.append("		,dbo.SFACODE_TO_DESC(b.schedule_type,'SCHEDULE_TYPE','SYS','','"+lang+"')					AS SCHEDULETYPEDESC	");
    	query.append("		,b.period_type																				AS PERIODTYPE	");
        query.append("		,dbo.SFACODE_TO_DESC(b.period_type,'PERIOD_TYPE','SYS','','"+lang+"')						AS PERIODTYPEDESC	");
    	query.append("		,b.cycle																						AS CYCLE	");
    	query.append("		,(SELECT top 1 x.item_no FROM eqipInfo x WHERE x.pm_id = b.pm_id ) 						AS EQUIPNO	");
    	query.append("		,(SELECT top 1 x.description FROM eqipInfo x WHERE x.pm_id = b.pm_id ) 				AS EQUIPDESC	");
    	query.append("		,(SELECT count(*) FROM TAPMINSPOINT x WHERE x.comp_no = a.comp_no AND x.pminslist_id = a.pminslist_id AND x.is_saved = 'Y') AS COMPLETEDCNT	");
    	query.append("		,(SELECT count(*) FROM TAPMPOINT x WHERE x.comp_no = a.comp_no AND x.pm_id = a.pm_id) AS POINTTOTALCNT		");
    	query.append("		,'' 																						AS STARTDATE	");
        query.append("		,'' 																						AS STARTTIME	");
        query.append("		,'' 																						AS ENDDATE		");
        query.append(" 		,'' 																						AS ENDTIME		");
    	query.append("		,b.pm_id																					AS PMID			");
    	query.append("FROM TAPMINSLIST a, TAPMLST b																						");
    	query.append("WHERE a.comp_no = b.comp_no																						");
    	query.append("AND a.pm_id = b.pm_id																								");
    	query.append("AND b.is_last_version='Y'																							");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.pm_id", pmId);
    	query.getStringEqualQuery("a.pminslist_id", pminslistId);
    	query.getStringEqualQuery("a.PMSCHED_STATUS", "S");
    	query.getStringEqualQuery("a.IS_DELETED", "N");
    	query.getStringEqualQuery("b.wo_type", "PMI");
    	query.getStringEqualQuery("b.pm_type", "RINS");
    	query.getStringEqualQuery("b.is_active", "Y");
    	query.append("  and a.WKOR_DATE >= (case when b.period_type in('Y', 'M') then  CONVERT(varchar(6), '"+startDate+"')+'01'								");
    	query.append("                           when b.period_type = 'W' then  CONVERT(varchar,DATEADD(wk, DATEDIFF(d, 0, CONVERT (DATETIME, '"+startDate+"')) / 7  , 0),112)			");
    	query.append("                           when b.period_type = 'D'  then '"+startDate+"'																	");
    	query.append("                      end)																												");
    	query.append("  and a.WKOR_DATE <=  '"+endDate+"'																										");
    	query.append("  and b.pm_id IN (SELECT pm_id FROM eqipInfo)									");
    	if (!empId.equals("null") && !"".equals(empId))
        {
    		query.getAndQuery("a.emp_id", empId);
        }
    	query.getDeptLevelQuery("a.dept_id", deptId, "", compNo);
    	query.getWkCtrLevelQuery("a.wkctr_id", wkctrId, "", compNo);
    	
    	if (!eqctgType.equals("null") && !"".equals(eqctgType))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.getStringEqualQuery("x.eqctg_type", eqctgType);
    		query.append("			)								");
        }
    	if (!eqlocId.equals("null") && !"".equals(eqlocId))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
        	query.getEqLocLevelQuery("x.eqloc_id", eqlocId, "", compNo);
    		query.append("			)								");
    	}
    	if (!equipDesc.equals("null") && !"".equals(equipDesc))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getLikeQuery("x.description+x.item_no", equipDesc);
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.append("			)								");
        }
        return getJdbcTemplate().queryForList(query.toString());
    } 
	
	public List findPointList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String lang = String.valueOf(map.get("lang"));
		String pminslistId = String.valueOf(map.get("pminslistId"));
		String pmId = String.valueOf(map.get("pmId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT 																	");
        query.append("		x.comp_no 									AS COMPNO				");
        query.append("		,y.pminslist_id 							AS PMINSLISTID			");
        query.append("		,y.pminspoint_id 							AS PMINSPOINTID			");
        query.append("		,x.pm_point_id								AS PMPOINTID			");
        query.append("		,y.pm_point_rslt_status 					AS PMPOINTRSLTSTATUS	");
        query.append("		,dbo.SFACODE_TO_DESC(y.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','"+lang+"')	AS PMPOINTRSLTSTATUSDESC	");
        query.append("		,y.result_value 							AS RESULTVALUE			");
        query.append("		,x.step_num									AS STEPNUM				");
        query.append("		,x.check_point 								AS CHECK_POINT			");
        query.append("		,x.check_method 							AS CHECKMETHOD			");
        query.append("		,x.fit_basis 								AS FITBASIS				");
        query.append("		,x.check_type 								AS CHECKTYPE			");
        query.append("		,x.check_min 								AS CHECKMIN				");
        query.append("		,x.check_basis_val 							AS CHECKBASISVAL		");
        query.append("		,x.check_max 								AS CHECKMAX				");
        query.append("		,x.uom 										AS UOM					");
        query.append("		,CASE WHEN y.pminspoint_id is null THEN 'P' ELSE 'C' END AS STATUS				");
        query.append("		,dbo.SFACODE_TO_DESC(CASE WHEN y.pminspoint_id is null THEN 'P' ELSE 'C' END,'WO_STATUS','SYS','','"+lang+"')	AS STATUSDESC	");
        query.append("		,y.remark 									AS REMARK				");
    	query.append("		,(SELECT count(1)																							");
    	query.append("				FROM TADOCDATA aa INNER JOIN TADOCUMENT bb															");
    	query.append("				ON aa.comp_no = bb.comp_no																			");
    	query.append("				AND aa.doc_id = bb.doc_id																			");
    	query.append("				WHERE 1=1																							");
    	query.append("				AND aa.file_ext IN (SELECT value											");
    	query.append("						FROM dbo.SPLIT_STR_TO_TABLE((select value$ from taconfig where comp_no = '"+compNo+"'		");
    	query.append("														AND name='IMG_FILE_TYPE'),',') )											");
    	query.getStringEqualQuery("aa.comp_no", compNo);
    	query.append("				AND aa.doc_id IN (																					");
    	query.append("						SELECT doc_id																				");
    	query.append("						FROM TAOBJDOC																				");
    	query.append("						WHERE 1=1																					");
    	query.getStringEqualQuery("comp_no", compNo);
    	query.getStringEqualQuery("object_type", "PM_ROUTINE_POINT");
    	query.append("						AND object_id = y.pminspoint_id																");
    	query.append("			))																						AS PHOTOCNT		");
        query.append("FROM TAPMPOINT x LEFT OUTER JOIN 											");
        query.append("(SELECT * FROM TAPMINSPOINT WHERE 1=1										");
        query.getAndQuery("pminslist_id",pminslistId);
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
		String pminslistId = String.valueOf(map.get("pminslistId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT 																	");
        query.append("		x.comp_no 									AS COMPNO				");
        query.append("		,x.pminslist_id 							AS PMINSLISTID			");
        query.append("		,x.pminspoint_id 							AS PMINSPOINTID			");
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
        query.append("		,CASE WHEN x.pminspoint_id is null THEN 'P' ELSE 'C' END			AS STATUS				");
        query.append("		,dbo.SFACODE_TO_DESC(CASE WHEN x.pminspoint_id is null THEN 'P' ELSE 'C' END,'WO_STATUS','SYS','','"+lang+"')	AS STATUSDESC	");
        query.append("		,x.remark 									AS REMARK				");
        query.append("FROM TAPMINSPOINT x INNER JOIN 											");
        query.append("	TAPMPOINT y																		");
        query.append("ON x.comp_no = y.comp_no													");
        query.append("AND x.pm_point_id = y.pm_point_id											");
        query.append("WHERE 1=1																	");
        query.getAndQuery("x.comp_no",compNo);
        query.getAndQuery("y.pm_point_id",pmPointId);
        query.getAndQuery("x.pminslist_id",pminslistId);
        query.append("ORDER BY y.step_num														");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
	public List findWoPointCount(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String pminslistId = String.valueOf(map.get("pminslistId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT 																	");
        query.append("		count(*) AS count													");
        query.append("FROM TAPMINSPOINT															");
        query.append("WHERE 1=1																	");
        query.getAndQuery("x.comp_no",compNo);
        query.getAndQuery("x.pminslist_id",pminslistId);
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
	public List findStatus(Map map) throws Exception
    {
		String compNo = convertString(map.get("compNo"));
		String pminslistId = convertString(map.get("pminslistId"));
		String pmId   = convertString(map.get("pmId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT 												");
        query.append("		CASE	(SELECT count(1)  						");
        query.append("				FROM TAPMPOINT							");
        query.append("				WHERE 1=1								");
        query.append("				AND comp_no = '"+compNo+"'				");
        query.append("				AND pm_id = "+pmId+")					");
        query.append("			WHEN	(SELECT count(1)  					");
        query.append("				FROM TAPMINSPOINT						");
        query.append("				WHERE 1=1								");
        query.append("				AND comp_no = '"+compNo+"'				");
        query.append("				AND pminslist_id = "+pminslistId+"		");
        query.append("				AND is_saved = 'Y'						");
        query.append("				AND pm_point_rslt_status is not null)	");
        query.append("			THEN 'C'									");
        query.append("			ELSE 'P'									");
        query.append("			END STATUS									");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
	public int updateIsStarted(Map map) throws Exception
	{
		
		QuerySqlBuffer query = new QuerySqlBuffer();
	    Object[] objects;
	
	    query.append("UPDATE TAPMINSLIST SET			");
	    query.append("       start_date		= ?			");
	    query.append("       ,start_time	= ?			");
	    query.append("       ,is_started	= ?			");
	    query.append("WHERE COMP_NO	= ?					");
	    query.append("  AND pminslist_id	= ?			");
	    
	    objects = new Object[] {
	    		convertString(map.get("startDate"))
	    		,convertString(map.get("startTime"))
	    		,"Y"
	    		,convertString(map.get("compNo"))
	    		,convertString(map.get("pminslistId"))
	    };
	
	    return getJdbcTemplate().update(query.toString(), getObject(objects));
	}
	public int insertPoint(Map map) throws Exception
    {
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("INSERT INTO TAPMINSPOINT (                                                  ");
        query.append("       COMP_NO, PMINSPOINT_ID, PMINSLIST_ID,PMINSSCHED_ID, PM_POINT_ID,     ");
        query.append("       PM_POINT_RSLT_STATUS, RESULT_VALUE, REMARK,IS_SAVED                  ");
        query.append("       )                                                                    ");
        query.append("VALUES                                                                      ");
        query.append("(                                                                           ");
        query.append("      ?,?,?,?,                                                              ");
        query.append("      ?,?,?,?,?                                                             ");
        query.append(")                                                                           ");
        
        objects = new Object[] {
        		convertString(map.get("compNo"))
        		,convertString(map.get("pminspointId"))
        		,convertString(map.get("pminslistId"))
        		,convertString(map.get("pminsschedId"))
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

        query.append("UPDATE TAPMINSPOINT SET                                    ");
        query.append("       PM_POINT_RSLT_STATUS = ?                            ");
        query.append("       ,RESULT_VALUE        = ?                            ");
        query.append("       ,REMARK              = ?                            ");
        query.append("       ,IS_SAVED            = ?                            ");
        query.append("WHERE COMP_NO    = ?                                       ");
        query.append("  AND PMINSLIST_ID    = ?                                  ");
        query.append("  AND PMINSPOINT_ID = ?                                    ");
        query.append("  AND PM_POINT_ID = ?                                      ");
        
        objects = new Object[] {
        		convertString(map.get("resultStatus"))
        		,convertString(map.get("resultVal"))
        		,convertString(map.get("remark"))
        		,"Y"
        		,convertString(map.get("compNo"))
        		,convertString(map.get("pminslistId"))
        		,convertString(map.get("pminspointId"))
        		,convertString(map.get("pmPointId"))
        };

        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
public int mergeAbnormalRslt(Map map) {
		
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("DECLARE @t1 TABLE(												");
		query.append("	COMP_NO NVARCHAR(1000)											");
		query.append("	,PMINSLIST_ID NVARCHAR(1000)									");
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
    	query.append("		AND 	a.PMINSLIST_ID = b.PMINSLIST_ID						");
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
    	query.append("		AND 	a.PMINSLIST_ID = b.PMINSLIST_ID						");
    	query.append("		AND 	a.PM_POINT_ID = b.PM_POINT_ID						");
		query.append("	END																");
		query.append("ELSE																");
		query.append("	BEGIN															");
		query.append("		INSERT INTO TAWONGPOINT										");
		query.append("			(comp_no,	wongpoint_id,			pm_point_id,	pmi_type,		pminspoint_id,							");
    	query.append("			pminsdlist_id,	pm_point_rslt_status,	pm_point_rep_status,	actual_date,	result_value,	remark	)	");
		query.append("		SELECT b.comp_no, 	next value for sqawongpoint_id,b.pm_point_id,	?,				?,							");
    	query.append("			b.pminsdlist_id,	b.pm_point_rslt_status,	b.pm_point_rslt_status,	?,b.result_value, b.remark				");
		query.append("		FROM @t1 b													");
		query.append("END																");
		
        Object[] objects = new Object[] {
                convertString(map.get("compNo"))
                ,convertString(map.get("pminslistId"))
                ,convertString(map.get("pmPointId"))
                ,convertString(map.get("resultStatus"))
                ,convertString(map.get("resultVal"))
                ,convertString(map.get("remark"))
                ,"RINS"
                ,convertString(map.get("pminspointId"))
                ,DateUtil.getDateTime("yyyyMMdd")
        };
        
    	return getJdbcTemplate().update(query.toString(), getObject(objects));

	}
	public int updateStartDate(Map map) throws Exception
    {
		
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSLIST SET		");
        query.append("       start_date		= ?		");
        query.append("       ,start_time	= ?		");
        query.append("WHERE COMP_NO	= ?				");
        query.append("  AND pminslist_id	= ?		");
        
        objects = new Object[] {
        		DateUtil.getDate()
        		,DateUtil.getDateTime("HH")+""+DateUtil.getDateTime("mm")
        		,convertString(map.get("compNo"))
        		,convertString(map.get("pminslistId"))
        };

        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	public int updateEndDate(Map map) throws Exception
    {
		
		QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSLIST SET									");
        query.append("       end_date		= ?									");
        query.append("       ,end_time		= ?									");
        query.append("       ,work_time		= CASE len(start_date+start_time) WHEN 12 THEN datediff(MI, CONVERT(DATETIME,STUFF(STUFF(STUFF(start_date+start_time+'00',13,0,':'),11,0,':'),9,0,' ')), getDate())	");
        query.append("       					ELSE ''  END					");
        query.append("WHERE COMP_NO	= ?											");
        query.append("  AND pminslist_id	= ?									");
        
        objects = new Object[] {
        		DateUtil.getDate()
        		,DateUtil.getDateTime("HH")+""+DateUtil.getDateTime("mm")
        		,convertString(map.get("compNo"))
        		,convertString(map.get("pminslistId"))
        };

        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	public String getWopointCount(Map map ) throws Exception
    {
		String compNo = convertString(map.get("compNo"));
		String pminslistId = convertString(map.get("pminslistId"));
		String pmId   = convertString(map.get("pmId"));
		
		QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(*)				");
        query.append("FROM TAPMINSPOINT x			");
        query.append("WHERE 1=1						");
        query.getAndQuery("x.comp_no",compNo);
        query.getAndQuery("x.is_saved","Y");
        query.getAndQuery("x.pminslist_id",pminslistId);
        
        return getJdbcTemplate().queryForInt(query.toString())+""; 
    }
	public String getPmpointCount(Map map ) throws Exception
    {
		String compNo = convertString(map.get("compNo"));
		String pminslistId = convertString(map.get("pminslistId"));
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
    	
    	query.append("UPDATE TAPMINSSCHED	 SET							");
    	query.append("	pmsched_status		= 'C'							");
    	query.append("	,actual_date		= ?								");
    	query.append("	,actual_time		= ?								");
    	query.append("	,check_by			= ?								");
    	query.append("WHERE pminssched_id	= ?								");
    	query.append("  AND comp_no			= ?								");
    	
    	Object[] objects = new Object[] {
    			convertString(map.get("actualDate")),
                convertString(map.get("actualTime")),
                convertString(map.get("userId")),
                convertString(map.get("pminsschedId")),
                convertString(map.get("compNo"))
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), getObject(objects));
	}
	public void updatePmPointSchedStatus(Map map) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSPOINT	 SET							");
    	query.append("	pmsched_status		= 'C'							");
    	query.append("	,is_saved			= 'Y'							");
    	query.append("WHERE pminssched_id	= ?								");
    	query.append("  AND comp_no			= ?								");
    	
    	Object[] objects = new Object[] {
                convertString(map.get("pminsschedId")),
                convertString(map.get("compNo"))
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), getObject(objects));
	}

    public int updatePminsList(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAPMINSLIST SET                     ");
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
        query.append("WHERE pminslist_id  = ?                     ");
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
                convertString(map.get("pminslistId")),
                convertString(map.get("compNo"))
        };

        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    

	public int executePmUpdate(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = convertString(map.get("compNo"));
        String pmId = convertString(map.get("pmId"));
        String pminsschedId = convertString(map.get("pminsschedId"));

        query.append("exec SP_PM_UPDATE_LASTCPLT_DATE '"+compNo+"', '"+pmId+"','"+pminsschedId+"' ;		");
      
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }

	@Override
	public int findRsltValueCnt(String compNo, String pminslistId) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String findWorkKind(String pmId) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
}