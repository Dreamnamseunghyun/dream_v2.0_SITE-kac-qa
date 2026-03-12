package dream.work.cal.pmrinsperiod.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.cal.pmrinsperiod.dao.WorkCalPmRInsPeriodListDAO;
import dream.work.cal.pmrinsperiod.dto.WorkCalPmRInsPeriodCommonDTO;

/**
 * 예방작업일정(기간) - 목록 dao
 * @author  kim21017
 * @version $Id: WorkCalPmRInsPeriodListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmRInsPeriodListDAOTarget"
 * @spring.txbn id="workCalPmRInsPeriodListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkCalPmRInsPeriodListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkCalPmRInsPeriodListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkCalPmRInsPeriodListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsPeriodCommonDTO
     * @return List
     */
    public List findSchedList(WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                   ");
        query.append("        ''                                                               as seqNo        ");
        query.append("       ,''                                                               as isDelCheck   ");
        query.append("       ,x.pminssched_id                                                  as pmInsSchedId ");
        query.append("       ,x.plan_date                                                      as planDate     ");
        query.append("       ,x.sched_date                                                     as schedDate    ");
        query.append("       ,z.wkor_date                                                      as wkorDate     ");
        query.append("       ,z.close_date                                                     as completeDate ");
        query.append("       ,y.pm_no                                                          as pmNo         ");
        query.append("       ,nvl(z.description, y.description)                                as pmDesc       ");
        query.append("       ,x.pmsched_status                                                 as pmStatusCode ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'PMSCHED_STATUS'                                           ");
        query.append("                    AND   bb.key_no = x.pmsched_status                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.pmsched_status                                                        ");
        query.append("         AND   aa.list_type = 'PMSCHED_STATUS'                                                     ");
        query.append("       )                                                                 AS pmSchedStatus          ");
//        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmSchedStatus ");
        query.append("       ,(SELECT MAX(aa.eqasmb_desc) 					                                    ");
        query.append("       	 FROM TAPMPOINT aa                          					                ");
        query.append("          WHERE x.comp_no = aa.comp_no                                                    ");
        query.append("            AND x.pm_id = aa.pm_id)			                           as eqasmbDesc    ");
        query.append("       ,(SELECT cc.description                                        					");
        query.append("       	 FROM TACDSYSD cc                                         						");
        query.append("          WHERE cc.list_type = 'AIRPORT_CODE'                                             ");
        query.append("         	  AND cc.cdsysd_no = (SELECT bb.airport_code                                    ");
        query.append("       	 						FROM TAEQUIPMENT aa, TAEQLOC bb                         ");
        query.append("          					   WHERE aa.comp_no = bb.comp_no                            ");
        query.append("            						 AND aa.eqloc_id = bb.eqloc_id			    			");
        query.append("            						 AND aa.equip_id = x.equip_id))		as airportDesc      ");
        query.append("       ,(SELECT bb.full_desc                                           					");
        query.append("       	 FROM TAEQUIPMENT aa, TAEQLOC bb                                          		");
        query.append("          WHERE aa.comp_no = bb.comp_no                                                   ");
        query.append("            AND aa.eqloc_id = bb.eqloc_id			    									");
        query.append("            AND aa.equip_id = x.equip_id)          	                  as eqlocDesc	    ");
        query.append("       ,(SELECT aa.description from TAEQUIPMENT aa                                          ");
        query.append("          WHERE x.comp_no = aa.comp_no                                                      ");
        query.append("                AND x.equip_id = aa.equip_id)                            as equipDesc       ");
        query.append("       ,(SELECT aa.description FROM TADEPT aa                                               ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("           AND y.dept_id = aa.dept_id)                                   as deptDesc        ");
        query.append("       ,(SELECT aa.description FROM TAWKCTR aa                                              ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("              AND y.wkctr_id = aa.wkctr_id)                              as wkCtrDesc       ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                           ");
        query.append("                    AND   bb.key_no = y.schedule_type                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.schedule_type                                                        ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                     ");
        query.append("       )                                                                 AS scheduleTypeDesc          ");
//        query.append("      ,SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"')    as scheduleTypeDesc");
        query.append("      ,y.cycle || y.period_type                                          as cycle           ");
//        query.append("       ,(SELECT                                                                               ");
//	    query.append("               NVL((SELECT                                                                    ");
//	    query.append("                          bb.key_name                                                         ");
//	    query.append("                    FROM TALANG bb                                                            ");
//	    query.append("                    WHERE 1=1                                                                 ");
//	    query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
//	    query.append("                    AND   bb.key_type = 'CODESET'			                                    ");
//	    query.append("                    AND   bb.key_no = 'CYCLE_TYPE.'||y.cycle 	                                ");
//	    query.append("                   ), aa.description)                                                         ");
//	    query.append("         FROM  TACDSYSD aa                                                                    ");
//	    query.append("         WHERE 1=1                                                                            ");
//	    query.append("         AND   aa.is_use = 'Y'                                                                ");
//	    query.append("         AND   aa.cdsysd_no = y.cycle                                              		    ");
//	    query.append("         AND   aa.list_type = 'CYCLE_TYPE'                                            		");
//	    query.append("       )                                                                 	AS cycle     	");
        query.append("      ,y.USAGE                                                           as USAGE           ");
        query.append("      ,y.pm_id                                                           as pmId            ");
        query.append("      ,x.PMINSLIST_ID                                                    as pmInsListId     ");
        query.append("      ,y.work_kind                                                       as workKindId   		");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'WORK_KIND'                                           ");
        query.append("                    AND   bb.key_no = y.work_kind                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.work_kind                                                        ");
        query.append("         AND   aa.list_type = 'WORK_KIND'                                                     ");
        query.append("       )                                                                 AS workKind          ");
//        query.append("      ,SFACODE_TO_DESC(y.work_kind,'WORK_KIND','SYS','','"+user.getLangId()+"') as workKind	");
        query.append("      ,x.equip_id                                                    	   as equipId     	  	");
        query.append("      ,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param  		");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id     ");
        query.append("		LEFT OUTER JOIN TAPMINSLIST z ON x.comp_no = z.comp_no AND x.pminssched_id = z.pminssched_id	");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmRInsPeriodCommonDTO, user));
     
        query.getOrderByQuery("x.plan_date, y.description", workCalPmRInsPeriodCommonDTO.getOrderBy(), workCalPmRInsPeriodCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workCalPmRInsPeriodCommonDTO.getIsLoadMaxCount(), workCalPmRInsPeriodCommonDTO.getFirstRow()));
    }
    public List findSchedFlyinsList(WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                   ");
        query.append("        ''                                                               as seqNo        ");
        query.append("       ,''                                                               as isDelCheck   ");
        query.append("       ,x.pminssched_id                                                  as pmInsSchedId ");
        query.append("       ,x.plan_date                                                      as planDate     ");
        query.append("       ,x.sched_date                                                     as schedDate    ");
        query.append("       ,z.wkor_date                                                      as wkorDate     ");
        query.append("       ,x.actual_date                                                    as completeDate ");
        query.append("       ,(SELECT cc.description                                        					");
        query.append("       	 FROM TACDSYSD cc                                         						");
        query.append("          WHERE cc.list_type = 'AIRPORT_CODE'                                             ");
        query.append("         	  AND cc.cdsysd_no = (SELECT bb.airport_code                                    ");
        query.append("       	 						FROM TAEQUIPMENT aa, TAEQLOC bb                         ");
        query.append("          					   WHERE aa.comp_no = bb.comp_no                            ");
        query.append("            						 AND aa.eqloc_id = bb.eqloc_id			    			");
        query.append("            						 AND aa.equip_id = x.equip_id))		as airportDesc      ");
        query.append("       ,(SELECT bb.full_desc                                           					");
        query.append("       	 FROM TAEQUIPMENT aa, TAEQLOC bb                                          		");
        query.append("          WHERE aa.comp_no = bb.comp_no                                                   ");
        query.append("            AND aa.eqloc_id = bb.eqloc_id			    									");
        query.append("            AND aa.equip_id = x.equip_id)          	                  as eqlocDesc	    ");
        query.append("		 ,(CASE y.work_kind WHEN 'FREGINS'  												");
        query.append("               THEN (SELECT aa.sched_date                                                 ");
        query.append("               	     FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id                   ");
        query.append("                      WHERE aa.comp_no = x.comp_no                                        ");
        query.append("                        AND aa.p_pminssched_id = x.pminssched_id                          ");
        query.append("                        AND bb.work_kind = 'FPREINS') 									");
        query.append("               ELSE (SELECT aa.sched_date 												");
        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
        query.append("                      WHERE aa.comp_no = x.comp_no 										");
        query.append("                        AND aa.p_pminssched_id = x.p_pminssched_id 						");
        query.append("                        AND bb.work_kind='FPREINS') END) 					AS fPreDate		");
        query.append("       ,(CASE y.work_kind WHEN 'FREGINS'  												");
        query.append("               THEN x.sched_date 															");
        query.append("               ELSE (SELECT aa.sched_date 												");
        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
        query.append("                      WHERE aa.comp_no = x.comp_no 										");
        query.append("                        AND aa.pminssched_id = x.p_pminssched_id 							");
        query.append("                        AND bb.work_kind='FREGINS') END)   				AS fRegDate		");
        query.append("		 ,(CASE y.work_kind WHEN 'FREGINS'  												");
        query.append("               THEN (SELECT aa.sched_date                                                 ");
        query.append("               	     FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id                   ");
        query.append("                      WHERE aa.comp_no = x.comp_no                                        ");
        query.append("                        AND aa.p_pminssched_id = x.pminssched_id                          ");
        query.append("                        AND bb.work_kind = 'FPOSINS') 									");
        query.append("               ELSE (SELECT aa.sched_date 												");
        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
        query.append("                      WHERE aa.comp_no = x.comp_no 										");
        query.append("                        AND aa.p_pminssched_id = x.p_pminssched_id 						");
        query.append("                        AND bb.work_kind='FPOSINS') END)  				AS fPosDate		");
        query.append("		 ,(CASE y.work_kind WHEN 'FREGINS'  												");
        query.append("               THEN (SELECT aa.sched_date                                                 ");
        query.append("               	     FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id                   ");
        query.append("                      WHERE aa.comp_no = x.comp_no                                        ");
        query.append("                        AND aa.p_pminssched_id = x.pminssched_id                          ");
        query.append("                        AND bb.work_kind = 'FRSTINS') 									");
        query.append("               ELSE (SELECT aa.sched_date 												");
        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
        query.append("                      WHERE aa.comp_no = x.comp_no 										");
        query.append("                        AND aa.p_pminssched_id = x.p_pminssched_id 						");
        query.append("                        AND bb.work_kind='FRSTINS')  END)					AS fRstDate		");
        query.append("       ,y.pm_no                                                          as pmNo         ");
        query.append("       ,nvl(z.description, y.description)                                as pmDesc       ");
        query.append("       ,x.pmsched_status                                                 as pmStatusCode ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'PMSCHED_STATUS'                                           ");
        query.append("                    AND   bb.key_no = x.pmsched_status                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.pmsched_status                                                        ");
        query.append("         AND   aa.list_type = 'PMSCHED_STATUS'                                                     ");
        query.append("       )                                                                 AS pmSchedStatus          ");
//        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmSchedStatus ");
        query.append("       ,(SELECT aa.description from TAEQUIPMENT aa                                          ");
        query.append("          WHERE x.comp_no = aa.comp_no                                                      ");
        query.append("                AND x.equip_id = aa.equip_id)                            as equipDesc       ");
        query.append("       ,(SELECT aa.description FROM TADEPT aa                                               ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("           AND y.dept_id = aa.dept_id)                                   as deptDesc        ");
        query.append("       ,(SELECT aa.description FROM TAWKCTR aa                                              ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("              AND y.wkctr_id = aa.wkctr_id)                              as wkCtrDesc       ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                           ");
        query.append("                    AND   bb.key_no = y.schedule_type                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.schedule_type                                                        ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                     ");
        query.append("       )                                                                 AS scheduleTypeDesc          ");
//        query.append("      ,SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"')    as scheduleTypeDesc");
        query.append("      ,y.cycle||y.period_type                                            as cycle           ");
        query.append("      ,y.USAGE                                                           as USAGE           ");
        query.append("      ,y.pm_id                                                           as pmId            ");
        query.append("      ,x.PMINSLIST_ID                                                    as pmInsListId     ");
        query.append("      ,y.work_kind                                                       as workKindId   		");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'WORK_KIND'                                           ");
        query.append("                    AND   bb.key_no = y.work_kind                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.work_kind                                                        ");
        query.append("         AND   aa.list_type = 'WORK_KIND'                                                     ");
        query.append("       )                                                                 AS workKind          ");
//        query.append("      ,SFACODE_TO_DESC(y.work_kind,'WORK_KIND','SYS','','"+user.getLangId()+"') as workKind	");
        query.append("      ,x.equip_id                                                    	   as equipId     	  	");
        query.append("      ,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param  		");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id     ");
        query.append("		LEFT OUTER JOIN TAPMINSLIST z ON x.comp_no = z.comp_no AND x.pminssched_id = z.pminssched_id	");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmRInsPeriodCommonDTO, user));
     
        query.getOrderByQuery("x.plan_date, y.description", workCalPmRInsPeriodCommonDTO.getOrderBy(), workCalPmRInsPeriodCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workCalPmRInsPeriodCommonDTO.getIsLoadMaxCount(), workCalPmRInsPeriodCommonDTO.getFirstRow()));
    }
    public List findSchedRadioinsList(WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                   ");
        query.append("        ''                                                               as seqNo        ");
        query.append("       ,''                                                               as isDelCheck   ");
        query.append("       ,x.pminssched_id                                                  as pmInsSchedId ");
        query.append("       ,x.plan_date                                                      as planDate     ");
        query.append("       ,x.sched_date                                                     as schedDate    ");
        query.append("       ,z.wkor_date                                                      as wkorDate     ");
        query.append("       ,x.actual_date                                                    as completeDate ");
        query.append("       ,(SELECT cc.description                                        					");
        query.append("       	 FROM TACDSYSD cc                                         						");
        query.append("          WHERE cc.list_type = 'AIRPORT_CODE'                                             ");
        query.append("         	  AND cc.cdsysd_no = (SELECT bb.airport_code                                    ");
        query.append("       	 						FROM TAEQUIPMENT aa, TAEQLOC bb                         ");
        query.append("          					   WHERE aa.comp_no = bb.comp_no                            ");
        query.append("            						 AND aa.eqloc_id = bb.eqloc_id			    			");
        query.append("            						 AND aa.equip_id = x.equip_id))		as airportDesc      ");
        query.append("       ,(SELECT bb.full_desc                                           					");
        query.append("       	 FROM TAEQUIPMENT aa, TAEQLOC bb                                          		");
        query.append("          WHERE aa.comp_no = bb.comp_no                                                   ");
        query.append("            AND aa.eqloc_id = bb.eqloc_id			    									");
        query.append("            AND aa.equip_id = x.equip_id)          	                  as eqlocDesc	    ");
        query.append("		 ,(CASE y.work_kind WHEN 'RREGINS'  												");
        query.append("               THEN (SELECT aa.sched_date                                                 ");
        query.append("               	     FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id                   ");
        query.append("                      WHERE aa.comp_no = x.comp_no                                        ");
        query.append("                        AND aa.p_pminssched_id = x.pminssched_id                          ");
        query.append("                        AND bb.work_kind = 'RPREINS') 									");
        query.append("               ELSE (SELECT aa.sched_date 												");
        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
        query.append("                      WHERE aa.comp_no = x.comp_no 										");
        query.append("                        AND aa.p_pminssched_id = x.p_pminssched_id 						");
        query.append("                        AND bb.work_kind='RPREINS') END) 					AS fPreDate		");
        query.append("       ,(CASE y.work_kind WHEN 'RREGINS'  												");
        query.append("               THEN x.sched_date 															");
        query.append("               ELSE (SELECT aa.sched_date 												");
        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
        query.append("                      WHERE aa.comp_no = x.comp_no 										");
        query.append("                        AND aa.pminssched_id = x.p_pminssched_id 							");
        query.append("                        AND bb.work_kind='RREGINS') END)   				AS fRegDate		");
        query.append("       ,y.pm_no                                                          as pmNo         ");
        query.append("       ,nvl(z.description, y.description)                                as pmDesc       ");
        query.append("       ,x.pmsched_status                                                 as pmStatusCode ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'PMSCHED_STATUS'                                           ");
        query.append("                    AND   bb.key_no = x.pmsched_status                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.pmsched_status                                                        ");
        query.append("         AND   aa.list_type = 'PMSCHED_STATUS'                                                     ");
        query.append("       )                                                                 AS pmSchedStatus          ");
//        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmSchedStatus ");
        query.append("       ,(SELECT aa.description from TAEQUIPMENT aa                                          ");
        query.append("          WHERE x.comp_no = aa.comp_no                                                      ");
        query.append("                AND x.equip_id = aa.equip_id)                            as equipDesc       ");
        query.append("       ,(SELECT aa.description FROM TADEPT aa                                               ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("           AND y.dept_id = aa.dept_id)                                   as deptDesc        ");
        query.append("       ,(SELECT aa.description FROM TAWKCTR aa                                              ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("              AND y.wkctr_id = aa.wkctr_id)                              as wkCtrDesc       ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                           ");
        query.append("                    AND   bb.key_no = y.schedule_type                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.schedule_type                                                        ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                     ");
        query.append("       )                                                                 AS scheduleTypeDesc          ");
//        query.append("      ,SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"')    as scheduleTypeDesc");
        query.append("      ,y.cycle||y.period_type                                            as cycle           ");
        query.append("      ,y.USAGE                                                           as USAGE           ");
        query.append("      ,y.pm_id                                                           as pmId            ");
        query.append("      ,x.PMINSLIST_ID                                                    as pmInsListId     ");
        query.append("      ,y.work_kind                                                       as workKindId   		");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'WORK_KIND'                                           ");
        query.append("                    AND   bb.key_no = y.work_kind                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.work_kind                                                        ");
        query.append("         AND   aa.list_type = 'WORK_KIND'                                                     ");
        query.append("       )                                                                 AS workKind          ");
//        query.append("      ,SFACODE_TO_DESC(y.work_kind,'WORK_KIND','SYS','','"+user.getLangId()+"') as workKind	");
        query.append("      ,x.equip_id                                                    	   as equipId     	  	");
        query.append("      ,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param  		");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id     ");
        query.append("		LEFT OUTER JOIN TAPMINSLIST z ON x.comp_no = z.comp_no AND x.pminssched_id = z.pminssched_id	");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmRInsPeriodCommonDTO, user));
     
        query.getOrderByQuery("x.plan_date, y.description", workCalPmRInsPeriodCommonDTO.getOrderBy(), workCalPmRInsPeriodCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workCalPmRInsPeriodCommonDTO.getIsLoadMaxCount(), workCalPmRInsPeriodCommonDTO.getFirstRow()));
    }
    
    
    public String  findTotalCount(WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workCalPmRInsPeriodCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id     ");
        query.append("      LEFT OUTER JOIN TAPMINSLIST z ON x.comp_no = z.comp_no AND x.pminssched_id = z.pminssched_id    ");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmRInsPeriodCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: WorkCalPmRInsPeriodListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param day
     * @param status
     * @param compNo
     * @param deptId
     * @param deptDesc
     * @return
     * @throws Exception
     */
    private String getWhere(WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
//        query.getStringEqualQuery("y.is_active", "Y");
        
        if(!"".equals(workCalPmRInsPeriodCommonDTO.getPmInsSchedId()) ||!"".equals(workCalPmRInsPeriodCommonDTO.getPmInsListId())){
            query.getAndNumKeyQuery("x.pminssched_id", workCalPmRInsPeriodCommonDTO.getPmInsSchedId());
            query.getAndNumKeyQuery("x.pminslist_id", workCalPmRInsPeriodCommonDTO.getPmInsListId());
            return query.toString();
            
        }
        //날짜 전체 검색(리스트조회 사용)
        query.getAndDateQuery("x.plan_date", workCalPmRInsPeriodCommonDTO.getFilterStartDate(), workCalPmRInsPeriodCommonDTO.getFilterEndDate());
    	query.getAndQuery("y.pm_no", workCalPmRInsPeriodCommonDTO.getFilterPmNo());
    	query.getDeptLevelQuery("y.dept_id", workCalPmRInsPeriodCommonDTO.getFilterDeptId(), workCalPmRInsPeriodCommonDTO.getFilterDeptDesc(), user.getCompNo());
        query.getWkCtrLevelQuery("y.wkctr_id", workCalPmRInsPeriodCommonDTO.getFilterWkCtrId(), workCalPmRInsPeriodCommonDTO.getFilterWkCtrDesc(), user.getCompNo());
        // 주기
        query.getAndQuery("y.cycle", workCalPmRInsPeriodCommonDTO.getFilterCycle());
        // 주기타입
        query.getAndQuery("y.period_type", workCalPmRInsPeriodCommonDTO.getFilterPeriodType());
    	
    	//법정설비여부
        if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterIsLawEq())){
        	query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("			   WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getLikeQuery("a.is_law_eq", workCalPmRInsPeriodCommonDTO.getFilterIsLawEq());
            query.append("									)					");
        }
        //설비
    	if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEquipId())||!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEquipDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("			   WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.equip_id", "a.description",workCalPmRInsPeriodCommonDTO.getFilterEquipId(), workCalPmRInsPeriodCommonDTO.getFilterEquipDesc());
            query.append("									)					");
        }
        //위치
        if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEqLocId()) && workCalPmRInsPeriodCommonDTO.getFilterEqLocId() != null)
        {
//          query.append("AND EXISTS (SELECT 1                      ");
//          query.append("              FROM TAEQUIPMENT a          ");
//          query.append("             WHERE a.equip_id=x.equip_id  ");
//          query.getStringEqualQuery("a.comp_no", user.getCompNo());
//          query.getEqLocLevelQuery("a.eqloc_id", workCalPmRInsPeriodCommonDTO.getFilterEqLocId(), workCalPmRInsPeriodCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//          query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH aa.eqloc_id = '" + workCalPmRInsPeriodCommonDTO.getFilterEqLocId() + "'  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
            
//          query.getEqLocLevelQuery("b.eqloc_id", workCalPmRInsPeriodCommonDTO.getFilterEqLocId(), eqLocDesc, compNo);
//            query.append("                                    )                   ");
        }
        if(("".equals(workCalPmRInsPeriodCommonDTO.getFilterEqLocId()) || workCalPmRInsPeriodCommonDTO.getFilterEqLocId() == null ) && !"".equals(workCalPmRInsPeriodCommonDTO.getFilterEqLocDesc()) && workCalPmRInsPeriodCommonDTO.getFilterEqLocDesc() != null)
        {
//            query.append("AND EXISTS (SELECT 1                      ");
//            query.append("              FROM TAEQUIPMENT a          ");
//            query.append("             WHERE a.equip_id=x.equip_id  ");
//            query.getStringEqualQuery("a.comp_no", user.getCompNo());
//            query.getEqLocLevelQuery("a.eqloc_id", workCalPmRInsPeriodCommonDTO.getFilterEqLocId(), workCalPmRInsPeriodCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//            query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH UPPER(aa.full_desc) LIKE UPPER('%' || '" + workCalPmRInsPeriodCommonDTO.getFilterEqLocDesc() + "' || '%')  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
        }
    	//종류
    	if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEqCtgId())||!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEqCtgDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("			   WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqCtgLevelQuery("a.eqctg_id", workCalPmRInsPeriodCommonDTO.getFilterEqCtgId(), workCalPmRInsPeriodCommonDTO.getFilterEqCtgDesc(), user.getCompNo());
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterMainMngId())||!"".equals(workCalPmRInsPeriodCommonDTO.getFilterMainMngName())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("			   WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.main_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmRInsPeriodCommonDTO.getFilterMainMngId(), workCalPmRInsPeriodCommonDTO.getFilterMainMngName());
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterSubMngId())||!"".equals(workCalPmRInsPeriodCommonDTO.getFilterSubMngName())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("			   WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.sub_mng_id", "(SELECT aa.emp_name FROM TAEMP aa WHERE aa.emp_id = a.sub_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmRInsPeriodCommonDTO.getFilterSubMngId(), workCalPmRInsPeriodCommonDTO.getFilterSubMngName());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEqCtgTypeId())||!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEqCtgTypeDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("			   WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.eqctg_type", workCalPmRInsPeriodCommonDTO.getFilterEqCtgTypeId(), workCalPmRInsPeriodCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//관리검사
    	if("Y".equals(workCalPmRInsPeriodCommonDTO.getFilterMngIns())){
    		query.append("AND EXISTS (SELECT 1									");
        	query.append("				FROM TAMNGINSEQUIP a        			");
        	query.append("			   WHERE a.pminssched_id=x.pminssched_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.append("						 )								");
        }
    	// 점검분류별 검색
    	if("RINS".equals(workCalPmRInsPeriodCommonDTO.getWorkKindGrp()))
        {
        	query.append("AND NVL(y.work_kind, 'N') = 'N'			");
        }
        else if(!"".equals(workCalPmRInsPeriodCommonDTO.getWorkKindGrp()))
        {
        	query.append("AND y.work_kind IN (SELECT cdsysd_no											");
        	query.append("						FROM TACDSYSD											");
        	query.append("					   WHERE list_type = 'WORK_KIND'							");
        	query.append("						 AND param1 = '"+workCalPmRInsPeriodCommonDTO.getWorkKindGrp()+"'	");
        	query.append("					 )															");
        }
    	//작업종류
        query.getSysCdQuery("y.wo_type", workCalPmRInsPeriodCommonDTO.getFilterWoTypeId(),workCalPmRInsPeriodCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(), user.getLangId());
        //작업형태
        if("EINS".equals(workCalPmRInsPeriodCommonDTO.getFilterPmTypeId())){
            query.getAndQuery("X.IS_EINS", "Y");
        }else {
            query.getSysCdQuery("y.pm_type", workCalPmRInsPeriodCommonDTO.getFilterPmTypeId(), workCalPmRInsPeriodCommonDTO.getFilterPmTypeDesc(), "y.wo_type||'_TYPE'", user.getCompNo(), user.getLangId());
        }
        //작업분류
        query.getSysCdQuery("y.work_kind", workCalPmRInsPeriodCommonDTO.getFilterWorkKindId(),workCalPmRInsPeriodCommonDTO.getFilterWorkKindDesc(), "WORK_KIND", user.getCompNo(), user.getLangId());
        //일정상태
        query.getSysCdQuery("x.pmsched_status", workCalPmRInsPeriodCommonDTO.getFilterPmschedStatusId(),workCalPmRInsPeriodCommonDTO.getFilterPmschedStatusDesc(), "PMSCHED_STATUS", user.getCompNo(), user.getLangId());

        query.getAndQuery("NVL(y.is_stopeq, 'N')", workCalPmRInsPeriodCommonDTO.getFilterIsStopEq());
        
        // 대시보드 팝업 전용 조건들 추가
        if("Y".equals(workCalPmRInsPeriodCommonDTO.getIsFromDashBoard()))
        {
        	query.append("  AND x.is_eins = 'N'                     								");
        	query.append("  AND x.IS_DELETED = 'N'      											");
        	query.append("    AND x.PM_ID in (SELECT aa.pm_id                                       ");
        	query.append("                  FROM TAPMLST aa                                         ");
        	query.append("                  WHERE aa.comp_no = x.comp_no                            ");
        	query.append("                      and NVL(aa.work_kind,'N')  = 'FUNCINS')				");
        	
        }

        return query.toString();
    }

    public boolean canDeleteWorkOrder(String id, String compNo)
    {

    	QueryBuffer query = new QueryBuffer();

    	String pmSchedId = id;

    	query.append("SELECT 1                                                ");
    	query.append("FROM TAWORKORDER                                        ");
    	query.append("WHERE comp_no = ?                                       ");
    	query.append("      AND wo_status = 'P'                               ");
    	query.append("      AND wkor_id = (SELECT wkor_id                     ");
    	query.append("                     FROM TAPMSCHED                     ");
    	query.append("                     WHERE comp_no = ?                  ");
    	query.append("                          and pmsched_id = ?            ");
    	query.append("                     )                                  ");

        Object[] objects = new Object[] {
        		compNo
        		,compNo
        		,pmSchedId
        };

        List resultList = this.getJdbcTemplate().queryForList(query.toString(), objects);
        return QueryBuffer.haveData(resultList);
    }

    public int deleteSched(String id, User user)
    {
    	QueryBuffer query = new QueryBuffer();

        String pmInsSchedId = id;
    	
    	int result = 0;
        query.append("DELETE FROM TAPMINSPOINT      ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminssched_id =  ?      ");
        query.append("  AND pmsched_status <> 'C'   ");
        Object[] objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM TAPMINSLIST       ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminssched_id =  ?      ");
        query.append("  AND pmsched_status <> 'C'   ");
        objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM TAPMINSSCHED      ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminssched_id =  ?      ");
        query.append("  AND pmsched_status <> 'C'   ");
        objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };

        return result;
    }
    
    public int updateDetail(String id, String scheDate, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
        String pmInsSchedId = id;
    	
        query.append("UPDATE TAPMINSPOINT  SET      ");
        query.append("     SCHED_DATE = ?           ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminssched_id =  ?      ");
        Object[] objects = new Object[]{
        		scheDate
        		,user.getCompNo()
        		,pmInsSchedId
        };
        
        return this.getJdbcTemplate().update(query.toString(),objects);
    }
}
