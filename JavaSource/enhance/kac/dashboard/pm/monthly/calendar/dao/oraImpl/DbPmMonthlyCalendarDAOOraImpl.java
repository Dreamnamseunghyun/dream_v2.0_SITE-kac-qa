package enhance.kac.dashboard.pm.monthly.calendar.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.dashboard.pm.monthly.calendar.dao.DbPmMonthlyCalendarDAO;
import enhance.kac.dashboard.pm.monthly.calendar.dto.DbPmMonthlyCalendarDTO;

/**
 * 대시보드 - 검사 일정
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 * @spring.bean id="dbPmMonthlyCalendarDAOTarget"
 * @spring.txbn id="dbPmMonthlyCalendarDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DbPmMonthlyCalendarDAOOraImpl extends BaseJdbcDaoSupportOra implements DbPmMonthlyCalendarDAO
{

	@Override
	public String[][] findFInsSchedule(DbPmMonthlyCalendarDTO dbPmMonthlyCalendarDTO, User user)
	{
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                         	");
        query.append("         a.tday                                                                        as  day 	");
        query.append("        ,CEIL((TO_NUMBER(SUBSTR(a.tday, 7, 2)) + 7 - to_number(a.dow))/7)              as week 	");
        query.append("        ,a.dow                                                                         as dow  	");
        query.append("        ,nvl(b.pCnt,0)                                                                 as pCnt 	");
        query.append("        ,nvl(b.sCnt,0)                                                                 as sCnt 	");
        query.append("        ,nvl(b.cCnt,0)                                                                 as cCnt 	");
        query.append("from TADAY a left outer join                                                                   	");
        query.append("       (select                                                                                 	");
        query.append("               x.plan_date                                                                     	");
        query.append("              ,sum(1) pCnt                                                                     	");
        query.append("              ,sum((case when x.pmsched_status = 'S' then 1 else 0 end)) sCnt                  	");
        query.append("              ,sum((case when x.pmsched_status = 'C' then 1 else 0 end)) cCnt                  	");
        query.append("        from TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id	");
        query.append("        where 1=1                                                                              	");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append("  AND SUBSTR(x.plan_date,0,6) = TO_CHAR(SYSDATE,'YYYYMM')  									 	");
        query.getAndQuery("y.work_kind", "FREGINS");
        if (!CommonUtil.isNullCheck(user.getEqLocId()))
        {
        	query.append("AND y.eqloc_id IN (    SELECT eqloc_id                            							");
        	query.append("                        FROM TAEQLOC                            								");
        	query.append("                        WHERE comp_no = "+user.getCompNo()+"						            ");
        	query.append("                        START wITH eqloc_id = "+user.getEqLocId()+"				            ");
        	query.append("                        CONNECT BY PRIOR eqloc_id = p_eqloc_id    							");
        	query.append("                    )                                            								");
		}
        query.append("       group by x.plan_date                                                                    	");
        query.append("       ) b on a.tday = b.plan_date                                                             	");
        query.append("where 1=1                                                                                      	");
        query.append("    and a.tmonth = TO_CHAR(SYSDATE,'YYYYMM')                                                   	");
        query.append("order by a.tday                                                                                	");

        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.toStringArray(resultList);
    }

	@Override
	public String[][] findRadioInsSchedule(DbPmMonthlyCalendarDTO dbPmMonthlyCalendarDTO, User user)
	{
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                         	");
        query.append("         a.tday                                                                        as  day 	");
        query.append("        ,CEIL((TO_NUMBER(SUBSTR(a.tday, 7, 2)) + 7 - to_number(a.dow))/7)              as week 	");
        query.append("        ,a.dow                                                                         as dow  	");
        query.append("        ,nvl(b.pCnt,0)                                                                 as pCnt 	");
        query.append("        ,nvl(b.sCnt,0)                                                                 as sCnt 	");
        query.append("        ,nvl(b.cCnt,0)                                                                 as cCnt 	");
        query.append("from TADAY a left outer join                                                                   	");
        query.append("       (select                                                                                 	");
        query.append("               x.plan_date                                                                     	");
        query.append("              ,sum(1) pCnt                                                                     	");
        query.append("              ,sum((case when x.pmsched_status = 'S' then 1 else 0 end)) sCnt                  	");
        query.append("              ,sum((case when x.pmsched_status = 'C' then 1 else 0 end)) cCnt                  	");
        query.append("        from TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id	");
        query.append("        where 1=1                                                                              	");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append("  AND SUBSTR(x.plan_date,0,6) = TO_CHAR(SYSDATE,'YYYYMM')  									 	");
        query.append("AND y.work_kind IN (SELECT cdsysd_no                                            					");
        query.append("                        FROM TACDSYSD                                            					");
        query.append("                       WHERE list_type = 'WORK_KIND'                            					");
        query.append("                         AND param1 = 'RADIOINS'    												");
        query.append("                     )      																		");

        if (!CommonUtil.isNullCheck(user.getEqLocId()))
        {
        	query.append("AND y.eqloc_id IN (    SELECT eqloc_id                            							");
        	query.append("                        FROM TAEQLOC                            								");
        	query.append("                        WHERE comp_no = "+user.getCompNo()+"						            ");
        	query.append("                        START wITH eqloc_id = "+user.getEqLocId()+"				            ");
        	query.append("                        CONNECT BY PRIOR eqloc_id = p_eqloc_id    							");
        	query.append("                    )                                            								");
		}
        query.append("       group by x.plan_date                                                                    	");
        query.append("       ) b on a.tday = b.plan_date                                                             	");
        query.append("where 1=1                                                                                      	");
        query.append("    and a.tmonth = TO_CHAR(SYSDATE,'YYYYMM')                                                   	");
        query.append("order by a.tday                                                                                	");

        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.toStringArray(resultList);
    }

	@Override
	public String[][] findWorkMngSchedule(DbPmMonthlyCalendarDTO dbPmMonthlyCalendarDTO, User user)
	{
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT																								");
        query.append("         a.tday                                                                        as  day		");
        query.append("        ,CEIL((TO_NUMBER(SUBSTR(a.tday, 7, 2)) + 7 - TO_NUMBER(a.dow))/7)              as week		");
        query.append("        ,a.dow                                                                         as dow			");
        query.append("        ,NVL(b.pCnt,0)                                                                 as pCnt		");
        query.append("        ,NVL(b.sCnt,0)                                                                 as sCnt		");
        query.append("        ,NVL(b.cCnt,0)                                                                 as cCnt		");
        query.append("from TADAY a left outer join																			");
        query.append("       (																								");
        query.append("                SELECT																				");
        query.append("                                  x.start_date                 AS plan_date							");
        query.append("                                 ,SUM(1)                       AS pCnt								");
        query.append("                                 ,SUM((case when x.mnginsfield_status = 'R' then 1 else 0 end)) sCnt  ");
        query.append("                                 ,SUM((case when x.mnginsfield_status = 'C' then 1 else 0 end)) cCnt  ");
        query.append("                    FROM TAMNGINSFIELD x																");
        query.append("                    WHERE 1=1																			");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        if (!CommonUtil.isNullCheck(user.getEqLocId()))
        {
        	query.append("AND x.fdloc_id IN (    SELECT eqloc_id                            							");
        	query.append("                        FROM TAEQLOC                            								");
        	query.append("                        WHERE comp_no = "+user.getCompNo()+"						            ");
        	query.append("                        START wITH eqloc_id = "+user.getEqLocId()+"				            ");
        	query.append("                        CONNECT BY PRIOR eqloc_id = p_eqloc_id    							");
        	query.append("                    )                                            								");
		}
        query.append("                            AND  SUBSTR(x.start_date, 1, 6)  =  TO_CHAR(SYSDATE,'YYYYMM')			");
        query.append("                    Group BY  x.start_date														");
        query.append("       ) b on a.tday = b.plan_date																");
        query.append("where 1=1																							");
        query.append("    and  SUBSTR(a.tday, 1, 6) =  TO_CHAR(SYSDATE,'YYYYMM')										");
        query.append("order by a.tday																					");
        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.toStringArray(resultList);
    }

}