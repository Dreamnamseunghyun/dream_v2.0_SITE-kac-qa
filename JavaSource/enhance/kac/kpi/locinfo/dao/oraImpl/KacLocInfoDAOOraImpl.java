package enhance.kac.kpi.locinfo.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.kpi.locinfo.dao.KacLocInfoDAO;
import enhance.kac.kpi.locinfo.dto.KacLocInfoDTO;

/**
 * 현장개요 DAO
 * @author  euna0207
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacLocInfoDAOTarget"
 * @spring.txbn id="kacLocInfoDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacLocInfoDAOOraImpl extends BaseJdbcDaoSupportOra implements KacLocInfoDAO
{
    /**
     * grid find
     * @author  euna0207
     * @version $Id$
     * @since   1.0
     * 
     * @param kacLocInfoDTO
     * @return List
     */
    public List findList(KacLocInfoDTO kacLocInfoDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String filterEqLocId = kacLocInfoDTO.getFilterEqLocId();
        String filterEqLocDesc = kacLocInfoDTO.getFilterEqLocDesc();
        String fromDate = kacLocInfoDTO.getFilterFromDate();
        String toDate = kacLocInfoDTO.getFilterToDate();
        String compNo = user.getCompNo();
        String fromDateYm = kacLocInfoDTO.getFilterFromDate().substring(0,6);
        String toDateYm = kacLocInfoDTO.getFilterToDate().substring(0,6);
        
        query.append("WITH		");
        query.append("raw_bd_data AS (		");
        query.append("SELECT		");
        query.append("         SUM(ROUND((TO_DATE(bd.EQSTOP_EDATE||''||bd.EQSTOP_ETIME, 'yyyy-mm-dd HH24:MI:SS') -  TO_DATE(bd.EQSTOP_SDATE||''||bd.EQSTOP_STIME, 'yyyy-mm-dd HH24:MI:SS')) * 24 )) StopHourTot 		");
        query.append("        ,eq.equip_id		");
        query.append("FROM TABDLST    bd,		");
        query.append("            TABDEQUIP  be,		");
        query.append("            TACDSYSD   cd,		");
        query.append("            TACDSYSM   cs,		");
        query.append("            TALANG     l1,		");
        query.append("            TAEQUIPMENT  eq,		");
        query.append("            TAEQLOC     lo,		");
        query.append("            TACDSYSD    lc		");
        query.append("WHERE 1=1		");
        query.append("  AND bd.comp_no    = be.comp_no(+)			");
        query.append("    AND bd.bdlst_id   = be.bdlst_id(+)		");
        query.append("  AND bd.bdlst_type = cd.cdsysd_no			");
        query.append("    AND cd.key_type  = l1.key_type			");
        query.append("  AND cd.key_no    = l1.key_no			");
        query.append("  AND l1.lang      = '"+user.getLangId()+"'				");
        query.append("  AND cd.cdsysm_id = cs.cdsysm_id			");
        query.append("  AND cs.list_type = 'BDLST_TYPE'			");
        query.append("    AND cs.is_use    = 'Y'				");
        query.append("    AND be.comp_no  = eq.comp_no			");
        query.append("    AND be.equip_id = eq.equip_id			");
        query.append("    AND bd.bdlst_status = 'C'				");
        query.append("    AND eq.comp_no    = lo.comp_no		");
        query.append("  AND eq.eqloc_id   = lo.eqloc_id			");
        query.append("  AND lc.cdsysd_no  = lo.airport_code		");
        query.append("  AND lc.list_type  = 'AIRPORT_CODE'		");
        query.append("  AND lc.is_use     = 'Y'					");
        query.getEqLocLevelQuery("be.eqloc_id", filterEqLocId, filterEqLocDesc, compNo);
        query.append("  AND bd.EQSTOP_SDATE  >=  '"+fromDate+"'	");
        query.append("  AND bd.EQSTOP_EDATE  <=  '"+toDate+"' 	");
        query.append("GROUP BY eq.equip_id		");
        query.append("),						");
        query.append("eq_def_hour AS			");
        query.append("(							");
        query.append("SELECT					");
        query.append("         eq.equip_id     AS Equip_Id		");
        query.append("        ,eq.eqloc_id     AS eqloc_id		");
        query.append("        ,eq.drun_hour    AS DrunHour		");
        query.append("        ,'Grouping'      AS GroupKey		");
        query.append("FROM TAEQUIPMENT eq		");
        query.append("WHERE 1=1					");
        query.getEqLocLevelQuery("eq.eqloc_id", filterEqLocId, filterEqLocDesc, compNo);
        query.append(")						");
        query.append(",						");
        query.append("manage_count AS		");
        query.append("(						");
        query.append("SELECT				");
        query.append("  '전체 '||(NVL(SUM(DECODE(x.eqctg_type, 'AS', COUNT(1)) ), 0) + NVL(SUM(DECODE(x.eqctg_type, 'UT', COUNT(1))), 0))||'개 시설'            AS MANAGEFACDESC        		");
        query.append("            ,NVL(SUM(DECODE(x.eqctg_type, 'AS', COUNT(1)) ), 0)||'개'	    	    	AS MANAGEFACS			");
        query.append("            ,NVL(SUM(DECODE(x.eqctg_type, 'UT', COUNT(1))), 0)||'개'   	    	    AS MANAGEFACF			");
        query.append("FROM   TAEQUIPMENT x, TACDSYSD xx				");
        query.append("WHERE  1 = 1									");
        query.append("        AND  x.eqctg_type  = xx.cdsysd_no		");
        query.append("        AND  xx.is_use = 'Y'					");
        query.append("        AND  xx.cdsysm_id = (SELECT tc.cdsysm_id		");
        query.append("                               FROM TACDSYSM tc		");
        query.append("                               WHERE 1 = 1			");
        query.append("                               AND  tc.list_type = 'EQCTG_TYPE'		");
        query.append("                               AND  tc.is_use = 'Y'					");
        query.append("                             )										");
        query.append("                AND x.comp_no = '"+compNo+"'				");
        query.append("        AND x.eq_status NOT IN ('D','X')					");
        query.append("        AND x.eqctg_type IN ('AS', 'UT'   )				");
        query.getEqLocLevelQuery("x.eqloc_id", filterEqLocId, filterEqLocDesc, compNo);
        query.append("GROUP BY				");
        query.append("                x.eqctg_type		");
        query.append(")						");
        query.append(",						");
        query.append("Notam_count  AS		");
        query.append("(						");
        query.append("SELECT				");
        query.append("                     max(nvl(decode( al.cdsysd_no , 'BD010',  al.count), 0) ||'건 '||to_char(nvl(decode( al.cdsysd_no , 'BD010', al.stop_min), 0),'999,999,999.0')||'시간' )                            AS WORKRUNRATEDIS		");
        query.append("                    ,max(nvl(decode( al.cdsysd_no , 'BD020',  al.count), 0) ||'건 '||to_char(nvl(decode( al.cdsysd_no , 'BD020',al.stop_min), 0), '999,999,999.0')||'시간' )                             AS WORKRUNRATEPMI		");
        query.append("                    ,max(nvl(decode( al.cdsysd_no , 'BD100',  al.count), 0) ||'건 '||to_char(nvl(decode( al.cdsysd_no , 'BD100',al.stop_min), 0), '999,999,999.0')||'시간' )                             AS WORKRUNRATEWOR		");
        query.append("                    ,max(nvl(decode( al.cdsysd_no , 'BD110',  al.count), 0) ||'건 '||to_char(nvl(decode( al.cdsysd_no , 'BD110',al.stop_min), 0), '999,999,999.0')||'시간' )                             AS WORKRUNRATEETC		");
        query.append("FROM (					");
        query.append("               SELECT		");
        query.append("                    xx.cdsysd_no                     AS cdsysd_no					");
        query.append("                    ,nvl(count(1) , 0)                             AS count		");
        query.append("                    ,sum(ROUND((TO_DATE(x.EQSTOP_EDATE||''||x.EQSTOP_ETIME, 'yyyy-mm-dd HH24:MI:SS') -  TO_DATE(x.EQSTOP_SDATE||''||x.EQSTOP_STIME, 'yyyy-mm-dd HH24:MI:SS')) * 24)) AS  stop_min		");
        query.append("              FROM TABDLST x, TABDEQUIP  be, TACDSYSD xx , TAEQUIPMENT eq			");
        query.append("                            WHERE 1=1												");
        query.append("                                        AND  x.bdlst_type = xx.cdsysd_no			");
        query.append("                                        AND x.bdlst_id = be.bdlst_id				");
        query.append("                                        AND be.equip_id = eq.equip_id				");
        query.append("                      AND  xx.is_use = 'Y'										");
        query.append("                      AND  xx.cdsysm_id = (SELECT cd.cdsysm_id					");
        query.append("                                            FROM TACDSYSM  cd						");
        query.append("                                            WHERE 1 = 1							");
        query.append("                                            AND  cd.list_type = 'BDLST_TYPE'		");
        query.append("                                            AND  cd.is_use = 'Y'					");
        query.append("                                                    )								");	
        query.getEqLocLevelQuery("eq.eqloc_id", filterEqLocId, filterEqLocDesc, compNo);
        query.getDateToDateQuery("x.eqstop_sdate", "x.eqstop_edate", fromDate, toDate);
        query.append("               GROUP BY xx.cdsysd_no		");
        query.append("               ORDER BY   xx.cdsysd_no	");
        query.append("            )  al							");
        query.append(")											");
        query.append(",						");
        query.append("RINS_COUNT  AS		");
        query.append("(						");
        query.append("         SELECT		");
        query.append("                ROUND(SUM(NVL(a.COMPLETE, 0)) / (SUM(NVL(a.planP, 0) ) + SUM(NVL(a.planS, 0) ) + SUM(NVL(a.COMPLETE, 0))) * 100, 1)       AS PMINSPECTRATEDESC		");
        query.append("               ,NVL(SUM(NVL(a.planP, 0) ) + SUM(NVL(a.planS, 0) ) + SUM(NVL(a.COMPLETE, 0)),0)||'건'                                                                                                                       AS PERINSPECTPLAN		");
        query.append("               ,NVL(SUM(NVL(a.COMPLETE, 0)),0)||'건'                                                                                                                                                                                                                                                                                                 AS PERINSPECTEND		");
        query.append("            FROM (		");
        query.append("                            SELECT x.equip_id    equip_id		");
        query.append("                                   ,DECODE(x.pmsched_status, 'P', COUNT(1))  planP		");
        query.append("                                   ,DECODE(x.pmsched_status, 'S', COUNT(1))  planS		");
        query.append("                                   ,DECODE(x.pmsched_status, 'C', COUNT(1))   COMPLETE	");
        query.append("                            FROM TAPMINSSCHED x INNER JOIN TAPMLST y  ON x.comp_no = y.comp_no AND x.pm_id=y.pm_id		");
        query.append("                            INNER JOIN TAEQUIPMENT E ON x.equip_id = E.equip_id		");
        query.append("                            WHERE 1=1									");
        query.append("                AND x.comp_no = '"+compNo+"'							");
        query.append("                            AND NVL(y.work_kind,'N')     = 'N'		");
        query.append("                            AND NVL(y.ordinary_insp,'N') !='Y'		");
        query.append("                            AND NVL(x.is_eins,'N')       != 'Y'		");
        query.append("                AND x.comp_no = '"+compNo+"'							");
        query.getEqLocLevelQuery("e.eqloc_id", filterEqLocId, filterEqLocDesc, compNo);
        query.getDateToDateQuery("x.plan_date", "x.plan_date", fromDate, toDate);
        query.append("                                            GROUP BY x.equip_id, x.pmsched_status		");
        query.append("                                       )   a		");
        query.append(")							");
        query.append(",							");
        query.append("FUNCINS_COUNT    AS		");
        query.append("(							");
        query.append("    SELECT				");
        query.append("          NVL(SUM(NVL(a.planP, 0) ) + SUM(NVL(a.planS, 0) ) + SUM(NVL(a.COMPLETE, 0)),0)||'건'   AS PERCHECKPLAN		");
        query.append("          ,NVL(SUM(NVL(a.COMPLETE, 0)),0)||'건'                                                                                          AS PERCHECKEND		");
        query.append("    FROM (		");
        query.append("                    SELECT x.equip_id    equip_id									");
        query.append("                           ,DECODE(x.pmsched_status, 'P', COUNT(1))  planP		");
        query.append("                           ,DECODE(x.pmsched_status, 'S', COUNT(1))  planS		");
        query.append("                                           ,DECODE(x.pmsched_status, 'C', COUNT(1))   COMPLETE		");
        query.append("                                    FROM TAPMINSSCHED x							");
        query.append("                                            INNER JOIN TAPMLST y  ON 1=1			");
        query.append("                                            AND x.comp_no = y.comp_no				");
        query.append("                                            AND x.pm_id   = y.pm_id				");
        query.append("                                            INNER JOIN TAEQUIPMENT  E ON 1=1		");
        query.append("                                            AND x.equip_id = E.equip_id			");
        query.append("                                  WHERE 1=1								");
        query.append("                AND x.comp_no = '"+compNo+"'								");
        query.getEqLocLevelQuery("e.eqloc_id", filterEqLocId, filterEqLocDesc, compNo);
        query.getDateToDateQuery("x.plan_date", "x.plan_date", fromDate, toDate);
        query.append("                                AND NVL(y.work_kind,'N')  = 'FUNCINS'		");
        query.append("                    GROUP BY									");
        query.append("                                     x.equip_id				");
        query.append("                                    , x.pmsched_status		");
        query.append("		");
        query.append("      )             a		");
        query.append(")		");
        query.append(",		");
        query.append("FUNCINS_GDBD_COUNT  AS		");
        query.append("(                SELECT		");
        query.append("                                                  SUM(cc.PERCHECKPASS)   AS PERCHECKPASS				");
        query.append("                                                 ,SUM(cc.PERCHECKFAIL)          AS PERCHECKFAIL		");
        query.append("                                FROM (				");
        query.append("														");
        query.append("                        SELECT						");
        query.append("                              x.equip_id               AS equip_id		");
        query.append("                              , a.pminssched_id		");
        query.append("                             ,NVL(DECODE(MAX(a.pm_point_rslt_status), 'GD'  , 1), 0)     AS PERCHECKPASS		");
        query.append("                             ,NVL(DECODE(MAX(a.pm_point_rslt_status), 'BD'  , 1), 0)     AS PERCHECKFAIL		");
        query.append("                        FROM TAPMINSSCHED x		");
        query.append("                                            INNER JOIN TAPMLST y           ON   x.comp_no = y.comp_no AND x.pm_id   = y.pm_id		");
        query.append("                                            INNER JOIN TAPMINSPOINT a  ON   x.pminslist_id = a.pminslist_id		");
        query.append("                                            INNER JOIN TAEQUIPMENT E   ON   x.equip_id = E.equip_id				");
        query.append("                        WHERE 1=1											");
        query.append("                AND x.comp_no = '"+compNo+"'								");
        query.append("                                AND NVL(y.work_kind,'N')  = 'FUNCINS'		");
        query.append("                                AND x.pmsched_status = 'C'				");
        query.getEqLocLevelQuery("e.eqloc_id", filterEqLocId, filterEqLocDesc, compNo);
        query.getDateToDateQuery("x.plan_date", "x.plan_date", fromDate, toDate);
        query.append("                        GROUP BY x.equip_id ,  a.pminssched_id			");
        query.append("                        )      cc		");
        query.append(")		");
        query.append("SELECT		");
        query.append(" '"+fromDate+"' 	AS FILTERFROMDATE				");
        query.append(", '"+toDate+"'   	AS FILTERTODATE					");
        query.append("            , x.description     AS EQLOCDESC		");
        query.append("            , x.eqloc_id         AS EQLOCID		");
        query.append("            , (SELECT		");
        query.append("                     COUNT(1) ||'명 (일근 : '||SUM(CASE WHEN WORK_GROUP = 'C' THEN 1 ELSE 0 END)||'명 / 교대근무 : '|| SUM(CASE WHEN WORK_GROUP IN ('A','B') THEN 1 ELSE 0 END)||'명)'		");
        query.append("                FROM  TAEDUWORKTABLE x							");
        query.append("                WHERE 1=1											");
        query.append("                AND x.comp_no = '"+compNo+"'						");
        query.append("                        AND  x.work_end_date  IS NULL				");
        query.getEqLocLevelQuery("x.eqloc_id", filterEqLocId, filterEqLocDesc, compNo);
        query.append("                )                         AS WORKERDESC			");
        query.append("            ,(SELECT COUNT(ed_type)||'종 ' || SUM(ct)||'개'		");
        query.append("                    FROM (		");
        query.append("                                            SELECT						");
        query.append("                                              y.educert_no  ed_type		");
        query.append("                                              ,COUNT(1)      ct			");
        query.append("                                            FROM  TAEDUUSRCERT x						");
        query.append("                                                                    ,TAEDUCERT y		");
        query.append("                                            WHERE 1=1									");
        query.append("                                                    AND   x.comp_no = y.comp_no		");
        query.append("                                                    AND   x.educert_id = y.educert_id	");
        query.append("                									  AND x.comp_no = '"+compNo+"'		");
        query.append("                                                    AND x.emp_id IN (SELECT xx.emp_id	");
        query.append("                                                                        FROM  TAEDUWORKTABLE xx			");
        query.append("                                                                        WHERE 1=1							");
        query.append("                														  AND xx.comp_no = '"+compNo+"'		");
        query.append("                                                                        AND  xx.work_end_date  IS NULL	");
        query.getEqLocLevelQuery("xx.eqloc_id", filterEqLocId, filterEqLocDesc, compNo);
        query.append("                                                                                                        )		");
        query.append("                                    GROUP BY y.educert_no		");
        query.append("                                    )							");
        query.append("                ) AS CERTIFIDESC								");
        query.append("            ,mc.MANAGEFACDESC            AS MANAGEFACDESC		");
        query.append("            ,mc.MANAGEFACS                              AS MANAGEFACS						");
        query.append("            ,mc.MANAGEFACF                           AS MANAGEFACF						");
        query.append("            , (SELECT  ROUND(U.RealRunHour / U.DRunHour * 100, 3) AS RunRate				");
        query.append("                FROM (SELECT																");
        query.append("                                             edh.GroupKey                AS GroupKey		");
        query.append("                                            ,SUM(((LAST_DAY(TO_DATE('"+toDate+"', 'yyyymmdd')) - TO_DATE('"+fromDate+"', 'yyyymmdd') ) * edh.DrunHour ) )                                AS DRunHour		");
        query.append("                                            ,SUM((LAST_DAY(TO_DATE('"+toDate+"', 'yyyymmdd')) - TO_DATE('"+fromDate+"', 'yyyymmdd') ) * edh.DrunHour  - NVL(rbd.StopHourTot, 0) )        AS RealRunHour		");
        query.append("                                FROM  raw_bd_data   rbd,						");
        query.append("                                            eq_def_hour   edh						");
        query.append("                                WHERE 1=1											");
        query.append("                                        AND rbd.equip_id(+) = edh.equip_id		");
        query.append("                                GROUP BY edh.GroupKey								");
        query.append("																					");
        query.append("                                ) U												");
        query.append("             )                                            AS WORKRUNRATEDESC		");
        query.append("      ,nvl(NC.WORKRUNRATEDIS, '0건 0시간')               AS WORKRUNRATEDIS		");
        query.append("      ,nvl(NC.WORKRUNRATEPMI, '0건 0시간')               AS WORKRUNRATEPMI		");
        query.append("      ,nvl(NC.WORKRUNRATEWOR, '0건 0시간')               AS WORKRUNRATEWOR		");
        query.append("      ,nvl(NC.WORKRUNRATEETC, '0건 0시간')               AS WORKRUNRATEETC		");
        query.append("            ,RC.PMINSPECTRATEDESC              			AS PMINSPECTRATEDESC	");
        query.append("            ,RC.PERINSPECTPLAN                          	AS PERINSPECTPLAN		");
        query.append("            ,RC.PERINSPECTEND                             AS PERINSPECTEND		");
        query.append(" , (SELECT COUNT(*)||'건'		");
        query.append("            FROM  (		");
        query.append("                                        SELECT		");
        query.append("                                                 x.wongpoint_id                          AS woNgPointId		");
        query.append("                                        FROM TAWONGPOINT x						");
        query.append("                                                            , TAPMINSLIST y		");
        query.append("                                                            , TAPMPOINT z			");
        query.append("                                                            , TAPMLST w			");
        query.append("                                                            , TAPMINSSCHED  v		");
        query.append("                                                            , TAEQUIPMENT  E		");
        query.append("                                        WHERE x.comp_no      = y.comp_no			");
        query.append("                                            AND y.comp_no      = z.comp_no		");
        query.append("                                            AND x.pm_point_id  = z.pm_point_id	");
        query.append("                                            AND x.pminslist_id = y.pminslist_id	");
        query.append("                                            AND y.pm_id        = w.pm_id			");
        query.append("                                            AND v.comp_no      = w.comp_no		");
        query.append("                                            AND v.pm_id        = w.pm_id			");
        query.append("                                            AND y.pminslist_id = v.pminslist_id		");
        query.append("                                            AND y.equip_id = E.equip_id				");
        query.append("                                            AND NVL(w.work_kind,'N')     = 'N'		");
        query.append("                                            AND NVL(w.ordinary_insp,'N') !='Y'		");
        query.append("                                            AND NVL(v.is_eins,'N')       != 'Y'		");
        query.append("                                            AND  x.comp_no                = '"+user.getCompNo()+"'		");
        query.append("                                            AND y.pmsched_status          = 'C'		");
        query.append("                                            AND x.pm_point_rslt_status    = 'BD'		");
        query.append("                                            AND x.pmi_type IN ( 'INS', 'RINS', 'DINS', 'PINS')		");
        query.append("                                            AND NVL(W.work_kind, '성능점검') <> 'FUNCINS'				");
        query.getEqLocLevelQuery("e.eqloc_id", filterEqLocId, filterEqLocDesc, compNo);
        query.getDateToDateQuery("x.actual_date", "x.actual_date", fromDate, toDate);
        query.append("                            )					");
        query.append("    ) AS PERINSPECTNG							");
        query.append(",fc.percheckplan          AS percheckplan		");
        query.append(",fc.percheckend                     AS percheckend		");
        query.append(" ,fg.percheckpass                                    AS percheckpass		");
        query.append(" ,fg.percheckfail                                            AS percheckfail		");
        query.append("FROM TAEQLOC x ,						");
        query.append("            MANAGE_COUNT MC,			");
        query.append("            NOTAM_COUNT  NC,			");
        query.append("            RINS_COUNT   RC,			");
        query.append("            FUNCINS_COUNT   FC,		");
        query.append("            FUNCINS_GDBD_COUNT FG		");
        query.append("WHERE 1=1		");
        query.getAndQuery("x.eqloc_id", filterEqLocId);
        query.append(this.getWhere(kacLocInfoDTO, user));
        query.getOrderByQuery("x.eqloc_id desc", kacLocInfoDTO.getOrderBy(), kacLocInfoDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacLocInfoDTO.getIsLoadMaxCount(), kacLocInfoDTO.getFirstRow()));

    }
    
    /**
     * Filter 조건
     * @author  euna0207
     * @version $Id$
     * @since   1.0
     * 
     * @param kacLocInfoDTO
     * @return
     * @throws Exception
     */
    private String getWhere(KacLocInfoDTO kacLocInfoDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();

        return query.toString();
    }

	public String findTotalCount(KacLocInfoDTO kacLocInfoDTO, User user) throws Exception 
	{
		QueryBuffer query = new QueryBuffer();
        
		String filterEqLocId = kacLocInfoDTO.getFilterEqLocId();

		query.append("SELECT											");
		query.append("     COUNT(1)										");
		query.append("FROM TAEQLOC		");
	    query.getAndQuery("x.eqloc", filterEqLocId);
        query.append(this.getWhere(kacLocInfoDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
}