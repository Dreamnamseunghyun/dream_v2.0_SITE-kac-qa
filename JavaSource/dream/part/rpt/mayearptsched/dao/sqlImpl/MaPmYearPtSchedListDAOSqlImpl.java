package dream.part.rpt.mayearptsched.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.DateUtil;
import common.util.QuerySqlBuffer;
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
public class MaPmYearPtSchedListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPmYearPtSchedListDAO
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
        QuerySqlBuffer query = new QuerySqlBuffer();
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
			deptId = QuerySqlBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
		}
        query = new QuerySqlBuffer();
        query.append("SELECT tb.deptid ID			 							");
        query.append("		 ,tb.deptid deptid		 							");
        query.append("		 ,tb.pdeptid			 							");
        query.append("		 ,dc.lvl lvl			 							");
        query.append("		 ,MIN(dc.lvl) OVER( ORDER BY tb.ordNo) AS minLvl	");
        query.append("		 ,tb.deptDesc deptdesc	 							");
        
        for(int i=1; i<=12; i++){
        	String month = (i<10)?"0"+i:""+i;
        	
        	query.append("		 ,(SELECT  SUM(a.cnt"+month+")																");
        	query.append("		 	FROM (SELECT dept_id 												AS deptId  			");
            query.append("       				,p_dept_id 												AS pdeptid			");
            query.append("       				,MAX(CASE yyyymm WHEN '"+year+month+"' THEN cnt END ) 	AS cnt"+month+"   	");
            query.append("					FROM (SELECT TOP 100 PERCENT a.comp_no, a.dept_id, a.p_dept_id, a.pdeptid,      ");
            query.append("            					 a.description, a.yyyymm, ISNULL(b.cnt,0) AS cnt, a.ord_no   		");
            query.append("       					FROM (SELECT b.comp_no, b.dept_id, b.dept_no, b.p_dept_id AS pdeptid,	");
            query.append("                   					 b.description, a.tmonth AS yyyymm,     					");
            query.append("                   					 b.ord_no, b.p_dept_id                						");
            query.append("              					FROM TAMONTH a, TADEPT b                    					");
            query.append("              				   WHERE 1=1                                   						");
            query.getAndQuery("a.tyyyy", year);
            query.getAndQuery("b.comp_no", compNo);
            query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
            query.append("            					 ) a LEFT OUTER JOIN                           						");
            query.append("          					 (SELECT y.comp_no, y.dept_id,                    					");
            query.append("                 						 SUBSTRING(x.sched_date, 1, 6) AS yyyymm,   				");
            query.append("                 						 COUNT(DISTINCT z.part_id)  AS cnt      					");
            query.append("            						FROM TAPMSCHED x, TAPMLST y, TAPMPART z     					");
            query.append("            					   WHERE  1=1                                    					");
            query.append("              					 AND  x.comp_no = y.comp_no                  					");
            query.append("              					 AND  x.pm_id   = y.pm_id                    					");
            query.append("              					 AND  y.comp_no = z.comp_no                  					");
            query.append("              					 AND  y.pm_id   = z.pm_id                    					");
            query.getAndQuery("x.comp_no", compNo);
            query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
        	//설비유형 
        	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
            	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 				");
            	query.append("				   WHERE equip_id IN (SELECT equip_id		");
            	query.append("									    FROM TAEQUIPMENT	");
            	query.append("									   WHERE 1=1			");
            	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
            	query.append("									  ) )					");
            }
            query.append("            					   GROUP BY  y.comp_no, y.dept_id, SUBSTRING(x.sched_date, 1, 6)  	");
            query.append("            					) b 																");
            query.append("       						ON  a.comp_no = b.comp_no                   						");
            query.append("         						AND a.dept_id = b.dept_id                   						");
            query.append("         						AND a.yyyymm  = b.yyyymm                    						");
            query.append("       				  WHERE 1=1                      											");
            query.append("       				  ORDER BY a.comp_no, a.ord_no, a.yyyymm             						");
            query.append("						 ) AS t"+month+"                                                         	");
            query.append("				   GROUP BY dept_id, p_dept_id, description, ord_no) a          					");
            query.append("		 WHERE a.deptid in (SELECT dept_id FROM dbo.SFADEPT_CALL('"+compNo+"',tb.deptid,''))) cnt"+month+"	");
        }
        
        query.append("FROM																				");
        query.append("(SELECT dept_id                                  AS deptId,  						");
        query.append("        p_dept_id                                AS pdeptid,						");
        query.append("        description                              AS deptDesc,						");
        query.append("        ord_no                                   AS ordNo							");
        query.append("   FROM ( SELECT TOP 100 PERCENT a.comp_no, a.dept_id, a.p_dept_id, a.pdeptid,    ");
        query.append("                 a.description, a.yyyymm,  ISNULL(b.cnt,0) AS cnt, a.ord_no   	");
        query.append("         	  FROM (SELECT b.comp_no, b.dept_id, b.dept_no,b.p_dept_id pdeptid,     ");
        query.append("                   	   b.description,a.tmonth AS yyyymm,     					");
        query.append("                   	   b.ord_no, b.p_dept_id                					");
        query.append("                 	  FROM TAMONTH a, TADEPT b                    					");
        query.append("                	 WHERE 1=1                                   					");
        query.getAndQuery("a.tyyyy", year);
        query.getAndQuery("b.comp_no", compNo);
        query.getDeptLevelQuery("b.dept_id", deptId, deptDesc, compNo);
        query.append("              	) a LEFT OUTER JOIN                           					");
        query.append("          		(SELECT y.comp_no, y.dept_id,                  					");
        query.append("                 			SUBSTRING(x.sched_date, 1, 6) AS yyyymm,   				");
        query.append("                 			COUNT(DISTINCT z.part_id)  AS cnt      					");
        query.append("            	   	   FROM TAPMSCHED x, TAPMLST y, TAPMPART z     					");
        query.append("            	  	  WHERE  1=1                                   					");
        query.append("              		AND  x.comp_no = y.comp_no                  				");
        query.append("              		AND  x.pm_id   = y.pm_id                    				");
        query.append("              		AND  y.comp_no = z.comp_no                  				");
        query.append("              		AND  y.pm_id   = z.pm_id                    				");
        query.getAndQuery("x.comp_no", compNo);
        query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//설비유형 
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 				");
        	query.append("				   WHERE equip_id IN (SELECT equip_id		");
        	query.append("										FROM TAEQUIPMENT	");
        	query.append("									   WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
        	query.append("									 ))						");
        }
        query.append("            	  	  GROUP BY y.comp_no, y.dept_id, SUBSTRING(x.sched_date, 1, 6)	");
        query.append("              	) b 															");
        query.append("          		ON  a.comp_no = b.comp_no                    					");
        query.append("         			AND a.dept_id = b.dept_id                     					");
        query.append("         			AND a.yyyymm  = b.yyyymm                      					");
        query.append("        	WHERE 1=1 																");
        query.append("        	ORDER BY a.comp_no, a.ord_no, a.yyyymm             						");
        query.append("	   		) tot                                                        			");
        query.append("	  GROUP BY dept_id, p_dept_id, description,ord_no) tb          					");
        query.append("	  ,(SELECT * FROM dbo.SFADEPT_CALL('"+compNo+"','"+deptId+"','')) dc          	");
        query.append("WHERE tb.deptId = dc.DEPT_ID 														");
        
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
        QuerySqlBuffer query = new QuerySqlBuffer();

        String year  = maPmYearPtSchedCommonDTO.getYearMon().substring(0, 4);
        String month = maPmYearPtSchedCommonDTO.getYearMon().substring(4, 6);   
        
        String lastDay = DateUtil.getLastDayOfMonth(year, month);
        
        String fromDate = maPmYearPtSchedCommonDTO.getYearMon()+"01";
        String toDate = maPmYearPtSchedCommonDTO.getYearMon()+lastDay;
        
        query.append("SELECT ''                             seqNo,              ");
        query.append("       deptDesc,                                          ");
        query.append("       y.part_no                      partNo,             ");
        query.append("       y.description+', '+y.pt_size partNameSize,       	");
        query.append("       useQty,                                            ");
        query.append("      (SELECT SUM(ISNULL(stock_qty, 0)) FROM TAPTSTOCK    ");
        query.append("       WHERE  comp_no  = x.comp_no                        ");
        query.append("         AND  wcode_id = x.wcode_id                       ");
        query.append("         AND  part_id  = y.part_id)   stockQty,           ");
        query.append("       lead_time                      leadTime            ");
        query.append("FROM (                                                    ");
        query.append("       SELECT TOP 100 PERCENT y.comp_no, y.dept_id        ");
        query.append("            , xx.description deptDesc, xx.wcode_id        ");
        query.append("            , SUBSTRING(x.sched_date,1,6)  AS yyyymm      ");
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
        query.append("       GROUP BY y.comp_no, y.dept_id, SUBSTRING(x.sched_date, 1, 6)	");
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
        QuerySqlBuffer query = new QuerySqlBuffer();

        String year  = maPmYearPtSchedCommonDTO.getYearMon().substring(0, 4);
        String month = maPmYearPtSchedCommonDTO.getYearMon().substring(4, 6);   
        
        String lastDay = DateUtil.getLastDayOfMonth(year, month);
        
        String fromDate = maPmYearPtSchedCommonDTO.getYearMon()+"01";
        String toDate = maPmYearPtSchedCommonDTO.getYearMon()+lastDay;
        
        query.append("SELECT ''                                 seqNo,          ");
        query.append("       dbo.SFAIDTODESC(xx.dept_id, '', 'DEPT', xx.comp_no) deptDesc, ");
        query.getDate("sched_date", "schedDate,");
        query.append("		STUFF((SELECT ',' + c.full_desc						");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b, TAEQLOC c		");
        query.append("			WHERE a.comp_no = b.comp_no						");
        query.append("				AND a.equip_id = b.equip_id					");
        query.append("				AND b.eqloc_id = c.eqloc_id					");
        query.append("				AND a.pm_id = xx.pm_id						");
        query.append("				AND a.comp_no = xx.comp_no					");
        query.append("			FOR XML PATH('')), 1, 1, '') AS eqlocDesc,		");
        query.append("		STUFF((SELECT ',' + b.description					");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b					");
        query.append("			WHERE a.comp_no = b.comp_no						");
        query.append("				AND a.equip_id = b.equip_id					");
        query.append("				AND a.pm_id = xx.pm_id						");
        query.append("				AND a.comp_no = xx.comp_no					");
        query.append("			FOR XML PATH('')), 1, 1, '') AS equipDesc,		");
        query.append("      (SELECT part_no FROM TAPARTS                        ");
        query.append("       WHERE comp_no = xx.comp_no                         ");
        query.append("         AND part_id = xx.part_id)        partNo,         ");
        query.append("      (SELECT description+', '+pt_size                  	");
        query.append("       FROM   TAPARTS                                     ");
        query.append("       WHERE  comp_no = xx.comp_no                        ");
        query.append("         AND  part_id = xx.part_id)       partNameSize,   ");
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