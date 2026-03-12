package dream.main.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.DateUtil;
import common.util.QueryBuffer;
import dream.main.dao.MaDbListDAO;
import dream.main.dto.MaDbListDTO;

/**
 * Dashboard - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maDbListDAOTarget"
 * @spring.txbn id="maDbListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaDbListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaDbListDAO
{
    public List findDbList(MaDbListDTO maDbListDTO, Map resultMap, User user)
    { 
        QueryBuffer query = new QueryBuffer(); 
        boolean  flag = false;
        
        //현황관리 - Notam 관리 - Notam 발행/현황 kacBdList
        if(resultMap.containsKey("A01"))
        {
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'A01'                         AS type       ");
            query.append("      ,'"+resultMap.get("A01")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TABDLST x                                   ");
            query.append("WHERE 1=1                                         ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.eqstop_sdate >= TO_CHAR (SYSDATE-7, 'yyyymmdd')                        								");
            query.append("AND x.eqstop_sdate <= TO_CHAR (SYSDATE+7, 'yyyymmdd')   													");
            query.append("AND x.eqloc_id IN (SELECT aa.eqloc_id																		");
            query.append("                   FROM TAEQLOC aa																		");
            query.append("                   START WITH eqloc_id = (SELECT a.eqloc_id                                               ");
            query.append("            		 						FROM TAEDUWORKTABLE a INNER JOIN TADAILYWORKTABLE b          	");
            query.append("                      					  ON a.comp_no = b.comp_no AND a.worktable_id = b.worktable_id 	");
            query.append("            		  						WHERE 1=1                 										");
            query.append("              	 						  AND b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')    			");
            query.getAndQuery("b.emp_id", user.getEmpId());
            query.getAndQuery("b.comp_no", user.getCompNo());
            query.append("          		   )   																					");
            query.append("                     CONNECT BY PRIOR eqloc_id = p_eqloc_id )												");
            
        }
        //현황관리 - 안전컨설팅 - 안전컨설팅 kacBdSafetyList
        if(resultMap.containsKey("A02"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'A02'                         AS type       ");
            query.append("      ,'"+resultMap.get("A02")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TASAFECONSLT x                              ");
            query.append("WHERE 1=1                                         ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.start_date >= TO_CHAR (SYSDATE-7, 'yyyymmdd')	");
            query.append("AND x.start_date <= TO_CHAR (SYSDATE+7, 'yyyymmdd')	");
        }
        //현황관리 - 전파혼신관리 - 전파혼신보고 radioIntrList
        if(resultMap.containsKey("A03"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'A03'                         AS type       ");
            query.append("      ,'"+resultMap.get("A03")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TARADIOINTRMNG x                            ");
            query.append("WHERE 1=1                                         ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.intr_date >= TO_CHAR (SYSDATE-7, 'yyyymmdd')                        								");
            query.append("AND x.intr_date <= TO_CHAR (SYSDATE+7, 'yyyymmdd')   														");
            query.append("AND x.eqloc_id IN (SELECT aa.eqloc_id																		");
            query.append("                   FROM TAEQLOC aa																		");
            query.append("                   START WITH eqloc_id = (SELECT a.eqloc_id                                               ");
            query.append("            		 						FROM TAEDUWORKTABLE a INNER JOIN TADAILYWORKTABLE b          	");
            query.append("                      					  ON a.comp_no = b.comp_no AND a.worktable_id = b.worktable_id 	");
            query.append("            		  						WHERE 1=1                 										");
            query.append("              	 						  AND b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')    			");
            query.getAndQuery("b.emp_id", user.getEmpId());
            query.getAndQuery("b.comp_no", user.getCompNo());
            query.append("          		   )   																					");
            query.append("                     CONNECT BY PRIOR eqloc_id = p_eqloc_id )												");
            
        }
        //현황관리 - 예비품관리 - 예비품현재고 maPtStckList
        if(resultMap.containsKey("A04"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'A04'                         AS type       ");
            query.append("      ,'"+resultMap.get("A04")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM ( SELECT                                                 ");
            query.append("          a.comp_no                                           ");
            query.append("          ,a.wcode_id                                         ");
            query.append("          ,b.wname                                            ");
            query.append("          ,a.part_id                                          ");
            query.append("          ,c.part_no                                          ");
            query.append("          ,c.model                                model       ");
            query.append("          ,c.vendor_code                          oldNo       ");
            query.append("          ,MAX(c.pt_abc_class)                    pt_abc_class");
            query.append("          ,c.description                                      ");
            query.append("          ,c.pt_size                                          ");
            query.append("          ,c.description||','||c.pt_size as partNameSize      ");
            query.append("          ,MAX(CASE WHEN a.part_grade='A' THEN a.bin_no END) AS abin_no");
            query.append("          ,MAX(CASE WHEN a.part_grade='B' THEN a.bin_no END) AS bbin_no");
            query.append("          ,MAX(CASE WHEN a.part_grade='C' THEN a.bin_no END) AS cbin_no");
            query.append("          ,(SELECT safty_qty                                  ");
            query.append("          FROM taptsaftystock aa                              ");
            query.append("          WHERE aa.comp_no = a.comp_no                        ");
            query.append("          AND aa.wcode_id = a.wcode_id                        ");
            query.append("          AND aa.part_id = a.part_id) AS min_safty_qty        ");
            query.append("          ,(SELECT max_safty_qty                              ");
            query.append("          FROM taptsaftystock aa                              ");
            query.append("          WHERE aa.comp_no = a.comp_no                        ");
            query.append("          AND aa.wcode_id = a.wcode_id                        ");
            query.append("          AND aa.part_id = a.part_id) AS max_safty_qty        ");
            query.append("           ,(SELECT use_qty                                       ");
            query.append("           FROM taptsaftystock aa                                 ");
            query.append("           WHERE aa.comp_no = a.comp_no                           ");
            query.append("           AND aa.wcode_id = a.wcode_id                           ");
            query.append("           AND aa.part_id = a.part_id) AS use_qty     ");
            query.append("           ,(SELECT att_qty                                               ");
            query.append("           FROM taptsaftystock aa                                     ");
            query.append("           WHERE aa.comp_no = a.comp_no                               ");
            query.append("           AND aa.wcode_id = a.wcode_id                               ");
            query.append("           AND aa.part_id = a.part_id) AS att_qty         ");
            query.append("          ,SUM(CASE WHEN a.part_grade='A' THEN a.stock_qty END) AS a_stock_qty");
            query.append("          ,SUM(CASE WHEN a.part_grade='B' THEN a.stock_qty END) AS b_stock_qty");
            query.append("          ,SUM(CASE WHEN a.part_grade='C' THEN a.stock_qty END) AS c_stock_qty        ");
            query.append("       ,(SELECT COUNT(1)                                          ");
            query.append("        FROM TARECPTSTOCK t                                   ");
            query.append("        WHERE t.wcode_id = a.wcode_id                         ");
            query.append("            AND t.part_id = a.part_id                         ");
            query.append("            AND recptstock_status = 'R'                       ");
            query.append("       ) recPtQty                                             ");
            query.append("          ,SUM(a.stock_qty) AS tot_stock_qty                  ");
            query.append("          ,(SELECT SUM(aa.po_qty)                             ");
            query.append("              FROM TAPTPOLIST aa                              ");
            query.append("              WHERE aa.comp_no= a.comp_no                     ");
            query.getAndQuery("aa.polist_status", "P");
            query.append("              AND aa.part_id = a.part_id           ) as ordered_qty");
            query.append("          ,(SELECT SUM(aa.rec_qty)                            ");
            query.append("              FROM TAPTPOLIST aa                              ");
            query.append("              WHERE aa.comp_no= a.comp_no                     ");
            query.getAndQuery("aa.polist_status", "P");
            query.append("              AND aa.part_id = a.part_id           ) as reced_qty");
            query.append("          ,(SELECT SUM(aa.issue_qty)                          ");
            query.append("          FROM TAPTISSLIST aa                                 ");
            query.append("          where aa.comp_no =a.comp_no                         ");
            query.append("          and aa.part_id = a.part_id                          ");
            query.append("          and aa.ptiss_status in ('W','X')) as current_using_qty  ");
            query.append("FROM taptstock a, tawarehouse b, taparts c                    ");
            query.append("WHERE 1=1                                                     ");
            query.append("AND a.comp_no = b.comp_no                                     ");
            query.append("AND a.wcode_id = b.wcode_id                                   ");
            query.append("AND a.comp_no = c.comp_no                                     ");
            query.append("AND a.part_id = c.part_id                                     ");
            query.getAndQuery("a.comp_no", user.getCompNo());
            query.getAndQuery("a.wcode_id", user.getWcodeId());
            query.getAndQuery("b.wh_categ", "PART");
            query.getAndQuery("c.part_categ", "SPPT");
            query.append("GROUP BY a.comp_no,a.wcode_id,b.wname,a.part_id,c.part_no,c.description||','||c.pt_size,c.model,c.vendor_code,c.description,c.pt_size");
            query.append(") a                                                           ");
            query.append("WHERE 1=1                                                     ");
        }
        //현황관리 - 예비품관리 - 구매 - 구매요청 maPtBuyReqHdrList
        if(resultMap.containsKey("A05"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'A05'                         AS type       ");
            query.append("      ,'"+resultMap.get("A05")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAPTPRLIST x                                ");
            query.append("WHERE 1=1                                         ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.req_date >= TO_CHAR (SYSDATE-7, 'yyyymmdd') ");
            query.append("AND x.req_date <= TO_CHAR (SYSDATE+7, 'yyyymmdd') ");
            query.getDeptLevelQuery("x.dept_id", user.getDeptId(), user.getDeptDesc(), user.getCompNo());
            
            
        }
        //예방점검관리 - 장애/작업 업무관리 - 작업관리(수리/교체) maWoPmwResultMstrList
        /*if(resultMap.containsKey("A06"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            
            query.append("SELECT 											");
            query.append("      'A06'                         AS type       ");
            query.append("      ,'"+resultMap.get("A06")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM TAWORKORDER x								");
            query.append("WHERE 1=1											");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.wo_type = 'PMW'								");
            query.append("AND x.wkor_date >= TO_CHAR (SYSDATE, 'yyyymmdd')	");
            query.append("AND x.wkor_date < TO_CHAR (ADD_MONTHS(SYSDATE,+1), 'yyyymmdd')	");
            query.append("AND x.wkor_id IN (SELECT a.wkor_id                          		");
            query.append("                    FROM TAWOEQUIP a, TAEQUIPMENT b            	");
            query.append("                    WHERE a.comp_no = b.comp_no                	");
            query.append("                      AND a.equip_id = b.equip_id            		");
            query.getAndQuery("a.comp_no", user.getCompNo());
            query.append("                      AND b.eqloc_id IN (SELECT aa.eqloc_id       ");
            query.append("                                         FROM TAEQLOC aa          ");
            query.append("                                         START WITH eqloc_id = (SELECT c.eqloc_id                                               	");
            query.append("                                                                FROM TAEDUWORKTABLE c INNER JOIN TADAILYWORKTABLE d              	");
            query.append("                                                                  ON c.comp_no = d.comp_no AND c.worktable_id = d.worktable_id    ");
            query.append("                                                                WHERE 1=1                                                         ");
            query.append("                                                                  AND d.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')                	");
            query.getAndQuery("d.emp_id", user.getEmpId());
            query.getAndQuery("d.comp_no", user.getCompNo());
            query.append("                                             )                    ");
            query.append("                                         CONNECT BY PRIOR eqloc_id = p_eqloc_id )");
            query.append("                    )    		");


        }*/
        
        return getJdbcTemplate().queryForList(query.toString());
    }     

    public List findDbList2(MaDbListDTO maDbListDTO, Map resultMap, User user)
    { 
        QueryBuffer query = new QueryBuffer(); 
        boolean  flag = false;
        
        //예방점검관리 - 장애/작업 요청관리 - 장애/작업 요청접수 maWoReqList
        if(resultMap.containsKey("B01"))
        {
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'B01'                         AS type       ");
            query.append("      ,'"+resultMap.get("B01")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAWOREQ x                                   ");
            query.append("WHERE 1=1                                         ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("  AND x.req_date >= TO_CHAR (SYSDATE-7, 'yyyymmdd')				");
            query.append("  AND x.req_date <= TO_CHAR (SYSDATE+7, 'yyyymmdd')				");
            query.append("  AND x.eqloc_id IN (SELECT aa.eqloc_id							");
            query.append("                     FROM TAEQLOC aa								");
            query.append("                     START WITH eqloc_id = (SELECT x.eqloc_id                                                 ");
            query.append("            		  						  FROM TAEDUWORKTABLE a INNER JOIN TADAILYWORKTABLE b          		");
            query.append("                      						ON a.comp_no = b.comp_no AND a.worktable_id = b.worktable_id 	");
            query.append("            		  						  WHERE 1=1                 										");
            query.append("              	 							AND b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')    				");
            query.getAndQuery("b.emp_id", user.getEmpId());
            query.getAndQuery("b.comp_no", user.getCompNo());
            query.append("          		   )   											");
            query.append("                     CONNECT BY PRIOR eqloc_id = p_eqloc_id )		");
        }
        //예방점검관리 - 장애/작업 업무관리 - 장애/작업 관리 maWoResultBmMstrList
        if(resultMap.containsKey("B02"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'B02'                         AS type       ");
            query.append("      ,'"+resultMap.get("B02")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAWORKORDER x                              	");
            query.append("WHERE 1=1                                         ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.wo_type = 'BM'								");
            query.append("AND x.wkor_date >= TO_CHAR (SYSDATE-7, 'yyyymmdd')				");
            query.append("AND x.wkor_date <= TO_CHAR (SYSDATE+7, 'yyyymmdd')				");
            query.append("AND x.wkor_id IN (SELECT a.wkor_id                          		");
            query.append("                    FROM TAWOEQUIP a, TAEQUIPMENT b            	");
            query.append("                    WHERE a.comp_no = b.comp_no                	");
            query.append("                      AND a.equip_id = b.equip_id            		");
            query.getAndQuery("a.comp_no", user.getCompNo());
            query.append("                      AND b.eqloc_id IN (SELECT aa.eqloc_id       ");
            query.append("                                         FROM TAEQLOC aa          ");
            query.append("                                         START WITH eqloc_id = (SELECT c.eqloc_id                                               	");
            query.append("                                                                FROM TAEDUWORKTABLE c INNER JOIN TADAILYWORKTABLE d              	");
            query.append("                                                                  ON c.comp_no = d.comp_no AND c.worktable_id = d.worktable_id    ");
            query.append("                                                                WHERE 1=1                                                         ");
            query.append("                                                                  AND d.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')                	");
            query.getAndQuery("d.emp_id", user.getEmpId());
            query.getAndQuery("d.comp_no", user.getCompNo());
            query.append("                                             )                    ");
            query.append("                                         CONNECT BY PRIOR eqloc_id = p_eqloc_id )													");
            query.append("                    )    											");
        }
        //예방점검관리 - 장애/작업 업무관리 - 작업 관리(수리/교체) maWoPmwResultMstrList
        if(resultMap.containsKey("B03"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'B03'                         AS type       ");
            query.append("      ,'"+resultMap.get("B03")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAWORKORDER x                               ");
            query.append("WHERE 1=1                                         ");
            query.append("AND   x.wo_type='PMW'                             ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.wkor_date >= TO_CHAR (SYSDATE-7, 'yyyymmdd')				");
            query.append("AND x.wkor_date <= TO_CHAR (SYSDATE+7, 'yyyymmdd')				");
            query.append("AND x.wkor_id IN (SELECT a.wkor_id                          		");
            query.append("                    FROM TAWOEQUIP a, TAEQUIPMENT b            	");
            query.append("                    WHERE a.comp_no = b.comp_no                	");
            query.append("                      AND a.equip_id = b.equip_id            		");
            query.getAndQuery("a.comp_no", user.getCompNo());
            query.append("                      AND b.eqloc_id IN (SELECT aa.eqloc_id       ");
            query.append("                                         FROM TAEQLOC aa          ");
            query.append("                                         START WITH eqloc_id = (SELECT c.eqloc_id                                               	");
            query.append("                                                                FROM TAEDUWORKTABLE c INNER JOIN TADAILYWORKTABLE d              	");
            query.append("                                                                  ON c.comp_no = d.comp_no AND c.worktable_id = d.worktable_id    ");
            query.append("                                                                WHERE 1=1                                                         ");
            query.append("                                                                  AND d.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')                	");
            query.getAndQuery("d.emp_id", user.getEmpId());
            query.getAndQuery("d.comp_no", user.getCompNo());
            query.append("                                             )                    ");
            query.append("                                         CONNECT BY PRIOR eqloc_id = p_eqloc_id )													");
            query.append("                    )    											");
        }

        return getJdbcTemplate().queryForList(query.toString());
    }    

    public List findDbList3(MaDbListDTO maDbListDTO, Map resultMap, User user)
    { 
        QueryBuffer query = new QueryBuffer(); 
        boolean  flag = false;
        
        //예방점검관리 - 성능점검 - 성능점검일지관리 workPmiRInsList
        if(resultMap.containsKey("C01"))
        {
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'C01'                         AS type       ");
            query.append("      ,'"+resultMap.get("C01")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAPMINSLIST x INNER JOIN TAPMLST y          ");
            query.append("      ON x.comp_no = y.comp_no                    ");
            query.append("      AND x.pm_id = y.pm_id                       ");
            query.append("      LEFT OUTER JOIN TAPMFINSLIST z              ");
            query.append("      ON x.comp_no = z.comp_no                    ");
            query.append("      AND x.pminslist_id = z.pminslist_id         ");
            query.append("WHERE 1=1                                         ");
            query.append("AND y.work_kind IS NULL                         ");
            query.append("AND x.wkor_date = TO_CHAR (SYSDATE, 'yyyymmdd')				");
            query.append("AND x.equip_id IN (SELECT b.equip_id                      		");
            query.append("                   FROM TAEQUIPMENT    b                    		");
            query.append("                   WHERE 1=1                                		");
            query.getAndQuery("b.comp_no", user.getCompNo());
            query.append("                   AND b.eqloc_id IN (SELECT aa.eqloc_id       	");
            query.append("                                      FROM TAEQLOC aa          	");
            query.append("                                      START WITH eqloc_id = (SELECT c.eqloc_id                                               	");
            query.append("                                                             FROM TAEDUWORKTABLE c INNER JOIN TADAILYWORKTABLE d              ");
            query.append("                                                               ON c.comp_no = d.comp_no AND c.worktable_id = d.worktable_id   ");
            query.append("                                                             WHERE 1=1                                                        ");
            query.append("                                                               AND d.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')                	");
            query.getAndQuery("d.emp_id", user.getEmpId());
            query.getAndQuery("d.comp_no", user.getCompNo());
            query.append("                                             )                    ");
            query.append("                                      CONNECT BY PRIOR eqloc_id = p_eqloc_id )												");
            query.append("                    )    											");
            query.getAndQuery("x.comp_no", user.getCompNo());
        }
        //예방점검관리 - 성능확인점검 - 성능확인점검표관리 workPmiFuncInsList
        if(resultMap.containsKey("C02"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'C02'                         AS type       ");
            query.append("      ,'"+resultMap.get("C02")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAPMINSLIST x INNER JOIN TAPMLST y          ");
            query.append("      ON x.comp_no = y.comp_no                    ");
            query.append("      AND x.pm_id = y.pm_id                       ");
            query.append("      LEFT OUTER JOIN TAPMFINSLIST z              ");
            query.append("      ON x.comp_no = z.comp_no                    ");
            query.append("      AND x.pminslist_id = z.pminslist_id         ");
            query.append("WHERE 1=1                                         ");
            query.append("AND x.wkor_date = TO_CHAR(SYSDATE, 'yyyyMMdd')	");
            query.append("AND y.work_kind IN (SELECT cdsysd_no              ");
            query.append("                      FROM TACDSYSD               ");
            query.append("                     WHERE list_type = 'WORK_KIND'");
            query.append("                       AND param1 = 'FUNCINS'     ");
            query.append("                   )                              ");
            query.append("AND y.eqloc_id IN (SELECT aa.eqloc_id				");
            query.append("                   FROM TAEQLOC aa				");
            query.append("                   START WITH eqloc_id = (SELECT a.eqloc_id                                               ");
            query.append("            		  						FROM TAEDUWORKTABLE a INNER JOIN TADAILYWORKTABLE b          	");
            query.append("                      					  ON a.comp_no = b.comp_no AND a.worktable_id = b.worktable_id 	");
            query.append("            		  						WHERE 1=1                 										");
            query.append("              	 						  AND b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')    			");
            query.getAndQuery("b.emp_id", user.getEmpId());
            query.getAndQuery("b.comp_no", user.getCompNo());
            query.append("          		   )   											");
            query.append("                     CONNECT BY PRIOR eqloc_id = p_eqloc_id )		");
            query.getAndQuery("x.comp_no", user.getCompNo());
        }
        //예방점검관리 - 성능점검 - 성능점검일지관리 workPmiRInsList
        if(resultMap.containsKey("C04"))
        {
            if(flag) 
            {
                query.append("UNION ALL             										");
            }
            flag = true;
            query.append("SELECT                                            				");
            query.append("      'C04'                         				AS type			");
            query.append("      ,'"+resultMap.get("C04")+"'   				AS typeDesc   	");
            query.append("      ,COUNT(*)                     				AS count      	");
            query.append("FROM TAPMINSLIST a INNER JOIN TAPMLST b							");
            query.append("  ON a.comp_no = b.comp_no AND a.pm_id = b.pm_id					");
            query.append("WHERE 1=1															");
            query.getAndQuery("a.comp_no", user.getCompNo());
            query.append("  AND a.wkor_date = TO_CHAR(SYSDATE, 'yyyyMMdd')					");
            query.append("  AND b.is_stopeq = 'Y' 											");
            query.append("  AND b.eqloc_id IN (SELECT aa.eqloc_id							");
            query.append("                     FROM TAEQLOC aa								");
            query.append("                     START WITH eqloc_id = (SELECT x.eqloc_id                                                 ");
            query.append("            		  						  FROM TAEDUWORKTABLE x INNER JOIN TADAILYWORKTABLE y          		");
            query.append("                      						ON x.comp_no = y.comp_no AND x.worktable_id = y.worktable_id 	");
            query.append("            		  						  WHERE 1=1                 										");
            query.append("              	 							AND y.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')    				");
            query.getAndQuery("y.emp_id", user.getEmpId());
            query.getAndQuery("y.comp_no", user.getCompNo());
            query.append("          		   )   											");
            query.append("                     CONNECT BY PRIOR eqloc_id = p_eqloc_id )		");
            query.append("  AND b.is_last_version='Y'										");
            query.append("  AND b.is_active = 'Y'											");
            query.append("  AND b.wo_type = 'PMI'											");
            query.append("  AND b.pm_type = 'RINS'											");
        }
        //예방점검관리 - 일상점검 - 일상점검결과기록/확인 workPmiDInsList
        if(resultMap.containsKey("C05"))
        {
            if(flag) 
            {
                query.append("UNION ALL             										");
            }
            flag = true;
            query.append("SELECT                                            				");
            query.append("      'C05'                         				AS type			");
            query.append("      ,'"+resultMap.get("C05")+"'   				AS typeDesc   	");
            query.append("      ,COUNT(*)                     				AS count      	");
            query.append("FROM TAPMINSDLIST a INNER JOIN TAPMLST b							");
            query.append("  ON a.comp_no = b.comp_no AND a.pm_id = b.pm_id					");
            query.append("WHERE 1=1															");
            query.getAndQuery("a.comp_no", user.getCompNo());
            query.append("  AND a.wkor_date = TO_CHAR(SYSDATE, 'yyyyMMdd')					");
//            query.append("  AND b.is_stopeq = 'Y' 											");
            query.append("  AND b.eqloc_id IN (SELECT aa.eqloc_id							");
            query.append("                     FROM TAEQLOC aa								");
            query.append("                     START WITH eqloc_id = (SELECT x.eqloc_id                                                 ");
            query.append("            		  						  FROM TAEDUWORKTABLE x INNER JOIN TADAILYWORKTABLE y          		");
            query.append("                      						ON x.comp_no = y.comp_no AND x.worktable_id = y.worktable_id 	");
            query.append("            		  						  WHERE 1=1                 										");
            query.append("              	 							AND y.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')    				");
            query.getAndQuery("y.emp_id", user.getEmpId());
            query.getAndQuery("y.comp_no", user.getCompNo());
            query.append("          		   )   											");
            query.append("                     CONNECT BY PRIOR eqloc_id = p_eqloc_id )		");
            query.append("  AND b.is_last_version='Y'										");
            query.append("  AND b.is_active = 'Y'											");
            query.append("  AND b.wo_type = 'PMI'											");
            query.append("  AND b.pm_type = 'DINS'											");
        }
        //예방점검관리 - 성능점검 - 성능점검일지관리 workPmiRInsList
        //점검기간 초과예정 항목
        if(resultMap.containsKey("C06"))
        {
            if(flag) 
            {
                query.append("UNION ALL             										");
            }
            flag = true;
            query.append("SELECT                                            				");
            query.append("      'C06'                         				AS type			");
            query.append("      ,'"+resultMap.get("C06")+"'   				AS typeDesc   	");
            query.append("      ,COUNT(*)                     				AS count      	");
            query.append("FROM TAPMINSLIST a INNER JOIN TAPMLST b							");
            query.append("  ON a.comp_no = b.comp_no AND a.pm_id = b.pm_id					");
            query.append("WHERE 1=1															");
            query.getAndQuery("a.comp_no", user.getCompNo());
            query.append("  AND b.is_last_version='Y'										");
            query.append("  AND b.is_active = 'Y'											");
            query.append("  AND b.wo_type = 'PMI'											");
            query.append("  AND b.pm_type = 'RINS'											");
            query.append("  AND NVL(b.work_kind,'N') = 'N'									");
            query.append("  AND b.eqloc_id IN (SELECT aa.eqloc_id							");
            query.append("                     FROM TAEQLOC aa								");
            query.append("                     START WITH eqloc_id = (SELECT x.eqloc_id                                                 ");
            query.append("            		  						  FROM TAEDUWORKTABLE x INNER JOIN TADAILYWORKTABLE y          		");
            query.append("                      						ON x.comp_no = y.comp_no AND x.worktable_id = y.worktable_id 	");
            query.append("            		  						  WHERE 1=1                 										");
            query.append("              	 							AND y.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')    				");
            query.getAndQuery("y.emp_id", user.getEmpId());
            query.getAndQuery("y.comp_no", user.getCompNo());
            query.append("          		   )   											");
            query.append("                     CONNECT BY PRIOR eqloc_id = p_eqloc_id )		");
            query.append("AND NVL(a.pmsched_status,'N') <> 'C' 								");
//            query.append("AND a.wkor_date > TO_CHAR(SYSDATE-NVL(b.period_date, 0), 'YYYYMMDD')	");
            query.append("AND a.wkor_date = TO_CHAR(SYSDATE-NVL(b.period_date, 0)+1, 'YYYYMMDD')	");
        }
        //예방점검관리 - 성능점검 - 성능점검일지관리 workPmiRInsList
        //점검기간 초과 항목
        if(resultMap.containsKey("C07"))
        {
            if(flag) 
            {
                query.append("UNION ALL             										");
            }
            flag = true;
            query.append("SELECT                                            				");
            query.append("      'C07'                         				AS type			");
            query.append("      ,'"+resultMap.get("C07")+"'   				AS typeDesc   	");
            query.append("      ,COUNT(*)                     				AS count      	");
            query.append("FROM TAPMINSLIST a INNER JOIN TAPMLST b							");
            query.append("  ON a.comp_no = b.comp_no AND a.pm_id = b.pm_id					");
            query.append("WHERE 1=1															");
            query.getAndQuery("a.comp_no", user.getCompNo());
            query.append("  AND b.is_last_version='Y'										");
            query.append("  AND b.is_active = 'Y'											");
            query.append("  AND b.wo_type = 'PMI'											");
            query.append("  AND b.pm_type = 'RINS'											");
            query.append("  AND NVL(b.work_kind,'N') = 'N'									");
            query.append("  AND b.eqloc_id IN (SELECT aa.eqloc_id							");
            query.append("                     FROM TAEQLOC aa								");
            query.append("                     START WITH eqloc_id = (SELECT x.eqloc_id                                                 ");
            query.append("            		  						  FROM TAEDUWORKTABLE x INNER JOIN TADAILYWORKTABLE y          		");
            query.append("                      						ON x.comp_no = y.comp_no AND x.worktable_id = y.worktable_id 	");
            query.append("            		  						  WHERE 1=1                 										");
            query.append("              	 							AND y.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')    				");
            query.getAndQuery("y.emp_id", user.getEmpId());
            query.getAndQuery("y.comp_no", user.getCompNo());
            query.append("          		   )   											");
            query.append("                     CONNECT BY PRIOR eqloc_id = p_eqloc_id )		");
            query.append("AND NVL(a.pmsched_status,'N') <> 'C' 								");
            query.append("AND a.wkor_date < TO_CHAR(SYSDATE-NVL(b.period_date, 0)+1, 'YYYYMMDD')	");
//            query.append("AND a.wkor_date = TO_CHAR(SYSDATE-NVL(b.period_date, 0)+1, 'YYYYMMDD')	");
        }
        
        return getJdbcTemplate().queryForList(query.toString());
    }    
    
    public List findDbList4(MaDbListDTO maDbListDTO, Map resultMap, User user)
    { 
        QueryBuffer query = new QueryBuffer(); 
        boolean  flag = false;
        
        //검사관리 - 비행검사 - 비행검사결과기록/확인 workPmiFInsList
        if(resultMap.containsKey("D01"))
        {
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'D01'                         AS type       ");
            query.append("      ,'"+resultMap.get("D01")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAPMINSLIST x INNER JOIN TAPMLST y          ");
            query.append("      ON x.comp_no = y.comp_no                    ");
            query.append("      AND x.pm_id = y.pm_id                       ");
            query.append("      LEFT OUTER JOIN TAPMFINSLIST z              ");
            query.append("      ON x.comp_no = z.comp_no                    ");
            query.append("      AND x.pminslist_id = z.pminslist_id         ");
            query.append("WHERE 1=1                                         ");
            query.append("AND y.work_kind IN (SELECT cdsysd_no              ");
            query.append("                      FROM TACDSYSD               ");
            query.append("                     WHERE list_type = 'WORK_KIND'");
            query.append("                       AND param1 = 'FLYINS'      ");
            query.append("                   )                              ");
            query.append("AND y.eqloc_id IN (SELECT aa.eqloc_id																			");
            query.append("                   FROM TAEQLOC aa																			");
            query.append("                   START WITH eqloc_id = (SELECT a.eqloc_id                                                 	");
            query.append("            		 						  FROM TAEDUWORKTABLE a INNER JOIN TADAILYWORKTABLE b          		");
            query.append("                      						ON a.comp_no = b.comp_no AND a.worktable_id = b.worktable_id 	");
            query.append("            		  						  WHERE 1=1                 										");
            query.append("              	 							AND b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')    				");
            query.getAndQuery("b.emp_id", user.getEmpId());
            query.getAndQuery("b.comp_no", user.getCompNo());
            query.append("          		   )   												");
            query.append("                     CONNECT BY PRIOR eqloc_id = p_eqloc_id )			");
            query.append("AND x.wkor_date >= TO_CHAR (SYSDATE, 'yyyymmdd')						");
            query.append("AND x.wkor_date < TO_CHAR (ADD_MONTHS(SYSDATE,+1), 'yyyymmdd') 		");

            query.getAndQuery("x.comp_no", user.getCompNo());
        }
        //검사관리 - 비행검사 일정 게시판 - 연간비행검사 reqQnaYFinsList
        if(resultMap.containsKey("D02"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'D02'                         AS type       ");
            query.append("      ,'"+resultMap.get("D02")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAQUESTION x                                ");
            query.append("WHERE 1=1                                         ");
            query.append("AND   x.question_type = 'YQNA'                    ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.reg_date >= TO_CHAR (SYSDATE-7, 'yyyymmdd')	");
            query.append("AND x.reg_date <= TO_CHAR (SYSDATE+7, 'yyyymmdd')	");
        }
        //검사관리 - 비행검사 일정 게시판 - 월간비행검사 reqQnaMFinsList
        if(resultMap.containsKey("D03"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'D03'                         AS type       ");
            query.append("      ,'"+resultMap.get("D03")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAQUESTION x                                ");
            query.append("WHERE 1=1                                         ");
            query.append("AND   x.question_type = 'MQNA'                    ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.reg_date >= TO_CHAR (SYSDATE-7, 'yyyymmdd')	");
            query.append("AND x.reg_date <= TO_CHAR (SYSDATE+7, 'yyyymmdd')	");
        }
        //검사관리 - 비행검사 일정 게시판 - 주간비행검사 reqQnaWFinsList
        if(resultMap.containsKey("D04"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'D04'                         AS type       ");
            query.append("      ,'"+resultMap.get("D04")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAQUESTION x                                ");
            query.append("WHERE 1=1                                         ");
            query.append("AND   x.question_type = 'WQNA'                    ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.reg_date >= TO_CHAR (SYSDATE-7, 'yyyymmdd')	");
            query.append("AND x.reg_date <= TO_CHAR (SYSDATE+7, 'yyyymmdd')	");
        }
        //검사관리 - 무선국검사 - 무선국검사 점검 결과기록/확인 workPmiRadioInsList  
        if(resultMap.containsKey("D05"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'D05'                         AS type       ");
            query.append("      ,'"+resultMap.get("D05")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAPMINSLIST x INNER JOIN TAPMLST y          ");
            query.append("      ON x.comp_no = y.comp_no                    ");
            query.append("      AND x.pm_id = y.pm_id                       ");
            query.append("      LEFT OUTER JOIN TAPMFINSLIST z              ");
            query.append("      ON x.comp_no = z.comp_no                    ");
            query.append("      AND x.pminslist_id = z.pminslist_id         ");
            query.append("WHERE 1=1                                         ");
            query.append("AND y.work_kind IN (SELECT cdsysd_no              ");
            query.append("                      FROM TACDSYSD               ");
            query.append("                     WHERE list_type = 'WORK_KIND'");
            query.append("                       AND param1 = 'RADIOINS'    ");
            query.append("                   )                              ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.wkor_date >= TO_CHAR (SYSDATE, 'yyyymmdd')					");
            query.append("AND x.wkor_date <= TO_CHAR (SYSDATE+60, 'yyyymmdd')				");
            query.append("AND x.equip_id IN (SELECT b.equip_id                      		");
            query.append("                   FROM TAEQUIPMENT    b                    		");
            query.append("                   WHERE 1=1                                		");
            query.getAndQuery("b.comp_no", user.getCompNo());
            query.append("                   AND b.eqloc_id IN (SELECT aa.eqloc_id       	");
            query.append("                                      FROM TAEQLOC aa          	");
            query.append("                                      START WITH eqloc_id = (SELECT c.eqloc_id                                               	");
            query.append("                                                             FROM TAEDUWORKTABLE c INNER JOIN TADAILYWORKTABLE d              ");
            query.append("                                                               ON c.comp_no = d.comp_no AND c.worktable_id = d.worktable_id   ");
            query.append("                                                             WHERE 1=1                                                        ");
            query.append("                                                               AND d.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')                	");
            query.getAndQuery("d.emp_id", user.getEmpId());
            query.getAndQuery("d.comp_no", user.getCompNo());
            query.append("                                             )                    ");
            query.append("                                      CONNECT BY PRIOR eqloc_id = p_eqloc_id )												");
            query.append("                    )    											");
            
        }

        return getJdbcTemplate().queryForList(query.toString());
    }    
    
    public List findDbList5(MaDbListDTO maDbListDTO, Map resultMap, User user)
    { 
        QueryBuffer query = new QueryBuffer(); 
        boolean  flag = false;
        
        //자격/교육관리 - 교육훈련계획 eduYearPlanHdrList
        //현재 기준으로 +- 1년 조회(ex. SYSDATE = 20180101 -> 2017, 2018, 2019 조회)
/*        if(resultMap.containsKey("E01"))
        {
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'E01'                         AS type       ");
            query.append("      ,'"+resultMap.get("E01")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAEDUYEARPLAN x                             ");
            query.append("WHERE 1=1                                         ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND   x.year IN (TO_CHAR(ADD_MONTHS(SYSDATE, -12), 'YYYY'), TO_CHAR(SYSDATE, 'YYYY'), TO_CHAR(ADD_MONTHS(SYSDATE, +12), 'YYYY'))      ");
        }*/
        //자격/교육관리 - 직무교육훈련 eduTrplanJobList
        //special_status IN ('A', 'B', 'F') : 계획중, 교육중, 반려만 표시
        if(resultMap.containsKey("E02"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'E02'                         AS type       ");
            query.append("      ,'"+resultMap.get("E02")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAEDUSPECIAL x                              ");
            query.append("WHERE 1=1                                         ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.getAndQuery("x.emp_id", user.getEmpId());
            query.append("AND x.edu_start_date <= TO_CHAR (SYSDATE, 'yyyymmdd')	");
            query.append("AND x.edu_end_date >= TO_CHAR (SYSDATE, 'yyyymmdd')	");
            query.append("AND   x.special_status IN ('A', 'B', 'F')         ");
        }
        //자격/교육관리 - 개인별훈련계획 eduUserPlanList
        //edu_status IN ('A', B'') : 훈련계획중, 훈련계획완료 상태건수만 표시
        if(resultMap.containsKey("E03"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'E03'                         AS type       ");
            query.append("      ,'"+resultMap.get("E03")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAEDUUSERPLAN x                             ");
            query.append("WHERE 1=1                                         ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.getAndQuery("x.emp_id", user.getEmpId());
            query.append("AND   x.edu_status IN ('A', 'B')                  ");
            query.append("AND x.plan_start_date <= TO_CHAR (SYSDATE, 'yyyymmdd')	");
            query.append("AND x.plan_end_date >= TO_CHAR (SYSDATE, 'yyyymmdd')		");
        }
        //자격/교육관리 - 직무교육훈련실기신청(담당교수만출력) eduTrevalJobList
        //직무교육훈련실기는 상태가 따로 있는 것이 아니라서 교수가 할당되지 않은 건은 담당교수에게 무조건 보이도록 설정
        //직무교육훈련실기요청은 직무교육훈련에서 실기요청에 대한 건수만 표시 -> 교수값이 null이라 그것을 기본으로 조회하며 해당 로직 변경시 같이 변경해야함.
        //EduTrevalJobDetailDAOOraImpl.java - insertPracDetail method 참조
        if(resultMap.containsKey("E04"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'E04'                         AS type       ");
            query.append("      ,'"+resultMap.get("E04")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAEDUPRACTICAL x                            ");
            query.append("WHERE 1=1                                         ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND   x.eduprof_id IS NULL                        ");
        }
        //자격/교육관리 - 자격증관리 자격증정지대상건 eduMngCertList
        //EDUUSRCERT_STATUS = ('S') : 훈련계획중, 훈련계획완료 상태건수만 표시
        if(resultMap.containsKey("E05"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'E05'                         AS type       ");
            query.append("      ,'"+resultMap.get("E05")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAEDUUSRCERT x                             	");
            query.append("		,TAEDUCERT y                             	");
            query.append("WHERE 1=1                                         ");
            query.append("AND	x.comp_no = y.comp_no						");
            query.append("AND	x.educert_id = y.educert_id					");
            query.append("AND	x.exp_date >= TO_CHAR (SYSDATE, 'yyyymmdd')	");
            query.append("AND	x.exp_date <= TO_CHAR (SYSDATE+30, 'yyyymmdd')	");
            query.getAndQuery("x.comp_no", user.getCompNo());
//            query.getAndQuery("x.emp_id", user.getEmpId());
            query.append("AND   x.eduusrcert_status = 'I'	                ");
        }
        //자격/교육관리 - 자격증관리 자격증취소대상건 eduMngCertList
        //EDUUSRCERT_STATUS = ('C') : 훈련계획중, 훈련계획완료 상태건수만 표시
        if(resultMap.containsKey("E06"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'E06'                         AS type       ");
            query.append("      ,'"+resultMap.get("E06")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAEDUUSRCERT x                              ");
            query.append("      ,TAEDUCERT y                                ");
            query.append("WHERE 1=1                                         ");
            query.append("AND   x.comp_no = y.comp_no                       ");
            query.append("AND   x.educert_id = y.educert_id                 ");
            query.getAndQuery("x.comp_no", user.getCompNo());
//            query.getAndQuery("x.emp_id", user.getEmpId());
            query.append("AND   x.eduusrcert_status = 'C'                   ");
        }
        if(resultMap.containsKey("E07"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'E07'                         AS type       ");
            query.append("      ,'"+resultMap.get("E07")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAEDUUSRCERT x                              ");
            query.append("      ,TAEDUCERT y                                ");
            query.append("WHERE 1=1                                         ");
            query.append("AND   x.comp_no = y.comp_no                       ");
            query.append("AND   x.educert_id = y.educert_id                 ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.getAndQuery("x.emp_id", user.getEmpId());
            query.getAndDateQuery("x.exp_date", DateUtil.getAfterMonth(DateUtil.getDate(), -1), DateUtil.getDate());
            
        }
        if(resultMap.containsKey("E08"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'E08'                         AS type       ");
            query.append("      ,'"+resultMap.get("E08")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAEDUUSRCERT x                              ");
            query.append("      ,TAEDUCERT y                                ");
            query.append("WHERE 1=1                                         ");
            query.append("AND   x.comp_no = y.comp_no                       ");
            query.append("AND   x.educert_id = y.educert_id                 ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.getAndDateQuery("x.exp_date", DateUtil.getAfterMonth(DateUtil.getDate(), -1), DateUtil.getDate());
            
        }
        
        return getJdbcTemplate().queryForList(query.toString());
    }    
    
    public List findDbList6(MaDbListDTO maDbListDTO, Map resultMap, User user)
    { 
        QueryBuffer query = new QueryBuffer(); 
        boolean  flag = false;
        
        //게시판 - 공지사항 maDocCntrCdList
        if(resultMap.containsKey("F01"))
        {
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'F01'                         AS type       ");
            query.append("      ,'"+resultMap.get("F01")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TADOCCNTR x                                 ");
            query.append("WHERE 1=1                                         ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.reg_date >= TO_CHAR (SYSDATE-7, 'yyyymmdd')				");
            query.append("AND x.reg_date <= TO_CHAR (SYSDATE+7, 'yyyymmdd')				");
        }
        //게시판 - FAQ maQnaList
        if(resultMap.containsKey("F02"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'F02'                         AS type       ");
            query.append("      ,'"+resultMap.get("F02")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAQUESTION x                                ");
            query.append("WHERE 1=1                                         ");
            query.append("AND   x.question_type = 'QNA'                     ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.reg_date >= TO_CHAR (SYSDATE-7, 'yyyymmdd')	");
            query.append("AND x.reg_date <= TO_CHAR (SYSDATE+7, 'yyyymmdd')	");
            query.append("AND x.user_id = " + user.getEmpId());
        }
        //개인설정 - 결재대기 appReadyList
        if(resultMap.containsKey("F03"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                            ");
            query.append("      'F03'                         AS type       ");
            query.append("      ,'"+resultMap.get("F03")+"'   AS typeDesc   ");
            query.append("      ,COUNT(*)                     AS count      ");
            query.append("FROM  TAAPPRLIST x , TAAPPRUSR y                  ");
            query.append("WHERE x.apprlist_id = y.apprlist_id               ");
            query.append("   AND y.apprusr_action = 'P'                     ");
            query.append("   AND x.appr_status IN ('R','P')                 "); //결재요청, 진행중
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.getAndQuery("y.appr_by", user.getEmpId());
        }

        //조직관리 - 근무보고 kacWorkReportHqList
        if(resultMap.containsKey("F04"))
        {
            if(flag) 
            {
                query.append("UNION ALL             ");
            }
            flag = true;
            query.append("SELECT                                             ");
            query.append("      'F04'                         AS type        ");
            query.append("      ,'"+resultMap.get("F04")+"'   AS typeDesc    ");
            query.append("      ,COUNT(*)                     AS count       ");
            query.append("FROM  TAWRKRPTHQ x 			                     ");
            query.append("WHERE 1=1                                          ");
            query.getAndQuery("x.comp_no", user.getCompNo());
            query.append("AND x.WORK_DATE >= TO_CHAR (SYSDATE-1, 'yyyymmdd') ");
            query.append("AND x.WORK_DATE <= TO_CHAR (SYSDATE+1, 'yyyymmdd') ");
        }
        
        return getJdbcTemplate().queryForList(query.toString());
    }    
    
    public List findAlarmCode(User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                        ");
        query.append("       cdsysd_no code,                                        ");
        query.append("       nvl((select aa.key_name							");
        query.append("            from talang aa								");
        query.append("            where  lang = '"+loginUser.getLangId()+"'		");
        query.append("            and x.key_type = aa.key_type					");
        query.append("            and x.key_no = aa.key_no), x.description)		");
        query.append("       description										");
        query.append("FROM   TACDSYSD x                                             ");
        query.append("WHERE  cdsysm_id = (SELECT a.cdsysm_id                        ");
        query.append("                    FROM   TACDSYSM a                         ");
        query.append("                    WHERE  a.list_type = 'INIT_ALARM_LIST')   ");
        query.append("  AND is_use = 'Y'                                            ");
        query.append("ORDER BY ord_no                                               ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    public List findMainNoticeCode(User loginUser, String param1)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                    ");
        query.append("      cdsysd_no code,                                     ");
        query.append("      nvl((select aa.key_name							    ");
        query.append("            from talang aa								");
        query.append("            where  lang = '"+loginUser.getLangId()+"'		");
        query.append("            and x.key_type = aa.key_type					");
        query.append("            and x.key_no = aa.key_no), x.description)		");
        query.append("       description										");
        query.append("FROM   TACDSYSD x                                         ");
        query.append("WHERE  cdsysm_id = (SELECT a.cdsysm_id                    ");
        query.append("                    FROM   TACDSYSM a                     ");
        query.append("                    WHERE  a.list_type = 'MAIN_NOTICE')   ");
        query.append("  AND is_use = 'Y'                                        ");
        query.append("AND   param1 = '" + param1 + "'                           ");
        query.append("ORDER BY ord_no                                           ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    public String findChargeProf(User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                    ");
        query.append("      NVL(a.is_charge, 'N') AS is_charge  ");
        query.append("FROM  TAEDUPROF a                         ");
        query.append("      ,TAEMP b                            ");
        query.append("WHERE 1=1                                 ");
        query.append("AND   b.comp_no = '" + loginUser.getCompNo() + "'");
        query.append("AND   b.emp_id = '" + loginUser.getEmpId() + "'");
        query.append("AND   a.emp_id(+) = b.emp_id              ");
        query.append("AND   a.comp_no(+) = b.comp_no            ");

        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
