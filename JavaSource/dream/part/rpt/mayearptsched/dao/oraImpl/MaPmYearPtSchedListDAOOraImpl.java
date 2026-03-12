package dream.part.rpt.mayearptsched.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.DateUtil;
import common.util.QueryBuffer;
import dream.part.rpt.mayearptsched.dao.MaPmYearPtSchedListDAO;
import dream.part.rpt.mayearptsched.dto.MaPmYearPtSchedCommonDTO;

/**
 * 연간부품사용일정 DAO
 * @author  ssong
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maPmYearPtSchedListDAOTarget"
 * @spring.txbn id="maPmYearPtSchedListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmYearPtSchedListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPmYearPtSchedListDAO
{
    /**
     * 연간 grid find
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param maPmYearPtSchedCommonDTO
     * @param user
     * @return List
     */
    public List findYearList(MaPmYearPtSchedCommonDTO maPmYearPtSchedCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        String year = maPmYearPtSchedCommonDTO.getFilterYear();
        String deptId = maPmYearPtSchedCommonDTO.getFilterDeptId();
        String deptDesc = maPmYearPtSchedCommonDTO.getFilterDeptDesc();
        String eqCtgTypeId = maPmYearPtSchedCommonDTO.getFilterEqCtgTypeId();
        String eqCtgTypeDesc = maPmYearPtSchedCommonDTO.getFilterEqCtgTypeDesc();
        if ("".equals(deptId)) {
        	query.append("SELECT dept_id				");
        	query.append("FROM TADEPT					");
        	query.append("WHERE comp_no = '"+compNo+"'	");
        	query.append("AND p_dept_id = 0				");
			deptId = QueryBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
		}
        query = new QueryBuffer();
        query.append("SELECT tb.deptid ID,			 							");
        query.append("		 tb.deptid deptid,		 							");
        query.append("		 tb.pdeptid,			 							");
        query.append("		 LEVEL lvl ,			 							");
        query.append("		 MIN(LEVEL) OVER( ORDER BY tb.ordNo) AS minLvl ,	");
        query.append("		 tb.deptDesc deptdesc,	 							");
//        query.append("		 tb.cnt01,				");
        query.append("		 (SELECT  sum(a.cnt01) FROM 						");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       MAX( DECODE(yyyymm, '"+year+"01', cnt)) cnt01   ");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) a          ");
        query.append("START WITH a.deptid = tb.deptid							");
        query.append("CONNECT BY PRIOR a.deptid = a.pdeptid) cnt01,				");
//        query.append("		 tb.cnt02,				");
        query.append("		 (SELECT  sum(a.cnt02) FROM 						");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       MAX( DECODE(yyyymm, '"+year+"02', cnt)) cnt02   ");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) a          ");
        query.append("START WITH a.deptid = tb.deptid							");
        query.append("CONNECT BY PRIOR a.deptid = a.pdeptid) cnt02,				");
//        query.append("		 tb.cnt03,				");
        query.append("		 (SELECT  sum(a.cnt03) FROM 						");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       MAX( DECODE(yyyymm, '"+year+"03', cnt)) cnt03   ");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) a          ");
        query.append("START WITH a.deptid = tb.deptid							");
        query.append("CONNECT BY PRIOR a.deptid = a.pdeptid) cnt03,				");
//        query.append("		 tb.cnt04,				");
        query.append("		 (SELECT  sum(a.cnt04) FROM 						");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       MAX( DECODE(yyyymm, '"+year+"04', cnt)) cnt04   ");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) a          ");
        query.append("START WITH a.deptid = tb.deptid							");
        query.append("CONNECT BY PRIOR a.deptid = a.pdeptid) cnt04,				");
//        query.append("		 tb.cnt05,				");
        query.append("		 (SELECT  sum(a.cnt05) FROM 						");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       MAX( DECODE(yyyymm, '"+year+"05', cnt)) cnt05   ");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) a          ");
        query.append("START WITH a.deptid = tb.deptid							");
        query.append("CONNECT BY PRIOR a.deptid = a.pdeptid) cnt05,				");
//        query.append("		 tb.cnt06,				");
        query.append("		 (SELECT  sum(a.cnt06) FROM 						");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       MAX( DECODE(yyyymm, '"+year+"06', cnt)) cnt06   ");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) a          ");
        query.append("START WITH a.deptid = tb.deptid							");
        query.append("CONNECT BY PRIOR a.deptid = a.pdeptid) cnt06,				");
//        query.append("		 tb.cnt07,				");
        query.append("		 (SELECT  sum(a.cnt07) FROM 						");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       MAX( DECODE(yyyymm, '"+year+"07', cnt)) cnt07   ");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) a          ");
        query.append("START WITH a.deptid = tb.deptid							");
        query.append("CONNECT BY PRIOR a.deptid = a.pdeptid) cnt07,				");
//        query.append("		 tb.cnt08,				");
        query.append("		 (SELECT  sum(a.cnt08) FROM 						");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       MAX( DECODE(yyyymm, '"+year+"08', cnt)) cnt08   ");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) a          ");
        query.append("START WITH a.deptid = tb.deptid							");
        query.append("CONNECT BY PRIOR a.deptid = a.pdeptid) cnt08,				");
//        query.append("		 tb.cnt09,				");
        query.append("		 (SELECT  sum(a.cnt09) FROM 						");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       MAX( DECODE(yyyymm, '"+year+"09', cnt)) cnt09   ");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) a          ");
        query.append("START WITH a.deptid = tb.deptid							");
        query.append("CONNECT BY PRIOR a.deptid = a.pdeptid) cnt09,				");
//        query.append("		 tb.cnt10,				");
        query.append("		 (SELECT  sum(a.cnt10) FROM 						");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       MAX( DECODE(yyyymm, '"+year+"10', cnt)) cnt10   ");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) a          ");
        query.append("START WITH a.deptid = tb.deptid							");
        query.append("CONNECT BY PRIOR a.deptid = a.pdeptid) cnt10,				");
//        query.append("		 tb.cnt11,			");
        query.append("		 (SELECT  sum(a.cnt11) FROM 						");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       MAX( DECODE(yyyymm, '"+year+"11', cnt)) cnt11   ");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) a          ");
        query.append("START WITH a.deptid = tb.deptid");
        query.append("CONNECT BY PRIOR a.deptid = a.pdeptid) cnt11,");
//        query.append("		 tb.cnt12			");
        query.append("		 (SELECT  sum(a.cnt12) FROM ");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       MAX( DECODE(yyyymm, '"+year+"12', cnt)) cnt12   ");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) a          ");
        query.append("START WITH a.deptid = tb.deptid							");
        query.append("CONNECT BY PRIOR a.deptid = a.pdeptid) cnt12				");
        query.append("FROM														");
        query.append("(SELECT dept_id                                   deptId,  ");
        query.append("       p_dept_id                                 pdeptid ,");
        query.append("       description                               deptDesc,");
        query.append("       ord_no                                    ordNo	");
        query.append("FROM ( SELECT a.comp_no,     a.dept_id, a.p_dept_id, a.pdeptid           ");
        query.append("            , a.description, a.yyyymm,  NVL(b.cnt,0) AS cnt, a.ord_no   ");
        query.append("       FROM ( SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid      ");
        query.append("                   , b.description,a.tmonth AS yyyymm     ");
        query.append("                   , b.ord_no, b.p_dept_id                ");
        query.append("              FROM tamonth a, tadept b                    ");
        query.append("              WHERE 1=1                                   ");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("            ) a                                           ");
        query.append("          ,(SELECT y.comp_no, y.dept_id                   ");
        query.append("                 , SUBSTR(x.sched_date, 1, 6) AS yyyymm   ");
        query.append("                 , COUNT(DISTINCT z.part_id)  AS cnt      ");
        query.append("            FROM   TAPMSCHED x, TAPMLST y, TAPMPART z     ");
        query.append("            WHERE  1=1                                    ");
        query.append("              AND  x.comp_no = y.comp_no                  ");
        query.append("              AND  x.pm_id   = y.pm_id                    ");
        query.append("              AND  y.comp_no = z.comp_no                  ");
        query.append("              AND  y.pm_id   = z.pm_id                    ");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }
        query.append("            GROUP BY  y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)  ");
        query.append("            ) b 											");
        query.append("       WHERE 1=1 											");
        query.append("         AND a.comp_no = b.comp_no(+)                     ");
        query.append("         AND a.dept_id = b.dept_id(+)                     ");
        query.append("         AND a.yyyymm  = b.yyyymm(+)                      ");
        query.append("       ORDER BY a.comp_no, a.ord_no, a.yyyymm             ");
        query.append(")                                                         ");
        query.append("GROUP BY dept_id,pdeptid, description,ord_no) tb          ");
        query.append("START WITH tb.deptid = "+deptId+"							");
        query.append("CONNECT BY PRIOR tb.deptid = tb.pdeptid					");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 부품별 grid find
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param maPmYearPtSchedCommonDTO
     * @param user
     * @return List
     */
    public List findPartsList(MaPmYearPtSchedCommonDTO maPmYearPtSchedCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        String year  = maPmYearPtSchedCommonDTO.getYearMon().substring(0, 4);
        String month = maPmYearPtSchedCommonDTO.getYearMon().substring(4, 6);   
        
        String lastDay = DateUtil.getLastDayOfMonth(year, month);
        
        String fromDate = maPmYearPtSchedCommonDTO.getYearMon()+"01";
        String toDate = maPmYearPtSchedCommonDTO.getYearMon()+lastDay;
        
        query.append("SELECT ''                             seqNo,              ");
        query.append("       deptDesc,                                          ");
        query.append("       y.part_no                      partNo,             ");
        query.append("       y.description||', '||y.pt_size partNameSize,       ");
        query.append("       (SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = y.comp_no                         ");
        query.append("         AND   pt.part_id = y.p_part_id                       ");
        query.append("       )              AS parentPart,                           ");
        query.append("       useQty,                                            ");
        query.append("      (SELECT SUM(NVL(stock_qty, 0)) FROM TAPTSTOCK       ");
        query.append("       WHERE  comp_no  = x.comp_no                        ");
        query.append("         AND  wcode_id = x.wcode_id                       ");
        query.append("         AND  part_id  = y.part_id)   stockQty,           ");
        query.append("       lead_time                      leadTime            ");
        query.append("FROM (                                                    ");
        query.append("       SELECT y.comp_no, y.dept_id                        ");
        query.append("            , xx.description deptDesc, xx.wcode_id        ");
        query.append("            , SUBSTR(x.sched_date,1,6)  AS yyyymm         ");
        query.append("            , z.part_id, SUM(z.use_qty) AS useQty         ");
        query.append("       FROM TAPMSCHED x, TAPMLST y, TAPMPART z, TADEPT xx ");
        query.append("       WHERE x.comp_no = y.comp_no                        ");
        query.append("         AND x.pm_id   = y.pm_id                          ");
        query.append("         AND y.comp_no = z.comp_no                        ");
        query.append("         AND y.pm_id   = z.pm_id                          ");
        query.append("         AND y.comp_no = xx.comp_no                       ");
        query.append("         AND y.dept_id = xx.dept_id                       ");
        query.getAndQuery("x.comp_no", maPmYearPtSchedCommonDTO.getCompNo());
        query.getDeptLevelQuery("y.dept_id", maPmYearPtSchedCommonDTO.getDeptId(), "", maPmYearPtSchedCommonDTO.getCompNo());
        query.getAndDateQuery("x.sched_date", fromDate, toDate);
    	//설비유형 
    	if(!"".equals(maPmYearPtSchedCommonDTO.getFilterEqCtgTypeId())||!"".equals(maPmYearPtSchedCommonDTO.getFilterEqCtgTypeDesc())){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", maPmYearPtSchedCommonDTO.getFilterEqCtgTypeId(), maPmYearPtSchedCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", maPmYearPtSchedCommonDTO.getCompNo(),user.getLangId());
        	query.append("									))					");
        }
        query.append("       GROUP BY y.comp_no, y.dept_id, SUBSTR(x.sched_date, 1, 6)      ");
        query.append("               ,z.part_id, xx.description, xx.wcode_id, xx.ord_no     ");
        query.append("       ORDER BY xx.ord_no                                 ");
        query.append(")x, TAPARTS y                                             ");
        query.append("WHERE x.comp_no  = y.comp_no                              ");
        query.append("  AND  x.part_id = y.part_id                              ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 일자별 grid find
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param maPmYearPtSchedCommonDTO
     * @param user
     * @return List
     */
    public List findDateList(MaPmYearPtSchedCommonDTO maPmYearPtSchedCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        String year  = maPmYearPtSchedCommonDTO.getYearMon().substring(0, 4);
        String month = maPmYearPtSchedCommonDTO.getYearMon().substring(4, 6);   
        
        String lastDay = DateUtil.getLastDayOfMonth(year, month);
        
        String fromDate = maPmYearPtSchedCommonDTO.getYearMon()+"01";
        String toDate = maPmYearPtSchedCommonDTO.getYearMon()+lastDay;
        
        query.append("SELECT ''                                 seqNo,          ");
        query.append("       SFAIDTODESC(xx.dept_id, '', 'DEPT', xx.comp_no) deptDesc, ");
        query.getDate("sched_date", "schedDate,");
        query.append("		(SELECT TO_CHAR(WM_CONCAT(c.full_desc))				");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b, TAEQLOC c		");
        query.append("			WHERE a.comp_no = b.comp_no						");
        query.append("				AND a.equip_id = b.equip_id					");
        query.append("				AND b.eqloc_id = c.eqloc_id					");
        query.append("				AND a.pm_id = xx.pm_id						");
        query.append("				AND a.comp_no = xx.comp_no					");
        query.append("			GROUP By a.comp_no, a.pm_id	) AS eqlocDesc,		");
        query.append("		(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)			");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b					");
        query.append("			WHERE a.comp_no = b.comp_no						");
        query.append("				AND a.equip_id = b.equip_id					");
        query.append("				AND a.pm_id = xx.pm_id						");
        query.append("				AND a.comp_no = xx.comp_no					");
        query.append("			GROUP By a.comp_no, a.pm_id	) AS equipDesc,		");
        query.append("      (SELECT part_no FROM TAPARTS                        ");
        query.append("       WHERE comp_no = xx.comp_no                         ");
        query.append("         AND part_id = xx.part_id)        partNo,         ");
        query.append("      (SELECT description||', '||pt_size                  ");
        query.append("       FROM   TAPARTS                                     ");
        query.append("       WHERE  comp_no = xx.comp_no                        ");
        query.append("         AND  part_id = xx.part_id)       partNameSize,   ");
        query.append("       (SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = xx.comp_no                         ");
        query.append("         AND   pt.part_id = (SELECT a.p_part_id FROM TAPARTS a WHERE a.part_id = xx.part_id)      ");
        query.append("       )              AS parentPart,                           ");
        query.append("       xx.use_qty                         useQty          ");
        query.append("FROM (                                                    ");
        query.append("       SELECT y.comp_no, y.dept_id, x.sched_date          ");
        query.append("            , z.part_id, x.pm_id                          ");
        query.append("            , SUM(z.use_qty) AS use_qty                   ");
        query.append("       FROM   TAPMSCHED x, TAPMLST y, TAPMPART z          ");
        query.append("       WHERE  x.comp_no = y.comp_no                       ");
        query.append("         AND  x.pm_id   = y.pm_id                         ");
        query.append("         AND  y.comp_no = z.comp_no                       ");
        query.append("         AND  y.pm_id   = z.pm_id                         ");
        query.getAndQuery("x.comp_no", maPmYearPtSchedCommonDTO.getCompNo());
        query.getDeptLevelQuery("y.dept_id", maPmYearPtSchedCommonDTO.getDeptId(), "", maPmYearPtSchedCommonDTO.getCompNo());
        query.getAndDateQuery("x.sched_date", fromDate, toDate);
      //설비유형 
    	if(!"".equals(maPmYearPtSchedCommonDTO.getFilterEqCtgTypeId())||!"".equals(maPmYearPtSchedCommonDTO.getFilterEqCtgTypeDesc())){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", maPmYearPtSchedCommonDTO.getFilterEqCtgTypeId(), maPmYearPtSchedCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", maPmYearPtSchedCommonDTO.getCompNo(),user.getLangId());
        	query.append("									))					");
        }
        query.append("       GROUP BY  y.comp_no, y.dept_id, x.sched_date ,z.part_id, x.pm_id ");
        query.append(")xx                                                       ");
        query.append("WHERE 1=1                                                 ");
        query.append("ORDER BY sched_date                                       ");

        return getJdbcTemplate().queryForList(query.toString());
    }
    
}