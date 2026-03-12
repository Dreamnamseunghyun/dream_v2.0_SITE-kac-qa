package intf.dream.android.online.count.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.dream.android.online.count.dao.AnOnCountListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnCountListDAOTarget"
 * @spring.txbn id="anOnCountListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnCountListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnOnCountListDAO
{
	public List findMainList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
    	String startDate = String.valueOf(map.get("startDate"));
    	String endDate = String.valueOf(map.get("endDate"));
    	String deptId = String.valueOf(map.get("deptId"));
    	String wkctrId = String.valueOf(map.get("wkctrId"));
    	String eqctgType = String.valueOf(map.get("eqctgType"));
    	String eqlocId = String.valueOf(map.get("eqlocId"));
    	String wcodeId = String.valueOf(map.get("wcodeId"));
    	String empId = String.valueOf(map.get("empId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("WITH eqipInfo AS (				");
        query.append("    SELECT a.equip_id,			");
        query.append("           a.pm_id,				");
        query.append("           0 wkor_id,				");
        query.append("           b.item_no,				");
        query.append("           a.comp_no,				");
        query.append("           b.sub_mng_id,			");
        query.append("           b.eqctg_id,			");
        query.append("           b.eqloc_id,			");
        query.append("           b.old_eq_no,			");
        query.append("           b.description ,		");
        query.append("           b.eqctg_type			");
        query.append("FROM  TAPMEQUIP a, TAEQUIPMENT b	");
        query.append("     WHERE a.comp_no = b.comp_no	");
        query.append("     AND a.equip_id = b.equip_id	");
        query.append("     AND b.is_last_version='Y'	");
        query.append("UNION ALL							");
        query.append("    SELECT a.equip_id,			");
        query.append("           0 pm_id,				");
        query.append("           a.wkor_id,				");
        query.append("           b.item_no,				");
        query.append("           a.comp_no,				");
        query.append("           b.sub_mng_id,			");
        query.append("           b.eqctg_id,			");
        query.append("           b.eqloc_id,			");
        query.append("           b.old_eq_no,			");
        query.append("           b.description ,		");
        query.append("           b.eqctg_type			");
        query.append("FROM  TAWOEQUIP a, TAEQUIPMENT b	");
        query.append("     WHERE a.comp_no = b.comp_no	");
        query.append("     AND a.equip_id = b.equip_id	");
        query.append("     AND b.is_last_version='Y')	");

        //작업요청 건수
    	query.append("SELECT count(*) count								");
    	query.append("FROM TAWOREQ a									");
        query.append("WHERE 1=1											");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.woreq_status", "WRT");
    	query.append("  and a.req_date >= '"+startDate+"'				");
    	query.append("  and a.req_date <=  '"+endDate+"'				");
    	query.append("UNION ALL											");
    	//요청접수 건수
    	query.append("SELECT count(*) count								");
    	query.append("FROM TAWOREQ a									");
        query.append("WHERE 1=1											");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.append("  and a.req_date >= '"+startDate+"'				");
    	query.append("  and a.req_date <=  '"+endDate+"'				");
    	query.getStringEqualQuery("a.woreq_status", "REQ");
//        query.append("AND a.woreq_status IN (SELECT cdsysd_no FROM TACDSYSD WHERE list_type='WOREQ_STATUS' AND param1= 'C')                           ");
    	query.append("UNION ALL											");
    	//분해점검 건수
    	query.append("SELECT count(*) count				");
    	query.append("FROM TAWORKORDER a, TAPMLST b		");
    	query.append("WHERE a.comp_no = b.comp_no		");
    	query.append("AND a.pm_id = b.pm_id				");
    	query.append("AND b.is_last_version='Y'			");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.wo_status", "P");
    	query.getStringEqualQuery("a.IS_DELETED", "N");
    	query.getStringEqualQuery("b.is_active", "Y");
    	query.getStringEqualQuery("b.wo_type", "PMI");
    	query.getStringEqualQuery("b.pm_type", "INS");
    	query.append("  and a.WKOR_DATE >= (case when b.period_type in('Y', 'M') then  CONVERT(varchar(6), '"+startDate+"')+'01'								");
    	query.append("                           when b.period_type = 'W' then  CONVERT(varchar,DATEADD(wk, DATEDIFF(d, 0, CONVERT (DATETIME, '"+startDate+"')) / 7  , 0),112)			");
    	query.append("                           when b.period_type = 'D'  then '"+startDate+"'																	");
    	query.append("                      end)																												");
    	query.append("  and a.WKOR_DATE <=  '"+endDate+"'																										");
    	query.append("  and b.pm_id IN (SELECT pm_id FROM eqipInfo)");
    	if (!empId.equals("null") && !"".equals(empId))
        {
    		query.getAndQuery("a.emp_id", empId);
        }
    	
    	query.getDeptLevelQuery("a.dept_id", deptId, "", compNo);
    	query.getWkCtrLevelQuery("a.wkctr_id", wkctrId, "", compNo);
    	
    	if (!"".equals(eqctgType) && !"null".equals(eqctgType))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.getStringEqualQuery("x.eqctg_type", eqctgType);
    		query.append("			)								");
        }
    	if (!"".equals(eqlocId) && !"null".equals(eqlocId))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
        	query.getEqLocLevelQuery("x.eqloc_id", eqlocId, "", compNo);
    		query.append("			)								");
    	}
    	query.append("UNION ALL	");
    	//일상점검 건수
    	query.append("SELECT count(*) count				");
    	query.append("FROM TAPMINSDLIST a, TAPMLST b	");
    	query.append("WHERE a.comp_no = b.comp_no		");
    	query.append("AND a.pm_id = b.pm_id				");
    	query.append("AND b.is_last_version='Y'			");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.PMSCHED_STATUS", "S");
    	query.getStringEqualQuery("a.IS_DELETED", "N");
    	query.getStringEqualQuery("b.is_active", "Y");
    	query.getStringEqualQuery("b.wo_type", "PMI");
    	query.getStringEqualQuery("b.pm_type", "DINS");
    	query.append("  and a.WKOR_DATE >=  '"+startDate+"'																										");
    	query.append("  and a.WKOR_DATE <=  '"+endDate+"'																										");
    	query.append("  and b.pm_id IN (SELECT pm_id FROM eqipInfo)");
    	if (!empId.equals("null") && !"".equals(empId))
        {
    		query.getAndQuery("a.emp_id", empId);
    		
        }
    	query.getDeptLevelQuery("a.dept_id", deptId, "", compNo);
    	query.getWkCtrLevelQuery("a.wkctr_id", wkctrId, "", compNo);
    	
    	if (!"".equals(eqctgType) && !"null".equals(eqctgType))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.getStringEqualQuery("x.eqctg_type", eqctgType);
    		query.append("			)								");
        }
    	if (!"".equals(eqlocId) && !"null".equals(eqlocId))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
        	query.getEqLocLevelQuery("x.eqloc_id", eqlocId, "", compNo);
    		query.append("			)								");
    	}
    	query.append("UNION ALL	");
    	//일상점검통합 건수
    	query.append("SELECT count(*) count				");
    	query.append("FROM TAPMINSDLIST a INNER JOIN TAPMLST b ON a.comp_no = b.comp_no AND a.pm_id = b.pm_id ");
    	query.append("         INNER JOIN TAPMINSDPOINT c ON a.pminsdlist_id = c.pminsdlist_id                ");
    	query.append("WHERE a.comp_no = b.comp_no		");
    	query.append("AND a.pm_id = b.pm_id				");
    	query.append("AND b.is_last_version='Y'			");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.PMSCHED_STATUS", "S");
    	query.getStringEqualQuery("a.IS_DELETED", "N");
    	query.getStringEqualQuery("b.is_active", "Y");
    	query.getStringEqualQuery("b.wo_type", "PMI");
    	query.getStringEqualQuery("b.pm_type", "DINS");
    	query.append("  and a.WKOR_DATE >=  '"+startDate+"'																										");
    	query.append("  and a.WKOR_DATE <=  '"+endDate+"'																										");
    	query.append("  and b.pm_id IN (SELECT pm_id FROM eqipInfo)");
    	if (!empId.equals("null") && !"".equals(empId))
        {
    		query.getAndQuery("a.emp_id", empId);
    		
        }
    	query.getDeptLevelQuery("a.dept_id", deptId, "", compNo);
    	query.getWkCtrLevelQuery("a.wkctr_id", wkctrId, "", compNo);
    	
    	if (!"".equals(eqctgType) && !"null".equals(eqctgType))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.getStringEqualQuery("x.eqctg_type", eqctgType);
    		query.append("			)								");
        }
    	if (!"".equals(eqlocId) && !"null".equals(eqlocId))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
        	query.getEqLocLevelQuery("x.eqloc_id", eqlocId, "", compNo);
    		query.append("			)								");
    	}
    	query.append("UNION ALL	");
    	
    	//Part Change 건수
    	query.append("SELECT count(*) count				");
    	query.append("FROM TAPMINSDLIST a, TAPMLST b	");
    	query.append("WHERE a.comp_no = b.comp_no		");
    	query.append("AND a.pm_id = b.pm_id				");
    	query.append("AND b.is_last_version='Y'			");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.PMSCHED_STATUS", "S");
    	query.getStringEqualQuery("a.IS_DELETED", "N");
    	query.getStringEqualQuery("b.is_active", "Y");
    	query.getStringEqualQuery("b.wo_type", "PMI");
    	query.getStringEqualQuery("b.pm_type", "CINS");
    	query.append("  and a.WKOR_DATE >=  '"+startDate+"'																									");
    	query.append("  and a.WKOR_DATE <=  '"+endDate+"'																										");
    	query.append("  and b.pm_id IN (SELECT pm_id FROM eqipInfo)");
    	if (!empId.equals("null") && !"".equals(empId))
        {
    		query.getAndQuery("a.emp_id", empId);
        }
    	query.getDeptLevelQuery("a.dept_id", deptId, "", compNo);
    	query.getWkCtrLevelQuery("a.wkctr_id", wkctrId, "", compNo);
    	if (!"".equals(eqctgType) && !"null".equals(eqctgType))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.getStringEqualQuery("x.eqctg_type", eqctgType);
    		query.append("			)								");
        }
    	if (!"".equals(eqlocId) && !"null".equals(eqlocId))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
        	query.getEqLocLevelQuery("x.eqloc_id", eqlocId, "", compNo);
    		query.append("			)								");
    	}
    	query.append("UNION ALL	");
    	
    	//정기점검건수
    	query.append("SELECT count(*) count				");
    	query.append("FROM TAPMINSLIST a, TAPMLST b	");
    	query.append("WHERE a.comp_no = b.comp_no		");
    	query.append("AND a.pm_id = b.pm_id				");
    	query.append("AND b.is_last_version='Y'			");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.PMSCHED_STATUS", "S");
    	query.getStringEqualQuery("a.IS_DELETED", "N");
    	query.getStringEqualQuery("b.is_active", "Y");
    	query.getStringEqualQuery("b.wo_type", "PMI");
    	query.getStringEqualQuery("b.pm_type", "RINS");
    	query.append("  and a.WKOR_DATE >= (case when b.period_type in('Y', 'M') then  CONVERT(varchar(6), '"+startDate+"')+'01'								");
    	query.append("                           when b.period_type = 'W' then  CONVERT(varchar,DATEADD(wk, DATEDIFF(d, 0, CONVERT (DATETIME, '"+startDate+"')) / 7  , 0),112)			");
    	query.append("                           when b.period_type = 'D'  then '"+startDate+"'																	");
    	query.append("                      end)																												");
    	query.append("  and a.WKOR_DATE <=  '"+endDate+"'																										");
    	query.append("  and b.pm_id IN (SELECT pm_id FROM eqipInfo)");
    	if (!empId.equals("null") && !"".equals(empId))
        {
    		query.getAndQuery("a.emp_id", empId);
        }
    	query.getDeptLevelQuery("a.dept_id", deptId, "", compNo);
    	query.getWkCtrLevelQuery("a.wkctr_id", wkctrId, "", compNo);
    	if (!"".equals(eqctgType) && !"null".equals(eqctgType))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.getStringEqualQuery("x.eqctg_type", eqctgType);
    		query.append("			)								");
        }
    	if (!"".equals(eqlocId) && !"null".equals(eqlocId))
        {
    		query.append("AND a.pm_id IN (							");
    		query.append("					SELECT x.pm_id			");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
        	query.getEqLocLevelQuery("x.eqloc_id", eqlocId, "", compNo);
    		query.append("			)								");
    	}
        
    	query.append("UNION ALL	");
    	
    	//순회점검검수
    	query.append("SELECT count(*) count				");
    	query.append("FROM TAPMPTRLSCHED a, TAPMLST b	");
    	query.append("WHERE a.comp_no = b.comp_no		");
    	query.append("AND a.pm_id = b.pm_id				");
    	query.append("AND b.is_last_version='Y'			");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.PMSCHED_STATUS", "S");
    	query.getStringEqualQuery("b.is_active", "Y");
    	query.getStringEqualQuery("b.wo_type", "PMI");
    	query.getStringEqualQuery("b.pm_type", "PINS");
    	query.append("  and a.SCHED_DATE >= (case when b.period_type in('Y', 'M') then  CONVERT(varchar(6), '"+startDate+"')+'01'								");
    	query.append("                           when b.period_type = 'W' then  CONVERT(varchar,DATEADD(wk, DATEDIFF(d, 0, CONVERT (DATETIME, '"+startDate+"')) / 7  , 0),112)			");
    	query.append("                           when b.period_type = 'D'  then '"+startDate+"'																	");
    	query.append("                      end)																												");
    	query.append("  and a.SCHED_DATE <=  '"+endDate+"'																										");
    	if (!empId.equals("null") && !"".equals(empId))
        {
    		query.append("AND a.pmptrlrsltlist_id IN ( SELECT x.pmptrlrsltlist_id					");
    		query.append("								FROM TAPMPTRLRSLTLIST x						");
    		query.append("								WHERE 1=1									");
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.getAndQuery("x.emp_id", empId);
    		query.append("								)											");
        }
    	query.getDeptLevelQuery("b.dept_id", deptId, "", compNo);
    	query.getWkCtrLevelQuery("b.wkctr_id", wkctrId, "", compNo);
    	query.append("UNION ALL	");
    	
    	//계획작업건수
    	query.append("SELECT count(*) count				");
    	query.append("FROM TAWORKORDER a				");
    	query.append("WHERE 1=1							");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.IS_DELETED", "N");
		query.append("AND a.wo_status IN ('P','PPWDA','PPWRA','PPWOA','PRW','PRWDA','PRWRA','PRWOA')	");
    	query.getStringEqualQuery("a.wo_type",   "PMW");
    	query.append("  and a.wkor_date >= '"+startDate+"'							");
    	query.append("  and a.wkor_date <=  '"+endDate+"'							");
    	query.append("  and a.wkor_id IN (SELECT wkor_id FROM eqipInfo)");
    	query.getAndQuery("a.emp_id", empId);
    	query.getDeptLevelQuery("a.dept_id", deptId, "", compNo);
    	query.getWkCtrLevelQuery("a.wkctr_id", wkctrId, "", compNo);
    	if (!"".equals(eqctgType) && !"null".equals(eqctgType))
        {
    		query.append("AND a.wkor_id IN (						");
    		query.append("					SELECT x.wkor_id		");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.getStringEqualQuery("x.eqctg_type", eqctgType);
    		query.append("			)								");
        }
    	if (!"".equals(eqlocId) && !"null".equals(eqlocId))
        {
    		query.append("AND a.wkor_id IN (						");
    		query.append("					SELECT x.wkor_id		");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
        	query.getEqLocLevelQuery("x.eqloc_id", eqlocId, "", compNo);
    		query.append("			)								");
    	}
        
    	query.append("UNION ALL	");
    	
    	//교정작업건수
    	query.append("SELECT count(*) count									");
    	query.append("FROM TAWORKORDER a INNER JOIN TAWOCALIB b				");
    	query.append("ON a.comp_no = b.comp_no								");
    	query.append("AND a.wkor_id = b.wkor_id								");
    	query.append("WHERE 1=1												");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.IS_DELETED", "N");
		query.append("AND a.wo_status IN ('P','PPWDA','PPWRA','PPWOA','PRW','PRWDA','PRWRA','PRWOA')	");
    	query.getStringEqualQuery("a.wo_type",   "PMC");
    	query.append("  and a.wkor_date >= '"+startDate+"'							");
    	query.append("  and a.wkor_date <=  '"+endDate+"'							");
    	query.append("  and a.wkor_id IN (SELECT wkor_id FROM eqipInfo)				");
    	query.getAndQuery("a.emp_id", empId);

    	query.getDeptLevelQuery("a.dept_id", deptId, "", compNo);
    	query.getWkCtrLevelQuery("a.wkctr_id", wkctrId, "", compNo);
    	if (!"".equals(eqctgType) && !"null".equals(eqctgType))
        {
    		query.append("AND a.wkor_id IN (						");
    		query.append("					SELECT x.wkor_id		");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.getStringEqualQuery("x.eqctg_type", eqctgType);
    		query.append("			)								");
        }
    	if (!"".equals(eqlocId) && !"null".equals(eqlocId))
        {
    		query.append("AND a.wkor_id IN (						");
    		query.append("					SELECT x.wkor_id		");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
        	query.getEqLocLevelQuery("x.eqloc_id", eqlocId, "", compNo);
    		query.append("			)								");
    	}
    	query.append("UNION ALL	");
    	
    	//돌발작업건수
    	query.append("SELECT count(*) count				");
    	query.append("FROM TAWORKORDER a				");
    	query.append("WHERE 1=1							");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.IS_DELETED", "N");
		query.append("AND a.wo_status IN ('P','PPWDA','PPWRA','PPWOA','PRW','PRWDA','PRWRA','PRWOA')	");
    	query.append("AND  a.wo_type NOT IN ('PMI','PMW','PMC')						");
    	query.append("  and a.wkor_date >= '"+startDate+"'							");
    	query.append("  and a.wkor_date <=  '"+endDate+"'							");
    	query.append("  and a.wkor_id IN (SELECT wkor_id FROM eqipInfo)				");
    	query.getAndQuery("a.emp_id", empId);

    	query.getDeptLevelQuery("a.dept_id", deptId, "", compNo);
    	query.getWkCtrLevelQuery("a.wkctr_id", wkctrId, "", compNo);
    	if (!"".equals(eqctgType) && !"null".equals(eqctgType))
        {
    		query.append("AND a.wkor_id IN (						");
    		query.append("					SELECT x.wkor_id		");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
    		query.getStringEqualQuery("x.eqctg_type", eqctgType);
    		query.append("			)								");
        }
    	if (!"".equals(eqlocId) && !"null".equals(eqlocId))
        {
    		query.append("AND a.wkor_id IN (						");
    		query.append("					SELECT x.wkor_id		");
    		query.append("					FROM eqipInfo x			");
    		query.append("					WHERE 1=1				");
    		query.getStringEqualQuery("x.comp_no", compNo);
        	query.getEqLocLevelQuery("x.eqloc_id", eqlocId, "", compNo);
    		query.append("			)								");
    	}
    	
    	query.append("UNION ALL							");
    	
    	//부품출고건수
    	query.append("SELECT count(*) count				");
    	query.append("FROM TAPTEMGISSLIST a INNER JOIN TAPARTS b												");
    	query.append("ON a.comp_no = b.comp_no																	");
    	query.append("AND a.part_id = b.part_id																	");
    	query.append("WHERE 1=1																					");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.ptemg_task_status", "W");
    	query.getStringEqualQuery("a.wcode_id", wcodeId);
    	query.append("  and a.issue_date >= '"+startDate+"'							");
    	query.append("  and a.issue_date <=  '"+endDate+"'							");
    	query.getAndQuery("a.issue_by", empId);
    	
    	query.getDeptLevelQuery("a.issue_dept", deptId, "", compNo);
    	
    	query.append("UNION ALL											");
    	
    	//현재고 건수
    	query.append("SELECT count(*) count								");
    	query.append("FROM TAPTSTOCK x INNER JOIN TAPARTS y				");
        query.append("ON x.comp_no = y.comp_no							");
        query.append("AND x.part_id = y.part_id							");
        query.append("WHERE 1=1											");
    	query.getStringEqualQuery("x.comp_no", compNo);
    	query.getAndQuery("x.wcode_id", wcodeId);
    	
    	query.append("UNION ALL											");
    	
    	//부품실사 건수
    	query.append("SELECT count(*) count								");
    	query.append("FROM TAPTSTKTAKELIST a							");
        query.append("WHERE 1=1											");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.ptstktake_status", "W");
    	query.getAndQuery("a.wcode_id", wcodeId);
    	query.append("  and a.plan_date >= '"+startDate+"'				");
    	query.append("  and a.plan_date <=  '"+endDate+"'				");
    	
    	query.getDeptLevelQuery("a.dept_id", deptId, "", compNo);
    	
    	query.append("UNION ALL											");
    	
    	//설비자산 건수
    	query.append("SELECT count(*) count		");
    	query.append("FROM TAEQUIPMENT a		");
        query.append("WHERE 1=1					");
        query.append("AND a.is_last_version='Y'	");
        query.getStringEqualQuery("a.comp_no", compNo);
        query.getStringEqualQuery("a.eqctg_type", eqctgType);
        
        query.getEqLocLevelQuery("a.eqloc_id", eqlocId, "", compNo);
        query.getDeptLevelQuery("a.dept_id", deptId, "", compNo);
    	
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
}