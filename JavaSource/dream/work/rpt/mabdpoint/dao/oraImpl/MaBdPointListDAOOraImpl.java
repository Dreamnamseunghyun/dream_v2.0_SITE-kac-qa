package dream.work.rpt.mabdpoint.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.rpt.mabdpoint.dao.MaBdPointListDAO;
import dream.work.rpt.mabdpoint.dto.MaBdPointCommonDTO;

/**
 * 이상점검조치 - 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maBdPointListDAOTarget"
 * @spring.txbn id="maBdPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaBdPointListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaBdPointListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maBdPointCommonDTO
     * @return List
     */
    public List findList(MaBdPointCommonDTO maBdPointCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT * FROM  (			");
        
        query.append("SELECT	'' 																AS seqNo			");
        query.append("		   ,'' 																AS isDelCheck		");
        query.append("		   ,x.wongpoint_id 													AS woNgPointId		");
        query.append("		   ,x.pm_rep_method_type 											AS pmRepMethodType	");
        query.append("		   ,x.actual_date 													AS inspectDate		");
        
        query.append("         , x.pm_wkor_id        ");
        query.append("         , y.pm_type           ");
        query.append("         , SFACODE_TO_DESC(y.pm_type,'PMI_TYPE','SYS',x.comp_no,'ko')     AS pmTypeDesc       ");
        //query.append("         , x.equip_id          ");
        query.append("         ,(SELECT b.equip_id                                                                  ");
        query.append("           FROM TAWOEQUIP a, TAEQUIPMENT b                                                    ");
        query.append("           WHERE a.comp_no = b.comp_no                                                        ");
        query.append("             AND a.equip_id = b.equip_id                                                      ");
        query.append("             AND a.wkor_id = y.wkor_id                                                        ");
        query.append("             AND a.comp_no = y.comp_no                                                        ");
        query.append("            GROUP BY a.comp_no, a.wkor_id, b.equip_id    )                AS equipId          ");
        query.append("         ,(SELECT (SELECT c.full_desc FROM TAEQLOC c WHERE c.eqloc_id = b.eqloc_id)                                                        ");
        query.append("           FROM TAWOEQUIP a, TAEQUIPMENT b                                                    ");
        query.append("           WHERE a.comp_no = b.comp_no                                                        ");
        query.append("             AND a.equip_id = b.equip_id                                                      ");
        query.append("             AND a.wkor_id = y.wkor_id                                                        ");
        query.append("             AND a.comp_no = y.comp_no                                                        ");
        query.append("           GROUP BY a.comp_no, a.wkor_id, b.eqloc_id    )                 AS eqLocDesc        ");

        query.append("		,(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)												");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.wkor_id = y.wkor_id														");
        query.append("				AND a.comp_no = y.comp_no														");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 								AS equipDesc		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND emp_id = y.emp_id) 										AS woCraft			");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TAEQASMB																	");
        query.append("		   		WHERE comp_no = z.comp_no														");
        query.append("		   		AND eqasmb_id = z.eqasmb_id)||'/'||												");
        query.append("		   	z.check_point 													AS asmbInspect		");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+user.getLangId()+"') 		");
        query.append("		   																	AS pmPointRsltStatus");
        query.append("		   ,x.result_value 													AS resultValue		");
        query.append("		   ,(SELECT wo_no FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)	AS inspectWoNo		");
        query.append("		   ,(SELECT description FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)	AS inspectWoDesc	");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"') 			");
        query.append("		   																	AS pmPointRepStatus	");
        query.append("		   ,x.repair_desc 													AS repairDesc		");
        query.append("		   ,x.repair_date													AS repairDate		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = x.comp_no														");
        query.append("		   		AND emp_id = x.repair_by) 									AS repairBy			");
        query.append("         , x.pmi_type                                                     AS pmiType          ");
        query.append("         ,SFACODE_TO_DESC(      																");
        query.append("          (SELECT a.airport_code   															");
        query.append("           FROM 	TAEQLOC a, TAEQUIPMENT b,TAWOEQUIP c      									");
        query.append("           WHERE 	a.comp_no = b.comp_no                                                       ");
        query.append("           AND   	a.eqloc_id = b.eqloc_id                                                     ");
        query.append("           AND   	b.equip_id = c.equip_id                                                     ");
        query.append("           AND   	b.comp_no = x.comp_no                                                       ");
        query.append("           AND   	c.wkor_id = y.wkor_id)                      								");
        query.append("         ,'AIRPORT_CODE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')	AS airportDesc  ");
        query.append("         ,null		AS cycle			                                               		");
        query.append("         ,null     	AS periodType       													");
        query.append("         ,w.description   	AS wkorDesc    													");
        query.append("FROM TAWONGPOINT x, TAWORKORDER y, TAPMPOINT z, TAPMLST w										");
        query.append("WHERE x.comp_no = y.comp_no																	");
        query.append("AND y.comp_no = z.comp_no																		");
        query.append("AND x.pm_point_id = z.pm_point_id																");
        query.append("AND x.wkor_id = y.wkor_id																		");
        query.append("AND y.pm_id = w.pm_id																			");
        query.append("AND y.wo_status = 'C'																			");
        query.append("AND x.pm_point_rslt_status = 'BD'																");
        query.append("AND x.pmi_type = 'INS'																		");
        query.append(this.getWhereIns(maBdPointCommonDTO, user));
        query.append("UNION ALL");
        
        query.append("SELECT	'' 																AS seqNo			");
        query.append("		   ,'' 																AS isDelCheck		");
        query.append("		   ,x.wongpoint_id 													AS woNgPointId		");
        query.append("		   ,x.pm_rep_method_type 											AS pmRepMethodType	");
        query.append("		   ,x.actual_date 													AS inspectDate		");
        query.append("         ,x.pm_wkor_id        																");
        query.append("         ,y.pm_type           																");
        query.append("         ,SFACODE_TO_DESC(y.pm_type,'PMI_TYPE','SYS',x.comp_no,'ko')     AS pmTypeDesc       	");
        query.append("         ,y.equip_id          																");
        query.append("         ,(SELECT full_desc   																");
        query.append("           FROM TAEQLOC       																");
        query.append("           WHERE comp_no = x.comp_no                                                         	");
        query.append("             AND eqloc_id = (SELECT eqloc_id       											");
        query.append("             		   		   FROM TAEQUIPMENT     											");
        query.append("          	   			   WHERE equip_id = y.equip_id))                eqLocDesc      		");

        query.append("		,(SELECT a.description																	");
        query.append("			FROM TAEQUIPMENT a																	");
        query.append("			WHERE a.comp_no = y.comp_no															");
        query.append("				AND a.equip_id = y.equip_id	) 								AS equipDesc		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND emp_id = y.emp_id) 										AS woCraft			");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TAEQASMB																	");
        query.append("		   		WHERE comp_no = z.comp_no														");
        query.append("		   		AND eqasmb_id = z.eqasmb_id)||'/'||												");
        query.append("		   	z.check_point 													AS asmbInspect		");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+user.getLangId()+"') 		");
        query.append("		   																	AS pmPointRsltStatus");
        query.append("		   ,x.result_value 													AS resultValue		");
        query.append("		   ,(SELECT wo_no FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)	AS inspectWoNo		");
        query.append("		   ,(SELECT description FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)	AS inspectWoDesc	");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"') 			");
        query.append("		   																	AS pmPointRepStatus	");
        query.append("		   ,x.repair_desc 													AS repairDesc		");
        query.append("		   ,x.repair_date													AS repairDate		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = x.comp_no														");
        query.append("		   		AND emp_id = x.repair_by) 									AS repairBy			");
        query.append("         , x.pmi_type                                                     AS pmiType          ");
        query.append("         ,SFACODE_TO_DESC(      																");
        query.append("          (SELECT a.airport_code   															");
        query.append("           FROM 	TAEQLOC a, TAEQUIPMENT b      												");
        query.append("           WHERE 	a.comp_no = b.comp_no                                                       ");
        query.append("           AND   	a.eqloc_id = b.eqloc_id                                                     ");
        query.append("           AND   	a.comp_no = x.comp_no                                                       ");
        query.append("           AND   	b.equip_id = y.equip_id)                      								");
        query.append("         ,'AIRPORT_CODE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')	AS airportDesc  ");
        query.append("         ,w.cycle			                                               					    ");
        query.append("         ,SFACODE_TO_DESC(w.period_type,'PERIOD_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')     AS periodType       	");
        query.append("         ,w.description   	AS wkorDesc    													");
        query.append("FROM TAWONGPOINT x, TAPMINSLIST y, TAPMPOINT z, TAPMLST w										");
        query.append("WHERE x.comp_no = y.comp_no																	");
        query.append("AND y.comp_no = z.comp_no																		");
        query.append("AND x.pm_point_id = z.pm_point_id																");
        query.append("AND x.pminslist_id = y.pminslist_id															");
        query.append("AND y.pm_id = w.pm_id																			");
        query.append("AND y.pmsched_status = 'C'																	");
        query.append("AND x.pm_point_rslt_status = 'BD'																");
        query.append("AND x.pmi_type = 'RINS'																		");
        query.append(this.getWhereRIns(maBdPointCommonDTO, user));
        query.append("UNION ALL");

        query.append("SELECT	'' 																AS seqNo			");
        query.append("		   ,'' 																AS isDelCheck		");
        query.append("		   ,x.wongpoint_id 													AS woNgPointId		");
        query.append("		   ,x.pm_rep_method_type 											AS pmRepMethodType	");
        query.append("		   ,x.actual_date 													AS inspectDate		");
        query.append("         , x.pm_wkor_id        																");
        query.append("         , y.pm_type          																");
        query.append("         , SFACODE_TO_DESC(y.pm_type,'PMI_TYPE','SYS',x.comp_no,'ko')     AS pmTypeDesc       ");
        query.append("         , y.equip_id          ");
        query.append("         , (SELECT full_desc   ");
        query.append("            FROM TAEQLOC       ");
        query.append("            WHERE comp_no = x.comp_no                                                         ");
        query.append("              AND eqloc_id = (SELECT d.eqloc_id FROM TAEQUIPMENT d WHERE d.equip_id = y.equip_id))                eqLocDesc      ");
        query.append("		,(SELECT a.description																	");
        query.append("			FROM TAEQUIPMENT a																	");
        query.append("			WHERE a.comp_no = y.comp_no															");
        query.append("				AND a.equip_id = y.equip_id	) 								AS equipDesc		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND emp_id = y.emp_id) 										AS woCraft			");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TAEQASMB																	");
        query.append("		   		WHERE comp_no = z.comp_no														");
        query.append("		   		AND eqasmb_id = z.eqasmb_id)||'/'||												");
        query.append("		   	z.check_point 													AS asmbInspect		");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+user.getLangId()+"') 		");
        query.append("		   																	AS pmPointRsltStatus");
        query.append("		   ,x.result_value 													AS resultValue		");
        query.append("		   ,(SELECT wo_no FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)	AS inspectWoNo		");
        query.append("		   ,(SELECT description FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)	AS inspectWoDesc	");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"') 			");
        query.append("		   																	AS pmPointRepStatus	");
        query.append("		   ,x.repair_desc 													AS repairDesc		");
        query.append("		   ,x.repair_date													AS repairDate		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = x.comp_no														");
        query.append("		   		AND emp_id = x.repair_by) 									AS repairBy			");
        query.append("         , x.pmi_type                                                     AS pmiType          ");
        query.append("         ,SFACODE_TO_DESC(      																");
        query.append("          (SELECT a.airport_code   															");
        query.append("           FROM 	TAEQLOC a, TAEQUIPMENT b      												");
        query.append("           WHERE 	a.comp_no = b.comp_no                                                       ");
        query.append("           AND   	a.eqloc_id = b.eqloc_id                                                     ");
        query.append("           AND   	a.comp_no = x.comp_no                                                       ");
        query.append("           AND   	b.equip_id = y.equip_id)                      								");
        query.append("         ,'AIRPORT_CODE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')	AS airportDesc  ");
        query.append("         ,w.cycle			                                               					    ");
        query.append("         ,SFACODE_TO_DESC(w.period_type,'PERIOD_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')     AS periodType       	");
        query.append("         ,w.description   	AS wkorDesc    													");
        query.append("FROM TAWONGPOINT x, TAPMINSDLIST y, TAPMPOINT z, TAPMLST w									");
        query.append("WHERE x.comp_no = y.comp_no																	");
        query.append("AND y.comp_no = z.comp_no																		");
        query.append("AND x.pm_point_id = z.pm_point_id																");
        query.append("AND x.pminsdlist_id = y.pminsdlist_id															");
        query.append("AND y.pm_id = w.pm_id																			");
        query.append("AND y.pmsched_status = 'C'																	");
        query.append("AND x.pm_point_rslt_status = 'BD'																");
        query.append("AND x.pmi_type = 'DINS'																		");
        query.append(this.getWhereRIns(maBdPointCommonDTO, user));
        query.append("UNION ALL");
        
        query.append("SELECT	'' 																AS seqNo			");
        query.append("		   ,'' 																AS isDelCheck		");
        query.append("		   ,x.wongpoint_id 													AS woNgPointId		");
        query.append("		   ,x.pm_rep_method_type 											AS pmRepMethodType	");
        query.append("		   ,x.actual_date 													AS inspectDate		");
        
        query.append("         , x.pm_wkor_id        ");
        query.append("         , y.pm_type           ");
        query.append("         , SFACODE_TO_DESC(y.pm_type,'PMI_TYPE','SYS',x.comp_no,'ko')     AS pmTypeDesc       ");
        query.append("         , y.equip_id          ");
        query.append("         , (SELECT full_desc   ");
        query.append("            FROM TAEQLOC       ");
        query.append("            WHERE comp_no = x.comp_no                                                         ");
        query.append("              AND eqloc_id = (SELECT d.eqloc_id FROM TAEQUIPMENT d WHERE d.equip_id = y.equip_id))                eqLocDesc      ");
        
        query.append("		,(SELECT a.description																	");
        query.append("			FROM TAEQUIPMENT a																	");
        query.append("			WHERE a.comp_no = y.comp_no															");
        query.append("				AND a.equip_id = y.equip_id	) 								AS equipDesc		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND emp_id = y.emp_id) 										AS woCraft			");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TAEQASMB																	");
        query.append("		   		WHERE comp_no = z.comp_no														");
        query.append("		   		AND eqasmb_id = z.eqasmb_id)||'/'||												");
        query.append("		   	z.check_point 													AS asmbInspect		");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+user.getLangId()+"') 		");
        query.append("		   																	AS pmPointRsltStatus");
        query.append("		   ,x.result_value 													AS resultValue		");
        query.append("		   ,(SELECT wo_no FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)	AS inspectWoNo		");
        query.append("		   ,(SELECT description FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)	AS inspectWoDesc	");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"') 			");
        query.append("		   																	AS pmPointRepStatus	");
        query.append("		   ,x.repair_desc 													AS repairDesc		");
        query.append("		   ,x.repair_date													AS repairDate		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = x.comp_no														");
        query.append("		   		AND emp_id = x.repair_by) 									AS repairBy			");
        query.append("         , x.pmi_type                                                     AS pmiType          ");
        query.append("         ,SFACODE_TO_DESC(      																");
        query.append("          (SELECT a.airport_code   															");
        query.append("           FROM 	TAEQLOC a, TAEQUIPMENT b      												");
        query.append("           WHERE 	a.comp_no = b.comp_no                                                       ");
        query.append("           AND   	a.eqloc_id = b.eqloc_id                                                     ");
        query.append("           AND   	a.comp_no = x.comp_no                                                       ");
        query.append("           AND   	b.equip_id = y.equip_id)                      								");
        query.append("         ,'AIRPORT_CODE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')	AS airportDesc  ");
        query.append("         ,w.cycle			                                               					    ");
        query.append("         ,SFACODE_TO_DESC(w.period_type,'PERIOD_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')     AS periodType       	");
        query.append("         ,w.description   	AS wkorDesc    													");
        query.append("FROM TAWONGPOINT x, TAPMPTRLRSLTLIST y, TAPMPOINT z, TAPMLST w								");
        query.append("WHERE x.comp_no = y.comp_no																	");
        query.append("AND y.comp_no = z.comp_no																		");
        query.append("AND x.pm_point_id = z.pm_point_id																");
        query.append("AND x.pmptrlrsltlist_id = y.pmptrlrsltlist_id													");
        query.append("AND y.pm_id = w.pm_id																			");
        query.append("AND y.pmsched_status = 'C'																	");
        query.append("AND x.pm_point_rslt_status = 'BD'																");
        query.append("AND x.pmi_type = 'PINS'																		");
        query.append(this.getWhereRIns(maBdPointCommonDTO, user));

        query.append(")						");
        query.append("WHERE 1=1						");
        query.append(this.getWhere(maBdPointCommonDTO, user));
        query.getOrderByQuery("inspectDate desc", maBdPointCommonDTO.getOrderBy(), maBdPointCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maBdPointCommonDTO.getIsLoadMaxCount(), maBdPointCommonDTO.getFirstRow()));
    }
    
    public String findTotalCount(MaBdPointCommonDTO maBdPointCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT count(*) FROM  (          ");
        
        query.append("SELECT    ''                                                              AS seqNo            ");
        query.append("         ,''                                                              AS isDelCheck       ");
        query.append("         ,x.wongpoint_id                                                  AS woNgPointId      ");
        query.append("         ,x.pm_rep_method_type                                            AS pmRepMethodType  ");
        query.append("         ,x.actual_date                                                   AS inspectDate      ");
        
        query.append("         , x.pm_wkor_id        ");
        query.append("         , y.pm_type           ");
        query.append("         , SFACODE_TO_DESC(y.pm_type,'PMI_TYPE','SYS',x.comp_no,'ko')     AS pmTypeDesc       ");
        //query.append("         , x.equip_id          ");
        query.append("         ,(SELECT b.equip_id                                                                  ");
        query.append("           FROM TAWOEQUIP a, TAEQUIPMENT b                                                    ");
        query.append("           WHERE a.comp_no = b.comp_no                                                        ");
        query.append("             AND a.equip_id = b.equip_id                                                      ");
        query.append("             AND a.wkor_id = y.wkor_id                                                        ");
        query.append("             AND a.comp_no = y.comp_no                                                        ");
        query.append("            GROUP BY a.comp_no, a.wkor_id, b.equip_id    )                AS equipId          ");
        query.append("         ,(SELECT (SELECT c.full_desc FROM TAEQLOC c WHERE c.eqloc_id = b.eqloc_id)                                                        ");
        query.append("           FROM TAWOEQUIP a, TAEQUIPMENT b                                                    ");
        query.append("           WHERE a.comp_no = b.comp_no                                                        ");
        query.append("             AND a.equip_id = b.equip_id                                                      ");
        query.append("             AND a.wkor_id = y.wkor_id                                                        ");
        query.append("             AND a.comp_no = y.comp_no                                                        ");
        query.append("           GROUP BY a.comp_no, a.wkor_id, b.eqloc_id    )                 AS eqLocDesc        ");

        query.append("      ,(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)                                              ");
        query.append("          FROM TAWOEQUIP a, TAEQUIPMENT b                                                     ");
        query.append("          WHERE a.comp_no = b.comp_no                                                         ");
        query.append("              AND a.equip_id = b.equip_id                                                     ");
        query.append("              AND a.wkor_id = y.wkor_id                                                       ");
        query.append("              AND a.comp_no = y.comp_no                                                       ");
        query.append("          GROUP By a.comp_no, a.wkor_id   )                               AS equipDesc        ");
        query.append("         ,(SELECT emp_name                                                                    ");
        query.append("              FROM TAEMP                                                                      ");
        query.append("              WHERE comp_no = y.comp_no                                                       ");
        query.append("              AND emp_id = y.emp_id)                                      AS woCraft          ");
        query.append("         ,(SELECT description                                                                 ");
        query.append("              FROM TAEQASMB                                                                   ");
        query.append("              WHERE comp_no = z.comp_no                                                       ");
        query.append("              AND eqasmb_id = z.eqasmb_id)||'/'||                                             ");
        query.append("          z.check_point                                                   AS asmbInspect      ");
        query.append("         ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+user.getLangId()+"')       ");
        query.append("                                                                          AS pmPointRsltStatus");
        query.append("         ,x.result_value                                                  AS resultValue      ");
        query.append("         ,(SELECT wo_no FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)  AS inspectWoNo      ");
        query.append("         ,(SELECT description FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)    AS inspectWoDesc    ");
        query.append("         ,SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"')             ");
        query.append("                                                                          AS pmPointRepStatus ");
        query.append("         ,x.repair_desc                                                   AS repairDesc       ");
        query.append("         ,x.repair_date                                                   AS repairDate       ");
        query.append("         ,(SELECT emp_name                                                                    ");
        query.append("              FROM TAEMP                                                                      ");
        query.append("              WHERE comp_no = x.comp_no                                                       ");
        query.append("              AND emp_id = x.repair_by)                                   AS repairBy         ");
        query.append("         , x.pmi_type                                                     AS pmiType          ");

        query.append("FROM TAWONGPOINT x, TAWORKORDER y, TAPMPOINT z, TAPMLST w                                     ");
        query.append("WHERE x.comp_no = y.comp_no                                                                   ");
        query.append("AND y.comp_no = z.comp_no                                                                     ");
        query.append("AND x.pm_point_id = z.pm_point_id                                                             ");
        query.append("AND x.wkor_id = y.wkor_id                                                                     ");
        query.append("AND y.pm_id = w.pm_id																			");
        query.append("AND y.wo_status = 'C'                                                                         ");
        query.append("AND x.pm_point_rslt_status = 'BD'                                                             ");
        query.append("AND x.pmi_type = 'INS'                                                                        ");
        query.append(this.getWhereIns(maBdPointCommonDTO, user));
        query.append("UNION ALL");
        
        query.append("SELECT    ''                                                              AS seqNo            ");
        query.append("         ,''                                                              AS isDelCheck       ");
        query.append("         ,x.wongpoint_id                                                  AS woNgPointId      ");
        query.append("         ,x.pm_rep_method_type                                            AS pmRepMethodType  ");
        query.append("         ,x.actual_date                                                   AS inspectDate      ");
        
        query.append("         , x.pm_wkor_id        ");
        query.append("         , y.pm_type           ");
        query.append("         , SFACODE_TO_DESC(y.pm_type,'PMI_TYPE','SYS',x.comp_no,'ko')     AS pmTypeDesc       ");
        query.append("         , y.equip_id          ");
        query.append("         , (SELECT full_desc   ");
        query.append("            FROM TAEQLOC       ");
        query.append("            WHERE comp_no = x.comp_no                                                         ");
        query.append("              AND eqloc_id = (SELECT d.eqloc_id FROM TAEQUIPMENT d WHERE d.equip_id = y.equip_id))                eqLocDesc      ");

        query.append("      ,(SELECT a.description                                                                  ");
        query.append("          FROM TAEQUIPMENT a                                                                  ");
        query.append("          WHERE a.comp_no = y.comp_no                                                         ");
        query.append("              AND a.equip_id = y.equip_id )                               AS equipDesc        ");
        query.append("         ,(SELECT emp_name                                                                    ");
        query.append("              FROM TAEMP                                                                      ");
        query.append("              WHERE comp_no = y.comp_no                                                       ");
        query.append("              AND emp_id = y.emp_id)                                      AS woCraft          ");
        query.append("         ,(SELECT description                                                                 ");
        query.append("              FROM TAEQASMB                                                                   ");
        query.append("              WHERE comp_no = z.comp_no                                                       ");
        query.append("              AND eqasmb_id = z.eqasmb_id)||'/'||                                             ");
        query.append("          z.check_point                                                   AS asmbInspect      ");
        query.append("         ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+user.getLangId()+"')       ");
        query.append("                                                                          AS pmPointRsltStatus");
        query.append("         ,x.result_value                                                  AS resultValue      ");
        query.append("         ,(SELECT wo_no FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)  AS inspectWoNo      ");
        query.append("         ,(SELECT description FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)    AS inspectWoDesc    ");
        query.append("         ,SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"')             ");
        query.append("                                                                          AS pmPointRepStatus ");
        query.append("         ,x.repair_desc                                                   AS repairDesc       ");
        query.append("         ,x.repair_date                                                   AS repairDate       ");
        query.append("         ,(SELECT emp_name                                                                    ");
        query.append("              FROM TAEMP                                                                      ");
        query.append("              WHERE comp_no = x.comp_no                                                       ");
        query.append("              AND emp_id = x.repair_by)                                   AS repairBy         ");
        query.append("         , x.pmi_type                                                     AS pmiType          ");
        
        query.append("FROM TAWONGPOINT x, TAPMINSLIST y, TAPMPOINT z, TAPMLST w                                     ");
        query.append("WHERE x.comp_no = y.comp_no                                                                   ");
        query.append("AND y.comp_no = z.comp_no                                                                     ");
        query.append("AND x.pm_point_id = z.pm_point_id                                                             ");
        query.append("AND x.pminslist_id = y.pminslist_id                                                           ");
        query.append("AND y.pm_id = w.pm_id																			");
        query.append("AND y.pmsched_status = 'C'                                                                    ");
        query.append("AND x.pm_point_rslt_status = 'BD'                                                             ");
        query.append("AND x.pmi_type = 'RINS'                                                                       ");
        query.append(this.getWhereRIns(maBdPointCommonDTO, user));
        query.append("UNION ALL");

        query.append("SELECT    ''                                                              AS seqNo            ");
        query.append("         ,''                                                              AS isDelCheck       ");
        query.append("         ,x.wongpoint_id                                                  AS woNgPointId      ");
        query.append("         ,x.pm_rep_method_type                                            AS pmRepMethodType  ");
        query.append("         ,x.actual_date                                                   AS inspectDate      ");
        
        query.append("         , x.pm_wkor_id        ");
        query.append("         , y.pm_type           ");
        query.append("         , SFACODE_TO_DESC(y.pm_type,'PMI_TYPE','SYS',x.comp_no,'ko')     AS pmTypeDesc       ");
        query.append("         , y.equip_id          ");
        query.append("         , (SELECT full_desc   ");
        query.append("            FROM TAEQLOC       ");
        query.append("            WHERE comp_no = x.comp_no                                                         ");
        query.append("              AND eqloc_id = (SELECT d.eqloc_id FROM TAEQUIPMENT d WHERE d.equip_id = y.equip_id))                eqLocDesc      ");
        
        query.append("      ,(SELECT a.description                                                                  ");
        query.append("          FROM TAEQUIPMENT a                                                                  ");
        query.append("          WHERE a.comp_no = y.comp_no                                                         ");
        query.append("              AND a.equip_id = y.equip_id )                               AS equipDesc        ");
        query.append("         ,(SELECT emp_name                                                                    ");
        query.append("              FROM TAEMP                                                                      ");
        query.append("              WHERE comp_no = y.comp_no                                                       ");
        query.append("              AND emp_id = y.emp_id)                                      AS woCraft          ");
        query.append("         ,(SELECT description                                                                 ");
        query.append("              FROM TAEQASMB                                                                   ");
        query.append("              WHERE comp_no = z.comp_no                                                       ");
        query.append("              AND eqasmb_id = z.eqasmb_id)||'/'||                                             ");
        query.append("          z.check_point                                                   AS asmbInspect      ");
        query.append("         ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+user.getLangId()+"')       ");
        query.append("                                                                          AS pmPointRsltStatus");
        query.append("         ,x.result_value                                                  AS resultValue      ");
        query.append("         ,(SELECT wo_no FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)  AS inspectWoNo      ");
        query.append("         ,(SELECT description FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)    AS inspectWoDesc    ");
        query.append("         ,SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"')             ");
        query.append("                                                                          AS pmPointRepStatus ");
        query.append("         ,x.repair_desc                                                   AS repairDesc       ");
        query.append("         ,x.repair_date                                                   AS repairDate       ");
        query.append("         ,(SELECT emp_name                                                                    ");
        query.append("              FROM TAEMP                                                                      ");
        query.append("              WHERE comp_no = x.comp_no                                                       ");
        query.append("              AND emp_id = x.repair_by)                                   AS repairBy         ");
        query.append("         , x.pmi_type                                                     AS pmiType          ");

        query.append("FROM TAWONGPOINT x, TAPMINSDLIST y, TAPMPOINT z, TAPMLST w                                    ");
        query.append("WHERE x.comp_no = y.comp_no                                                                   ");
        query.append("AND y.comp_no = z.comp_no                                                                     ");
        query.append("AND x.pm_point_id = z.pm_point_id                                                             ");
        query.append("AND x.pminsdlist_id = y.pminsdlist_id                                                         ");
        query.append("AND y.pm_id = w.pm_id																			");
        query.append("AND y.pmsched_status = 'C'                                                                    ");
        query.append("AND x.pm_point_rslt_status = 'BD'                                                             ");
        query.append("AND x.pmi_type = 'DINS'                                                                       ");
        query.append(this.getWhereRIns(maBdPointCommonDTO, user));
        query.append("UNION ALL");
        
        query.append("SELECT    ''                                                              AS seqNo            ");
        query.append("         ,''                                                              AS isDelCheck       ");
        query.append("         ,x.wongpoint_id                                                  AS woNgPointId      ");
        query.append("         ,x.pm_rep_method_type                                            AS pmRepMethodType  ");
        query.append("         ,x.actual_date                                                   AS inspectDate      ");
        
        query.append("         , x.pm_wkor_id        ");
        query.append("         , y.pm_type           ");
        query.append("         , SFACODE_TO_DESC(y.pm_type,'PMI_TYPE','SYS',x.comp_no,'ko')     AS pmTypeDesc       ");
        query.append("         , y.equip_id          ");
        query.append("         , (SELECT full_desc   ");
        query.append("            FROM TAEQLOC       ");
        query.append("            WHERE comp_no = x.comp_no                                                         ");
        query.append("              AND eqloc_id = (SELECT d.eqloc_id FROM TAEQUIPMENT d WHERE d.equip_id = y.equip_id))                eqLocDesc      ");
        
        query.append("      ,(SELECT a.description                                                                  ");
        query.append("          FROM TAEQUIPMENT a                                                                  ");
        query.append("          WHERE a.comp_no = y.comp_no                                                         ");
        query.append("              AND a.equip_id = y.equip_id )                               AS equipDesc        ");
        query.append("         ,(SELECT emp_name                                                                    ");
        query.append("              FROM TAEMP                                                                      ");
        query.append("              WHERE comp_no = y.comp_no                                                       ");
        query.append("              AND emp_id = y.emp_id)                                      AS woCraft          ");
        query.append("         ,(SELECT description                                                                 ");
        query.append("              FROM TAEQASMB                                                                   ");
        query.append("              WHERE comp_no = z.comp_no                                                       ");
        query.append("              AND eqasmb_id = z.eqasmb_id)||'/'||                                             ");
        query.append("          z.check_point                                                   AS asmbInspect      ");
        query.append("         ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+user.getLangId()+"')       ");
        query.append("                                                                          AS pmPointRsltStatus");
        query.append("         ,x.result_value                                                  AS resultValue      ");
        query.append("         ,(SELECT wo_no FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)  AS inspectWoNo      ");
        query.append("         ,(SELECT description FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)    AS inspectWoDesc    ");
        query.append("         ,SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"')             ");
        query.append("                                                                          AS pmPointRepStatus ");
        query.append("         ,x.repair_desc                                                   AS repairDesc       ");
        query.append("         ,x.repair_date                                                   AS repairDate       ");
        query.append("         ,(SELECT emp_name                                                                    ");
        query.append("              FROM TAEMP                                                                      ");
        query.append("              WHERE comp_no = x.comp_no                                                       ");
        query.append("              AND emp_id = x.repair_by)                                   AS repairBy         ");
        query.append("         , x.pmi_type                                                     AS pmiType          ");

        query.append("FROM TAWONGPOINT x, TAPMPTRLRSLTLIST y, TAPMPOINT z, TAPMLST w                                ");
        query.append("WHERE x.comp_no = y.comp_no                                                                   ");
        query.append("AND y.comp_no = z.comp_no                                                                     ");
        query.append("AND x.pm_point_id = z.pm_point_id                                                             ");
        query.append("AND x.pmptrlrsltlist_id = y.pmptrlrsltlist_id                                                 ");
        query.append("AND y.pm_id = w.pm_id																			");
        query.append("AND y.pmsched_status = 'C'                                                                    ");
        query.append("AND x.pm_point_rslt_status = 'BD'                                                             ");
        query.append("AND x.pmi_type = 'PINS'                                                                       ");
        query.append(this.getWhereRIns(maBdPointCommonDTO, user));

        query.append(")                     ");
        query.append("WHERE 1=1                     ");
        query.append(this.getWhere(maBdPointCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    
    private String getWhere(MaBdPointCommonDTO maBdPointCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();

        query.getSysCdQuery("pm_type", maBdPointCommonDTO.getFilterPmTypeId(), maBdPointCommonDTO.getFilterPmTypeDesc(), "PMI_TYPE", maBdPointCommonDTO.getCompNo(), user.getLangId());
        
        return query.toString();
    }
    //Ins 조건
    private String getWhereIns(MaBdPointCommonDTO maBdPointCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
      
        query.getAndQuery("x.comp_no", maBdPointCommonDTO.getCompNo());
        
        if (!"".equals(maBdPointCommonDTO.getWoNgPointId()))
        {
            query.getAndQuery("X.woNgPoint_Id", maBdPointCommonDTO.getWoNgPointId());
        }
        
        //점검일자
        query.getAndDateQuery("x.actual_date", maBdPointCommonDTO.getFilterStartDate(), maBdPointCommonDTO.getFilterEndDate());
        //조치결과
        if("".equals(maBdPointCommonDTO.getWoNgPointId())){
        query.getCodeLikeQuery("x.pm_point_rep_status", "SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"')", 
        		maBdPointCommonDTO.getFilterRepStatus(), maBdPointCommonDTO.getFilterRepStatusDesc());
        }
        // 부서
        query.getDeptLevelQuery("y.dept_id", maBdPointCommonDTO.getFilterDeptId(), maBdPointCommonDTO.getFilterDeptDesc(), maBdPointCommonDTO.getCompNo());
        //작업자
        query.getCodeLikeQuery("y.emp_id", "(SELECT emp_name FROM TAEMP WHERE comp_no = y.comp_no AND emp_id = y.emp_id)", 
        		maBdPointCommonDTO.getFilterEmpId(), maBdPointCommonDTO.getFilterEmpName());
        //위치
        if(!"".equals(maBdPointCommonDTO.getFilterEqLocId())||!"".equals(maBdPointCommonDTO.getFilterEqLocDesc())){
        	query.append("AND y.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqloc_id", maBdPointCommonDTO.getFilterEqLocId(), maBdPointCommonDTO.getFilterEqLocDesc(), maBdPointCommonDTO.getCompNo());
        	query.append("									))					");
        }
        //종류
        if(!"".equals(maBdPointCommonDTO.getFilterEqCtgId())||!"".equals(maBdPointCommonDTO.getFilterEqCtgDesc())){
        	query.append("AND y.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqctg_id", maBdPointCommonDTO.getFilterEqCtgId(), maBdPointCommonDTO.getFilterEqCtgDesc(), maBdPointCommonDTO.getCompNo());
        	query.append("									))					");
        }
        //설비유형
        if(!"".equals(maBdPointCommonDTO.getFilterEqCtgTypeId())||!"".equals(maBdPointCommonDTO.getFilterEqCtgTypeDesc())){
        	query.append("AND y.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", maBdPointCommonDTO.getFilterEqCtgTypeId(), maBdPointCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", maBdPointCommonDTO.getCompNo(), user.getLangId());
            query.append("									))					");
        }
        query.getWkCtrLevelQuery("y.wkctr_id", maBdPointCommonDTO.getFilterWkCtrId(), maBdPointCommonDTO.getFilterWkCtrDesc(), user.getCompNo());
        // 주기
        query.getAndQuery("w.cycle", maBdPointCommonDTO.getFilterCycle());
        // 주기타입
        query.getAndQuery("w.period_type", maBdPointCommonDTO.getFilterPeriodType());
        //작업명
        query.getLikeQuery("w.description",maBdPointCommonDTO.getFilterWkOrDesc());
        
        return query.toString();
    }
    
    private String getWhereRIns(MaBdPointCommonDTO maBdPointCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
      
        query.getAndQuery("x.comp_no", maBdPointCommonDTO.getCompNo());
        
        if (!"".equals(maBdPointCommonDTO.getWoNgPointId()))
        {
            query.getAndQuery("X.woNgPoint_Id", maBdPointCommonDTO.getWoNgPointId());
        }
        
        //점검일자
        query.getAndDateQuery("x.actual_date", maBdPointCommonDTO.getFilterStartDate(), maBdPointCommonDTO.getFilterEndDate());
        
        //조치결과
        if("".equals(maBdPointCommonDTO.getWoNgPointId())){
            query.getCodeLikeQuery("x.pm_point_rep_status", "SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"')", 
        		maBdPointCommonDTO.getFilterRepStatus(), maBdPointCommonDTO.getFilterRepStatusDesc());
        }
        // 부서
        query.getDeptLevelQuery("y.dept_id", maBdPointCommonDTO.getFilterDeptId(), maBdPointCommonDTO.getFilterDeptDesc(), maBdPointCommonDTO.getCompNo());
        //작업자
        query.getCodeLikeQuery("y.emp_id", "(SELECT emp_name FROM TAEMP WHERE comp_no = y.comp_no AND emp_id = y.emp_id)", 
        		maBdPointCommonDTO.getFilterEmpId(), maBdPointCommonDTO.getFilterEmpName());
        //위치
        if(!"".equals(maBdPointCommonDTO.getFilterEqLocId())||!"".equals(maBdPointCommonDTO.getFilterEqLocDesc())){
        	query.append("AND  y.equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqloc_id", maBdPointCommonDTO.getFilterEqLocId(), maBdPointCommonDTO.getFilterEqLocDesc(), maBdPointCommonDTO.getCompNo());
        	query.append("									)					");
        }
        //종류
        if(!"".equals(maBdPointCommonDTO.getFilterEqCtgId())||!"".equals(maBdPointCommonDTO.getFilterEqCtgDesc())){
        	query.append("AND y.equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqctg_id", maBdPointCommonDTO.getFilterEqCtgId(), maBdPointCommonDTO.getFilterEqCtgDesc(), maBdPointCommonDTO.getCompNo());
        	query.append("									)					");
        }
        //설비유형
        if(!"".equals(maBdPointCommonDTO.getFilterEqCtgTypeId())||!"".equals(maBdPointCommonDTO.getFilterEqCtgTypeDesc())){
        	query.append("AND y.equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", maBdPointCommonDTO.getFilterEqCtgTypeId(), maBdPointCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", maBdPointCommonDTO.getCompNo(), user.getLangId());
            query.append("									)					");
        }
        query.getWkCtrLevelQuery("y.wkctr_id", maBdPointCommonDTO.getFilterWkCtrId(), maBdPointCommonDTO.getFilterWkCtrDesc(), user.getCompNo());
        // 주기
        query.getAndQuery("w.cycle", maBdPointCommonDTO.getFilterCycle());
        // 주기타입
        query.getAndQuery("w.period_type", maBdPointCommonDTO.getFilterPeriodType());
        //작업명
        query.getLikeQuery("w.description",maBdPointCommonDTO.getFilterWkOrDesc());
        
        return query.toString();
    }

    
    /**
     * 조치 wo 발행
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param loginUser
     * @return
     */
    public int createBdWo(MaBdPointCommonDTO maBdPointCommonDTO, String id, User loginUser)
    {

    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT SQAWKOR_ID.nextval	");
        query.append("FROM DUAL					");
        
		String wkorId = QueryBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
		
		query = new QueryBuffer();
    	int rtnValue  = 0;
    	query.append("INSERT INTO TAWORKORDER(																			");
    	query.append("	comp_no, 					wkor_id, 					wo_no,									");
    	query.append("	wkor_date,                  description,				wo_status,								");
    	query.append("	wo_type,					pm_type,					start_date,								");
    	query.append("	end_date,					dept_id,					emp_id,									");
    	query.append("	wo_gen_type,				wongpoint_id,				wkctr_id)							    ");
    	query.append("SELECT																							");
    	query.append("	x.comp_no,					'"+wkorId+"', 				'"+wkorId+"',							");
    	query.append("	TO_CHAR(sysdate,'yyyymmdd'),																					");
    	query.append("	'['||(SELECT aa.key_name FROM TALANG aa WHERE key_no='bdPm' AND key_type='LABEL' AND lang='"+loginUser.getLangId()+"') ||']'||	");

    	if("INS".equals(maBdPointCommonDTO.getPmiType()))
        {
    	    
        query.append("		(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)													");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b															");
        query.append("			WHERE a.comp_no = b.comp_no																");
        query.append("				AND a.equip_id = b.equip_id															");
        query.append("				AND a.wkor_id = x.wkor_id															");
        query.append("				AND a.comp_no = x.comp_no															");
        query.append("			GROUP By a.comp_no, a.wkor_id	)||' '||												");
    	query.append("	(SELECT description FROM TAEQASMB WHERE comp_no = x.comp_no AND eqasmb_id = 					");
    	query.append("	(SELECT eqasmb_id FROM TAPMPOINT WHERE comp_no='"+loginUser.getCompNo()+"' AND pm_point_id = z.pm_point_id))||' '||	");
    	query.append("	(SELECT check_point FROM TAPMPOINT WHERE comp_no='"+loginUser.getCompNo()+"' AND pm_point_id = z.pm_point_id),		");
    	query.append("	'P',																							");
    	query.append("	'"+maBdPointCommonDTO.getWoType()+"',	'"+maBdPointCommonDTO.getPmType()+"',	TO_CHAR(sysdate,'yyyymmdd'),		");
    	query.append("	TO_CHAR(sysdate,'yyyymmdd'),x.dept_id,					x.emp_id, 								");
    	query.append("	'WOPOINT', 					'"+id+"',					x.wkctr_id								");
    	query.append("FROM TAWORKORDER x, TAWONGPOINT z																	");
    	query.append("WHERE 1=1																					 		");
    	query.append("AND x.wkor_id = z.wkor_id																			");
    	
        }
    	else if("RINS".equals(maBdPointCommonDTO.getPmiType()))
    	{
    	    
	    query.append("    (SELECT a.description FROM TAEQUIPMENT a WHERE a.comp_no = x.comp_no AND a.equip_id = x.equip_id) ||' '||     ");
	    query.append("    (SELECT description FROM TAEQASMB WHERE comp_no = x.comp_no AND eqasmb_id =                                   ");
	    query.append("    (SELECT eqasmb_id FROM TAPMPOINT WHERE comp_no='"+loginUser.getCompNo()+"' AND pm_point_id = z.pm_point_id))||' '||                ");
	    query.append("    (SELECT check_point FROM TAPMPOINT WHERE comp_no='"+loginUser.getCompNo()+"' AND pm_point_id = z.pm_point_id) AS description,      ");
	    query.append("    'P',                                                                                                          ");
	    query.append("    '"+maBdPointCommonDTO.getWoType()+"',    '"+maBdPointCommonDTO.getPmType()+"',    TO_CHAR(SYSDATE,'yyyymmdd'),");
	    query.append("    TO_CHAR(SYSDATE,'yyyymmdd'),x.dept_id,                    x.emp_id,                                           ");
	    query.append("    'WOPOINT',                    '"+id+"',                   x.wkctr_id                                          ");
	    query.append("FROM TAPMINSLIST x, TAWONGPOINT z                                                                                 ");
	    query.append("WHERE 1=1                                                                                                         ");
	    query.append("AND x.pminslist_id = z.pminslist_id                                                                               ");
	    
    	}
    	
        else if("DINS".equals(maBdPointCommonDTO.getPmiType()))
        {
            
        query.append("    (SELECT a.description FROM TAEQUIPMENT a WHERE a.comp_no = x.comp_no AND a.equip_id = x.equip_id) ||' '||     ");
        query.append("    (SELECT description FROM TAEQASMB WHERE comp_no = x.comp_no AND eqasmb_id =                                   ");
        query.append("    (SELECT eqasmb_id FROM TAPMPOINT WHERE comp_no='"+loginUser.getCompNo()+"' AND pm_point_id = z.pm_point_id))||' '||                ");
        query.append("    (SELECT check_point FROM TAPMPOINT WHERE comp_no='"+loginUser.getCompNo()+"' AND pm_point_id = z.pm_point_id) AS description,      ");
        query.append("    'P',                                                                                                          ");
        query.append("    '"+maBdPointCommonDTO.getWoType()+"',    '"+maBdPointCommonDTO.getPmType()+"',    TO_CHAR(SYSDATE,'yyyymmdd'),");
        query.append("    TO_CHAR(SYSDATE,'yyyymmdd'),x.dept_id,                    x.emp_id,                                           ");
        query.append("    'WOPOINT',                    '"+id+"',                   x.wkctr_id                                          ");
        query.append("FROM TAPMINSDLIST x, TAWONGPOINT z                                                                                ");
        query.append("WHERE 1=1                                                                                                         ");
        query.append("AND x.pminsdlist_id = z.pminsdlist_id                                                                             ");
         
        }
    	
        else if("PINS".equals(maBdPointCommonDTO.getPmiType()))
        {
            
            query.append("    (SELECT a.description FROM TAEQUIPMENT a WHERE a.comp_no = x.comp_no AND a.equip_id = x.equip_id) ||' '||     ");
            query.append("    (SELECT description FROM TAEQASMB WHERE comp_no = x.comp_no AND eqasmb_id =                                   ");
            query.append("    (SELECT eqasmb_id FROM TAPMPOINT WHERE comp_no='"+loginUser.getCompNo()+"' AND pm_point_id = z.pm_point_id))||' '||                ");
            query.append("    (SELECT check_point FROM TAPMPOINT WHERE comp_no='"+loginUser.getCompNo()+"' AND pm_point_id = z.pm_point_id) AS description,      ");
            query.append("    'P',                                                                                                          ");
            query.append("    '"+maBdPointCommonDTO.getWoType()+"',    '"+maBdPointCommonDTO.getPmType()+"',    TO_CHAR(SYSDATE,'yyyymmdd'),");
            query.append("    TO_CHAR(SYSDATE,'yyyymmdd'),x.dept_id,                    x.emp_id,                                           ");
            query.append("    'WOPOINT',                    '"+id+"',                   x.wkctr_id                                          ");
            query.append("FROM TAPMPTRLRSLTLIST x, TAWONGPOINT z                                                                            ");
            query.append("WHERE 1=1                                                                                                         ");
            query.append("AND x.pmptrlrsltlist_id = z.pmptrlrsltlist_id                                                                     ");
            
        }
    	
    	query.append("AND x.comp_no = z.comp_no																			");
    	query.append("AND z.pm_rep_method_type IS NULL																	");
    	query.getAndQuery("z.wongpoint_id", id);
    	query.getAndQuery("z.comp_no", loginUser.getCompNo());
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	String equipId = "";
    	
    	if("INS".equals(maBdPointCommonDTO.getPmiType()))
        {
    	    query.setClear();
    	    query.append("     SELECT y.equip_id           ");
    	    query.append("     FROM TAWONGPOINT x, TAPMINSLIST y WHERE x.pminslist_id = y.pminslist_id AND x.comp_no = y.comp_no    ");
    	    query.append("     AND wongpoint_id = "+id+"     ");
    	    
    	    equipId = QueryBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
    	    
    	    if("".equals(equipId))
    	    {
    	        equipId = "''";
    	    }
        }
    	else if("RINS".equals(maBdPointCommonDTO.getPmiType()))
    	{
    	    query.setClear();
    	    query.append("     SELECT y.equip_id           ");
    	    query.append("     FROM TAWONGPOINT x, TAPMINSLIST y WHERE x.pminslist_id = y.pminslist_id AND x.comp_no = y.comp_no    ");
    	    query.append("     AND wongpoint_id = "+id+"     ");
    	    
    	    equipId = QueryBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
    	    
    	    if("".equals(equipId))
    	    {
    	        equipId = "''";
    	    }
    	}
    	else if("DINS".equals(maBdPointCommonDTO.getPmiType()))
    	{
    	    query.setClear();
            query.append("     SELECT y.equip_id           ");
            query.append("     FROM TAWONGPOINT x, TAPMINSDLIST y WHERE x.pminsdlist_id = y.pminsdlist_id AND x.comp_no = y.comp_no    ");
            query.append("     AND wongpoint_id = "+id+"     ");
            
            equipId = QueryBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
            
            if("".equals(equipId))
            {
                equipId = "''";
            }
    	}
    	else if("PINS".equals(maBdPointCommonDTO.getPmiType()))
    	{
    	    query.setClear();
    	    query.append("     SELECT y.equip_id           ");
    	    query.append("     FROM TAWONGPOINT x, TAPMPTRLRSLTLIST y WHERE x.pmptrlrsltlist_id = y.pmptrlrsltlist_id AND x.comp_no = y.comp_no    ");
    	    query.append("     AND wongpoint_id = "+id+"     ");
    	    
    	    equipId = QueryBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
    	    
    	    if("".equals(equipId))
    	    {
    	        equipId = "''";
    	    }
    	}
    	
    	if(!"".equals(id)){
        	query = new QueryBuffer();
        	
        	query.append("INSERT INTO TAWOEQUIP(comp_no, woequip_id,wkor_id,equip_id)		");
    		query.append("SELECT comp_no, SQAWOEQUIP_ID.nextval, "+wkorId+", "+equipId+"			");
    		query.append("FROM TAWOEQUIP															");
    		query.append("WHERE 1=1                                                         ");
    		query.append("  AND (SELECT wkor_id FROM TAWORKORDER                            ");
    		query.append("            WHERE wongpoint_id = ?                                ");
    		query.append("            AND comp_no = ?  ) IS NOT NULL                            ");
    		query.append(" and rownum = 1     ");

    		Object[] objects1 = new Object[] {
    				id,
    				loginUser.getCompNo()
        	};
        	rtnValue = this.getJdbcTemplate().update(query.toString(), objects1);
        	
        	equipId = "";
        }
    	
    	query = new QueryBuffer();
    	query.append("UPDATE TAWONGPOINT	SET 					");
    	query.append("pm_rep_method_type = 'WO'						");
    	query.append(",pm_wkor_id = 								");
    	query.append("				(SELECT wkor_id					");
    	query.append("					FROM TAWORKORDER			");
    	query.append("					WHERE 1=1					");
    	query.getAndQuery("comp_no", loginUser.getCompNo());
    	query.getAndQuery("wongpoint_id", id);
    	query.append("				)								");
    	query.append("WHERE pm_rep_method_type IS NULL				");
    	query.getAndQuery("wongpoint_id", id);
    	query.getAndQuery("comp_no", loginUser.getCompNo());
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;

    }
    
}