package enhance.kac.dashboard.work.run.rate.chart.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.dashboard.work.run.rate.chart.dao.DbWorkRunRateChartDAO;
import enhance.kac.dashboard.work.run.rate.chart.dto.DbWorkRunRateChartDTO;

/**
 * 대시보드 - 항해안전시설 운용율
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 * @spring.bean id="dbWorkRunRateChartDAOTarget"
 * @spring.txbn id="dbWorkRunRateChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DbWorkRunRateChartDAOOraImpl extends BaseJdbcDaoSupportOra implements DbWorkRunRateChartDAO
{

	@Override
	public List findBdBarChartList(DbWorkRunRateChartDTO dbWorkRunRateChartDTO, User user)
	{
		QueryBuffer query = new QueryBuffer();
		query.append("With														");
		query.append("raw_data AS (												");
		query.append("SELECT													");
		query.append("		 SUBSTR(bd.EQSTOP_SDATE, 1, 6)      AS StopMon		");
		query.append("		 ,bd.bdlst_type                     AS bdlst_type	");
		query.append("		 ,NVL(l1.key_name, cd.description)  AS bdlst_desc   ");
		query.append("		,SUM(ROUND((TO_DATE(bd.EQSTOP_EDATE||''||bd.EQSTOP_ETIME, 'yyyy-mm-dd HH24:MI:SS') -  TO_DATE(bd.EQSTOP_SDATE||''||bd.EQSTOP_STIME, 'yyyy-mm-dd HH24:MI:SS')) * 24)) stophour ");
		query.append("FROM TABDLST        bd,									");
		query.append("			TABDEQUIP     be,								");
		query.append("			TACDSYSD      cd,								");
		query.append("			TACDSYSM      cs,								");
		query.append("			TALANG        l1,								");
		query.append("			TAEQUIPMENT   eq,								");
		query.append("			TAEQLOC       lo,								");
		query.append("			TACDSYSD      lc								");
		query.append("WHERE 1=1													");
		query.append("  AND bd.comp_no    = be.comp_no(+)						");
		query.append("	AND bd.bdlst_id   = be.bdlst_id(+)						");
		query.append("  AND bd.bdlst_type = cd.cdsysd_no						");
		query.append("	AND cd.key_type  = l1.key_type							");
		query.append("  AND cd.key_no    = l1.key_no							");
		query.append("  AND l1.lang      = 'ko'									");
		query.append("  AND cd.cdsysm_id = cs.cdsysm_id							");
		query.append("  AND cs.list_type = 'BDLST_TYPE'							");
		query.append("	AND cs.is_use    = 'Y'									");
		query.append("	AND be.comp_no  = eq.comp_no(+)							");
		query.append("	AND be.equip_id = eq.equip_id(+)						");
		query.append("	AND bd.bdlst_status = 'C'								");
		query.append("	AND eq.comp_no    = lo.comp_no							");
		query.append("  AND eq.eqloc_id   = lo.eqloc_id							");
		query.append("  AND lc.cdsysd_no  = lo.airport_code						");
		query.append("  AND lc.list_type  = 'AIRPORT_CODE'						");
		query.append("  AND lc.is_use     = 'Y'									");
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
		query.append("  AND SUBSTR(bd.EQSTOP_SDATE, 1, 4)   = to_char(sysdate, 'yyyy') 								");
		query.append("group by																						");
		query.append("		 SUBSTR(bd.EQSTOP_SDATE, 1, 6)															");
		query.append("		,bd.bdlst_type																			");
		query.append("	  ,NVL(l1.key_name, cd.description)															");
		query.append("order by bd.bdlst_type																		");
		query.append("),																							");
		query.append("bd_list   AS    --||  장애, 점검, 공사, 기타 구분   (막대 그래프)  : 'BD010' 장애 , 'BD020' 점검 , 'BD100' 공사, 'BD110' 기타		");
		query.append("(																								");
		query.append("SELECT																						");
		query.append("       NVL( l.key_name, x.description)   AS  bdtype_desc										");
		query.append("       ,x.cdsysd_no                              AS  bdtype_code								");
		query.append("FROM   TACDSYSD x,																			");
		query.append("             TALANG        l																	");
		query.append("WHERE  1=1																					");
		query.append("and l.lang = 'ko'																				");
		query.append("and x.key_type = l.key_type																	");
		query.append("and x.key_no = l.key_no																		");
		query.append("and x.is_use = 'Y'																			");
		query.append("and x.cdsysm_id = (SELECT cdsysm_id															");
		query.append("					FROM TACDSYSM																");
		query.append("					WHERE 1 = 1																	");
		query.append("					AND  list_type = 'BDLST_TYPE'												");
		query.append("					AND  is_use = 'Y'															");
		query.append("					)																			");
		query.append("ORDER BY  x.ord_no																			");
		query.append("),																							");
		query.append("month_list_single AS																			");
		query.append("(																								");
		query.append("select  distinct  ca.tmonth    StopMon														");
		query.append("from TADAY ca																					");
		query.append("where 1=1																						");
		query.append("        and SUBSTR(ca.tyyyy, 1, 4)  =TO_CHAR(SYSDATE, 'yyyy') 								");
		query.append("order by  ca.tmonth																			");
		query.append(") ,																							");
		query.append("month_list  AS																				");
		query.append("(																								");
		query.append("select																						");
		query.append("			m.stopmon            AS stopmon														");
		query.append("          ,b.bdtype_desc       AS BdTypeDesc													");
		query.append("          ,b.bdtype_code       AS BdTypeCode													");
		query.append("from  month_list_single     m,																");
		query.append("          bd_list                     b     --주의   12개월 별별 BD Type에 대한 Cartesian Join 	");
		query.append(")  ,																							");
		query.append("raw_layout    AS																				");
		query.append("(																								");
		query.append("select																						");
		query.append("		 ml.StopMon					AS StopMon													");
		query.append("		,NVL(rd.StopHour, 0)    	AS StopHour													");
		query.append("		,ml.BdTypeCode				AS BdTypeCode												");
		query.append("		,ml.BdTypeDesc           	AS BdTypeDesc												");
		query.append("from raw_data   rd,																			");
		query.append("          month_list ml																		");
		query.append("where 1=1																						");
		query.append("  and ml.StopMon          = rd.StopMon(+)														");
		query.append("  and ml.BdTypeCode   = rd.bdlst_type(+)														");
		query.append("order by ml.StopMon,  ml.BdTypeCode															");
		query.append(" )																							");
		query.append("    --|| 최종 레이아웃 형태																		");
		query.append(" select																						");
		query.append("				 l.BdTypeCode																	");
		query.append("				,l.BdTypeDesc																	");
		query.append("				,SUM(DECODE(SUBSTR(l.stopmon, 5,2),  '01',  l.StopHour, 0))   AS month01		");
		query.append("				,SUM(DECODE(SUBSTR(l.stopmon, 5,2),  '02',  l.StopHour, 0))   AS month02		");
		query.append("				,SUM(DECODE(SUBSTR(l.stopmon, 5,2),  '03',  l.StopHour, 0))   AS month03		");
		query.append("				,SUM(DECODE(SUBSTR(l.stopmon, 5,2),  '04',  l.StopHour, 0))   AS month04		");
		query.append("				,SUM(DECODE(SUBSTR(l.stopmon, 5,2),  '05',  l.StopHour, 0))   AS month05		");
		query.append("				,SUM(DECODE(SUBSTR(l.stopmon, 5,2),  '06',  l.StopHour, 0))   AS month06		");
		query.append("				,SUM(DECODE(SUBSTR(l.stopmon, 5,2),  '07',  l.StopHour, 0))   AS month07		");
		query.append("				,SUM(DECODE(SUBSTR(l.stopmon, 5,2),  '08',  l.StopHour, 0))   AS month08		");
		query.append("				,SUM(DECODE(SUBSTR(l.stopmon, 5,2),  '09',  l.StopHour, 0))   AS month09		");
		query.append("				,SUM(DECODE(SUBSTR(l.stopmon, 5,2),  '10',  l.StopHour, 0))   AS month10		");
		query.append("				,SUM(DECODE(SUBSTR(l.stopmon, 5,2),  '11',  l.StopHour, 0))   AS month11		");
		query.append("				,SUM(DECODE(SUBSTR(l.stopmon, 5,2),  '12',  l.StopHour, 0))   AS month12		");
		query.append(" from raw_layout  l																			");
		query.append(" group by																						");
		query.append(" 				 l.BdTypeCode																	");
		query.append("			 ,l.BdTypeDesc																		");
		query.append("order by  l.BdTypeCode																		");
		
		return getJdbcTemplate().queryForList(query.toString());
	}

	@Override
	public List findRateLineChartList(DbWorkRunRateChartDTO dbWorkRunRateChartDTO, User user) 
	{
		QueryBuffer query = new QueryBuffer();
		query.append("With																							");
		query.append("raw_data as (																					");
		query.append("SELECT																						");
		query.append("		   eq.equip_id												AS equipid					");
		query.append("		  ,eq.description                                          	AS eqdesc  --구분			");
		query.append("		,SUBSTR(bd.EQSTOP_SDATE, 1, 6)                            	AS stopMon					");
		query.append("		,TO_DATE(bd.EQSTOP_SDATE||''||bd.EQSTOP_STIME, 'yyyy-mm-dd HH24:MI:SS') AS EQSTOPSDATE    --운용중(정)지시간 - 발생일시		");
		query.append("		,TO_DATE(bd.EQSTOP_EDATE||''||bd.EQSTOP_ETIME, 'yyyy-mm-dd HH24:MI:SS') AS EQSTOPEDATE    --운용중(정)지시간 - 복구일시		");
		query.append("		,ROUND((TO_DATE(bd.EQSTOP_EDATE||''||bd.EQSTOP_ETIME, 'yyyy-mm-dd HH24:MI:SS') -  TO_DATE(bd.EQSTOP_SDATE||''||bd.EQSTOP_STIME, 'yyyy-mm-dd HH24:MI:SS')) * 24 ) stophour --운용중(정)지시간 - 계		");
		query.append("    ,eq.drun_hour                                             	AS drunhour					");
		query.append("		,eq.eqloc_id                                                AS eqlocID					");
		query.append("FROM																							");
		query.append("      TABDLST        bd,																		");
		query.append("			TABDEQUIP      be,																	");
		query.append("			TACDSYSD       cd,																	");
		query.append("			TACDSYSM       cs,																	");
		query.append("			TALANG              l1,																");
		query.append("			TAEQUIPMENT  eq,																	");
		query.append("			TAEQLOC           lo,																");
		query.append("			TACDSYSD         lc																	");
		query.append("WHERE 1=1																						");
		query.append("  AND bd.comp_no    = be.comp_no(+)															");
		query.append("	AND bd.bdlst_id   = be.bdlst_id(+)															");
		query.append("  AND bd.bdlst_type = cd.cdsysd_no															");
		query.append("	AND cd.key_type  = l1.key_type																");
		query.append("  AND cd.key_no    = l1.key_no																");
		query.append("  AND l1.lang      = 'ko'																		");
		query.append("  AND cd.cdsysm_id = cs.cdsysm_id																");
		query.append("  AND cs.list_type = 'BDLST_TYPE'																");
		query.append("	AND cs.is_use    = 'Y'																		");
		query.append("	AND be.comp_no  = eq.comp_no(+)																");
		query.append("	AND be.equip_id = eq.equip_id(+)															");
		query.append("	AND eq.comp_no    = lo.comp_no																");
		query.append("  AND eq.eqloc_id   = lo.eqloc_id																");
		query.append("  AND lc.cdsysd_no  = lo.airport_code															");
		query.append("  AND lc.list_type  = 'AIRPORT_CODE'															");
		query.append("  AND lc.is_use     = 'Y'																		");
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
		query.append("  AND SUBSTR(bd.EQSTOP_SDATE, 1, 4)   = to_char(sysdate, 'yyyy') 								");
		query.append(") ,																							");
		query.append("bd_raw_data  AS																				");
		query.append("(																								");
		query.append("	select																						");
		query.append("	        ro.eqlocID                      AS eqlocID											");
		query.append("	       ,ro.equipid                      AS  equipid											");
		query.append("				 ,SUM(ro.stophour)           AS stophour										");
		query.append("				,ro.stopMon                       AS stopMon									");
		query.append("	from raw_data  ro																			");
		query.append("	group by																					");
		query.append("	       ro.stopMon																			");
		query.append("	       ,ro.eqlocID																			");
		query.append("	       ,ro.equipid																			");
		query.append("	) ,																							");
		query.append("raw_equip_list AS (																			");
		query.append("SELECT																						");
		query.append("			 em.equip_id                                               AS equipId				");
		query.append("			,em.description                                           AS eqDesc					");
		query.append("			,em.eqloc_id                                               AS eqlocid				");
		query.append("			,em.drun_hour                                             AS DefDaydRunHour			");
		query.append("FROM																							");
		query.append("      TAEQUIPMENT em,																			");
		query.append("			TAEQLOC         lo,																	");
		query.append("			TACDSYSD       lc																	");
		query.append("WHERE  1 = 1																					");
		query.append("	AND em.comp_no    = lo.comp_no																");
		query.append("  AND em.eqloc_id   = lo.eqloc_id																");
		query.append("  AND lc.cdsysd_no  = lo.airport_code															");
		query.append("  AND lc.list_type  = 'AIRPORT_CODE'															");
		query.append("  AND lc.is_use     = 'Y'																		");
		query.append("	AND em.eqctg_type = 'AS'																	");
		query.append("  AND em.comp_no = '"+user.getCompNo()+"'														");
		query.append("	AND em.eq_status NOT IN ('D','X')															");
        if (!CommonUtil.isNullCheck(user.getEqLocId()))
        {
        	query.append("	AND em.eqloc_id IN (	SELECT el.eqloc_id												");
        	query.append("							FROM TAEQLOC el													");
        	query.append("							WHERE el.comp_no = em.comp_no									");
        	query.append("							START wITH el.eqloc_id = "+user.getEqLocId()+"					");
        	query.append("							CONNECT BY PRIOR el.eqloc_id = el.p_eqloc_id					");
        	query.append("											)												");
		}
		query.append(")  ,																							");
		query.append("--||월별 날짜 확인 31일, 30일, 28일.....															");
		query.append("month_day_count AS																			");
		query.append("(																								");
		query.append("select																						");
		query.append("                 SUBSTR(ca.tday, 1, 6)    AS Months											");
		query.append("                , COUNT(1)                AS MonthDayCount									");
		query.append("from TADAY  ca																				");
		query.append("where 1=1																						");
		query.append("        and ca.tyyyy  =                 TO_CHAR(SYSDATE, 'yyyy') 								");
		query.append("group by SUBSTR(ca.tday, 1, 6)																");
		query.append("order by SUBSTR(ca.tday, 1, 6)																");
		query.append(")																								");
		query.append(",																								");
		query.append("--||    해당 위치들의 전체 시설의 기본 운영시간을 확인...(고장이 없는건을 포함하이귀함)				");
		query.append("raw_equip_default_run   AS (																	");
		query.append("select																						");
		query.append("				 el.eqlocid     										AS eqlocid				");
		query.append("				,el.equipid     										AS equipid				");
		query.append("				,el.eqDesc     											AS eqDesc				");
		query.append("				,dc.Months 												AS Months				");
		query.append("				,el.DefDaydRunHour    *  dc.MonthDayCount           	AS MonthlyDefRun		");
		query.append("				,el.DefDaydRunHour          							AS DefDaydRunHour		");
		query.append("				,dc.MonthDayCount           							AS MonthDayCount		");
		query.append("from																							");
		query.append("				raw_equip_list          el,														");
		query.append("				month_day_count     dc															");
		query.append("where 1=1																						");
		query.append(")																								");
		query.append(",																								");
		query.append("raw_data_last AS (																			");
		query.append("select																						");
		query.append("				edr.eqlocid												AS eqlocid				");
		query.append("				,edr.equipid											AS equipid				");
		query.append("				,edr.eqdesc												AS eqdesc				");
		query.append("				,edr.months												AS months				");
		query.append("				,edr.monthlydefrun                      				AS monthlydefrun		");
		query.append("				,NVL(rd.stophour, 0)                     				AS stophour				");
		query.append("				,NVL(rd.stopmon, edr.months)     						AS stopmon				");
		query.append("from raw_equip_default_run edr,																");
		query.append("				bd_raw_data                 rd													");
		query.append("where 1=1																						");
		query.append("		AND rd.equipid(+)       = edr.equipid													");
		query.append("		AND rd.eqlocid(+)       = edr.eqlocid													");
		query.append("		AND rd.stopMon(+)     = edr.months														");
		query.append("		)    ,																					");
		query.append("--|| Layout_View1																				");
		query.append("Layout_View1   AS (																			");
		query.append("select																						");
		query.append("				 rdl.months                          AS months									");
		query.append("				, ROUND((SUM(rdl.monthlydefrun) -   SUM(rdl.stophour)  ) / SUM(rdl.monthlydefrun)  * 100 , 3)  RunRate		");
		query.append("from  raw_data_last  rdl																		");
		query.append("where 1=1																						");
		query.append("group by																						");
		query.append("				 rdl.months																		");
		query.append("order by rdl.months																			");
		query.append(")																								");
		query.append("--Layout_View2																				");
		query.append("select																						");
		query.append("  MAX(DECODE(SUBSTR(lv.months, 5, 2), '01',  lv.RunRate, 0))     AS mon01		");
		query.append(" ,MAX(DECODE(SUBSTR(lv.months, 5, 2), '02',  lv.RunRate, 0))     AS mon02		");
		query.append(" ,MAX(DECODE(SUBSTR(lv.months, 5, 2), '03',  lv.RunRate, 0))     AS mon03		");
		query.append(" ,MAX(DECODE(SUBSTR(lv.months, 5, 2), '04',  lv.RunRate, 0))     AS mon04		");
		query.append(" ,MAX(DECODE(SUBSTR(lv.months, 5, 2), '05',  lv.RunRate, 0))     AS mon05		");
		query.append(" ,MAX(DECODE(SUBSTR(lv.months, 5, 2), '06',  lv.RunRate, 0))     AS mon06		");
		query.append(" ,MAX(DECODE(SUBSTR(lv.months, 5, 2), '07',  lv.RunRate, 0))     AS mon07		");
		query.append(" ,MAX(DECODE(SUBSTR(lv.months, 5, 2), '08',  lv.RunRate, 0))     AS mon08		");
		query.append(" ,MAX(DECODE(SUBSTR(lv.months, 5, 2), '09',  lv.RunRate, 0))     AS mon09		");
		query.append(" ,MAX(DECODE(SUBSTR(lv.months, 5, 2), '10',  lv.RunRate, 0))     AS mon10		");
		query.append(" ,MAX(DECODE(SUBSTR(lv.months, 5, 2), '11',  lv.RunRate, 0))     AS mon11		");
		query.append(" ,MAX(DECODE(SUBSTR(lv.months, 5, 2), '12',  lv.RunRate, 0))     AS mon12		");
		query.append("from   Layout_View1  lv														");

		
		return getJdbcTemplate().queryForList(query.toString());
	}

}