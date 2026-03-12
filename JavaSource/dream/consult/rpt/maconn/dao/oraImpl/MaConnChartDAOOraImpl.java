package dream.consult.rpt.maconn.dao.oraImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.DateUtil;
import common.util.QueryBuffer;
import dream.consult.rpt.maconn.dao.MaConnChartDAO;
import dream.consult.rpt.maconn.dto.MaConnChartDTO;

/**
 * 접속현황 DAO
 * @author  kim21017
 * @version $Id: MaConnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maConnChartDAOTarget"
 * @spring.txbn id="maConnChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaConnChartDAOOraImpl extends BaseJdbcDaoSupportOra implements MaConnChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaConnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maConnChartDTO
     * @return List
     */
    public List findConnList(MaConnChartDTO maConnChartDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String deptId = maConnChartDTO.getFilterDeptId();
        String[] dateArr = maConnChartDTO.getDateArrStr().split(",");
        String[] typeArr = {"T","U","C"};//접속대상, 접속자수, 접속횟수
        
        query.append("SELECT                            ");
        query.append("      a.dept_id AS deptId         ");
        query.append("      ,a.description AS deptDesc  ");
        for (int i = 1; i < dateArr.length; i++) 
        {
            String date = CommonUtil.convertDate(dateArr[i]);
            query.append(",(SELECT NVL(sum(aa.deptId),0) FROM TADEPT td,                                        ");
            query.append("  (SELECT count(te.dept_id) deptId, te.dept_id, te.comp_no FROM TAEMP te, TAUSER tu   ");
            query.append("  WHERE te.comp_no = tu.comp_no                                                       ");
            query.append("  AND te.emp_id = tu.emp_id                                                           ");
            query.getAndQuery("te.is_join", "Y");
            query.getAndQuery("tu.is_use", "Y");
            query.getAndQuery("tu.is_monitor", "Y");
            query.getAndQuery("te.comp_no", maConnChartDTO.getCompNo());
            query.append("GROUP BY te.comp_no , te.dept_id ) aa                                                 ");
            query.append("WHERE td.comp_no = aa.comp_no(+)                                                      ");
            query.append("AND td.dept_id = aa.dept_id(+)                                                        ");
            query.getAndQuery("td.comp_no", maConnChartDTO.getCompNo());
            query.append("AND td.dept_id = a.dept_id) AS \""+typeArr[0]+dateArr[i]+"\"                          ");
            
            query.append(",(SELECT NVL(sum (aa.userId),0) FROM TADEPT td                                        ");
            query.append("  ,(SELECT count(DISTINCT log.user_id) userId, log.comp_no, te.dept_id                ");
            query.append("FROM talogincclog log, taemp te, tauser tu                                            ");
            query.append("WHERE log.comp_no = te.comp_no                                                        ");
            query.append("AND log.comp_no = tu.comp_no                                                          ");
            query.append("AND log.user_id = tu.user_id                                                          ");
            query.append("AND tu.emp_id = te.emp_id                                                             ");
            query.getAndQuery("te.is_join", "Y");
            query.getAndQuery("tu.is_use", "Y");
            query.getAndQuery("tu.is_monitor", "Y");
            query.getAndQuery("log.comp_no", maConnChartDTO.getCompNo());
            query.getAndQuery("log.login_date", date);
            query.append("GROUP BY log.comp_no, te.dept_id, log.user_id) aa                                     ");
            query.append("WHERE td.comp_no = aa.comp_no(+)                                                      ");
            query.append("AND td.dept_id = aa.dept_id(+)                                                        ");
            query.getAndQuery("td.comp_no", maConnChartDTO.getCompNo());
            query.append("AND td.dept_id = a.dept_id) AS \""+typeArr[1]+dateArr[i]+"\"                          ");
        
            query.append(",(SELECT NVL(sum (aa.userId),0) FROM TADEPT td                                        ");
            query.append("  ,(SELECT count(log.user_id) userId, log.comp_no, te.dept_id                         ");
            query.append("FROM talogincclog log, taemp te, tauser tu                                            ");
            query.append("WHERE log.comp_no = te.comp_no                                                        ");
            query.append("AND log.comp_no = tu.comp_no                                                          ");
            query.append("AND log.user_id = tu.user_id                                                          ");
            query.append("AND tu.emp_id = te.emp_id                                                             ");
            query.getAndQuery("te.is_join", "Y");
            query.getAndQuery("tu.is_use", "Y");
            query.getAndQuery("tu.is_monitor", "Y");
            query.getAndQuery("log.comp_no", maConnChartDTO.getCompNo());
            query.getAndQuery("log.login_date", date);
            query.append("GROUP BY log.comp_no, te.dept_id, log.user_id) aa                                     ");
            query.append("WHERE td.comp_no = aa.comp_no(+)                                                      ");
            query.append("AND td.dept_id = aa.dept_id(+)                                                        ");
            query.getAndQuery("td.comp_no", maConnChartDTO.getCompNo());
            query.append("AND td.dept_id = a.dept_id) AS \""+typeArr[2]+dateArr[i]+"\"                          ");
        }
        query.append("FROM  TADEPT a                                                                        ");
        query.append("WHERE 1=1                                                                             ");
        query.getAndQuery("a.comp_no", maConnChartDTO.getCompNo());
        query.getAndQuery("a.dept_id", deptId);
        query.append("ORDER BY TO_NUMBER(a.ord_no)                                                          ");
        return getJdbcTemplate().queryForList(query.toString());
        
        /*
        query.append("SELECT	a.dept_id AS ID									");
        query.append("			,LEVEL lvl										");
        query.append("			,MIN(LEVEL) OVER( ORDER BY a.ord_no) AS minLvl	");
        query.append("			,a.dept_id AS deptId							");
        query.append("			,a.p_dept_id AS pdeptId							");
        query.append("			,a.description AS deptDesc						");
        
        for (int i = 1; i < dateArr.length; i++) {
        	String date = CommonUtil.convertDate(dateArr[i]);
        	query.append(",(SELECT NVL(sum(aa.deptId),0) FROM TADEPT td,										");
        	query.append("	(SELECT count(te.dept_id) deptId, te.dept_id, te.comp_no FROM TAEMP te, TAUSER tu	");
        	query.append("	WHERE te.comp_no = tu.comp_no														");
        	query.append("	AND te.emp_id = tu.emp_id 															");
        	query.getAndQuery("te.is_join", "Y");
        	query.getAndQuery("tu.is_use", "Y");
        	query.getAndQuery("tu.is_monitor", "Y");
        	query.getAndQuery("te.comp_no", maConnChartDTO.getCompNo());
        	query.append("GROUP BY te.comp_no , te.dept_id ) aa													");
        	query.append("WHERE td.comp_no = aa.comp_no(+)														");
        	query.append("AND td.dept_id = aa.dept_id(+)														");
        	query.getAndQuery("td.comp_no", maConnChartDTO.getCompNo());
        	query.append("START WITH td.dept_id = a.dept_id														");
        	query.append("CONNECT BY PRIOR td.dept_id = td.p_dept_id) AS \""+typeArr[0]+dateArr[i]+"\"			");
        	
        	query.append(",(SELECT NVL(sum (aa.userId),0) FROM TADEPT td										");
        	query.append("	,(SELECT count(DISTINCT log.user_id) userId, log.comp_no, te.dept_id				");
        	query.append("FROM talogincclog log, taemp te, tauser tu											");
        	query.append("WHERE log.comp_no = te.comp_no														");
        	query.append("AND log.comp_no = tu.comp_no															");
        	query.append("AND log.user_id = tu.user_id															");
        	query.append("AND tu.emp_id = te.emp_id 															");
        	query.getAndQuery("tu.is_monitor", "Y");
        	query.getAndQuery("log.comp_no", maConnChartDTO.getCompNo());
        	query.getAndQuery("log.login_date", date);
        	query.append("GROUP BY log.comp_no, te.dept_id, log.user_id) aa 									");
        	query.append("WHERE td.comp_no = aa.comp_no(+)														");
        	query.append("AND td.dept_id = aa.dept_id(+)														");
        	query.getAndQuery("td.comp_no", maConnChartDTO.getCompNo());
        	query.append("START WITH td.dept_id = a.dept_id														");
        	query.append("CONNECT BY PRIOR td.dept_id = td.p_dept_id) AS \""+typeArr[1]+dateArr[i]+"\"			");
		
        	query.append(",(SELECT NVL(sum (aa.userId),0) FROM TADEPT td										");
        	query.append("	,(SELECT count(log.user_id) userId, log.comp_no, te.dept_id							");
        	query.append("FROM talogincclog log, taemp te, tauser tu											");
        	query.append("WHERE log.comp_no = te.comp_no														");
        	query.append("AND log.comp_no = tu.comp_no															");
        	query.append("AND log.user_id = tu.user_id															");
        	query.append("AND tu.emp_id = te.emp_id 															");
        	query.getAndQuery("tu.is_monitor", "Y");
        	query.getAndQuery("log.comp_no", maConnChartDTO.getCompNo());
        	query.getAndQuery("log.login_date", date);
        	query.append("GROUP BY log.comp_no, te.dept_id, log.user_id) aa 									");
        	query.append("WHERE td.comp_no = aa.comp_no(+)														");
        	query.append("AND td.dept_id = aa.dept_id(+)														");
        	query.getAndQuery("td.comp_no", maConnChartDTO.getCompNo());
        	query.append("START WITH td.dept_id = a.dept_id														");
        	query.append("CONNECT BY PRIOR td.dept_id = td.p_dept_id) AS \""+typeArr[2]+dateArr[i]+"\"			");
        
        }
        query.append("FROM	TADEPT a																		");
        query.append("WHERE 1=1																				");
        query.getAndQuery("a.comp_no", maConnChartDTO.getCompNo());
        if ("".equals(deptId)) {
        	query.append("START WITH a.p_dept_id = 0 															");
		}else{	
			query.append("START WITH a.dept_id = "+deptId+" 													");
		}
        query.append("CONNECT BY PRIOR a.dept_id = a.p_dept_id												");
        query.append("ORDER BY TO_NUMBER(a.ord_no)															");
        return getJdbcTemplate().queryForList(query.toString());
        */
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaConnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maConnChartDTO
     * @return List
     */
    public List findUsrList(MaConnChartDTO maConnChartDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String deptId = maConnChartDTO.getFilterDeptId();
        String[] dateArr = maConnChartDTO.getDateArrStr().split(",");
        String[] typeArr = {"U","C"};//접속자수, 접속횟수
        query.append("SELECT	a.dept AS deptDesc																			");
        query.append("			,(SELECT user_name FROM TAUSER																");
        query.append("			  WHERE comp_no = a.comp_no AND user_id= a.user_id) AS userName								");
        for (int i = 1; i < dateArr.length; i++) {
        	String date = CommonUtil.convertDate(dateArr[i]);
        	query.append(",decode(sum(decode(a.login_date,'"+date+"',a.connCnt,0)),0,'N','Y') AS \""+typeArr[0]+dateArr[i]+"\"");
        	query.append(",sum(decode(a.login_date,'"+date+"',a.connCnt,0))	AS \""+typeArr[1]+dateArr[i]+"\"				");
		}
        query.append(",NVL(count(a.connCnt),0) total																		");
        query.append(",NVL(sum(a.connCnt), 0) totalSum																		");

        query.append("FROM																									");
        query.append("	(SELECT (SELECT description FROM TADEPT WHERE comp_no = tu.comp_no AND dept_id =					");
        query.append("				(SELECT dept_id FROM TAEMP WHERE comp_no=tu.comp_no AND emp_id = tu.emp_id)) dept		");
        query.append("			,tu.emp_id																					");
        query.append("			,tu.user_id																					");
        query.append("			,y.connCnt																					");
        query.append("			,y.login_date																				");
        query.append("			,tu.comp_no																					");
        query.append("	FROM TAUSER tu,																						");
        query.append("			(SELECT w.login_date,w.comp_no, x.user_id, y.emp_id											");
        query.append("					, count(*) connCnt																	");
        query.append("			FROM TALOGINCCLOG w, TAUSER x, TAEMP y, TADEPT z 											");
        query.append("			WHERE w.comp_no = x.comp_no 																");
        query.getAndQuery("x.is_use", "Y");
        query.getAndQuery("y.is_join", "Y");
        query.append("			AND w.user_id = x.user_id  																	");
        query.append("			AND x.comp_no= y.comp_no																	");
        query.append("			AND x.emp_id = y.emp_id																		");
        query.append("			AND y.comp_no = z.comp_no																	");
        query.append("			AND y.dept_id = z.dept_id																	");
        query.getAndDateQuery("w.login_date", maConnChartDTO.getFilterStartDate(), maConnChartDTO.getFilterEndDate());
        for (int i = 1; i < dateArr.length; i++) {
        	String date = CommonUtil.convertDate(dateArr[i]);
        	if (DateUtil.getDayOfWeek(date)==1||DateUtil.getDayOfWeek(date)==7) {
        		query.append("AND w.login_date != '"+date+"'																");
			}
        }
        query.getAndQuery("w.comp_no", maConnChartDTO.getCompNo());
        query.getAndQuery("z.dept_id", deptId);
        query.append("			GROUP BY w.login_date,w.comp_no, x.user_id, y.emp_id) y										");
        query.append("	WHERE tu.comp_no = y.comp_no(+)																		");
        query.append("	AND tu.emp_id = y.emp_id(+)																			");
    	query.getAndQuery("tu.is_monitor", "Y");
        query.append("  AND (SELECT dept_id FROM TAEMP WHERE comp_no=tu.comp_no AND emp_id = tu.emp_id)");
        query.append("    IN (SELECT dept_id  FROM tadept WHERE 1=1 														");
        query.getAndQuery("comp_no", maConnChartDTO.getCompNo());
        query.getAndQuery("dept_id", deptId);
        /*
        if ("".equals(deptId)) {
        	query.append("START WITH p_dept_id = 0 																				");
		}else{
			query.append("START WITH dept_id = "+deptId+" 																		");
		}
        query.append("CONNECT BY PRIOR dept_id = p_dept_id																	");
         */
        query.append(")																										");
        query.append("	) a																									");
        query.append("GROUP BY comp_no,user_id,dept																			");
        query.append("ORDER BY totalSum desc,deptDesc																		");
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * chart find
     * @author  kim21017
     * @version $Id: MaConnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maConnChartDTO
     * @return List
     */
    public List findConnChart(MaConnChartDTO maConnChartDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	String type = maConnChartDTO.getType();
    	String deptId = maConnChartDTO.getDeptId();
    	query.append("SELECT ROW_NUMBER() OVER(ORDER BY x.tday) AS ID					");
    	query.append("		,x.tday DAY													");
    	query.append("		,TO_CHAR(TO_DATE(x.tday,'yyyymmdd'),'mm/dd') dayFormat		");
		query.append("		,NVL(y.cnt_user,0) cnt1										");
		query.append("		,NVL(y.access_cnt,0) cnt2									");
        query.append("FROM TADAY x, (													");
    	query.append("		SELECT a.login_date,count(DISTINCT a.user_id) AS cnt_user	");
    	query.append("				,count(*) AS access_cnt								");
    	query.append("		FROM talogincclog a,tauser b,taemp c,tadept d				");
    	query.append("		WHERE 1=1													");
    	query.append("		AND a.comp_no = b.comp_no									");
    	query.append("		AND a.user_id = b.user_id									");
    	query.append("		AND b.comp_no= c.comp_no									");
    	query.append("		AND b.emp_id = c.emp_id										");
    	query.append("		AND c.comp_no = d.comp_no									");
    	query.append("		AND c.dept_id = d.dept_id									");
    	query.getAndQuery("b.is_monitor", "Y");
        query.getAndQuery("c.is_join", "Y");
        query.getAndQuery("b.is_use", "Y");
//    	query.getAndQuery("c.dept_id", deptId);
    	query.getDeptLevelQuery("c.dept_id", deptId, "", maConnChartDTO.getCompNo());
    	query.append("		GROUP BY a.login_date										");
    	query.append("		) y															");
    	query.append("WHERE x.tday = y.login_date(+)									");
    	query.getAndDateQuery("x.tday", maConnChartDTO.getFilterStartDate(), maConnChartDTO.getFilterEndDate());
    	query.append("  AND x.dow NOT IN ('1','7')										");
    	query.append("ORDER BY x.tday													");
    	
    	
    	
    	return getJdbcTemplate().queryForList(query.toString());
    }
}