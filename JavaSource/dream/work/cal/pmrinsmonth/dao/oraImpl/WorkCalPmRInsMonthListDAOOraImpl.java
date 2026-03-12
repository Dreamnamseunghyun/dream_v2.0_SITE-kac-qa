package dream.work.cal.pmrinsmonth.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.work.cal.pmrinsmonth.dao.WorkCalPmRInsMonthListDAO;
import dream.work.cal.pmrinsmonth.dto.WorkCalPmRInsMonthCommonDTO;

/**
 * 월간예방일정 - 목록 dao
 * @author  kim21017
 * @version $Id: WorkCalPmRInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmRInsMonthListDAOTarget"
 * @spring.txbn id="workCalPmRInsMonthListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkCalPmRInsMonthListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkCalPmRInsMonthListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkCalPmRInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsMonthCommonDTO
     * @return List
     */
    public List findSchedList(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
    {

        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                   		");
        query.append("        ''                                                               as seqNo        		");
        query.append("       ,''                                                               as isDelCheck   		");
        query.append("       ,x.pminssched_id                                                  as pmInsSchedId 		");
        query.append("       ,x.plan_date                                                      as planDate     		");
        query.append("       ,x.sched_date                                                     as schedDate    		");
        query.append("       ,z.wkor_date                                                      as wkorDate     		");
        query.append("       ,z.close_date	                                                   as completeDate 		");
        query.append("       ,y.pm_no                                                          as pmNo         		");
        query.append("       ,y.description                                                    as pmDesc       		");
        query.append("       ,x.pmsched_status                                                 as pmStatusCode 		");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'PMSCHED_STATUS'                                      ");
        query.append("                    AND   bb.key_no = x.pmsched_status                                        ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.pmsched_status                                                   ");
        query.append("         AND   aa.list_type = 'PMSCHED_STATUS'                                                ");
        query.append("       )                                                                 AS pmSchedStatus     ");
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
        query.append("       ,(SELECT aa.description from TAEQUIPMENT aa                                          	");
        query.append("          WHERE x.comp_no = aa.comp_no                                                      	");
        query.append("                AND x.equip_id = aa.equip_id)                            as equipDesc       	");
        query.append("       ,(SELECT aa.description FROM TADEPT aa                                               	");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       	");
        query.append("           AND y.dept_id = aa.dept_id)                                   as deptDesc        	");
        query.append("       ,(SELECT aa.description FROM TAWKCTR aa                                              	");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       	");
        query.append("              AND y.wkctr_id = aa.wkctr_id)                              as wkCtrDesc       	");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                      ");
        query.append("                    AND   bb.key_no = y.schedule_type                                        ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.schedule_type                                                   ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                ");
        query.append("       )                                                                 AS scheduleTypeDesc     ");
//        query.append("      ,SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"')    as scheduleTypeDesc");
        query.append("      ,y.cycle||y.period_type                                            as cycle           	");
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
        query.append("      ,y.USAGE                                                           as USAGE           	");
        query.append("      ,y.pm_id                                                           as pmId            	");
        query.append("      ,x.PMINSLIST_ID                                                    as pmInsListId     	");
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
        query.append("		,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param  ");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id       ");
        query.append("		LEFT OUTER JOIN TAPMINSLIST z ON x.comp_no = z.comp_no AND x.pminssched_id = z.pminssched_id	");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmRInsMonthCommonDTO,user));
        

        query.getOrderByQuery("x.plan_date, y.description", workCalPmRInsMonthCommonDTO.getOrderBy(), workCalPmRInsMonthCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workCalPmRInsMonthCommonDTO.getIsLoadMaxCount(), workCalPmRInsMonthCommonDTO.getFirstRow()));
    }
    public List findSchedFlyinsList(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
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
        
        query.append("       ,(SELECT aa.sched_date                                                					");
        query.append("           FROM TAPMINSSCHED aa                      					    					");
        query.append("              INNER JOIN TAPMLST bb ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id            ");
        query.append("          WHERE aa.comp_no = x.comp_no                                     					");
        query.append("            AND aa.p_pminssched_id = x.pminssched_id                       					");
        query.append("            AND bb.work_kind = 'FPREINS')									AS fPreDate			");
        query.append("       ,x.sched_date														AS fRegDate			");
        query.append("       ,(SELECT aa.sched_date                                                					");
        query.append("           FROM TAPMINSSCHED aa                     					    					");
        query.append("            	INNER JOIN TAPMLST bb ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id            ");
        query.append("          WHERE aa.comp_no = x.comp_no                                     					");
        query.append("            AND aa.p_pminssched_id = x.pminssched_id                       					");
        query.append("            AND bb.work_kind = 'FPOSINS')									AS fPosDate			");
        query.append("       ,(SELECT aa.sched_date                                                					");
        query.append("           FROM TAPMINSSCHED aa                    					    					");
        query.append("            	INNER JOIN TAPMLST bb ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id            ");
        query.append("          WHERE aa.comp_no = x.comp_no                                     					");
        query.append("            AND aa.p_pminssched_id = x.pminssched_id                       					");
        query.append("            AND bb.work_kind = 'FRSTINS')									AS fRstDate			");
        
        query.append("       ,(SELECT cc.description                                                				");
        query.append("           FROM TAPMINSSCHED aa                      											");
        query.append("         		INNER JOIN TAPMLST bb ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id            ");
        query.append("          	INNER JOIN TACDSYSD cc ON aa.pmsched_status=cc.cdsysd_no						");
        query.append("          WHERE aa.comp_no = x.comp_no                                     					");
        query.append("            AND aa.p_pminssched_id = x.pminssched_id                       					");
        query.append("            AND cc.list_type='PMSCHED_STATUS'                       							");
        query.append("            AND bb.work_kind = 'FPREINS')									AS fPreStatus		");
        query.append("       ,(SELECT cc.description                                                				");
        query.append("           FROM TAPMINSSCHED aa                      											");
        query.append("         		INNER JOIN TAPMLST bb ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id            ");
        query.append("          	INNER JOIN TACDSYSD cc ON aa.pmsched_status=cc.cdsysd_no						");
        query.append("          WHERE aa.comp_no = x.comp_no                                     					");
        query.append("            AND aa.p_pminssched_id = x.pminssched_id                       					");
        query.append("            AND cc.list_type='PMSCHED_STATUS'                       							");
        query.append("            AND bb.work_kind = 'FPOSINS')									AS fPosStatus		");
        query.append("       ,(SELECT cc.description                                                				");
        query.append("           FROM TAPMINSSCHED aa                      											");
        query.append("         		INNER JOIN TAPMLST bb ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id            ");
        query.append("          	INNER JOIN TACDSYSD cc ON aa.pmsched_status=cc.cdsysd_no						");
        query.append("          WHERE aa.comp_no = x.comp_no                                     					");
        query.append("            AND aa.p_pminssched_id = x.pminssched_id                       					");
        query.append("            AND cc.list_type='PMSCHED_STATUS'                       							");
        query.append("            AND bb.work_kind = 'FRSTINS')									AS fRstStatus		");
        
//        query.append("		 ,(CASE y.work_kind WHEN 'FREGINS'  												");
//        query.append("               THEN (SELECT aa.sched_date                                                 ");
//        query.append("               	     FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
//        query.append("                         ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id                   ");
//        query.append("                      WHERE aa.comp_no = x.comp_no                                        ");
//        query.append("                        AND aa.p_pminssched_id = x.pminssched_id                          ");
//        query.append("                        AND bb.work_kind = 'FPREINS') 									");
//        query.append("               ELSE (SELECT aa.sched_date 												");
//        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
//        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
//        query.append("                      WHERE aa.comp_no = x.comp_no 										");
//        query.append("                        AND aa.p_pminssched_id = x.p_pminssched_id 						");
//        query.append("                        AND bb.work_kind='FPREINS') END) 					AS fPreDate		");
//        query.append("       ,(CASE y.work_kind WHEN 'FREGINS'  												");
//        query.append("               THEN x.sched_date 															");
//        query.append("               ELSE (SELECT aa.sched_date 												");
//        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
//        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
//        query.append("                      WHERE aa.comp_no = x.comp_no 										");
//        query.append("                        AND aa.pminssched_id = x.p_pminssched_id 							");
//        query.append("                        AND bb.work_kind='FREGINS') END)   				AS fRegDate		");
//        query.append("		 ,(CASE y.work_kind WHEN 'FREGINS'  												");
//        query.append("               THEN (SELECT aa.sched_date                                                 ");
//        query.append("               	     FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
//        query.append("                         ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id                   ");
//        query.append("                      WHERE aa.comp_no = x.comp_no                                        ");
//        query.append("                        AND aa.p_pminssched_id = x.pminssched_id                          ");
//        query.append("                        AND bb.work_kind = 'FPOSINS') 									");
//        query.append("               ELSE (SELECT aa.sched_date 												");
//        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
//        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
//        query.append("                      WHERE aa.comp_no = x.comp_no 										");
//        query.append("                        AND aa.p_pminssched_id = x.p_pminssched_id 						");
//        query.append("                        AND bb.work_kind='FPOSINS') END)  				AS fPosDate		");
//        query.append("		 ,(CASE y.work_kind WHEN 'FREGINS'  												");
//        query.append("               THEN (SELECT aa.sched_date                                                 ");
//        query.append("               	     FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
//        query.append("                         ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id                   ");
//        query.append("                      WHERE aa.comp_no = x.comp_no                                        ");
//        query.append("                        AND aa.p_pminssched_id = x.pminssched_id                          ");
//        query.append("                        AND bb.work_kind = 'FRSTINS') 									");
//        query.append("               ELSE (SELECT aa.sched_date 												");
//        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
//        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
//        query.append("                      WHERE aa.comp_no = x.comp_no 										");
//        query.append("                        AND aa.p_pminssched_id = x.p_pminssched_id 						");
//        query.append("                        AND bb.work_kind='FRSTINS')  END)					AS fRstDate		");
        
        query.append("       ,y.pm_no                                                          as pmNo         ");
        query.append("       ,y.description                                                    as pmDesc       ");
        query.append("       ,x.pmsched_status                                                 as pmStatusCode ");
//        query.append("       ,(SELECT                                                                               ");
//        query.append("               NVL((SELECT                                                                    ");
//        query.append("                          bb.key_name                                                         ");
//        query.append("                    FROM TALANG bb                                                            ");
//        query.append("                    WHERE 1=1                                                                 ");
//        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
//        query.append("                    AND   bb.key_type = 'PMSCHED_STATUS'                                      ");
//        query.append("                    AND   bb.key_no = x.pmsched_status                                        ");
//        query.append("                   ), aa.description)                                                         ");
//        query.append("         FROM  TACDSYSD aa                                                                    ");
//        query.append("         WHERE 1=1                                                                            ");
//        query.append("         AND   aa.is_use = 'Y'                                                                ");
//        query.append("         AND   aa.cdsysd_no = x.pmsched_status                                                   ");
//        query.append("         AND   aa.list_type = 'PMSCHED_STATUS'                                                ");
//        query.append("       )                                                                 AS pmSchedStatus     ");
        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmSchedStatus ");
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
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                       ");
        query.append("                    AND   bb.key_no = y.schedule_type                                         ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.schedule_type                                                    ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                 ");
        query.append("       )                                                                 AS scheduleTypeDesc  ");
//        query.append("      ,SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"')    as scheduleTypeDesc");
        query.append("      ,y.cycle||y.period_type                                            as cycle           	");
        query.append("      ,y.USAGE                                                           as USAGE           	");
        query.append("      ,y.pm_id                                                           as pmId            	");
        query.append("      ,x.PMINSLIST_ID                                                    as pmInsListId     	");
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
        query.append("		,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param  ");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id       ");
        query.append("		LEFT OUTER JOIN TAPMINSLIST z ON x.comp_no = z.comp_no AND x.pminssched_id = z.pminssched_id	");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmRInsMonthCommonDTO,user));

        query.getOrderByQuery("x.plan_date, y.description", workCalPmRInsMonthCommonDTO.getOrderBy(), workCalPmRInsMonthCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workCalPmRInsMonthCommonDTO.getIsLoadMaxCount(), workCalPmRInsMonthCommonDTO.getFirstRow()));
    }
    public List findSchedRadioinsList(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
    {

        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                   	");
        query.append("        ''                                                               as seqNo        	");
        query.append("       ,''                                                               as isDelCheck   	");
        query.append("       ,x.pminssched_id                                                  as pmInsSchedId 	");
        query.append("       ,x.plan_date                                                      as planDate     	");
        query.append("       ,x.sched_date                                                     as schedDate    	");
        query.append("       ,z.wkor_date                                                      as wkorDate     	");
        query.append("       ,x.actual_date                                                    as completeDate 	");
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
        query.append("       ,y.pm_no                                                          as pmNo         	");
        query.append("       ,y.description                                                    as pmDesc       	");
        query.append("       ,x.pmsched_status                                                 as pmStatusCode 	");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'PMSCHED_STATUS'                                      ");
        query.append("                    AND   bb.key_no = x.pmsched_status                                        ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.pmsched_status                                                   ");
        query.append("         AND   aa.list_type = 'PMSCHED_STATUS'                                                ");
        query.append("       )                                                                 AS pmSchedStatus     ");
//        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmSchedStatus ");
        query.append("       ,(SELECT aa.description from TAEQUIPMENT aa                                        ");
        query.append("          WHERE x.comp_no = aa.comp_no                                                    ");
        query.append("                AND x.equip_id = aa.equip_id)                            as equipDesc     ");
        query.append("       ,(SELECT aa.description FROM TADEPT aa                                             ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                     ");
        query.append("           AND y.dept_id = aa.dept_id)                                   as deptDesc      ");
        query.append("       ,(SELECT aa.description FROM TAWKCTR aa                                            ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                     ");
        query.append("              AND y.wkctr_id = aa.wkctr_id)                              as wkCtrDesc     ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                       ");
        query.append("                    AND   bb.key_no = y.schedule_type                                         ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.schedule_type                                                    ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                 ");
        query.append("       )                                                                 AS scheduleTypeDesc  ");
//        query.append("      ,SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"')    as scheduleTypeDesc");
        query.append("      ,y.cycle||y.period_type                                            as cycle         ");
        query.append("      ,y.USAGE                                                           as USAGE         ");
        query.append("      ,y.pm_id                                                           as pmId          ");
        query.append("      ,x.PMINSLIST_ID                                                    as pmInsListId   ");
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
        query.append("		,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param  ");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id   ");
        query.append("		LEFT OUTER JOIN TAPMINSLIST z ON x.comp_no = z.comp_no AND x.pminssched_id = z.pminssched_id	");
        query.append("WHERE 1=1                                                                                 ");
        query.append(this.getWhere(workCalPmRInsMonthCommonDTO,user));
        

        query.getOrderByQuery("x.plan_date, y.description", workCalPmRInsMonthCommonDTO.getOrderBy(), workCalPmRInsMonthCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workCalPmRInsMonthCommonDTO.getIsLoadMaxCount(), workCalPmRInsMonthCommonDTO.getFirstRow()));
    }

    public String  findTotalCount(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workCalPmRInsMonthCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id       ");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmRInsMonthCommonDTO,user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    /**
     * find Schedule
     * @author  kim21017
     * @version $Id: WorkCalPmRInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsMonthCommonDTO
     * @return List
     */
    public String[][] findSchedule(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String yyyymm      = workCalPmRInsMonthCommonDTO.getFilterYyyymm().substring(0, 6);
        
        query.append("select                                                                                         ");
        query.append("         a.tday                                                                        as  day ");
        query.append("        ,CEIL((TO_NUMBER(SUBSTR(a.tday, 7, 2)) + 7 - to_number(a.dow))/7)              as week ");
        query.append("        ,a.dow                                                                         as dow  ");
        query.append("        ,nvl(b.pCnt,0)                                                                 as pCnt ");
        query.append("        ,nvl(b.sCnt,0)                                                                 as sCnt ");
        query.append("        ,nvl(b.cCnt,0)                                                                 as cCnt ");
        query.append("from TADAY a left outer join                                                                   ");
        query.append("       (select                                                                                 ");
        query.append("               x.plan_date                                                                     ");
        query.append("              ,sum(1) pCnt                                                                     ");
        query.append("              ,sum((case when x.pmsched_status = 'S' then 1 else 0 end)) sCnt                  ");
        query.append("              ,sum((case when x.pmsched_status = 'C' then 1 else 0 end)) cCnt                  ");
        query.append("        from TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id");
        query.append("        where 1=1                                                                              ");
        query.append(this.getFilterWhere(workCalPmRInsMonthCommonDTO,user));
//        query.append("            and x.plan_date like '"+yyyymm +"%'                                                ");
        query.append("       group by x.plan_date                                                                    ");
        query.append("       ) b on a.tday = b.plan_date                                                             ");
        query.append("where 1=1                                                                                      ");
        query.append("    and a.tday like '"+yyyymm +"%'                                                             ");
        query.append("order by a.tday                                                                                ");

        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.toStringArray(resultList);
    }

    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: WorkCalPmRInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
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
    private String getFilterWhere(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String yyyymmdd    = workCalPmRInsMonthCommonDTO.getYyyymmdd();
        String yyyymm      = workCalPmRInsMonthCommonDTO.getFilterYyyymm();

        if(!"".equals(yyyymmdd) && yyyymmdd != null)
        {
        	query.getAndQuery("x.plan_date", yyyymmdd);
        }
        else
        {        	
        	query.append("  AND SUBSTR(x.plan_date, 1, 6)	= '"+yyyymm+"'				");
        }

        query.getStringEqualQuery("x.comp_no", user.getCompNo());
//        query.getStringEqualQuery("y.is_active", "Y");
        
    	query.getAndQuery("y.pm_no", workCalPmRInsMonthCommonDTO.getFilterPmNo());
    	query.getDeptLevelQuery("y.dept_id", workCalPmRInsMonthCommonDTO.getFilterDeptId(), workCalPmRInsMonthCommonDTO.getFilterDeptDesc(), user.getCompNo());
    	
    	query.getAndQuery("y.cycle", workCalPmRInsMonthCommonDTO.getFilterCycle());
        query.getAndQuery("y.period_type", workCalPmRInsMonthCommonDTO.getFilterPeriodType());
        query.getWkCtrLevelQuery("y.wkctr_id", workCalPmRInsMonthCommonDTO.getFilterWkCtrId(), workCalPmRInsMonthCommonDTO.getFilterWkCtrDesc(), user.getCompNo());
    	
    	//법정설비여부
        if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterIsLawEq())){
        	query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE 1=1                    ");
        	query.append("			 	 AND a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getLikeQuery("a.is_law_eq", workCalPmRInsMonthCommonDTO.getFilterIsLawEq());
            query.append("			 )								");
        }
        //설비
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterEquipId())||!"".equals(workCalPmRInsMonthCommonDTO.getFilterEquipDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE 1=1                    ");
        	query.append("			 	 AND a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.equip_id", "a.description",workCalPmRInsMonthCommonDTO.getFilterEquipId(), workCalPmRInsMonthCommonDTO.getFilterEquipDesc());
            query.append("									)					");
        }
        //위치
        if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterEqLocId()) && workCalPmRInsMonthCommonDTO.getFilterEqLocId() != null)
        {
//          query.append("AND EXISTS (SELECT 1                      ");
//          query.append("              FROM TAEQUIPMENT a          ");
//          query.append("             WHERE 1=1                    ");
//          query.append("               AND a.equip_id=x.equip_id  ");
//          query.getStringEqualQuery("a.comp_no", user.getCompNo());
//          query.getEqLocLevelQuery("a.eqloc_id", workCalPmRInsMonthCommonDTO.getFilterEqLocId(), workCalPmRInsMonthCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//          query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH aa.eqloc_id = '" + workCalPmRInsMonthCommonDTO.getFilterEqLocId() + "'  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
            
//          query.getEqLocLevelQuery("b.eqloc_id", workCalPmRInsMonthCommonDTO.getFilterEqLocId(), eqLocDesc, compNo);
//            query.append("                                    )                   ");
        }
        if(("".equals(workCalPmRInsMonthCommonDTO.getFilterEqLocId()) || workCalPmRInsMonthCommonDTO.getFilterEqLocId() == null ) && !"".equals(workCalPmRInsMonthCommonDTO.getFilterEqLocDesc()) && workCalPmRInsMonthCommonDTO.getFilterEqLocDesc() != null)
        {
//            query.append("AND EXISTS (SELECT 1                      ");
//            query.append("              FROM TAEQUIPMENT a          ");
//            query.append("             WHERE 1=1                    ");
//            query.append("               AND a.equip_id=x.equip_id  ");
//            query.getStringEqualQuery("a.comp_no", user.getCompNo());
//            query.getEqLocLevelQuery("a.eqloc_id", workCalPmRInsMonthCommonDTO.getFilterEqLocId(), workCalPmRInsMonthCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//            query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH UPPER(aa.full_desc) LIKE UPPER('%' || '" + workCalPmRInsMonthCommonDTO.getFilterEqLocDesc() + "' || '%')  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
        }
    	//종류
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterEqCtgId())||!"".equals(workCalPmRInsMonthCommonDTO.getFilterEqCtgDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE 1=1                    ");
        	query.append("			 	 AND a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqCtgLevelQuery("a.eqctg_id", workCalPmRInsMonthCommonDTO.getFilterEqCtgId(), workCalPmRInsMonthCommonDTO.getFilterEqCtgDesc(), user.getCompNo());
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterMainMngId())||!"".equals(workCalPmRInsMonthCommonDTO.getFilterMainMngName())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE 1=1                    ");
        	query.append("			 	 AND a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.main_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmRInsMonthCommonDTO.getFilterMainMngId(), workCalPmRInsMonthCommonDTO.getFilterMainMngName());
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterSubMngId())||!"".equals(workCalPmRInsMonthCommonDTO.getFilterSubMngName())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE 1=1                    ");
        	query.append("			 	 AND a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.sub_mng_id", "(SELECT aa.emp_name FROM TAEMP aa WHERE aa.emp_id = a.sub_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmRInsMonthCommonDTO.getFilterSubMngId(), workCalPmRInsMonthCommonDTO.getFilterSubMngName());
            query.append("									)					");
        }
    	//내/외자 구분
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterPlfTypeId())||!"".equals(workCalPmRInsMonthCommonDTO.getFilterPlfTypeDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE 1=1                    ");
        	query.append("			 	 AND a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.plf_type", workCalPmRInsMonthCommonDTO.getFilterPlfTypeId(), workCalPmRInsMonthCommonDTO.getFilterPlfTypeDesc(), "PLF_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterEqCtgTypeId())||!"".equals(workCalPmRInsMonthCommonDTO.getFilterEqCtgTypeDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.eqctg_type", workCalPmRInsMonthCommonDTO.getFilterEqCtgTypeId(), workCalPmRInsMonthCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//관리검사
    	if("Y".equals(workCalPmRInsMonthCommonDTO.getFilterMngIns())){
    		query.append("AND EXISTS (SELECT 1									");
        	query.append("				FROM TAMNGINSEQUIP a        			");
        	query.append("			   WHERE a.pminssched_id=x.pminssched_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.append("			 )											");
        }
    	// 점검분류별 검색
    	if("RINS".equals(workCalPmRInsMonthCommonDTO.getWorkKindGrp()))
        {
        	query.append("AND NVL(y.work_kind,'N') = 'N'			");
        }
        else if(!"".equals(workCalPmRInsMonthCommonDTO.getWorkKindGrp()))
        {
        	query.append("AND y.work_kind IN (SELECT cdsysd_no											");
        	query.append("						FROM TACDSYSD											");
        	query.append("					   WHERE list_type = 'WORK_KIND'							");
        	query.append("						 AND param1 = '"+workCalPmRInsMonthCommonDTO.getWorkKindGrp()+"'	");
        	query.append("					 )															");
        }
        //작업종류
        query.getSysCdQuery("y.wo_type", workCalPmRInsMonthCommonDTO.getFilterWoTypeId(),workCalPmRInsMonthCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(), user.getLangId());
        //작업형태
        if("EINS".equals(workCalPmRInsMonthCommonDTO.getFilterPmTypeId())){
            query.getAndQuery("X.IS_EINS", "Y");
        }else {
            query.getSysCdQuery("y.pm_type", workCalPmRInsMonthCommonDTO.getFilterPmTypeId(), workCalPmRInsMonthCommonDTO.getFilterPmTypeDesc(), "y.wo_type||'_TYPE'", user.getCompNo(), user.getLangId());
        }
        //작업분류
        query.getSysCdQuery("y.work_kind", workCalPmRInsMonthCommonDTO.getFilterWorkKindId(),workCalPmRInsMonthCommonDTO.getFilterWorkKindDesc(), "WORK_KIND", user.getCompNo(), user.getLangId());

        query.getAndQuery("NVL(y.is_stopeq, 'N')", workCalPmRInsMonthCommonDTO.getFilterIsStopEq());

        return query.toString();
    }
    
    private String getWhere(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String yyyymmdd    = workCalPmRInsMonthCommonDTO.getYyyymmdd();
        String yyyymm      = workCalPmRInsMonthCommonDTO.getFilterYyyymm();

        query.getAndQuery("x.plan_date", yyyymmdd);
        
        if("S".equals(workCalPmRInsMonthCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'S'																");
        }
        if("C".equals(workCalPmRInsMonthCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'C'																");
        }
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
//        query.getStringEqualQuery("y.is_active", "Y");
        
    	query.getAndQuery("y.pm_no", workCalPmRInsMonthCommonDTO.getFilterPmNo());
    	query.getDeptLevelQuery("y.dept_id", workCalPmRInsMonthCommonDTO.getFilterDeptId(), workCalPmRInsMonthCommonDTO.getFilterDeptDesc(), user.getCompNo());
    	
    	query.getAndQuery("y.cycle", workCalPmRInsMonthCommonDTO.getFilterCycle());
        query.getAndQuery("y.period_type", workCalPmRInsMonthCommonDTO.getFilterPeriodType());
        query.getWkCtrLevelQuery("y.wkctr_id", workCalPmRInsMonthCommonDTO.getFilterWkCtrId(), workCalPmRInsMonthCommonDTO.getFilterWkCtrDesc(), user.getCompNo());
    	
    	//법정설비여부
        if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterIsLawEq())){
        	query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE 1=1                    ");
        	query.append("			 	 AND a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getLikeQuery("a.is_law_eq", workCalPmRInsMonthCommonDTO.getFilterIsLawEq());
            query.append("			 )								");
        }
        //설비
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterEquipId())||!"".equals(workCalPmRInsMonthCommonDTO.getFilterEquipDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE 1=1                    ");
        	query.append("			 	 AND a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.equip_id", "a.description",workCalPmRInsMonthCommonDTO.getFilterEquipId(), workCalPmRInsMonthCommonDTO.getFilterEquipDesc());
            query.append("									)					");
        }
        //위치
        if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterEqLocId()) && workCalPmRInsMonthCommonDTO.getFilterEqLocId() != null)
        {
//          query.append("AND EXISTS (SELECT 1                      ");
//          query.append("              FROM TAEQUIPMENT a          ");
//          query.append("             WHERE 1=1                    ");
//          query.append("               AND a.equip_id=x.equip_id  ");
//          query.getStringEqualQuery("a.comp_no", user.getCompNo());
//          query.getEqLocLevelQuery("a.eqloc_id", workCalPmRInsMonthCommonDTO.getFilterEqLocId(), workCalPmRInsMonthCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//          query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH aa.eqloc_id = '" + workCalPmRInsMonthCommonDTO.getFilterEqLocId() + "'  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
            
//          query.getEqLocLevelQuery("b.eqloc_id", workCalPmRInsMonthCommonDTO.getFilterEqLocId(), eqLocDesc, compNo);
//            query.append("                                    )                   ");
        }
        if(("".equals(workCalPmRInsMonthCommonDTO.getFilterEqLocId()) || workCalPmRInsMonthCommonDTO.getFilterEqLocId() == null ) && !"".equals(workCalPmRInsMonthCommonDTO.getFilterEqLocDesc()) && workCalPmRInsMonthCommonDTO.getFilterEqLocDesc() != null)
        {
//            query.append("AND EXISTS (SELECT 1                      ");
//            query.append("              FROM TAEQUIPMENT a          ");
//            query.append("             WHERE 1=1                    ");
//            query.append("               AND a.equip_id=x.equip_id  ");
//            query.getStringEqualQuery("a.comp_no", user.getCompNo());
//            query.getEqLocLevelQuery("a.eqloc_id", workCalPmRInsMonthCommonDTO.getFilterEqLocId(), workCalPmRInsMonthCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//            query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH UPPER(aa.full_desc) LIKE UPPER('%' || '" + workCalPmRInsMonthCommonDTO.getFilterEqLocDesc() + "' || '%')  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
        }
    	//종류
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterEqCtgId())||!"".equals(workCalPmRInsMonthCommonDTO.getFilterEqCtgDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE 1=1                    ");
        	query.append("			 	 AND a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqCtgLevelQuery("a.eqctg_id", workCalPmRInsMonthCommonDTO.getFilterEqCtgId(), workCalPmRInsMonthCommonDTO.getFilterEqCtgDesc(), user.getCompNo());
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterMainMngId())||!"".equals(workCalPmRInsMonthCommonDTO.getFilterMainMngName())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE 1=1                    ");
        	query.append("			 	 AND a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.main_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmRInsMonthCommonDTO.getFilterMainMngId(), workCalPmRInsMonthCommonDTO.getFilterMainMngName());
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterSubMngId())||!"".equals(workCalPmRInsMonthCommonDTO.getFilterSubMngName())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE 1=1                    ");
        	query.append("			 	 AND a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.sub_mng_id", "(SELECT aa.emp_name FROM TAEMP aa WHERE aa.emp_id = a.sub_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmRInsMonthCommonDTO.getFilterSubMngId(), workCalPmRInsMonthCommonDTO.getFilterSubMngName());
            query.append("									)					");
        }
    	//내/외자 구분
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterPlfTypeId())||!"".equals(workCalPmRInsMonthCommonDTO.getFilterPlfTypeDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE 1=1                    ");
        	query.append("			 	 AND a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.plf_type", workCalPmRInsMonthCommonDTO.getFilterPlfTypeId(), workCalPmRInsMonthCommonDTO.getFilterPlfTypeDesc(), "PLF_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getFilterEqCtgTypeId())||!"".equals(workCalPmRInsMonthCommonDTO.getFilterEqCtgTypeDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.eqctg_type", workCalPmRInsMonthCommonDTO.getFilterEqCtgTypeId(), workCalPmRInsMonthCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//관리검사
    	if("Y".equals(workCalPmRInsMonthCommonDTO.getFilterMngIns())){
    		query.append("AND EXISTS (SELECT 1									");
        	query.append("				FROM TAMNGINSEQUIP a        			");
        	query.append("			   WHERE a.pminssched_id=x.pminssched_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.append("			 )											");
        }
    	// 점검분류별 검색
    	if("RINS".equals(workCalPmRInsMonthCommonDTO.getWorkKindGrp()))
        {
        	query.append("AND NVL(y.work_kind,'N') = 'N'			");
        }
        else if(!"".equals(workCalPmRInsMonthCommonDTO.getWorkKindGrp()))
        {
        	query.append("AND y.work_kind IN (SELECT cdsysd_no											");
        	query.append("						FROM TACDSYSD											");
        	query.append("					   WHERE list_type = 'WORK_KIND'							");
        	query.append("						 AND param1 = '"+workCalPmRInsMonthCommonDTO.getWorkKindGrp()+"'	");
        	query.append("					 )															");
        }
    	
        //작업종류
        query.getSysCdQuery("y.wo_type", workCalPmRInsMonthCommonDTO.getFilterWoTypeId(),workCalPmRInsMonthCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(), user.getLangId());
        //작업형태
        if("EINS".equals(workCalPmRInsMonthCommonDTO.getFilterPmTypeId())){
            query.getAndQuery("X.IS_EINS", "Y");
        }else {
            query.getSysCdQuery("y.pm_type", workCalPmRInsMonthCommonDTO.getFilterPmTypeId(), workCalPmRInsMonthCommonDTO.getFilterPmTypeDesc(), "y.wo_type||'_TYPE'", user.getCompNo(), user.getLangId());
        }
        //작업분류
        query.getSysCdQuery("y.work_kind", workCalPmRInsMonthCommonDTO.getFilterWorkKindId(),workCalPmRInsMonthCommonDTO.getFilterWorkKindDesc(), "WORK_KIND", user.getCompNo(), user.getLangId());

        query.getAndQuery("NVL(y.is_stopeq, 'N')", workCalPmRInsMonthCommonDTO.getFilterIsStopEq());

        return query.toString();
    }
    
    
    private String getWhere2(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String yyyymmdd    = workCalPmRInsMonthCommonDTO.getYyyymmdd();
        String yyyymm      = workCalPmRInsMonthCommonDTO.getFilterYyyymm().substring(0, 6);
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
//        query.getStringEqualQuery("y.is_active", "Y");
        
    	query.append("  AND SUBSTR(x.plan_date, 1, 6) = '"+yyyymm+"'	");
    	query.getAndQuery("y.pm_no", workCalPmRInsMonthCommonDTO.getPmNo());
    	query.getDeptLevelQuery("y.dept_id", workCalPmRInsMonthCommonDTO.getDeptId(), workCalPmRInsMonthCommonDTO.getDeptDesc(), user.getCompNo());
    	
    	query.getAndQuery("y.cycle", workCalPmRInsMonthCommonDTO.getCycle());
        query.getAndQuery("y.period_type", workCalPmRInsMonthCommonDTO.getPeriodType());
        query.getWkCtrLevelQuery("y.wkctr_id", workCalPmRInsMonthCommonDTO.getWkCtrId(), workCalPmRInsMonthCommonDTO.getWkCtrDesc(), user.getCompNo());
        
    	
    	if("S".equals(workCalPmRInsMonthCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'S'																");
        }
        if("C".equals(workCalPmRInsMonthCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'C'																");
        }
    	//법정설비여부
        if(!"".equals(workCalPmRInsMonthCommonDTO.getIsLawEq())){
        	query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getLikeQuery("a.is_law_eq", workCalPmRInsMonthCommonDTO.getIsLawEq());
            query.append("									)					");
        }
        //설비
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getEquipId())||!"".equals(workCalPmRInsMonthCommonDTO.getEquipDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.equip_id", "a.description",workCalPmRInsMonthCommonDTO.getEquipId(), workCalPmRInsMonthCommonDTO.getEquipDesc());
            query.append("									)					");
        }
    	//위치
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getEqLocId())||!"".equals(workCalPmRInsMonthCommonDTO.getEqLocDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqLocLevelQuery("a.eqloc_id", workCalPmRInsMonthCommonDTO.getEqLocId(), workCalPmRInsMonthCommonDTO.getEqLocDesc(), user.getCompNo());
            query.append("									)					");
        }
    	//종류
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getEqCtgId())||!"".equals(workCalPmRInsMonthCommonDTO.getEqCtgDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqCtgLevelQuery("a.eqctg_id", workCalPmRInsMonthCommonDTO.getEqCtgId(), workCalPmRInsMonthCommonDTO.getEqCtgDesc(), user.getCompNo());
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getMainMngId())||!"".equals(workCalPmRInsMonthCommonDTO.getMainMngName())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.main_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmRInsMonthCommonDTO.getMainMngId(), workCalPmRInsMonthCommonDTO.getMainMngName());
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getSubMngId())||!"".equals(workCalPmRInsMonthCommonDTO.getSubMngName())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.sub_mng_id", "(SELECT aa.emp_name FROM TAEMP aa WHERE aa.emp_id = a.sub_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmRInsMonthCommonDTO.getSubMngId(), workCalPmRInsMonthCommonDTO.getSubMngName());
            query.append("									)					");
        }
    	//내/외자 구분
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getPlfTypeId())||!"".equals(workCalPmRInsMonthCommonDTO.getPlfTypeDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.plf_type", workCalPmRInsMonthCommonDTO.getPlfTypeId(), workCalPmRInsMonthCommonDTO.getPlfTypeDesc(), "PLF_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(workCalPmRInsMonthCommonDTO.getEqCtgTypeId())||!"".equals(workCalPmRInsMonthCommonDTO.getEqCtgTypeDesc())){
    		query.append("AND EXISTS (SELECT 1						");
        	query.append("			    FROM TAEQUIPMENT a          ");
        	query.append("		       WHERE a.equip_id=x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.eqctg_type", workCalPmRInsMonthCommonDTO.getEqCtgTypeId(), workCalPmRInsMonthCommonDTO.getEqCtgTypeDesc(), "EQCTG_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//관리검사
    	if("Y".equals(workCalPmRInsMonthCommonDTO.getFilterMngIns())){
    		query.append("AND EXISTS (SELECT 1									");
        	query.append("				FROM TAMNGINSEQUIP a        			");
        	query.append("			   WHERE a.pminssched_id=x.pminssched_id	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.append("						 )								");
        }
    	// 점검분류별 검색
    	if("RINS".equals(workCalPmRInsMonthCommonDTO.getWorkKindGrp()))
        {
        	query.append("AND NVL(y.work_kind,'N') = 'N'		");
        }
    	else if(!"".equals(workCalPmRInsMonthCommonDTO.getWorkKindGrp()))
        {
        	query.append("AND y.work_kind IN (SELECT cdsysd_no											");
        	query.append("						FROM TACDSYSD											");
        	query.append("					   WHERE list_type = 'WORK_KIND'							");
        	query.append("						 AND param1 = '"+workCalPmRInsMonthCommonDTO.getWorkKindGrp()+"'	");
        	query.append("					 )															");
        }
    	//작업종류
        query.getSysCdQuery("y.wo_type", workCalPmRInsMonthCommonDTO.getFilterWoTypeId(),workCalPmRInsMonthCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(), user.getLangId());
        //작업형태
        query.getSysCdQuery("y.pm_type", workCalPmRInsMonthCommonDTO.getFilterPmTypeId(),workCalPmRInsMonthCommonDTO.getFilterPmTypeDesc(), "y.wo_type||'_TYPE'", user.getCompNo(), user.getLangId());
        //작업분류
        query.getSysCdQuery("y.work_kind", workCalPmRInsMonthCommonDTO.getFilterWorkKindId(),workCalPmRInsMonthCommonDTO.getFilterWorkKindDesc(), "WORK_KIND", user.getCompNo(), user.getLangId());


        return query.toString();
    }
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkCalPmRInsMonthListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param id
     * @param compNo
     * @return
     */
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
        
        return  this.getJdbcTemplate().update(query.toString(),objects);
    }

    /**
     * 다음 스케쥴 생성할 리스트
     * @author kim21017
     * @version $Id: WorkCalPmRInsMonthListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsMonthCommonDTO
     * @return
     */
    public String[] nextSchedList(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("SELECT x.pminssched_id        				                                              ");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id     ");
        query.append("WHERE 1=1                                                                     			  ");
        query.append(this.getFilterWhere(workCalPmRInsMonthCommonDTO,user));

    	return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString()));
    }
    
    
    public void SP_PM_MAKE_TO_PMI(String pminsschedId, User user ) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("begin                                                       ");
        query.append("SP_PM_MAKE_TO_PMI('"+user.getCompNo()+"',"+pminsschedId+"); ");
        query.append("end;                                                        ");

        this.getJdbcTemplate().execute(query.toString());
    }
    
    
  
   public int updateScheduleDate(String id, String scheDate, User user)
   {
   	QueryBuffer query = new QueryBuffer();
   	
       String pmInsSchedId = id;
   	
       query.append("UPDATE TAPMINSSCHED  SET      ");
       query.append("     PLAN_DATE = ?	           ");
       query.append("     ,SCHED_DATE = ?          ");
       query.append("WHERE comp_no = ?             ");
       query.append("  AND pminssched_id =  ?      ");
       Object[] objects = new Object[]{
            CommonUtil.getRowDateToNum(scheDate)
          	,CommonUtil.getRowDateToNum(scheDate)
       		,user.getCompNo()
       		,pmInsSchedId
       };
       
       return this.getJdbcTemplate().update(query.toString(),objects);
       
   }
   


    
}