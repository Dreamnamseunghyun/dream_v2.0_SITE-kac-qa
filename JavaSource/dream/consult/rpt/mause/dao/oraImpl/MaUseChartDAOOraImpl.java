package dream.consult.rpt.mause.dao.oraImpl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.consult.rpt.mause.dao.MaUseChartDAO;
import dream.consult.rpt.mause.dto.MaUseChartDTO;

/**
 * 사용현황 DAO
 * @author  kim21017
 * @version $Id: MaUseChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maUseChartDAOTarget"
 * @spring.txbn id="maUseChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaUseChartDAOOraImpl extends BaseJdbcDaoSupportOra implements MaUseChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaUseChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maUseChartDTO
     * @return List
     */
    public List findUseList(MaUseChartDTO maUseChartDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maUseChartDTO.getCompNo();
        String lang = maUseChartDTO.getUserLang();
        String[] dateArr = maUseChartDTO.getDateArrStr().split(",");
        List list = this.getLang("'all','targetUsrCnt','connUsrCnt','connCnt','woPlanCnt','woCompCnt','woRunRate','pmMstrCnt','pmWoPlan','pmWoComp','pmWoRunRate'", lang);
        HashMap<Object, Object> map1 = new HashMap();
        for (Iterator it = list.iterator(); it.hasNext();)
        {
            try
            {
                Map map = (Map) it.next();
                map1.put(map.get("KEY_NO"), map.get("KEY_NAME"));
            }
            catch (Exception ignored)
            {}
        }
        String total 		= (String) map1.get("all");
        String targetUsrCnt = (String) map1.get("targetUsrCnt");
        String connUsrCnt 	= (String) map1.get("connUsrCnt");
        String connCnt 		= (String) map1.get("connCnt");
        String woPlanCnt 	= (String) map1.get("woPlanCnt");
        String woCompCnt 	= (String) map1.get("woCompCnt");
        String woRunRate 	= (String) map1.get("woRunRate");
        String pmMstrCnt 	= (String) map1.get("pmMstrCnt");
        String pmWoPlan 	= (String) map1.get("pmWoPlan");
        String pmWoComp 	= (String) map1.get("pmWoComp");
        String pmWoRunRate 	= (String) map1.get("pmWoRunRate");
//        String[] titleArr = {"targetUsrCnt","connUsrCnt","connCnt","woPlanCnt","woCompCnt","woRunRate","pmMstrCnt","pmWoPlan","pmWoComp","pmWoRunRate"};
//        String[] titleArr_lang = {targetUsrCnt,connUsrCnt,connCnt,woPlanCnt,woCompCnt,woRunRate,pmMstrCnt,pmWoPlan,pmWoComp,pmWoRunRate};
        String[] titleArr = {"targetUsrCnt","connUsrCnt","connCnt","pmMstrCnt","pmWoPlan","pmWoComp","pmWoRunRate"};
        String[] titleArr_lang = {targetUsrCnt,connUsrCnt,connCnt,pmMstrCnt,pmWoPlan,pmWoComp,pmWoRunRate};
        
        
        for (int i = 0; i < titleArr.length; i++) {
			if(i!=0){
				query.append("UNION ALL");
			}
			query.append("SELECT	'' AS DEPTID						");
			query.append("			,NVL(MAX((SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no = 'all')),'"+total+"')||'' AS DEPTDESC		");
			query.append("			,NVL(MAX((SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no = '"+titleArr[i]+"')),'"+titleArr_lang[i]+"')||'' AS TITLE		");
		
			for (int j = 1; j < dateArr.length; j++) {
				String date = CommonUtil.convertDate(dateArr[j]);
				switch (i) {
				case 0:
					query.append(", NVL(count(1),0)||'' AS \""+dateArr[j]+"\"		");
					break;
				case 1:
					query.append(" ,NVL(sum(decode(b.login_date,'"+date+"',count(DISTINCT b.user_id),0)),0)||'' ");
					break;
				case 2:
					query.append(" ,NVL(sum(decode(b.login_date,'"+date+"',count(b.user_id),0)),0)||'' ");
					break;
//				case 3:
//					query.append(" ,NVL(sum(decode(x.wkor_date,'"+date+"',count(x.wkor_date),0)),0)||''");
//					break;
//				case 4:
//					query.append(" ,NVL(sum(decode(x.wkor_date,'"+date+"',count(x.wkor_date),0)),0)||''");
//					break;
//				case 5:
//					query.append(",NVL(ROUND(sum(decode(x.wo_status,'C',decode(x.wkor_date,'"+date+"',1,0),0))/	");
//					query.append("	DECODE(sum(decode(x.wkor_date,'"+date+"',1,0)),0,NULL		");
//					query.append("	,sum(decode(x.wkor_date,'"+date+"',1,0)))*100,2),0)||''		");
//					break;
				case 3:
					query.append(",NVL(count(1),0)||''		");
					break;
				case 4:
					query.append(",NVL(sum(decode(d.wkor_date,'"+date+"',1,0)),0)||''				");
					break;
				case 5:
					query.append(",NVL(sum(decode(d.wkor_date,'"+date+"',1,0)),0)||''				");
					break;
				case 6:
					query.append(",NVL(ROUND(sum(decode(x.pmsched_status,'C',decode(d.wkor_date,'"+date+"',1,0),0))/		");
					query.append("		DECODE(sum(decode(d.wkor_date,'"+date+"',1,0)),0,NULL		");
					query.append("		,sum(decode(d.wkor_date,'"+date+"',1,0)))*100,2),0)||''");
					break;
				default:
					break;
				}
			}
			query.append(",''  ");
			switch (i) {
			case 0:
				query.append("FROM TAUSER		");
				query.append("WHERE 1=1			");
				query.getAndQuery("comp_no", compNo);
				query.getAndQuery("is_monitor", "Y");
				break;
			case 1:
				query.append("FROM TAUSER a,		");
				query.append("(							");
				query.append("SELECT * FROM TADAY x, TALOGINCCLOG y		");
				query.append("WHERE x.tday = y.login_date		");
				query.getAndDateQuery("x.tday", maUseChartDTO.getFilterStartDate(), maUseChartDTO.getFilterEndDate());
				query.getAndQuery("y.comp_no", compNo);
				query.append(") b					");
				query.append("WHERE a.comp_no = b.comp_no		");
				query.append("AND a.user_id = b.user_id		");
				query.getAndQuery("a.comp_no", compNo);
				query.getAndQuery("a.is_monitor", "Y");
				query.append("GROUP BY b.comp_no , b.login_date, b.user_id	");
				break;
			case 2:
				query.append("FROM TAUSER a,		");
				query.append("(							");
				query.append("SELECT * FROM TADAY x, TALOGINCCLOG y		");
				query.append("WHERE x.tday = y.login_date		");
				query.getAndDateQuery("x.tday", maUseChartDTO.getFilterStartDate(), maUseChartDTO.getFilterEndDate());
				query.getAndQuery("y.comp_no", compNo);
				query.append(") b					");
				query.append("WHERE a.comp_no = b.comp_no		");
				query.append("AND a.user_id = b.user_id		");
				query.getAndQuery("a.comp_no", compNo);
				query.getAndQuery("a.is_monitor", "Y");
				query.append("GROUP BY b.comp_no , b.login_date, b.user_id	");
				break;
//			case 3: 
//				query.append("FROM tAWORKORDER x				");
//				query.append("WHERE 1=1							");
//				query.getAndQuery("x.comp_no", compNo);
//				query.getAndDateQuery("x.wkor_date", maUseChartDTO.getFilterStartDate(), maUseChartDTO.getFilterEndDate());
//				query.append("GROUP BY x.wkor_date");
//				break;
//			case 4:
//				query.append("FROM tAWORKORDER x				");
//				query.append("WHERE 1=1							");
//				query.getAndQuery("x.comp_no", compNo);
//				query.getAndQuery("x.wo_status", "C");
//				query.getAndDateQuery("x.wkor_date", maUseChartDTO.getFilterStartDate(), maUseChartDTO.getFilterEndDate());
//				query.append("GROUP BY x.wkor_date");
//				break;
//			case 5:
//				query.append("FROM tAWORKORDER x				");
//				query.append("WHERE 1=1							");
//				query.getAndQuery("x.comp_no", compNo);
//				break;
			case 3:
				query.append("FROM TAPMLST x					");
				query.append("WHERE 1=1		");
				query.getAndQuery("x.comp_no", compNo);
				break;
			case 4:
				query.append("FROM TAPMSCHED x, TAPMLST y, TAWORKORDER d	");
				query.append("WHERE x.comp_no = y.comp_no	");
				query.append("AND y.comp_no = d.comp_no		");
				query.append("AND x.pm_id = y.pm_id			");
				query.append("AND x.wkor_id = d.wkor_id		");
				query.getAndQuery("x.comp_no", compNo);
				break;
			case 5:
				query.append("FROM TAPMSCHED x, TAPMLST y, TAWORKORDER d	");
				query.append("WHERE x.comp_no = y.comp_no	");
				query.append("AND y.comp_no = d.comp_no		");
				query.append("AND x.pm_id = y.pm_id			");
				query.append("AND x.wkor_id = d.wkor_id		");
				query.getAndQuery("x.comp_no", compNo);
				query.getAndQuery("x.pmsched_status", "C");
				break;
			case 6:
				query.append("FROM TAPMSCHED x, TAPMLST y, TAWORKORDER d	");
				query.append("WHERE x.comp_no = y.comp_no	");
				query.append("AND y.comp_no = d.comp_no		");
				query.append("AND x.pm_id = y.pm_id			");
				query.append("AND x.wkor_id = d.wkor_id		");
				query.getAndQuery("x.comp_no", compNo);
				break;
			default:
				break;
			}
        }
        
        String[][] deptArr = getDeptInfo(maUseChartDTO);
		for (int m = 0; m < deptArr.length; m++) {
				query.append("UNION ALL														");
				query.append("SELECT *														");
				query.append("FROM 															");
				query.append("(SELECT	'"+deptArr[m][0]+"' AS DEPTID						");
				query.append("			,'"+deptArr[m][1]+"' AS DEPTDESC					");
				query.append("			,(SELECT description FROM TACDSYSD WHERE list_type='USINGRPT_TYPE' AND cdsysd_no = x.cdsysd_no)||'' AS TITLE		");
			
				for (int b = 1; b < dateArr.length; b++) {
					String date = CommonUtil.convertDate(dateArr[b]);
					query.append(", NVL(SUM(DECODE(y.login_date,'"+date+"',y.d_value,0)),0)||'' AS \""+dateArr[b]+"\"		");
				}
				query.append(", x.ord_no ordNo												");
				query.append("FROM TACDSYSD x, TAUSRPTDAY y									");
				query.append("WHERE x.cdsysd_no = y.usingrpt_type							");
				query.getAndQuery("y.comp_no", compNo);
				query.getAndQuery("x.list_type", "USINGRPT_TYPE");
				query.append("and  x.cdsysd_no not like 'WO%'       ");
				query.getAndDateQuery("y.login_date", maUseChartDTO.getFilterStartDate(), maUseChartDTO.getFilterEndDate());
				query.getAndQuery("y.dept_id", deptArr[m][0]);
				query.append("GROUP BY x.cdsysd_no, x.ord_no								");
				query.append("ORDER BY x.ord_no	) a											");
		}
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * 부서
     * @param maUseChartDTO
     * @return
     */
    public String[][] getDeptInfo(MaUseChartDTO maUseChartDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("SELECT                       ");
    	query.append("		dept_id                ");
    	query.append("		,description           ");
    	query.append("FROM  TADEPT                 ");
    	query.append("WHERE 1=1                    ");
    	query.append("AND   dept_id IN (           ");
    	query.append("SELECT                       ");
    	query.append("      y.dept_id              ");
    	query.append("FROM  TAUSER x               ");
    	query.append("      ,TAEMP y               ");
    	query.append("WHERE 1=1                    ");
    	query.append("AND   x.comp_no = y.comp_no  ");
    	query.append("AND   x.emp_id = y.emp_id    ");
    	query.append("AND   x.is_monitor = 'Y'     ");
    	query.append("AND   y.is_join = 'Y'        ");
    	query.append("GROUP BY y.dept_id           ");
    	query.append("                 )           ");
    	query.append("AND   is_use = 'Y'           ");
    	query.getAndQuery("comp_no", maUseChartDTO.getCompNo());
//    	query.append("AND dept_id = '"+maUseChartDTO.getFilterDeptId()+"'");
//    	query.getAndQuery("dept_categ", "OG");
    	query.append("ORDER BY ord_no					");
    	return QueryBuffer.toStringArray(getJdbcTemplate().queryForList(query.toString()));
    }
    private List getLang(String ids, String lang){
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT key_no, key_name");
    	query.append("FROM TALANG");
    	query.append("WHERE 1=1");
    	query.getAndQuery("lang", lang);
    	query.getAndQuery("key_type", "LABEL");
    	query.append("AND key_no IN ("+ids+")");
    	
    	return this.getJdbcTemplate().queryForList(query.toString());
    }
}