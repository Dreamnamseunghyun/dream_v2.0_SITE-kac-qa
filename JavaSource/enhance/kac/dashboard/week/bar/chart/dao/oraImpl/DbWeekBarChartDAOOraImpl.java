package enhance.kac.dashboard.week.bar.chart.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.CommonUtil;
import common.util.DateUtil;
import common.util.QueryBuffer;
import enhance.kac.dashboard.week.bar.chart.dao.DbWeekBarChartDAO;
import enhance.kac.dashboard.week.bar.chart.dto.DbWeekBarChartDTO;

/**
 * 대시보드 - 금주작업현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 * @spring.bean id="dbWeekBarChartDAOTarget"
 * @spring.txbn id="dbWeekBarChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DbWeekBarChartDAOOraImpl extends BaseJdbcDaoSupportOra implements DbWeekBarChartDAO
{

	@Override
	public List findBdBarList(DbWeekBarChartDTO dbWeekBarChartDTO, User user)
	{
		QueryBuffer query = new QueryBuffer();
		query.append("WITH																		");
		query.append("raw_data AS																");
		query.append("(																			");
		query.append("SELECT																	");
		query.append("         bd.EQSTOP_SDATE                         AS    EqStopsDate		");
		query.append("        ,SUM(ROUND((TO_DATE(bd.EQSTOP_EDATE||''||bd.EQSTOP_ETIME, 'yyyy-mm-dd HH24:MI:SS') -  TO_DATE(bd.EQSTOP_SDATE||''||bd.EQSTOP_STIME, 'yyyy-mm-dd HH24:MI:SS')) * 24,2))  AS StopHour ");
		query.append("FROM TABDLST    bd,														");
		query.append("            TABDEQUIP  be,												");
		query.append("            TACDSYSD   cd,												");
		query.append("            TACDSYSM   cs,												");
		query.append("            TALANG     l1,												");
		query.append("            TAEQUIPMENT  eq,												");
		query.append("            TAEQLOC     lo,												");
		query.append("            TACDSYSD    lc												");
		query.append("WHERE 1=1																	");
		query.append("  AND bd.comp_no    = be.comp_no(+)										");
		query.append("    AND bd.bdlst_id   = be.bdlst_id(+)									");
		query.append("  AND bd.bdlst_type = cd.cdsysd_no										");
		query.append("    AND cd.key_type  = l1.key_type										");
		query.append("  AND cd.key_no    = l1.key_no											");
		query.append("  AND l1.lang      = 'ko'													");
		query.append("  AND cd.cdsysm_id = cs.cdsysm_id											");
		query.append("  AND cs.list_type = 'BDLST_TYPE'											");
		query.append("    AND cs.is_use    = 'Y'												");
		query.append("    AND be.comp_no  = eq.comp_no(+)										");
		query.append("    AND be.equip_id = eq.equip_id(+)										");
		query.append("    AND bd.bdlst_status = 'C'												");
		query.append("    AND eq.comp_no    = lo.comp_no										");
		query.append("  AND eq.eqloc_id   = lo.eqloc_id											");
		query.append("  AND lc.cdsysd_no  = lo.airport_code										");
		query.append("  AND lc.list_type  = 'AIRPORT_CODE'										");
		query.append("  AND lc.is_use     = 'Y'													");
        if (!CommonUtil.isNullCheck(user.getEqLocId()))
        {
        	query.append("  AND be.equip_id  IN (SELECT aa.equip_id													");
        	query.append("                      FROM TAEQUIPMENT aa													");
        	query.append("                      WHERE aa.comp_no = be.comp_no										");
        	query.append("                        and aa.eqloc_id in (												");
        	query.append("                                      		SELECT eqloc_id								");
        	query.append("                                              FROM TAEQLOC								");
        	query.append("                                              WHERE comp_no = be.comp_no					");
        	query.append("                                              START wITH eqloc_id = "+user.getEqLocId()+" ");
        	query.append("                                              CONNECT BY PRIOR eqloc_id = p_eqloc_id		");
        	query.append("                      ))																	");
		}
		
		query.append("  AND bd.EQSTOP_SDATE   >= TO_CHAR(SYSDATE - 6, 'yyyymmdd')				");
		query.append("  AND bd.EQSTOP_SDATE   <= TO_CHAR(SYSDATE , 'yyyymmdd')					");
		query.append("group by bd.EQSTOP_SDATE													");
		query.append(")																			");
		query.append("SELECT 																	");
		query.append("            SUBSTR(x.tday,5,2)||'-'||SUBSTR(x.tday,7,2) 		DAY  		");
		query.append("            ,NVL(y.StopHour, 0)         						STOPHOUR  	");
		query.append("from TADAY x left outer join raw_data y									");
		query.append("on x.tday = y.EqStopsDate													");
		query.append("where 1=1																	");
		query.append("and x.tday >= TO_CHAR(SYSDATE-6, 'YYYYMMDD') 								");
		query.append("and x.tday <=  TO_CHAR(SYSDATE, 'YYYYMMDD') 								");
		query.append("order by x.tday		");

		return getJdbcTemplate().queryForList(query.toString());
	}

	@Override
	public List findPmBarList(DbWeekBarChartDTO dbWeekBarChartDTO, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("WITH PM AS (																					");
		query.append("SELECT a.PLAN_DATE																			");
		query.append("     , a.PMSCHED_STATUS 																		");
		query.append("     , COUNT(1)   					AS CNT													");
		query.append("FROM TAPMINSSCHED a  																			");
		query.append("WHERE 1=1																						");
		query.append("	AND a.COMP_NO = "+user.getCompNo()+"														");
		query.append("  AND a.IS_DELETED = 'N'																		");
		query.append("  AND a.PLAN_DATE >= TO_CHAR(SYSDATE-6, 'YYYYMMDD') 											");
		query.append("	AND a.PLAN_DATE <=  TO_CHAR(SYSDATE, 'YYYYMMDD') 											");
		// is_eins = 'N'  정기점검	
		query.append("  AND a.is_eins = 'N'                                                         				");
		//	성능확인점검
		query.append("  AND a.PM_ID in (SELECT aa.pm_id																");
		query.append("                  FROM TAPMLST aa																");
		query.append("                  WHERE aa.comp_no = a.comp_no												");
		query.append("                  	and NVL(aa.work_kind,'N')  = 'FUNCINS')          						");
        if (!CommonUtil.isNullCheck(user.getEqLocId()))
        {
        	query.append("  AND a.equip_id  IN (SELECT aa.equip_id													");
        	query.append("                      FROM TAEQUIPMENT aa													");
        	query.append("                      WHERE aa.comp_no = a.comp_no										");
        	query.append("                        and aa.eqloc_id in (												");
        	query.append("                                      		SELECT eqloc_id								");
        	query.append("                                              FROM TAEQLOC								");
        	query.append("                                              WHERE comp_no = a.comp_no					");
        	query.append("                                              START wITH eqloc_id = "+user.getEqLocId()+" ");
        	query.append("                                              CONNECT BY PRIOR eqloc_id = p_eqloc_id		");
        	query.append("                      ))																	");
		}
		
		query.append("GROUP BY a.plan_date, a.pmsched_status 														");
		query.append(")																								");
		
		query.append("SELECT 																		");
		query.append("            SUBSTR(x.tday,5,2)||'-'||SUBSTR(x.tday,7,2) 		DAY    			");
		query.append("            , (SELECT NVL(SUM(a.cnt),0)										");
		query.append("            FROM PM a 														");
		query.append("            WHERE a.plan_date = x.tday										");
		query.append("            AND a.pmsched_status != 'C'										");
		query.append("            )                           						INCOMPLETED		");
		query.append("            , (SELECT NVL(SUM(a.cnt),0)										");
		query.append("            FROM PM a 														");
		query.append("            WHERE a.plan_date = x.tday										");
		query.append("            AND a.pmsched_status = 'C'										");
		query.append("            )                           						COMPLETED		");
		query.append("            ,ROUND(															");	
		query.append("            (SELECT NVL(SUM(a.cnt),0)											");
		query.append("            FROM PM a 														");
		query.append("            WHERE a.plan_date = x.tday										");
		query.append("            AND a.pmsched_status = 'C'										");
		query.append("            )																	");
		query.append("             / 																");
		query.append("            NVL((SELECT SUM(a.cnt)											");
		query.append("            FROM PM a 														");
		query.append("            WHERE a.plan_date = x.tday										");
		query.append("            ) ,1)																");
		query.append("              * 100 															");
		query.append("             , 1)||'%'										RATE			");
		query.append("FROM TADAY x																	");
		query.append("WHERE 1=1																		");
		query.append("AND x.tday >= TO_CHAR(SYSDATE-6, 'YYYYMMDD') 									");
		query.append("AND x.tday <=  TO_CHAR(SYSDATE, 'YYYYMMDD') 									");
		query.append("ORDER BY x.tday																");
		
		return getJdbcTemplate().queryForList(query.toString());
	}

}