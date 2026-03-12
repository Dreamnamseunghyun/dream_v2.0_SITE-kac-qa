package dream.work.pm.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.comm.revision.dto.CommRevCommonDTO;
import dream.work.pm.list.dao.MaPmMstrListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * 설비종류 - 목록 dao
 * @author  jung7126
 * @version $Id: MaPmMstrListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="maPmMstrListDAOTarget"
 * @spring.txbn id="maPmMstrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmMstrListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPmMstrListDAO
{
    /**
     * grid find
     * @author  jung7126
     * @version $Id: MaPmMstrListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @return List
     */
    public List findList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPmMstrCommonDTO.getCompNo();

        query.append("SELECT                                                                                        ");
        query.append("        '' seqNo                                                                              ");
        query.append("        ,'' isDelCheck                                                                        ");
        query.append("        ,x.pm_no pmNo                                                                         ");
        query.append("        ,x.description                                                                        ");
        query.append("          ,(SELECT MAX(b.description)                                                     ");
        query.append("            FROM TAPMEQUIP a, TAEQUIPMENT b                                                               ");
        query.append("            WHERE a.comp_no = b.comp_no                                                                   ");
        query.append("                AND a.equip_id = b.equip_id                                                               ");
        query.append("                AND a.pm_id = x.pm_id                                                                 ");
        query.append("                AND a.comp_no = x.comp_no  )                                     AS equipDesc             ");
        query.append("          ,(SELECT dd.full_desc                                                       ");
        query.append("            FROM TAEQLOC dd                                                   ");
        query.append("            WHERE 1=1     ");
        query.append("            AND   dd.comp_no = x.comp_no                                                                  ");
        query.append("            AND   dd.eqloc_id = x.eqloc_id)                                       AS eqlocDesc            ");
//        query.append("		  ,(SELECT TO_CHAR(WM_CONCAT(DECODE(b.eqctg_type,'MD','('||b.old_eq_no||')'||b.description,b.description)))												");
//        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
//        query.append("			WHERE a.comp_no = b.comp_no															");
//        query.append("				AND a.equip_id = b.equip_id														");
//        query.append("				AND a.pm_id = x.pm_id															");
//        query.append("				AND a.comp_no = x.comp_no														");
//        query.append("			GROUP By a.comp_no, a.pm_id	)                                     AS equipDesc		");
//        query.append("		  ,(SELECT TO_CHAR(WM_CONCAT(c.full_desc))												");
//        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b, TAEQLOC c											");
//        query.append("			WHERE a.comp_no = b.comp_no															");
//        query.append("				AND a.equip_id = b.equip_id														");
//        query.append("				AND b.comp_no = c.comp_no														");
//        query.append("				AND b.eqloc_id = c.eqloc_id														");
//        query.append("				AND a.pm_id = x.pm_id															");
//        query.append("				AND a.comp_no = x.comp_no														");
//        query.append("			GROUP By a.comp_no, a.pm_id	) 									  AS eqlocDesc		");
        query.append("            ,(SELECT      ");
        query.append("                    bb.description        ");
        query.append("              FROM  TACDSYSD bb       ");
        query.append("              WHERE 1=1       ");
        query.append("              AND   bb.list_type = 'AIRPORT_CODE'     ");
        query.append("              AND   bb.is_use = 'Y'       ");
        query.append("              AND   bb.cdsysd_no = (SELECT        ");
        query.append("                                          cc.airport_code     ");
        query.append("                                    FROM  TAEQLOC cc      ");
        query.append("                                    WHERE 1=1     ");
        query.append("                                    AND   cc.comp_no = x.comp_no      ");
        query.append("                                    AND   cc.eqloc_id = x.eqloc_id        ");
        query.append("                                   )      ");
        query.append("           ) AS airportDesc       ");

//        query.append("		  ,(SELECT description																	");
//        query.append("			FROM   TACDSYSD																		");
//        query.append("			WHERE  list_type = 'AIRPORT_CODE'													");
//        query.append("			AND    cdsysd_no = (																");
//        query.append("		  						SELECT c.airport_code											");
//        query.append("								  FROM TAPMEQUIP a, TAEQUIPMENT b, TAEQLOC c					");
//        query.append("								 WHERE a.comp_no = b.comp_no									");
//        query.append("								   AND b.comp_no = c.comp_no									");
//        query.append("								   AND a.equip_id = b.equip_id									");
//        query.append("								   AND b.eqloc_id = c.eqloc_id									");
//        query.append("								   AND a.pm_id = x.pm_id										");
//        query.append("								   AND a.comp_no = x.comp_no 									");
//        query.append("								) ) 									  	AS airportDesc		");
        query.append("        ,(SELECT      ");
        query.append("                aa.description        ");
        query.append("          FROM  TADEPT aa     ");
        query.append("          WHERE 1=1       ");
        query.append("          AND   aa.comp_no = '"+compNo+"'        ");
        query.append("          AND   aa.dept_id = x.dept_id        ");
        query.append("        )          AS deptDesc        ");
//        query.append("        ,SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+compNo+"')                  deptDesc          ");
        query.append("		  ,(SELECT description																	");
        query.append("		  FROM TAWKCTR																			");
        query.append("		  WHERE comp_no = x.comp_no																");
        query.append("		  AND wkctr_id = x.wkctr_id)                                          wkCtrDesc			");
        query.append("        ,(SELECT a.emp_name                                            						");
        query.append("         FROM   TAEMP a                                               						");
        query.append("        WHERE  a.emp_id = x.emp_id)                                         empName           ");
//        query.append("        ,SFACODE_TO_DESC(x.pm_type, x.wo_type||'_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"')                   pmTypeDesc      ");
//        query.append("        ,SFACODE_TO_DESC(x.work_kind, 'WORK_KIND', 'SYS', '"+compNo+"','"+user.getLangId()+"')                        workKindDesc    ");
//        query.append("        ,SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"')                scheduleType    ");
//        query.append("        ,TO_CHAR(cycle) || SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"')  cycleDesc       ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = x.wo_type||'_TYPE'                                    ");
        query.append("                    AND   bb.key_no = x.pm_type                                               ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.pm_type                                                       ");
        query.append("         AND   aa.list_type = x.wo_type||'_TYPE'                                              ");
        query.append("       )                                                                 AS pmTypeDesc        ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'WORK_KIND'                                           ");
        query.append("                    AND   bb.key_no = x.work_kind                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.work_kind                                                     ");
        query.append("         AND   aa.list_type = 'WORK_KIND'                                                     ");
        query.append("       )                                                                 AS workKindDesc      ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                       ");
        query.append("                    AND   bb.key_no = x.schedule_type                                         ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.schedule_type                                                 ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                 ");
        query.append("       )                                                                 AS scheduleType      ");
        query.append("       ,TO_CHAR(x.cycle) || (SELECT                                                           ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'PERIOD_TYPE'                                         ");
        query.append("                    AND   bb.key_no = x.period_type                                           ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.period_type                                                   ");
        query.append("         AND   aa.list_type = 'PERIOD_TYPE'                                                   ");
        query.append("       )                                                                 AS cycleDesc         ");
//	    query.append("       ,(SELECT                                                                               ");
//	    query.append("               NVL((SELECT                                                                    ");
//	    query.append("                          bb.key_name                                                         ");
//	    query.append("                    FROM TALANG bb                                                            ");
//	    query.append("                    WHERE 1=1                                                                 ");
//	    query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
//	    query.append("                    AND   bb.key_type = 'CODESET'			                                    ");
//	    query.append("                    AND   bb.key_no = 'CYCLE_TYPE.'||x.cycle 	                                ");
//	    query.append("                   ), aa.description)                                                         ");
//	    query.append("         FROM  TACDSYSD aa                                                                    ");
//	    query.append("         WHERE 1=1                                                                            ");
//	    query.append("         AND   aa.is_use = 'Y'                                                                ");
//	    query.append("         AND   aa.cdsysd_no = x.cycle                                              		    ");
//	    query.append("         AND   aa.list_type = 'CYCLE_TYPE'                                            		");
//	    query.append("       )                                                                 	AS cycleDesc     	");
        query.append("        ,x.USAGE                                                                              ");
        query.append("		  ,(SELECT max(last_sch_date)															");
        query.append("		      FROM TAPMEQUIP																	");
        query.append("		     WHERE comp_no = x.comp_no															");
        query.append("		       AND pm_id = x.pm_id)						                     lastSchDate		");
        query.append("        ,x.is_active isActive                                                                 ");
        query.append("        ,x.pm_id pmId                                                                         ");
        query.append("        ,x.pm_type pmType                                                                     ");
        query.append("        ,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type||'_TYPE')                    param           ");
//        query.append("        ,SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')                         revisionStatus  ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'REVISION_STATUS'                                      ");
        query.append("                    AND   bb.key_no = x.revision_status                                        ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.revision_status                                                   ");
        query.append("         AND   aa.list_type = 'REVISION_STATUS'                                                ");
        query.append("       )                                                                 AS revisionStatus     ");
        query.append("        ,x.revisionhist_id                                               AS revisionHistId     ");
        query.append("        ,x.is_last_version                                                 isLastVersion       ");
        query.append("FROM    TAPMLST x                                                                              ");

        query.append(this.getWhere(maPmMstrCommonDTO,user));
        
        query.getOrderByQuery("x.pm_id DESC", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPmMstrCommonDTO.getIsLoadMaxCount(), maPmMstrCommonDTO.getFirstRow()));
    }
    public List findWorkList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPmMstrCommonDTO.getCompNo();

        query.append("SELECT                                                                                        ");
        query.append("        '' seqNo,                                                                             ");
        query.append("        '' isDelCheck,                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.description,                                                                        ");
        query.append("          (SELECT MAX(b.description)                                                     ");
        query.append("            FROM TAPMEQUIP a, TAEQUIPMENT b                                                               ");
        query.append("            WHERE a.comp_no = b.comp_no                                                                   ");
        query.append("                AND a.equip_id = b.equip_id                                                               ");
        query.append("                AND a.pm_id = x.pm_id                                                                 ");
        query.append("                AND a.comp_no = x.comp_no  )                                     AS equipDesc,             ");
//        query.append("		(SELECT TO_CHAR(WM_CONCAT(DECODE(b.eqctg_type,'MD','('||b.old_eq_no||')'||b.description,b.description)))												");
//        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
//        query.append("			WHERE a.comp_no = b.comp_no															");
//        query.append("				AND a.equip_id = b.equip_id														");
//        query.append("				AND a.pm_id = x.pm_id															");
//        query.append("				AND a.comp_no = x.comp_no														");
//        query.append("			GROUP By a.comp_no, a.pm_id	) AS equipDesc,											");
        query.append("        (SELECT      ");
        query.append("                aa.description        ");
        query.append("          FROM  TADEPT aa     ");
        query.append("          WHERE 1=1       ");
        query.append("          AND   aa.comp_no = '"+compNo+"'        ");
        query.append("          AND   aa.dept_id = x.dept_id        ");
        query.append("        )          AS deptDesc,       ");
//        query.append("        SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+compNo+"') deptDesc,                           ");
        query.append("		 (SELECT description																	");
        query.append("		  FROM TAWKCTR																			");
        query.append("		  WHERE comp_no = x.comp_no																");
        query.append("		  AND wkctr_id = x.wkctr_id) wkCtrDesc,													");
        query.append("        (SELECT a.emp_name                                            						");
        query.append("         FROM   TAEMP a                                               						");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         						");
//        query.append("        SFACODE_TO_DESC(x.pm_type, x.wo_type||'_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmTypeDesc,         ");
//        query.append("        SFACODE_TO_DESC(x.work_kind, 'WORK_KIND', 'SYS', '"+compNo+"','"+user.getLangId()+"')      workKindDesc,       ");
//        query.append("        SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') scheduleType,    ");
//        query.append("        TO_CHAR(cycle) || SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') cycleDesc,");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = x.wo_type||'_TYPE'                                    ");
        query.append("                    AND   bb.key_no = x.pm_type                                               ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.pm_type                                                       ");
        query.append("         AND   aa.list_type = x.wo_type||'_TYPE'                                              ");
        query.append("       )                                                                 AS pmTypeDesc,        ");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'WORK_KIND'                                           ");
        query.append("                    AND   bb.key_no = x.work_kind                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.work_kind                                                        ");
        query.append("         AND   aa.list_type = 'WORK_KIND'                                                     ");
        query.append("       )                                                                 AS workKindDesc,          ");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                      ");
        query.append("                    AND   bb.key_no = x.schedule_type                                        ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.schedule_type                                                   ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                ");
        query.append("       )                                                                 AS scheduleType,     ");
//        query.append("       TO_CHAR(x.cycle) || (SELECT                                                                               ");
//        query.append("               NVL((SELECT                                                                    ");
//        query.append("                          bb.key_name                                                         ");
//        query.append("                    FROM TALANG bb                                                            ");
//        query.append("                    WHERE 1=1                                                                 ");
//        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
//        query.append("                    AND   bb.key_type = 'PERIOD_TYPE'                                      ");
//        query.append("                    AND   bb.key_no = x.period_type                                        ");
//        query.append("                   ), aa.description)                                                         ");
//        query.append("         FROM  TACDSYSD aa                                                                    ");
//        query.append("         WHERE 1=1                                                                            ");
//        query.append("         AND   aa.is_use = 'Y'                                                                ");
//        query.append("         AND   aa.cdsysd_no = x.period_type                                                   ");
//        query.append("         AND   aa.list_type = 'PERIOD_TYPE'                                                ");
//        query.append("       )                                                                 AS cycleDesc,     ");
        query.append("        (SELECT                                                                    			");
        query.append("               bb.key_name                                                         			");
        query.append("         FROM TALANG bb                                                            			");
        query.append("         WHERE 1=1                                                                 			");
        query.append("         AND   bb.lang='"+user.getLangId()+"'                                      			");
        query.append("         AND   bb.key_type = 'CYCLE_TYPE'     	                                 			");
        query.append("         AND   bb.key_no = x.cycle 			                                     			");
        query.append("         )		                                                        AS cycleDesc,     	");
        query.append("        x.USAGE,                                                                              ");
        query.append("		   (SELECT max(last_sch_date)															");
        query.append("		      FROM TAPMEQUIP																	");
        query.append("		     WHERE comp_no = x.comp_no															");
        query.append("		       AND pm_id = x.pm_id)						lastSchDate,							");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type||'_TYPE') param,             ");
//        query.append("        SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus,    ");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'REVISION_STATUS'                                      ");
        query.append("                    AND   bb.key_no = x.revision_status                                        ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.revision_status                                                   ");
        query.append("         AND   aa.list_type = 'REVISION_STATUS'                                                ");
        query.append("       )                                                                 AS revisionStatus,     ");
        query.append("        x.is_last_version                                  isLastVersion        				 ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append(this.getWhere(maPmMstrCommonDTO,user));
        
        query.getOrderByQuery("x.pm_id DESC", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPmMstrCommonDTO.getIsLoadMaxCount(), maPmMstrCommonDTO.getFirstRow()));
    }
    public List findInsList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPmMstrCommonDTO.getCompNo();

        query.append("SELECT                                                                                        ");
        query.append("        '' seqNo,                                                                             ");
        query.append("        '' isDelCheck,                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.description,                                                                        ");
        query.append("         (SELECT MAX(b.description)                                                     ");
        query.append("            FROM TAPMEQUIP a, TAEQUIPMENT b                                                               ");
        query.append("            WHERE a.comp_no = b.comp_no                                                                   ");
        query.append("                AND a.equip_id = b.equip_id                                                               ");
        query.append("                AND a.pm_id = x.pm_id                                                                 ");
        query.append("                AND a.comp_no = x.comp_no  )                                     AS equipDesc,             ");
        query.append("          (SELECT dd.full_desc                                                       ");
        query.append("            FROM TAEQLOC dd                                                   ");
        query.append("            WHERE 1=1     ");
        query.append("            AND   dd.comp_no = x.comp_no                                                                  ");
        query.append("            AND   dd.eqloc_id = x.eqloc_id)                                       AS eqlocDesc,            ");
//        query.append("		(SELECT TO_CHAR(WM_CONCAT(DECODE(b.eqctg_type,'MD','('||b.old_eq_no||')'||b.description,b.description)))												");
//        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
//        query.append("			WHERE a.comp_no = b.comp_no															");
//        query.append("				AND a.equip_id = b.equip_id														");
//        query.append("				AND a.pm_id = x.pm_id															");
//        query.append("				AND a.comp_no = x.comp_no														");
//        query.append("			GROUP By a.comp_no, a.pm_id	) AS equipDesc,											");
//        query.append("		(SELECT TO_CHAR(WM_CONCAT(c.full_desc))													");
//        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b, TAEQLOC c											");
//        query.append("			WHERE a.comp_no = b.comp_no															");
//        query.append("				AND a.equip_id = b.equip_id														");
//        query.append("				AND b.comp_no = c.comp_no														");
//        query.append("				AND b.eqloc_id = c.eqloc_id														");
//        query.append("				AND a.pm_id = x.pm_id															");
//        query.append("				AND a.comp_no = x.comp_no														");
//        query.append("			GROUP By a.comp_no, a.pm_id	) AS eqlocDesc,											");
        query.append("        (SELECT      ");
        query.append("                aa.description        ");
        query.append("          FROM  TADEPT aa     ");
        query.append("          WHERE 1=1       ");
        query.append("          AND   aa.comp_no = '"+compNo+"'        ");
        query.append("          AND   aa.dept_id = x.dept_id        ");
        query.append("        )          AS deptDesc,       ");
//        query.append("        SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+compNo+"') deptDesc,                           ");
        query.append("		 (SELECT description																	");
        query.append("		  FROM TAWKCTR																			");
        query.append("		  WHERE comp_no = x.comp_no																");
        query.append("		  AND wkctr_id = x.wkctr_id) wkCtrDesc,													");
        query.append("        (SELECT a.emp_name                                            						");
        query.append("         FROM   TAEMP a                                               						");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         						");
//        query.append("        SFACODE_TO_DESC(x.pm_type, x.wo_type||'_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmTypeDesc,         ");
//        query.append("        SFACODE_TO_DESC(x.work_kind, 'WORK_KIND', 'SYS', '"+compNo+"','"+user.getLangId()+"')      workKindDesc,       ");
//        query.append("        SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') scheduleType,    ");
//        query.append("        TO_CHAR(cycle) || SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') cycleDesc,");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = x.wo_type||'_TYPE'                                    ");
        query.append("                    AND   bb.key_no = x.pm_type                                               ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.pm_type                                                       ");
        query.append("         AND   aa.list_type = x.wo_type||'_TYPE'                                              ");
        query.append("       )                                                                 AS pmTypeDesc,        ");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'WORK_KIND'                                           ");
        query.append("                    AND   bb.key_no = x.work_kind                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.work_kind                                                        ");
        query.append("         AND   aa.list_type = 'WORK_KIND'                                                     ");
        query.append("       )                                                                 AS workKindDesc,          ");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                      ");
        query.append("                    AND   bb.key_no = x.schedule_type                                        ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.schedule_type                                                   ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                ");
        query.append("       )                                                                 AS scheduleType,     ");
//        query.append("       TO_CHAR(x.cycle) || (SELECT                                                                               ");
//        query.append("               NVL((SELECT                                                                    ");
//        query.append("                          bb.key_name                                                         ");
//        query.append("                    FROM TALANG bb                                                            ");
//        query.append("                    WHERE 1=1                                                                 ");
//        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
//        query.append("                    AND   bb.key_type = 'PERIOD_TYPE'                                      ");
//        query.append("                    AND   bb.key_no = x.period_type                                        ");
//        query.append("                   ), aa.description)                                                         ");
//        query.append("         FROM  TACDSYSD aa                                                                    ");
//        query.append("         WHERE 1=1                                                                            ");
//        query.append("         AND   aa.is_use = 'Y'                                                                ");
//        query.append("         AND   aa.cdsysd_no = x.period_type                                                   ");
//        query.append("         AND   aa.list_type = 'PERIOD_TYPE'                                                ");
//        query.append("       )                                                                 AS cycleDesc,     ");
        query.append("        (SELECT                                                                    			");
        query.append("               bb.key_name                                                         			");
        query.append("         FROM TALANG bb                                                            			");
        query.append("         WHERE 1=1                                                                 			");
        query.append("         AND   bb.lang='"+user.getLangId()+"'                                      			");
        query.append("         AND   bb.key_type = 'CYCLE_TYPE'     	                                 			");
        query.append("         AND   bb.key_no = x.cycle 			                                     			");
        query.append("         )		                                                        AS cycleDesc,     	");
        query.append("        x.USAGE,                                                                              ");
        query.append("		   (SELECT max(last_sch_date)															");
        query.append("		      FROM TAPMEQUIP																	");
        query.append("		     WHERE comp_no = x.comp_no															");
        query.append("		       AND pm_id = x.pm_id)						lastSchDate,							");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type||'_TYPE') param,             ");
//        query.append("        SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus,    ");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'REVISION_STATUS'                                      ");
        query.append("                    AND   bb.key_no = x.revision_status                                        ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.revision_status                                                   ");
        query.append("         AND   aa.list_type = 'REVISION_STATUS'                                                ");
        query.append("       )                                                                 AS revisionStatus,     ");
        query.append("        x.is_last_version                                  isLastVersion        				 ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append(this.getWhere(maPmMstrCommonDTO,user));
        
        query.getOrderByQuery("x.pm_id DESC", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPmMstrCommonDTO.getIsLoadMaxCount(), maPmMstrCommonDTO.getFirstRow()));
    }
    public List findTrList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPmMstrCommonDTO.getCompNo();

        query.append("SELECT                                                                                        ");
        query.append("        '' seqNo,                                                                             ");
        query.append("        '' isDelCheck,                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.description,                                                                        ");
        query.append("         (SELECT MAX(b.description)                                                     ");
        query.append("            FROM TAPMEQUIP a, TAEQUIPMENT b                                                               ");
        query.append("            WHERE a.comp_no = b.comp_no                                                                   ");
        query.append("                AND a.equip_id = b.equip_id                                                               ");
        query.append("                AND a.pm_id = x.pm_id                                                                 ");
        query.append("                AND a.comp_no = x.comp_no  )                                     AS equipDesc,             ");
//        query.append("		(SELECT TO_CHAR(WM_CONCAT(DECODE(b.eqctg_type,'MD','('||b.old_eq_no||')'||b.description,b.description)))												");
//        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
//        query.append("			WHERE a.comp_no = b.comp_no															");
//        query.append("				AND a.equip_id = b.equip_id														");
//        query.append("				AND a.pm_id = x.pm_id															");
//        query.append("				AND a.comp_no = x.comp_no														");
//        query.append("			GROUP By a.comp_no, a.pm_id	) AS equipDesc,											");
        query.append("        (SELECT      ");
        query.append("                aa.description        ");
        query.append("          FROM  TADEPT aa     ");
        query.append("          WHERE 1=1       ");
        query.append("          AND   aa.comp_no = '"+compNo+"'        ");
        query.append("          AND   aa.dept_id = x.dept_id        ");
        query.append("        )          AS deptDesc,       ");
//        query.append("        SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+compNo+"') deptDesc,                           ");
        query.append("		 (SELECT description																	");
        query.append("		  FROM TAWKCTR																			");
        query.append("		  WHERE comp_no = x.comp_no																");
        query.append("		  AND wkctr_id = x.wkctr_id) wkCtrDesc,													");
        query.append("        (SELECT a.emp_name                                            						");
        query.append("         FROM   TAEMP a                                               						");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         						");
//        query.append("        SFACODE_TO_DESC(x.pm_type, x.wo_type||'_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmTypeDesc,         ");
//        query.append("        SFACODE_TO_DESC(x.work_kind, 'WORK_KIND', 'SYS', '"+compNo+"','"+user.getLangId()+"')      workKindDesc,       ");
//        query.append("        SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') scheduleType,    ");
//        query.append("        TO_CHAR(cycle) || SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') cycleDesc,");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = x.wo_type||'_TYPE'                                    ");
        query.append("                    AND   bb.key_no = x.pm_type                                               ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.pm_type                                                       ");
        query.append("         AND   aa.list_type = x.wo_type||'_TYPE'                                              ");
        query.append("       )                                                                 AS pmTypeDesc,        ");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'WORK_KIND'                                           ");
        query.append("                    AND   bb.key_no = x.work_kind                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.work_kind                                                        ");
        query.append("         AND   aa.list_type = 'WORK_KIND'                                                     ");
        query.append("       )                                                                 AS workKindDesc,          ");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                      ");
        query.append("                    AND   bb.key_no = x.schedule_type                                        ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.schedule_type                                                   ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                ");
        query.append("       )                                                                 AS scheduleType,     ");
//        query.append("       TO_CHAR(x.cycle) || (SELECT                                                                               ");
//        query.append("               NVL((SELECT                                                                    ");
//        query.append("                          bb.key_name                                                         ");
//        query.append("                    FROM TALANG bb                                                            ");
//        query.append("                    WHERE 1=1                                                                 ");
//        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
//        query.append("                    AND   bb.key_type = 'PERIOD_TYPE'                                      ");
//        query.append("                    AND   bb.key_no = x.period_type                                        ");
//        query.append("                   ), aa.description)                                                         ");
//        query.append("         FROM  TACDSYSD aa                                                                    ");
//        query.append("         WHERE 1=1                                                                            ");
//        query.append("         AND   aa.is_use = 'Y'                                                                ");
//        query.append("         AND   aa.cdsysd_no = x.period_type                                                   ");
//        query.append("         AND   aa.list_type = 'PERIOD_TYPE'                                                ");
//        query.append("       )                                                                 AS cycleDesc,     ");
        query.append("        (SELECT                                                                    			");
        query.append("               bb.key_name                                                         			");
        query.append("         FROM TALANG bb                                                            			");
        query.append("         WHERE 1=1                                                                 			");
        query.append("         AND   bb.lang='"+user.getLangId()+"'                                      			");
        query.append("         AND   bb.key_type = 'CYCLE_TYPE'     	                                 			");
        query.append("         AND   bb.key_no = x.cycle 			                                     			");
        query.append("         )		                                                        AS cycleDesc,     	");
        query.append("        x.USAGE,                                                                              ");
        query.append("		   (SELECT max(last_sch_date)															");
        query.append("		      FROM TAPMEQUIP																	");
        query.append("		     WHERE comp_no = x.comp_no															");
        query.append("		       AND pm_id = x.pm_id)						lastSchDate,							");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type||'_TYPE') param,             ");
//        query.append("        SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus,    ");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'REVISION_STATUS'                                      ");
        query.append("                    AND   bb.key_no = x.revision_status                                        ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.revision_status                                                   ");
        query.append("         AND   aa.list_type = 'REVISION_STATUS'                                                ");
        query.append("       )                                                                 AS revisionStatus,     ");
        query.append("        x.is_last_version                                  isLastVersion        				 ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append(this.getWhere(maPmMstrCommonDTO,user));

        query.getOrderByQuery("x.pm_id DESC", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPmMstrCommonDTO.getIsLoadMaxCount(), maPmMstrCommonDTO.getFirstRow()));
    }
    public List findCalList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPmMstrCommonDTO.getCompNo();

        query.append("SELECT                                                                                        ");
        query.append("        '' seqNo,                                                                             ");
        query.append("        '' isDelCheck,                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.description,                                                                        ");
        query.append("         (SELECT MAX(b.description)                                                     ");
        query.append("            FROM TAPMEQUIP a, TAEQUIPMENT b                                                               ");
        query.append("            WHERE a.comp_no = b.comp_no                                                                   ");
        query.append("                AND a.equip_id = b.equip_id                                                               ");
        query.append("                AND a.pm_id = x.pm_id                                                                 ");
        query.append("                AND a.comp_no = x.comp_no  )                                     AS equipDesc,             ");
//        query.append("		(SELECT TO_CHAR(WM_CONCAT(DECODE(b.eqctg_type,'MD','('||b.old_eq_no||')'||b.description,b.description)))												");
//        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
//        query.append("			WHERE a.comp_no = b.comp_no															");
//        query.append("				AND a.equip_id = b.equip_id														");
//        query.append("				AND a.pm_id = x.pm_id															");
//        query.append("				AND a.comp_no = x.comp_no														");
//        query.append("			GROUP By a.comp_no, a.pm_id	) AS equipDesc,											");
        query.append("        (SELECT      ");
        query.append("                aa.description        ");
        query.append("          FROM  TADEPT aa     ");
        query.append("          WHERE 1=1       ");
        query.append("          AND   aa.comp_no = '"+compNo+"'        ");
        query.append("          AND   aa.dept_id = x.dept_id        ");
        query.append("        )          AS deptDesc,       ");
//        query.append("        SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+compNo+"') deptDesc,                           ");
        query.append("		 (SELECT description																	");
        query.append("		  FROM TAWKCTR																			");
        query.append("		  WHERE comp_no = x.comp_no																");
        query.append("		  AND wkctr_id = x.wkctr_id) wkCtrDesc,													");
        query.append("        (SELECT a.emp_name                                            						");
        query.append("         FROM   TAEMP a                                               						");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         						");
//        query.append("        SFACODE_TO_DESC(x.pm_type, x.wo_type||'_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmTypeDesc,         ");
//        query.append("        SFACODE_TO_DESC(x.work_kind, 'WORK_KIND', 'SYS', '"+compNo+"','"+user.getLangId()+"')      workKindDesc,       ");
//        query.append("        SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') scheduleType,    ");
//        query.append("        TO_CHAR(cycle) || SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') cycleDesc,");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = x.wo_type||'_TYPE'                                    ");
        query.append("                    AND   bb.key_no = x.pm_type                                               ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.pm_type                                                       ");
        query.append("         AND   aa.list_type = x.wo_type||'_TYPE'                                              ");
        query.append("       )                                                                 AS pmTypeDesc,        ");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'WORK_KIND'                                           ");
        query.append("                    AND   bb.key_no = x.work_kind                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.work_kind                                                        ");
        query.append("         AND   aa.list_type = 'WORK_KIND'                                                     ");
        query.append("       )                                                                 AS workKindDesc,          ");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                      ");
        query.append("                    AND   bb.key_no = x.schedule_type                                        ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.schedule_type                                                   ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                ");
        query.append("       )                                                                 AS scheduleType,     ");
//        query.append("       TO_CHAR(x.cycle) || (SELECT                                                                               ");
//        query.append("               NVL((SELECT                                                                    ");
//        query.append("                          bb.key_name                                                         ");
//        query.append("                    FROM TALANG bb                                                            ");
//        query.append("                    WHERE 1=1                                                                 ");
//        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
//        query.append("                    AND   bb.key_type = 'PERIOD_TYPE'                                      ");
//        query.append("                    AND   bb.key_no = x.period_type                                        ");
//        query.append("                   ), aa.description)                                                         ");
//        query.append("         FROM  TACDSYSD aa                                                                    ");
//        query.append("         WHERE 1=1                                                                            ");
//        query.append("         AND   aa.is_use = 'Y'                                                                ");
//        query.append("         AND   aa.cdsysd_no = x.period_type                                                   ");
//        query.append("         AND   aa.list_type = 'PERIOD_TYPE'                                                ");
//        query.append("       )                                                                 AS cycleDesc,     ");
        query.append("        (SELECT                                                                    			");
        query.append("               bb.key_name                                                        			");
        query.append("         FROM TALANG bb                                                            			");
        query.append("         WHERE 1=1                                                                 			");
        query.append("         AND   bb.lang='"+user.getLangId()+"'                                      			");
        query.append("         AND   bb.key_type = 'CYCLE_TYPE'     	                                 			");
        query.append("         AND   bb.key_no = x.cycle 			                                     			");
        query.append("         )                                                         		AS cycleDesc,     	");
        query.append("        x.USAGE,                                                                              ");
        query.append("		   (SELECT max(last_sch_date)															");
        query.append("		      FROM TAPMEQUIP																	");
        query.append("		     WHERE comp_no = x.comp_no															");
        query.append("		       AND pm_id = x.pm_id)						lastSchDate,							");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type||'_TYPE') param,             ");
//        query.append("        SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus,    ");
        query.append("       (SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'REVISION_STATUS'                                      ");
        query.append("                    AND   bb.key_no = x.revision_status                                        ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.revision_status                                                   ");
        query.append("         AND   aa.list_type = 'REVISION_STATUS'                                                ");
        query.append("       )                                                                 AS revisionStatus,     ");
        query.append("        x.is_last_version                                  isLastVersion        				 ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append(this.getWhere(maPmMstrCommonDTO,user));
        query.getOrderByQuery("x.pm_id DESC", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPmMstrCommonDTO.getIsLoadMaxCount(), maPmMstrCommonDTO.getFirstRow()));
    }
    
    
    public String  findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPmMstrCommonDTO.getCompNo();
        
        query.append("SELECT                                        ");
        query.append("      count(1)                                ");
        query.append("FROM    TAPMLST x                             ");
        query.append(this.getWhere(maPmMstrCommonDTO,user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaPmMstrListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAPMLST					");
    	query.append("WHERE  pm_id	 = '"+id+"'				");
    	query.append("  AND  comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deletePmPart(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAPMPART					");
    	query.append("WHERE  pm_id	 = '"+id+"'				");
    	query.append("  AND  comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deletePmPoint(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAPMPOINT					");
    	query.append("WHERE  pm_id 		    = '"+id+"'		");
    	query.append("  AND  comp_no		= '"+compNo+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteStEqPoint(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TASTEQPOINT				");
    	query.append("WHERE  pm_id 		    = '"+id+"'		");
    	query.append("  AND  comp_no		= '"+compNo+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deletePmEquip(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAPMEQUIP					");
    	query.append("WHERE  pm_id 		    = '"+id+"'		");
    	query.append("  AND  comp_no		= '"+compNo+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deletePmEventSched(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAPMEVENTSCHED			");
    	query.append("WHERE  pm_id 		    = '"+id+"'		");
    	query.append("  AND  comp_no		= '"+compNo+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    /**
     * Filter 조건
     * @author  jung7126
     * @version $Id: MaPmMstrListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();

        query.append("WHERE   1=1 ");
        query.getAndQuery("x.COMP_NO", compNo);

        if (!"".equals(maPmMstrCommonDTO.getPmId()))
        {
            query.getAndQuery("x.pm_id", maPmMstrCommonDTO.getPmId());
            return query.toString();
        }
        
        if(!"".equals(maPmMstrCommonDTO.getPmType()))
        {
        	if("DINS".equals(maPmMstrCommonDTO.getPmType()))
        	{
        		query.append("AND x.pm_type = 'DINS'				");
        	} 
        	else 
        	{
        		query.append("AND x.pm_type <> 'DINS'				");
        	}
        }
        else
        {
        	query.append("AND x.pm_type <> 'DINS'				");
        }
        
        query.getLikeQuery("x.pm_no", maPmMstrCommonDTO.getPmNo());
        query.getAndQuery("x.cycle", maPmMstrCommonDTO.getCycle());
        query.getAndQuery("x.period_type", maPmMstrCommonDTO.getPeriodType());
        query.getLikeQuery("x.description", maPmMstrCommonDTO.getPmDesc());
        query.getDeptLevelQuery("x.dept_id", maPmMstrCommonDTO.getDeptId(), maPmMstrCommonDTO.getDeptDesc(), compNo);
        
        //작업종류
    	query.getSysCdQuery("x.wo_type", maPmMstrCommonDTO.getWoType(), maPmMstrCommonDTO.getWoTypeDesc(), "WO_TYPE", compNo,user.getLangId());
    	
    	if(!"".equals(maPmMstrCommonDTO.getWoType())&&!"".equals(maPmMstrCommonDTO.getPmType()))
    	{	
	    	//작업형태
	    	query.getSysCdQuery("x.pm_type", maPmMstrCommonDTO.getPmType(), maPmMstrCommonDTO.getPmTypeDesc(), "x.wo_type||'_TYPE'", compNo,user.getLangId());
    	}
    	
    	//작업분류
    	query.getSysCdQuery("x.work_kind", maPmMstrCommonDTO.getWorkKind(), maPmMstrCommonDTO.getWorkKindDesc(), "WORK_KIND", compNo,user.getLangId());
        
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM TAEMP a WHERE a.emp_id = x.emp_id)", maPmMstrCommonDTO.getEmpId(), maPmMstrCommonDTO.getEmpName());
        
        query.getDateToDateQuery("x.start_time", "x.end_time", maPmMstrCommonDTO.getStartTime(), maPmMstrCommonDTO.getEndTime());
        
        if(!"".equals(maPmMstrCommonDTO.getPlfType())||!"".equals(maPmMstrCommonDTO.getPlfTypeDesc())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.plf_type", maPmMstrCommonDTO.getPlfType(), maPmMstrCommonDTO.getPlfTypeDesc(), "PLF_TYPE", compNo,user.getLangId());
            query.append("									)					");
        }
        if(!"".equals(maPmMstrCommonDTO.getEqCtgTypeId())||!"".equals(maPmMstrCommonDTO.getEqCtgTypeDesc())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.eqctg_type", maPmMstrCommonDTO.getEqCtgTypeId(), maPmMstrCommonDTO.getEqCtgTypeDesc(), "EQCTG_TYPE", compNo,user.getLangId());
            query.append("									)					");
        }
        if(!"".equals(maPmMstrCommonDTO.getEquipId())||!"".equals(maPmMstrCommonDTO.getEquipDesc())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.equip_id", "b.description", maPmMstrCommonDTO.getEquipId(), maPmMstrCommonDTO.getEquipDesc());
            query.append("									)					");
        }
        if(!"".equals(maPmMstrCommonDTO.getMainMngId())||!"".equals(maPmMstrCommonDTO.getMainMngName())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')", 
                    maPmMstrCommonDTO.getMainMngId(), maPmMstrCommonDTO.getMainMngName());
            query.append("									)					");
        }
        if(!"".equals(maPmMstrCommonDTO.getSubMngId())||!"".equals(maPmMstrCommonDTO.getSubMngName())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')", 
                    maPmMstrCommonDTO.getSubMngId(), maPmMstrCommonDTO.getSubMngName());
            query.append("									)					");
        }
        //위치
        if(!"".equals(maPmMstrCommonDTO.getEqLocId()) && maPmMstrCommonDTO.getEqLocId() != null)
        {
            query.append("AND x.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH aa.eqloc_id = '" + maPmMstrCommonDTO.getEqLocId() + "'  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
        }
        if(("".equals(maPmMstrCommonDTO.getEqLocId()) || maPmMstrCommonDTO.getEqLocId() == null ) && !"".equals(maPmMstrCommonDTO.getEqLocDesc()) && maPmMstrCommonDTO.getEqLocDesc() != null)
        {
            query.append("AND x.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH UPPER(aa.full_desc) LIKE UPPER('%' || '" + maPmMstrCommonDTO.getEqLocDesc() + "' || '%')  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
        }
        /*
        if(!"".equals(maPmMstrCommonDTO.getEqLocId())||!"".equals(maPmMstrCommonDTO.getEqLocDesc())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqLocLevelQuery("b.eqloc_id", maPmMstrCommonDTO.getEqLocId(), maPmMstrCommonDTO.getEqLocDesc(), compNo);
            query.append("									)					");
        }
        */
        if(!"".equals(maPmMstrCommonDTO.getEqCtgId())||!"".equals(maPmMstrCommonDTO.getEqCtgDesc())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqCtgLevelQuery("b.eqctg_id", maPmMstrCommonDTO.getEqCtgId(), maPmMstrCommonDTO.getEqCtgDesc(), compNo);
            query.append("									)					");
        }
        if(!"".equals(maPmMstrCommonDTO.getIsLawEq())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getLikeQuery("b.is_law_eq", maPmMstrCommonDTO.getIsLawEq());
            query.append("									)					");
        }
        query.getWkCtrLevelQuery("x.wkctr_id", maPmMstrCommonDTO.getWkCtrId(), maPmMstrCommonDTO.getWkCtrDesc(), compNo);
        
        // Revision 진행상태
        query.getAndQuery("x.revision_status", maPmMstrCommonDTO.getRevisionStatus());
        // 최종Version 여부
        query.getAndQuery("x.is_last_version", maPmMstrCommonDTO.getIsLastVersion());
        // 평상점검여부
        query.getAndQuery("NVL(x.ordinary_insp, 'N')", maPmMstrCommonDTO.getFilterOrdinaryInsp());
        
        if(!"".equals(maPmMstrCommonDTO.getRevNo())){
        	query.append("AND x.revisionhist_id IN (SELECT 	a.revisionhist_id  								");
        	query.append("							FROM 	TAREVISIONHIST a								");
        	query.append("							WHERE 	a.comp_no = x.comp_no							");
        	query.append("					  		AND 	a.revision_object_type = 'PMSTD'				");
        	query.append("					  		AND 	a.rev_no = '"+maPmMstrCommonDTO.getRevNo()+"'	");
            query.append("						 	)														");
        }
        // 표준점검항목으로 검색
        if(!"".equals(maPmMstrCommonDTO.getStwrkPointId())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  										");
        	query.append("					FROM TAPMPOINT a INNER JOIN TASTWRKPOINT b			");
        	query.append("					  ON a.comp_no = b.comp_no							");
        	query.append("					 AND a.pm_point_no = b.stwrk_point_no				");
        	query.append("				   WHERE a.comp_no = x.comp_no							");
        	query.append("					 AND b.stwrk_point_id = '"+maPmMstrCommonDTO.getStwrkPointId()+"'	");
            query.append("				  )														");
        }
        
        // 점검분류별 검색
        if("RINS".equals(maPmMstrCommonDTO.getWorkKindGrp()))
        {
        	query.append("AND x.work_kind IS NULL													");
        }
        else if(!"".equals(maPmMstrCommonDTO.getWorkKindGrp()))
        {
        	query.append("AND x.work_kind IN (SELECT cdsysd_no											");
        	query.append("						FROM TACDSYSD											");
        	query.append("					   WHERE list_type = 'WORK_KIND'							");
        	query.append("						 AND param1 = '"+maPmMstrCommonDTO.getWorkKindGrp()+"'	");
        	query.append("					 )															");
        }
        
        query.getAndQuery("NVL(x.is_stopeq, 'N')", maPmMstrCommonDTO.getFilterIsStopEq());
        
        
        return query.toString();
    }

    public int insertCopyDetail(CommRevCommonDTO commRevCommonDTO, String eqlocId, User user, boolean revFlag)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAPMLST                      ");
    	query.append("(                                        ");
    	query.append("    pm_id,           comp_no,            ");
    	query.append("    pm_no,						       ");
    	query.append("    description,        				   ");
    	query.append("    init_wrk_date,   					   ");
    	query.append("    ordinary_insp,	                   ");
    	query.append("    pm_type,         schedule_type,      ");
    	query.append("    cycle,           period_type,        ");
    	query.append("    USAGE,           wo_res_bef,         ");
    	query.append("    work_kind,	   work_number,	       ");
    	query.append("    wo_type,         pm_categ,           ");
    	query.append("    emp_id,                              ");
    	query.append("    dept_id,         eqloc_id,           ");
    	query.append("    is_active,       remark,             ");
    	query.append("    wkctr_id,		   wrkcallist_id, 	   ");
    	query.append("    revisionhist_id, revision_status,    ");
    	query.append("    is_last_version, is_stopeq,		   ");
    	query.append("    stwrk_no, 	   target_sch_date,	   ");
    	query.append("    lnwrklist_id,    courselist_id,	   ");
    	query.append("    is_sys_gen,      dow,				   ");
    	query.append("    is_saved,		   week_nd,			   ");
    	query.append("    start_time,	   end_time,		   ");
    	query.append("    step_num							   ");
    	query.append(") SELECT                                 ");
    	query.append("    ?,               x.comp_no,          ");
    	
    	if(revFlag)
    	{
    		query.append("    "+commRevCommonDTO.getObjectId()+",     					");
    		query.append("    '['||(SELECT a.key_name FROM TALANG a WHERE a.key_type='LABEL' AND a.key_no='copied' AND a.lang = '"+user.getLangId()+"')||']'||x.description,      ");
    		query.append("    to_char(sysdate-1,'yyyymmdd'),	");
    	}
    	else 
    	{
    		query.append("    x.pm_no,               			");
    		query.append("    x.description,      				");
    		query.append("    x.init_wrk_date,     				");
    	}
    	
    	query.append("    x.ordinary_insp,	                   ");
    	query.append("    x.pm_type,       x.schedule_type,    ");
    	query.append("    x.cycle,         x.period_type,      ");
    	query.append("    x.USAGE,         x.wo_res_bef,       ");
    	query.append("    x.work_kind,	   x.work_number,	   ");
    	query.append("    x.wo_type,       x.pm_categ,         ");
    	query.append("    x.emp_id,                            ");
        if(CommonUtil.isNullCheck(eqlocId)) {
            query.append("    x.dept_id,     ");
            query.append("    x.eqloc_id,    ");
        }else {
            query.append("    "+user.getDeptId()+",    ");
            query.append("    "+eqlocId+",    ");
        }
    	query.append("    x.is_active, 	   x.remark,           ");
    	query.append("    x.wkctr_id,	   x.wrkcallist_id,    ");
    	query.append("    ?,	   		   ?,		           ");
    	query.append("    ?,			   x.is_stopeq,        ");
    	query.append("    stwrk_no, 	   target_sch_date,	   ");
    	query.append("    lnwrklist_id,    courselist_id,	   ");
    	query.append("    is_sys_gen,      dow,				   ");
    	query.append("    is_saved,		   week_nd,			   ");
    	query.append("    start_time,	   end_time,		   ");
    	query.append("    step_num							   ");
    	query.append("	FROM TAPMLST x						   ");
    	query.append("	WHERE 1=1							   ");
    	query.append("	AND comp_no = ?						   ");
    	query.append("	AND pm_id   = ?						   ");

    	
    	Object[] objects = new Object[] {
                commRevCommonDTO.getObjectId()
    			,commRevCommonDTO.getRevisionhistId()
    			,commRevCommonDTO.getRevisionStatusId()
    			,"N"
    			,user.getCompNo()
    			,commRevCommonDTO.getOldObjectId()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	return rtnValue;
    }
    public int insertCopyEquip(String newId, String oldId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	query.append("INSERT INTO TAPMEQUIP(												");
    	query.append("		comp_no, 			pmequip_id,			pm_id,					");
    	query.append("		equip_id,			init_wrk_date,		last_sch_date,			");
    	query.append("		eqctg_id,			description,		remark,					");
    	query.append("		next_sch_date,		last_cplt_date,		next_plan_date,			");
    	query.append("		is_active, 			step_num		)							");
    	query.append("SELECT 																");
    	query.append("		x.comp_no, 			SQAPMEQUIP_ID.nextval, 	?,					");
    	query.append("		x.equip_id, 		x.init_wrk_date, 		x.init_wrk_date,	");
    	query.append("		x.eqctg_id, 		x.description, 			x.remark,			");
    	query.append("		next_sch_date,		last_cplt_date,		next_plan_date,			");
    	query.append("		x.is_active, 		x.step_num									");
    	query.append("	FROM TAPMEQUIP x										");
    	query.append("	WHERE 1=1												");
    	query.append("	AND comp_no = ?											");
    	query.append("	AND pm_id   = ?											");
    	
    	Object[] objects = new Object[] {
    			newId,
    			user.getCompNo(),
    			oldId
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	return rtnValue;
    }
    
    public int insertCopyEquip(String newId, String oldId,String copyEquipId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	query.append("INSERT INTO TAPMEQUIP(												");
    	query.append("		comp_no, 			pmequip_id,			pm_id,					");
    	query.append("		equip_id,			init_wrk_date,		last_sch_date,			");
    	query.append("		eqctg_id,			description,		remark,					");
    	query.append("		next_sch_date,		last_cplt_date,		next_plan_date,			");
    	query.append("		is_active, 			step_num		)							");
    	query.append("SELECT 																");
    	query.append("		x.comp_no, 			SQAPMEQUIP_ID.nextval, 	?,					");
    	query.append("		?,					x.init_wrk_date, 		x.init_wrk_date,	");
    	query.append("		x.eqctg_id, 		x.description, 			x.remark,			");
    	query.append("		next_sch_date,		last_cplt_date,		next_plan_date,			");
    	query.append("		x.is_active, 		x.step_num									");
    	query.append("	FROM TAPMEQUIP x										");
    	query.append("	WHERE 1=1												");
    	query.append("	AND comp_no = ?											");
    	query.append("	AND pm_id   = ?											");
    	
    	Object[] objects = new Object[] {
    			newId,
    			copyEquipId,
    			user.getCompNo(),
    			oldId
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	return rtnValue;
    }
    
    public int insertCopyPoint(String newId, String oldId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	query.append("INSERT INTO TAPMPOINT(     								");
    	query.append("			COMP_NO, PM_POINT_ID, PM_ID,					");
    	query.append("			STEP_NUM, EQASMB_ID, CHECK_POINT,				");
    	query.append("			CHECK_METHOD, FIT_BASIS, CHECK_TYPE,			");
    	query.append("			CHECK_MIN, CHECK_BASIS_VAL, CHECK_MAX,			");
    	query.append("			UOM, IS_ACTIVE, REMARK,	EQASMB_DESC,			");
    	query.append("			MOD_REASON, MOD_DATE,                           ");
    	query.append("			MOD_VAL, INIT_BASIS_VAL,	                    ");
    	query.append("			STWRK_POINT_ID, PM_POINT_NO, IS_FUNCINSRSLT,	");
    	query.append("			CHECK_POINT1, CHECK_POINT2, CHECK_POINT3,		");
    	query.append("			CHECK_POINT4, IS_PRINT, PM_GROUP_NO,			");
    	query.append("			FIRST_STD_VALUE, ZWORK_NUMBER					");
    	query.append("			, zis_day, zis_morning, zis_night				");
    	query.append("			, FIRST_FIT_BASIS				                ");
        query.append("			, MOD_BY				                ");
    	query.append(" )														");
    	query.append("SELECT 	COMP_NO, SQAPM_POINT_ID.nextval, ?,				");
    	query.append("			STEP_NUM, EQASMB_ID, CHECK_POINT,				");
    	query.append("			CHECK_METHOD, FIT_BASIS, CHECK_TYPE,			");
    	query.append("			CHECK_MIN, CHECK_BASIS_VAL, CHECK_MAX,			");
    	query.append("			UOM, IS_ACTIVE, REMARK,	EQASMB_DESC,			");
    	query.append("			MOD_REASON, MOD_DATE,               	        ");
    	query.append("			MOD_VAL, INIT_BASIS_VAL,	                    ");
    	query.append("			STWRK_POINT_ID, PM_POINT_NO, IS_FUNCINSRSLT,	");
    	query.append("			CHECK_POINT1, CHECK_POINT2, CHECK_POINT3,		");
    	query.append("			CHECK_POINT4, IS_PRINT, PM_GROUP_NO,			");
    	query.append("			FIRST_STD_VALUE, ZWORK_NUMBER					");
    	query.append("			, zis_day, zis_morning, zis_night				");
        query.append("			, FIRST_FIT_BASIS				                ");
        query.append("			, MOD_BY				                ");
    	query.append("	FROM TAPMPOINT x										");
    	query.append("	WHERE 1=1												");
    	query.append("	AND comp_no = ?											");
    	query.append("	AND pm_id   = ?											");
    	
    	Object[] objects = new Object[] {
    			newId,
    			user.getCompNo(),
    			oldId
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	return rtnValue;
    }
    
    public int insertCopyStEqPoint(String newId, String oldId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	query.append("INSERT INTO TASTEQPOINT(     								");
    	query.append("			COMP_NO, PM_POINT_ID, PM_ID,					");
    	query.append("			SCHEDULE_TYPE, CYCLE, PERIOD_TYPE,				");
    	query.append("			USAGE, IS_FORCE, IS_STOPEQ,						");
    	query.append("			IS_FUNCINS, MIN_ARITH, MAX_ARITH,				");
    	query.append("			MIN_ARITH_TYPE, MAX_ARITH_TYPE, FINS_TYPE,		");
    	query.append("			PM_POINT_NO, MIN_ARITH_VAL, MAX_ARITH_VAL)      ");
    	query.append("SELECT 	x.COMP_NO, 										");
    	query.append("			(select pm_point_id from tapmpoint where pm_point_no = x.pm_point_no and pm_id = ?),	");
    	query.append("			?,												");
    	query.append("			x.SCHEDULE_TYPE, x.CYCLE, x.PERIOD_TYPE,		");
    	query.append("			x.USAGE, x.IS_FORCE, x.IS_STOPEQ,				");
    	query.append("			x.IS_FUNCINS, x.MIN_ARITH, x.MAX_ARITH,			");
    	query.append("			x.MIN_ARITH_TYPE, x.MAX_ARITH_TYPE, x.FINS_TYPE,");
    	query.append("			x.PM_POINT_NO, x.MIN_ARITH_VAL, x.MAX_ARITH_VAL ");
    	query.append("    FROM TASTEQPOINT x 									");
    	query.append("    WHERE 1=1 											");
    	query.append("    AND x.comp_no = ?                                     ");
    	query.append("    AND x.pm_id   = ?  									");
    	
    	Object[] objects = new Object[] {
    			newId,
    			newId,
    			user.getCompNo(),
    			oldId
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	return rtnValue;
    }
    
    public int insertCopyEvtSchd(String newId, String oldId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	query.append("INSERT INTO TAPMEVENTSCHED(						");
    	query.append("		comp_no, 	pmeventsched_id,				");
    	query.append("		pm_id,		plan_date,						");
    	query.append("		pminssched_id				)				");
    	query.append("SELECT 											");
    	query.append("		x.comp_no, 	SQAPMEVENTSCHED_ID.nextval,		");
    	query.append("		?, 			x.plan_date,					");
    	query.append("		x.pminssched_id								");
    	query.append("	FROM TAPMEVENTSCHED x							");
    	query.append("	WHERE 1=1										");
    	query.append("	AND comp_no = ?									");
    	query.append("	AND pm_id   = ?									");
    	
    	Object[] objects = new Object[] {
    			newId,
    			user.getCompNo(),
    			oldId
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	return rtnValue;
    }
    
    public int insertCopySched(String newId, String oldId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                                          ");
        query.append("SP_PM_MAKE_SCHEDULE_BYONE(                                     ");
        query.append("                  '"+user.getCompNo()+"'                       ");
        query.append("                 ,'"+newId+"'                                  ");
        query.append("                 ,'"+user.getUserId()+"'                       ");
        query.append("                 ,TO_CHAR(ADD_MONTHS(SYSDATE,12),'YYYY')||'1231'	");
//        query.append("                 ,to_char(add_months(sysdate,+12),'yyyymmdd')  ");
        query.append("                 );                                            ");
        query.append("end;                                                           ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    public int deleteQrCode(User loginUser) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TAPMQRPRINT      ");
        query.append("WHERE  comp_no = :comp_no ");
        query.append("AND    user_id = :user_id ");

        Object[] objects = new Object[]{
                loginUser.getCompNo()
                ,loginUser.getUserId()
        };

        int result = this.getJdbcTemplate().update(query.toString(),objects);

        return result;
    }
    
    public int insertQrCode(String id, User loginUser) {
		QueryBuffer query = new QueryBuffer();
    	
		 query.append("INSERT INTO TAPMQRPRINT (        ");
	        query.append("        comp_no               ");
	        query.append("        ,user_id              ");
	        query.append("        ,pm_id                ");
	        query.append(")                             ");
	        query.append("VALUES (                      ");
	        query.append("        :comp_no              ");
	        query.append("        ,:user_id             ");
	        query.append("        ,:pm_id               ");
	        query.append(")                             ");
    	
	        
	        Object[] objects = new Object[]{
	        		loginUser.getCompNo(),
	        		loginUser.getUserId(),
	        		id
	        };
	        
	        int result = this.getJdbcTemplate().update(query.toString(),objects);

	        return result;
	}
    public int insertListQrCode(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser) {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAPMQRPRINT (     ");
    	query.append("        comp_no               ");
    	query.append("        ,user_id              ");
    	query.append("        ,pm_id                ");
    	query.append(")                             ");
    	query.append("SELECT x.comp_no, ?, x.pm_id  ");
    	query.append("FROM    TAPMLST x             ");
        query.append(this.getWhere(maPmMstrCommonDTO,loginUser));
    	
    	
    	Object[] objects = new Object[]{
    			loginUser.getUserId()
    	};
    	
    	int result = this.getJdbcTemplate().update(query.toString(),objects);
    	
    	return result;
    }
    
    public int updateRevStatus(String id, String compNo, String revStatus) 
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMLST SET     				");
    	query.append("    revision_status = ?               ");
        query.append("WHERE comp_no = ?						");
        query.append("AND	pm_no   = (SELECT pm_no			");
        query.append("				     FROM TAPMLST		");
        query.append("				    WHERE comp_no 	= ?	");
        query.append("				   	  AND pm_id 	= ?	");
        query.append("				  )						");
        query.append("AND	is_last_version = 'Y'			");
    	
    	Object[] objects = new Object[]{
    			revStatus
    			,compNo
    			,compNo
    			,id
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(),objects);
    }
    
    public String findRevHistId(String id, String compNo)
    {
        
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT revisionhist_id FROM TAPMLST	");
        query.append("WHERE comp_no = '"+compNo+"'			");
        query.append("  AND pm_id 	= '"+id+"'				");
     
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
}