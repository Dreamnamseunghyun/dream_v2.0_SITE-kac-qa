package enhance.kac.kpi.equip.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.kpi.equip.dao.KacKpiEquipDAO;
import enhance.kac.kpi.equip.dto.KacKpiEquipDTO;

/**
 * 시설목록 DAO
 * @author  euna0207
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacKpiEquipDAOTarget"
 * @spring.txbn id="kacKpiEquipDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacKpiEquipDAOOraImpl extends BaseJdbcDaoSupportOra implements KacKpiEquipDAO
{

	public List findList(KacKpiEquipDTO kacKpiEquipDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String equipId = kacKpiEquipDTO.getEquipId();
        String eqLocId = kacKpiEquipDTO.getFilterEqLocId();
        String eqLocDesc = kacKpiEquipDTO.getFilterEqLocDesc();
        String fromDate = kacKpiEquipDTO.getFilterFromDate();
        String toDate = kacKpiEquipDTO.getFilterToDate();
        String compNo = user.getCompNo();
        
        query.append("SELECT																		");
        query.append("       ''                                                   AS SEQNO			");
        query.append("      ,x.equip_id                                			  AS EQUIPID		");
        query.append("      ,"+fromDate+"                                		  AS FROMDATE		");
        query.append("      ,"+toDate+"                                			  AS TODATE			");
        query.append("      ,x.item_no                                 			  AS ITEMNO  		");
        query.append("      ,z.eqloc_id											  AS EQLOCID		");
        query.append("      ,(SELECT																");
        query.append("        l.description                                       					");
        query.append("        FROM   TAEQLOC l														");
        query.append("        WHERE  1=1															");
        query.append("        AND  l.is_use   = 'Y'													");
        query.append("        AND  l.comp_no  = '"+compNo+"'										");
        query.append("        AND  l.eqloc_lvl_type = 'L'											");
        query.append("        START WITH    l.eqloc_id  =   x.eqloc_id								");
        query.append("        CONNECT BY PRIOR l.p_eqloc_id  = l.eqloc_id)     AS EQLOCDESC			");
        query.append("      ,DECODE(x.eqctg_type,'MD','('||x.old_eq_no||')'||x.description,x.description)  AS EQUIPDESC    		");
        query.append("      ,x.model_no                                  		AS MODELDESC 		");
        query.append("      ,x.maker                                        	AS MAKERDESC  		");
        query.append("      ,x.setup_date                                		AS SETUPDATEDESC	");
        query.append("FROM   TAEQUIPMENT x  		 		 			");
        query.append("LEFT OUTER JOIN TAEQNAVIGATION y 		 			");
        query.append("ON x.comp_no = y.comp_no 		 		 			");
        query.append("AND x.equip_id = y.equip_id	 		 			");
        query.append("LEFT OUTER JOIN TAEQLOC z        		 			");
        query.append("ON x.eqloc_id  = z.eqloc_id	 		 			");
        query.append("WHERE  1 = 1		 		 		 		 		");
        query.append("AND x.eqctg_type= 'AS'							");
        query.append("AND x.comp_no = '"+compNo+"'						");
        query.append("AND x.eq_status NOT IN ('D','X')					");
        query.getAndQuery("x.equip_id", equipId);
        query.getEqLocLevelQuery("x.eqloc_id", eqLocId, eqLocDesc, compNo);
        query.append(this.getWhere(kacKpiEquipDTO, user));
        query.getOrderByQuery("x.equip_id DESC", kacKpiEquipDTO.getOrderBy(), kacKpiEquipDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString(kacKpiEquipDTO.getIsLoadMaxCount(), kacKpiEquipDTO.getFirstRow()));
    }
	
    public KacKpiEquipDTO findDetail(KacKpiEquipDTO kacKpiEquipDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String equipId = kacKpiEquipDTO.getEquipId();
        String fromDate = kacKpiEquipDTO.getFilterFromDate();
        String toDate = kacKpiEquipDTO.getFilterToDate();
        String compNo = user.getCompNo();
        String fromDateYm = kacKpiEquipDTO.getFilterFromDate().substring(0,6);
        String toDateYm = kacKpiEquipDTO.getFilterToDate().substring(0,6);
        
        query.append("WITH					");
        query.append("raw_bd_data AS (		");
        query.append("SELECT				");
        query.append("         SUM(ROUND((TO_DATE(bd.EQSTOP_EDATE||''||bd.EQSTOP_ETIME, 'yyyy-mm-dd HH24:MI:SS') -  TO_DATE(bd.EQSTOP_SDATE||''||bd.EQSTOP_STIME, 'yyyy-mm-dd HH24:MI:SS')) * 24 )) StopHourTot --운용중(정)지시간 - 계		");
        query.append("        ,eq.equip_id		");
        query.append("FROM TABDLST    bd,		");
        query.append("            TABDEQUIP  be,		");
        query.append("            TACDSYSD   cd,		");
        query.append("            TACDSYSM   cs,		");
        query.append("            TALANG     l1,		");
        query.append("            TAEQUIPMENT  eq,		");
        query.append("            TAEQLOC     lo,		");
        query.append("            TACDSYSD    lc		");
        query.append("WHERE 1=1							");
        query.append("AND bd.comp_no    = be.comp_no(+)		");
        query.append("AND bd.bdlst_id   = be.bdlst_id(+)	");
        query.append("AND bd.bdlst_type = cd.cdsysd_no		");
        query.append("AND cd.key_type  = l1.key_type		");
        query.append("AND cd.key_no    = l1.key_no			");
        query.append("AND l1.lang      = '"+user.getLangId()+"'				");
        query.append("AND cd.cdsysm_id = cs.cdsysm_id		");
        query.append("AND cs.list_type = 'BDLST_TYPE'		");
        query.append("AND cs.is_use    = 'Y'				");
        query.append("AND be.comp_no  = eq.comp_no			");
        query.append("AND be.equip_id = eq.equip_id			");
        query.append("AND bd.bdlst_status = 'C'				");
        query.append("AND eq.comp_no    = lo.comp_no		");
        query.append("AND eq.eqloc_id   = lo.eqloc_id		");
        query.append("AND lc.cdsysd_no  = lo.airport_code	");
        query.append("AND lc.list_type  = 'AIRPORT_CODE'	");
        query.append("AND lc.is_use     = 'Y'				");
        query.getAndQuery("eq.equip_id", equipId);
        query.append(" AND SUBSTR(bd.EQSTOP_SDATE, 1, 6)  >= '"+fromDateYm+"'  				");
        query.append(" AND SUBSTR(bd.EQSTOP_EDATE, 1, 6)  <= '"+toDateYm+"'  				");
        query.append("GROUP BY eq.equip_id		");
        query.append(")						");
        query.append(",						");
        query.append("eq_def_hour AS		");
        query.append("(						");
        query.append("SELECT				");
        query.append("         eq.equip_id     AS Equip_Id		");
        query.append("        ,eq.eqloc_id     AS eqloc_id		");
        query.append("        ,eq.drun_hour    AS DrunHour		");
        query.append("        ,'Grouping'      AS GroupKey		");
        query.append("FROM TAEQUIPMENT eq		");
        query.append("WHERE 1=1			");
        query.getAndQuery("eq.equip_id", equipId);
        query.append(")					");
        query.append(",					");
        query.append("BD_ALL  AS		");
        query.append("(					");
        query.append(" SELECT			");
        query.append("                                 al.Equip_Id         AS Equip_Id														");
        query.append("                                ,MAX(DECODE(al.CdSysdNo, 'BD010', NVL(al.BdCountTime,0)))    AS WORKRUNRATEDIS		");
        query.append("                                ,MAX(DECODE(al.CdSysdNo, 'BD020', NVL(al.BdCountTime,0)))    AS WORKRUNRATEPMI		");
        query.append("                                ,MAX(DECODE(al.CdSysdNo, 'BD100', NVL(al.BdCountTime,0)))    AS WORKRUNRATEWOR		");
        query.append("                                ,MAX(DECODE(al.CdSysdNo, 'BD110', NVL(al.BdCountTime,0)))    AS WORKRUNRATEETC		");
        query.append("																											");
        query.append("                    FROM (																				");
        query.append("                                                SELECT													");
        query.append("                                                             xx.cdsysd_no         AS CdSysdNo				");
        query.append("                                                            ,be.equip_id               AS equip_id		");
        query.append("                                                            ,NVL(COUNT(x.bdlst_id ), 0) ||'건 '||");
        query.append("                                                             TO_CHAR(NVL(ROUND((SUM(TO_DATE(x.EQSTOP_EDATE||''||x.EQSTOP_ETIME, 'yyyy-mm-dd HH24:MI:SS') -  TO_DATE(x.EQSTOP_SDATE||''||x.EQSTOP_STIME, 'yyyy-mm-dd HH24:MI:SS')) * 24)), 0) , '999,999,999.0')||'시간'   BdCountTime		");
        query.append("                                                FROM TABDLST x, TABDEQUIP  be, TACDSYSD xx				");
        query.append("                                                WHERE 1=1													");
        query.append("                                                        AND  x.bdlst_type = xx.cdsysd_no					");
        query.append("                                                        AND x.bdlst_id = be.bdlst_id						");
        query.append("                                                        AND   xx.is_use = 'Y'								");
        query.append("                                                        AND  xx.cdsysm_id = (SELECT cd.cdsysm_id			");
        query.append("                                                                              FROM TACDSYSM  cd			");
        query.append("                                                                              WHERE 1 = 1					");
        query.append("                                                                              AND  cd.list_type = 'BDLST_TYPE'		");
        query.append("                                                                              AND  cd.is_use = 'Y'					");
        query.append("                                                                            )											");
        query.getAndQuery("be.equip_id", equipId);
        query.getDateToDateQuery("x.eqstop_sdate", "x.eqstop_edate", fromDate, toDate);
        query.append("                                                GROUP BY						");
        query.append("                                                            xx.cdsysd_no		");
        query.append("                                                            ,be.equip_id		");
        query.append("                                                ORDER BY						");
        query.append("                                                             xx.cdsysd_no		");
        query.append("                                            )          al						");
        query.append("            GROUP BY															");
        query.append("                        al.Equip_Id											");
        query.append(")																				");
        query.append(",							");
        query.append("EINS_COUNT_RATE  AS		");
        query.append("    (						");
        query.append("               SELECT		");
        query.append("                      a.equip_id		");
        query.append("                      ,NVL(SUM(NVL(a.planP, 0) ) + SUM(NVL(a.planS, 0) ) + SUM(NVL(a.COMPLETE, 0)),0)||'건'   AS PERINSPECTPLAN		");
        query.append("                      ,SUM(NVL(a.COMPLETE, 0))||'건'                                                                                                                                                        AS PERINSPECTEND		");
        query.append("                      ,ROUND(SUM(NVL(a.COMPLETE, 0)) / (SUM(NVL(a.planP, 0) ) + SUM(NVL(a.planS, 0) ) + SUM(NVL(a.COMPLETE, 0))) * 100, 1)  AS PMINSPECTRATEDESC		");
        query.append("                    FROM (		");
        query.append("                            SELECT x.equip_id    equip_id		");
        query.append("                                   ,DECODE(x.pmsched_status, 'P', COUNT(1))  planP		");
        query.append("                                   ,DECODE(x.pmsched_status, 'S', COUNT(1))  planS		");
        query.append("                                   ,DECODE(x.pmsched_status, 'C', COUNT(1))   COMPLETE		");
        query.append("                            FROM TAPMINSSCHED x INNER JOIN TAPMLST y  ON x.comp_no = y.comp_no AND x.pm_id=y.pm_id		");
        query.append("                            WHERE 1=1										");
        query.append("  AND x.comp_no      = '"+compNo+"'                    			   		");
        query.getAndQuery("x.equip_id", equipId);
        query.getAndDateQuery("x.plan_date", fromDate, toDate);
        query.append("                                    AND NVL(y.work_kind,'N') = 'N'		");
        query.append("                                    AND NVL(y.ordinary_insp,'N') !='Y'	");
        query.append("                                    AND NVL(x.is_eins,'N') != 'Y'			");
        query.append("                            GROUP BY x.equip_id, x.pmsched_status			");
        query.append("													");
        query.append("                                ) a				");
        query.append("                       GROUP BY					");
        query.append("                                   a.equip_id		");
        query.append("    )												");
        query.append(",													");
        query.append("FUNCINS_COUNT  AS				");
        query.append("(								");
        query.append("   SELECT						");
        query.append("             a.equip_id		");
        query.append("            ,NVL(SUM(NVL(a.planP, 0) ) + SUM(NVL(a.planS, 0) ) + SUM(NVL(a.COMPLETE, 0)),0)||'건'   AS PERCHECKPLAN		");
        query.append("            ,NVL(SUM(NVL(a.COMPLETE, 0)),0)||'건'     											  AS PERCHECKEND		");
        query.append("        FROM (																			");
        query.append("                SELECT x.equip_id    equip_id												");
        query.append("                       ,DECODE(NVL(x.pmsched_status, 0), 'P', COUNT(1))  planP			");
        query.append("                       ,DECODE(NVL(x.pmsched_status, 0), 'S', COUNT(1))  planS			");
        query.append("                       ,DECODE(NVL(x.pmsched_status, 0), 'C', COUNT(1))   COMPLETE		");
        query.append("                FROM TAPMINSSCHED x														");
        query.append("                                        INNER JOIN TAPMLST y  ON x.comp_no = y.comp_no AND x.pm_id=y.pm_id		");
        query.append("                WHERE 1=1													");
        query.append("  AND x.comp_no      = '"+compNo+"'                    			   		");
        query.getAndQuery("x.equip_id", equipId);
        query.getAndDateQuery("x.plan_date", fromDate, toDate);
        query.append("                        AND NVL(y.work_kind,'N')  = 'FUNCINS'				");
        query.append("                GROUP BY x.equip_id, x.pmsched_status						");
        query.append("                        )             a									");
        query.append("            GROUP BY														");
        query.append("                        a.equip_id										");
        query.append(")		");
        query.append(",		");
        query.append("FUNCINS_GDBD_COUNT  AS			");
        query.append("(              					");
        query.append("                      SELECT		");
        query.append("                                                  cc.equip_id                 AS equip_id			");
        query.append("                                                 ,SUM(cc.PERCHECKPASS)        AS PERCHECKPASS		");
        query.append("                                                 ,SUM(cc.PERCHECKFAIL)        AS PERCHECKFAIL		");
        query.append("                                FROM (															");
        query.append("																									");
        query.append("                                        SELECT													");
        query.append("                                              x.equip_id                 AS equip_id				");
        query.append("                                             ,NVL(DECODE(MAX(a.pm_point_rslt_status), 'GD'  , 1), 0)     AS PERCHECKPASS		");
        query.append("                                             ,NVL(DECODE(MAX(a.pm_point_rslt_status), 'BD'  , 1), 0)     AS PERCHECKFAIL		");
        query.append("                                        FROM TAPMINSSCHED x		");
        query.append("                                                            INNER JOIN TAPMLST y           ON   x.comp_no = y.comp_no AND x.pm_id   = y.pm_id		");
        query.append("                                                            INNER JOIN TAPMINSPOINT a  ON   x.pminslist_id = a.pminslist_id		");
        query.append("                                                            INNER JOIN TAEQUIPMENT E   ON   x.equip_id = E.equip_id		");
        query.append("                                        WHERE 1=1											");
        query.append("  AND x.comp_no      = '"+compNo+"'                    			   						");
        query.append("                                                AND NVL(y.work_kind,'N')  = 'FUNCINS'		");
        query.append("                                                AND x.pmsched_status = 'C'		");
        query.getAndQuery("x.equip_id", equipId);
        query.getAndDateQuery("x.plan_date", fromDate, toDate);
        query.append("                                        GROUP BY x.equip_id ,  a.pminssched_id	");
        query.append("                                        )      cc									");
        query.append("                              GROUP BY     cc.equip_id							");
        query.append(")				");
        query.append("SELECT		");
        query.append("      ''                                                    	AS ISDELCHECK		");
        query.append("      , ''                                                  	AS SEQNO			");
        query.append("      ,x.equip_id                                           	AS EQUIPID			");
        query.append("      ,x.description                                          AS EQUIPDESC		");
        query.append("      ,"+fromDate+"                                		 	AS FROMDATE			");
        query.append("      ,"+toDate+"                                			  	AS TODATE			");
        query.append("      ,x.item_no                                              AS ITEMNO			");
        query.append("      ,z.eqloc_id												AS EQLOCID			");
        query.append("      ,(SELECT																	");
        query.append("        l.description                                       						");
        query.append("        FROM   TAEQLOC l															");
        query.append("        WHERE  1=1																");
        query.append("        AND  l.is_use   = 'Y'														");
        query.append("        AND  l.comp_no  = '"+compNo+"'											");
        query.append("        AND  l.eqloc_lvl_type = 'L'												");
        query.append("        START WITH    l.eqloc_id  =   x.eqloc_id									");
        query.append("        CONNECT BY PRIOR l.p_eqloc_id  = l.eqloc_id)     		AS EQLOCDESC		");
        query.append("      ,x.model_no                                        		AS MODELDESC		");
        query.append("      ,x.maker                                                AS MAKERDESC		");
        query.append("      ,x.setup_date                                        	AS SETUPDATEDESC	");
        query.append("                , (SELECT  ROUND(U.RealRunHour / U.DRunHour * 100, 3) AS RunRate			");
        query.append("                FROM (SELECT																");
        query.append("                                             edh.GroupKey                AS GroupKey		");
        query.append("                                            ,SUM(((LAST_DAY(TO_DATE('"+toDate+"', 'yyyymmdd')) - TO_DATE('"+fromDate+"', 'yyyymmdd') ) * edh.DrunHour ) )                                AS DRunHour		");
        query.append("                                            ,SUM((LAST_DAY(TO_DATE('"+toDate+"', 'yyyymmdd')) - TO_DATE('"+fromDate+"', 'yyyymmdd') ) * edh.DrunHour  - NVL(rbd.StopHourTot, 0) )        AS RealRunHour		");
        query.append("                                FROM  raw_bd_data   rbd,			");
        query.append("                                            eq_def_hour   edh		");
        query.append("                                WHERE 1=1							");
        query.append("                                        AND rbd.equip_id(+) = edh.equip_id		");
        query.getAndQuery("edh.equip_id", equipId);
        query.append("                                GROUP BY edh.GroupKey								");
        query.append("																					");
        query.append("                                ) U												");
        query.append("             )                                             				AS workrunratedesc		");
        query.append("      ,nvl(bd.workrunratedis, '0건  0시간')                               AS workrunratedis		");
        query.append("      ,nvl(bd.workrunratepmi, '0건  0시간')                               AS workrunratepmi		");
        query.append("      ,nvl(bd.workrunratewor, '0건  0시간')                               AS workrunratewor		");
        query.append("      ,nvl(bd.workrunrateetc, '0건  0시간')                               AS workrunrateetc		");
        query.append("      ,ec.perinspectplan                                            		AS perinspectplan		");
        query.append("      ,ec.perinspectend                                             		AS perinspectend		");
        query.append("      ,ec.pminspectratedesc                                        		AS pminspectratedesc	");
        query.append(" , (SELECT COUNT(*)||'건'						");
        query.append("        FROM  (		");
        query.append("                                SELECT		");
        query.append("                                         x.wongpoint_id                          AS woNgPointId		");
        query.append("                                FROM TAWONGPOINT x, TAPMINSLIST y, TAPMPOINT z, TAPMLST w, TAPMINSSCHED  v		");
        query.append("                                WHERE x.comp_no      = y.comp_no				");
        query.append("                                    AND y.comp_no      = z.comp_no			");
        query.append("                                    AND x.pm_point_id  = z.pm_point_id		");
        query.append("                                    AND x.pminslist_id = y.pminslist_id		");
        query.append("                                    AND y.pm_id        = w.pm_id				");
        query.append("                                    AND v.comp_no      = w.comp_no			");
        query.append("                                    AND v.pm_id        = w.pm_id				");
        query.append("                                    AND y.pminslist_id = v.pminslist_id		");
        query.append("                                    AND NVL(w.work_kind,'N')     = 'N'		");
        query.append("                                    AND NVL(w.ordinary_insp,'N') !='Y'		");
        query.append("                                    AND NVL(v.is_eins,'N')       != 'Y'		");
        query.append("  AND x.comp_no      = '"+compNo+"'                    			   			");
        query.append("                                    AND y.pmsched_status  = 'C'				");
        query.append("                                    AND x.pm_point_rslt_status  = 'BD'		");
        query.append("                                    AND x.pmi_type IN ( 'INS', 'RINS', 'DINS', 'PINS') 		");
        query.append("                                    AND NVL(W.work_kind, '성능점검') <> 'FUNCINS'		");
        query.getAndQuery("x.equip_id", equipId);
        query.getAndDateQuery("x.actual_date", fromDate, toDate);
        query.append("                                )				");
        query.append("        )           		AS PERINSPECTNG		");
        query.append(" ,fc.percheckplan      	AS percheckplan		");
        query.append(" ,fc.percheckend       	AS percheckend		");
        query.append(" ,fg.percheckpass         AS percheckpass		");
        query.append(" ,fg.percheckfail         AS percheckfail		");
        query.append("FROM   TAEQUIPMENT x		");
        query.append("                        LEFT OUTER JOIN TAEQNAVIGATION y	");
        query.append("                        ON x.comp_no = y.comp_no			");
        query.append("                        AND x.equip_id = y.equip_id		");
        query.append("                        LEFT OUTER JOIN TAEQLOC z			");
        query.append("                        ON x.eqloc_id  = z.eqloc_id		");
        query.append("                        LEFT OUTER JOIN BD_ALL  BD		");
        query.append("                        ON x.equip_id  = bd.equip_id		");
        query.append("                        LEFT OUTER JOIN EINS_COUNT_RATE  EC");
        query.append("                        ON x.equip_id  = EC.equip_id		");
        query.append("                        LEFT OUTER JOIN FUNCINS_COUNT     FC");
        query.append("                        ON x.equip_id  = FC.equip_id		");
        query.append("                        LEFT OUTER JOIN FUNCINS_GDBD_COUNT     FG		");
        query.append("                        ON x.equip_id  = FG.equip_id		");
        query.append("WHERE  1 = 1							");
        query.append("        AND x.eqctg_type= 'AS'		");
        query.append("  AND x.comp_no      = '"+compNo+"'                    			   		");
        query.append("        AND x.eq_status NOT IN ('D','X')		");
        query.getAndQuery("x.equip_id", equipId);
        query.append(this.getWhere(kacKpiEquipDTO, user));
        query.getOrderByQuery("x.equip_id DESC", kacKpiEquipDTO.getOrderBy(), kacKpiEquipDTO.getDirection());
        
        kacKpiEquipDTO = (KacKpiEquipDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new KacKpiEquipDTO()));

        return kacKpiEquipDTO;
    }
    
    /**
     * Filter 조건
     * @author  euna0207
     * @version $Id$
     * @since   1.0
     * 
     * @param kacKpiEquipDTO
     * @return
     * @throws Exception
     */
    private String getWhere(KacKpiEquipDTO kacKpiEquipDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();

        return query.toString();
    }

	public String findTotalCount(KacKpiEquipDTO kacKpiEquipDTO, User user) throws Exception 
	{
		QueryBuffer query = new QueryBuffer();
        
		String equipId = kacKpiEquipDTO.getEquipId();
        String eqLocId = kacKpiEquipDTO.getFilterEqLocId();
        String eqLocDesc = kacKpiEquipDTO.getFilterEqLocDesc();
        String compNo = user.getCompNo();
		
        query.append("SELECT											");
		query.append("     COUNT(1)										");
		query.append("FROM   TAEQUIPMENT x  		 		 			");
        query.append("LEFT OUTER JOIN TAEQNAVIGATION y 		 			");
        query.append("ON x.comp_no = y.comp_no 		 		 			");
        query.append("AND x.equip_id = y.equip_id	 		 			");
        query.append("LEFT OUTER JOIN TAEQLOC z        		 			");
        query.append("ON x.eqloc_id  = z.eqloc_id	 		 			");
        query.append("WHERE  1 = 1		 		 		 		 		");
        query.append("AND x.eqctg_type= 'AS'							");
        query.append("AND x.comp_no = '"+compNo+"'						");
        query.append("AND x.eq_status NOT IN ('D','X')					");
        query.getAndQuery("x.equip_id", equipId);
        query.getEqLocLevelQuery("x.eqloc_id", eqLocId, eqLocDesc, compNo);
        query.append(this.getWhere(kacKpiEquipDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
}