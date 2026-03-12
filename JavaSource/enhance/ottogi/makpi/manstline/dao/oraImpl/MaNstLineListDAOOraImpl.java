package enhance.ottogi.makpi.manstline.dao.oraImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.ottogi.makpi.manstline.dao.MaNstLineListDAO;
import enhance.ottogi.makpi.manstline.dto.MaNstLineListDTO;

/**
 * 무정지현황 DAO
 * @author  kim21017
 * @version $Id: MaNstLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maNstLineListDAOTarget"
 * @spring.txbn id="maNstLineListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaNstLineListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaNstLineListDAO
{
    /**
     * wo grid find
     * @author  kim21017
     * @version $Id: MaNstLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstLineListDTO
     * @return List
     */
    public List findGoalList(MaNstLineListDTO maNstLineListDTO)
    {
        QueryBuffer query = new QueryBuffer();

        String[] dateArr = maNstLineListDTO.getDateArrStr().split(",");
        String[] typeArr = {"P","C","R"};
        query.append("SELECT                                                                                ");
        query.append("		SFAPLANTTODESC('"+maNstLineListDTO.getCompNo()+"',pop_plant) plant ");
        query.append(" ,NVL2(MAX(plant_rate), max(plant_rate)||'%', '') plantRate                           ");
        for (int i = 1; i < dateArr.length; i++) 
        {
        	String date = CommonUtil.convertDate(dateArr[i]);
			query.append(",SUM(DECODE(work_date, '"+date+"' , totCnt, 0)) AS \""+typeArr[0]+dateArr[i]+"\" 				");
			query.append(",SUM(DECODE(work_date, '"+date+"' , totCnt, 0)) - SUM(DECODE(work_date, '"+date+"' , stopCnt, 0)) AS \""+typeArr[1]+dateArr[i]+"\" 				");
			query.append(",ROUND(((SUM(DECODE(work_date, '"+date+"' , totCnt, 0)) - SUM(decode(work_date, '"+date+"' , stopCnt,0))) / DECODE(SUM(DECODE(work_date, '"+date+"', totCnt, 0)),0,1, SUM(DECODE(work_date, '"+date+"', totCnt, 0) )))*100,1) AS \""+typeArr[2]+dateArr[i]+"\" 				");
        }
//        query.append("		pop_plant");
        query.append("FROM (                                                                                ");
        query.append("      SELECT                                                                                  ");
        query.append("          x.pop_plant                                                                         ");
        query.append("          ,SFAPLANTTODESC('"+maNstLineListDTO.getCompNo()+"',x.pop_plant) plant                               ");
        query.append("          ,x.pop_dept_no                                                                      ");
        query.append("          ,(SELECT description FROM TADEPT WHERE dept_no = x.pop_dept_no) deptdesc            ");
        query.append("          ,x.pop_line_no      ");
        query.append("          ,x.work_date work_date      ");
        query.append("          ,DECODE((SELECT COUNT(1)        ");
        query.append("                   FROM  TAPOPLNBMLIST a      ");
        query.append("                   WHERE a.pop_line_no = x.pop_line_no        ");
        query.append("                     AND  a.work_date = x.work_date       ");
        query.append("                     AND x.pop_plant = a.pop_plant        ");
        query.append("                     AND x.pop_dept_no = a.pop_dept_no        ");
        query.append("                     AND a.is_lnbm = 'Y'      ");
        query.append("                  ),0, 0, 1) stopcnt      ");
//        query.append("           ,DECODE((SELECT COUNT(1)       ");
//        query.append("                   FROM  TAPOPLNBMLIST a      ");
//        query.append("                   WHERE a.pop_line_no = x.pop_line_no        ");
//        query.append("                     AND  a.work_date = x.work_date       ");
//        query.append("                     AND x.pop_plant = a.pop_plant        ");
//        query.append("                     AND x.pop_dept_no = a.pop_dept_no        ");
//        query.append("                  ),0, 0, 1) totcnt       ");
        query.append("          ,1 totcnt       ");
        query.append("          ,y.m_pop_line_no        ");
        query.append("          ,MIN(plant_rate) plant_rate                 ");
        query.append("          ,MIN(gw_rate) gw_rate               ");
        query.append("          ,MIN(line_rate) line_rate               ");
        query.append("          ,MIN(m_line_rate) m_line_rate               ");
        query.append("      FROM TAPOPLNRUNLIST x, TAPOPLINE y, TAPOPLNRUNRATE z                ");
        query.append("         WHERE x.pop_plant= y.pop_plant               ");
        query.append("             AND x.pop_dept_no = y.pop_dept_no                ");
        query.append("             AND x.pop_line_no = y.pop_line_no                ");
        query.append("             AND y.pop_plant = z.pop_plant(+)             ");
        query.append("             AND y.pop_dept_no = z.pop_dept_no(+)             ");
        query.append("             AND y.pop_line_no = z.pop_line_no(+)             ");
        query.append("             AND z.yyyy(+) = '"+dateArr[1].substring(0,4)+"'               ");
        query.append(getWhere(maNstLineListDTO));
        query.append("         GROUP BY  x.work_date, x.pop_plant, x.pop_dept_no, y.m_pop_line_no, x.pop_line_no        ");
        query.append(" 	    ) a ");
        query.append("WHERE 1 = 1");
        query.append("GROUP BY pop_plant");
        query.append("ORDER BY 1");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * pm grid find
     * @author  kim21017
     * @version $Id: MaNstLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstLineListDTO
     * @return List
     */
    public List findSumList(MaNstLineListDTO maNstLineListDTO)
    {
    	QueryBuffer query = new QueryBuffer();

        String[] dateArr = maNstLineListDTO.getDateArrStr().split(",");
        String[] typeArr = {"L","P","C","R","MD","GD"};
        query.append("SELECT  ");
        query.append("        SFAPLANTTODESC('"+maNstLineListDTO.getCompNo()+"',pop_plant) plant            ");
        query.append("        ,(SELECT description FROM TADEPT WHERE dept_no = a.pop_dept_no) dept      ");
        query.append("        ,CASE GROUPING(m_pop_line_no)||GROUPING(pop_dept_no)||GROUPING(pop_plant)             ");
        query.append("           WHEN '000' THEN NVL(m_pop_line_no,'대표라인지정안됨')      ");
        query.append("           WHEN '100' THEN (SELECT description FROM TADEPT WHERE dept_no = a.pop_dept_no)||' 소계'      ");
        query.append("           WHEN '110' THEN SFAPLANTTODESC('"+maNstLineListDTO.getCompNo()+"',pop_plant) ||' 소계'       ");
        query.append("         --   WHEN '111' THEN NVL2(MAX(m_line_rate), MAX(m_line_rate)||'%', '')       ");
        query.append("        END mPopLineNo        ");
        query.append("        ,CASE GROUPING(m_pop_line_no)||GROUPING(pop_dept_no)||GROUPING(pop_plant)         ");
        query.append("            WHEN '000' THEN NVL2(MAX(m_line_rate), MAX(m_line_rate)||'%', '')     ");
        query.append("            WHEN '100' THEN NVL2(MAX(gw_rate), MAX(gw_rate)||'%', '')     ");
        query.append("            WHEN '110' THEN NVL2(MAX(plant_rate), MAX(plant_rate)||'%', '')       ");
        query.append("         --   WHEN '111' THEN NVL2(MAX(m_line_rate), MAX(m_line_rate)||'%', '')       ");
        query.append("         END goal         ");
        String lastMon= "";
        for (int i = 1; i < dateArr.length; i++) 
        {
        	String date = CommonUtil.convertDate(dateArr[i]);
        	String lastDate = date.substring(4,6);
        	if(lastDate == "01") 
        	{
        		String _year = (Integer.parseInt(date.substring(0, 4))-1)+"";
        		lastDate = _year+"12";
        	}
        	else
        	{
        		String _year = date.substring(0, 4)+"";
        		int _month= Integer.parseInt(date.substring(4,6)) - 1;
        		String _mon = _month+"";
        		if(_month < 10) _mon = "0"+_month;
        		lastDate = _year+_mon;
        	}
        	
        	if(i == 1) lastMon = lastDate;
        	
        	query.append(",ROUND(((SUM(DECODE(substr(work_date,0,6), '"+lastDate+"' , totCnt, 0)) - SUM(decode(substr(work_date,0,6), '"+lastDate+"' , stopCnt,0))) ");
        	query.append(" / DECODE(SUM(DECODE(substr(work_date,0,6), '"+lastDate+"', totCnt, 0)),0,1, SUM(DECODE(substr(work_date,0,6), '"+lastDate+"', totCnt, 0) )))*100,1) AS \""+typeArr[0]+dateArr[i]+"\"");
        	query.append(",SUM(DECODE(substr(work_date,0,6), '"+date+"' , totCnt, 0)) AS \""+typeArr[1]+dateArr[i]+"\"");
        	query.append(",SUM(DECODE(substr(work_date,0,6), '"+date+"' , totCnt, 0)) - SUM(DECODE(substr(work_date,0,6), '"+date+"' , stopCnt, 0)) AS \""+typeArr[2]+dateArr[i]+"\""); //무정지라인
        	query.append(",ROUND(((SUM(DECODE(substr(work_date,0,6), '"+date+"' , totCnt, 0)) - SUM(decode(substr(work_date,0,6), '"+date+"' , stopCnt,0))) ");
        	query.append(" / DECODE(SUM(DECODE(substr(work_date,0,6), '"+date+"', totCnt, 0)),0,1, SUM(DECODE(substr(work_date,0,6), '"+date+"', totCnt, 0) )))*100,1) AS \""+typeArr[3]+dateArr[i]+"\"");
        	query.append(",ROUND(((SUM(DECODE(substr(work_date,0,6), '"+date+"' , totCnt, 0)) - SUM(decode(substr(work_date,0,6), '"+date+"' , stopCnt,0))) ");
        	query.append(" / DECODE(SUM(DECODE(substr(work_date,0,6), '"+date+"', totCnt, 0)),0,1, SUM(DECODE(substr(work_date,0,6), '"+date+"', totCnt, 0) )))*100,1)");
        	query.append(" - ROUND(((SUM(DECODE(substr(work_date,0,6), '"+lastDate+"' , totCnt, 0)) - SUM(decode(substr(work_date,0,6), '"+lastDate+"' , stopCnt,0))) ");
        	query.append(" / DECODE(SUM(DECODE(substr(work_date,0,6), '"+lastDate+"', totCnt, 0)),0,1, SUM(DECODE(substr(work_date,0,6), '"+lastDate+"', totCnt, 0) )))*100,1) as \""+typeArr[4]+dateArr[i]+"\"");
            query.append(",CASE GROUPING(m_pop_line_no)||GROUPING(pop_dept_no)||GROUPING(pop_plant)         ");
            query.append("      WHEN '000' THEN ROUND(((SUM(DECODE(substr(work_date,0,6), '"+date+"' , totCnt, 0)) - SUM(decode(substr(work_date,0,6), '"+date+"' , stopCnt,0)))/ DECODE(SUM(DECODE(substr(work_date,0,6), '"+date+"', totCnt, 0)),0,1, SUM(DECODE(substr(work_date,0,6), '"+date+"', totCnt, 0) )))*100,1) - MAX(m_line_rate)    ");
            query.append("      WHEN '100' THEN ROUND(((SUM(DECODE(substr(work_date,0,6), '"+date+"' , totCnt, 0)) - SUM(decode(substr(work_date,0,6), '"+date+"' , stopCnt,0)))/ DECODE(SUM(DECODE(substr(work_date,0,6), '"+date+"', totCnt, 0)),0,1, SUM(DECODE(substr(work_date,0,6), '"+date+"', totCnt, 0) )))*100,1) - MAX(gw_rate)        ");
            query.append("      WHEN '110' THEN ROUND(((SUM(DECODE(substr(work_date,0,6), '"+date+"' , totCnt, 0)) - SUM(decode(substr(work_date,0,6), '"+date+"' , stopCnt,0)))/ DECODE(SUM(DECODE(substr(work_date,0,6), '"+date+"', totCnt, 0)),0,1, SUM(DECODE(substr(work_date,0,6), '"+date+"', totCnt, 0) )))*100,1) - MAX(plant_rate)     ");
            query.append("      END as \""+typeArr[5]+dateArr[i]+"\"");
        }
        query.append("          ,GROUPING(pop_dept_no) AS GROUPING_ID            ");
        query.append("          ,GROUPING_ID (pop_plant, pop_dept_no, m_pop_line_no) AS GROUPING_ID      ");
        query.append("FROM (                                                                                ");
        query.append("      SELECT                                                                                  ");
        query.append("          x.pop_plant                                                                         ");
        query.append("          ,SFAPLANTTODESC(x.comp_no, x.pop_plant) plant                               ");
        query.append("          ,x.pop_dept_no                                                                      ");
        query.append("          ,(SELECT description FROM TADEPT WHERE dept_no = x.pop_dept_no) deptdesc            ");
        query.append("          ,x.pop_line_no      ");
        query.append("          ,x.work_date work_date      ");
        query.append("          ,DECODE((SELECT COUNT(1)        ");
        query.append("                   FROM  TAPOPLNBMLIST a      ");
        query.append("                   WHERE a.pop_line_no = x.pop_line_no        ");
        query.append("                     AND  a.work_date = x.work_date       ");
        query.append("                     AND x.pop_plant = a.pop_plant        ");
        query.append("                     AND x.pop_dept_no = a.pop_dept_no        ");
        query.append("                     AND a.is_lnbm = 'Y'      ");
        query.append("                  ),0, 0, 1) stopcnt      ");
//        query.append("           ,DECODE((SELECT COUNT(1)       ");
//        query.append("                   FROM  TAPOPLNBMLIST a      ");
//        query.append("                   WHERE a.pop_line_no = x.pop_line_no        ");
//        query.append("                     AND  a.work_date = x.work_date       ");
//        query.append("                     AND x.pop_plant = a.pop_plant        ");
//        query.append("                     AND x.pop_dept_no = a.pop_dept_no        ");
//        query.append("                  ),0, 0, 1) totcnt       ");
        query.append("          ,1 totcnt       ");
        query.append("          ,y.m_pop_line_no        ");
        query.append("          ,MIN(plant_rate) plant_rate                 ");
        query.append("          ,MIN(gw_rate) gw_rate               ");
        query.append("          ,MIN(line_rate) line_rate               ");
        query.append("          ,MIN(m_line_rate) m_line_rate               ");
        query.append("      FROM TAPOPLNRUNLIST x, TAPOPLINE y, TAPOPLNRUNRATE z                ");
        query.append("         WHERE x.pop_plant= y.pop_plant               ");
        query.append("             AND x.pop_dept_no = y.pop_dept_no                ");
        query.append("             AND x.pop_line_no = y.pop_line_no                ");
        query.append("             AND y.pop_plant = z.pop_plant(+)             ");
        query.append("             AND y.pop_dept_no = z.pop_dept_no(+)             ");
        query.append("             AND y.pop_line_no = z.pop_line_no(+)             ");
        query.append("             AND z.yyyy(+) = '"+dateArr[1].substring(0,4)+"'               ");
        //query.append(getWhere(maNstLineListDTO));
        query.getAndDateQuery("substr(x.work_date,0,6)", lastMon, maNstLineListDTO.getFilterEndDate().substring(0, 6));
        query.append("         GROUP BY  x.work_date, x.pop_plant, x.pop_dept_no, y.m_pop_line_no, x.pop_line_no        ");
        query.append(" 	    ) a ");
        query.append("WHERE 1 = 1");
        query.append("GROUP BY GROUPING SETS ((a.pop_plant, a.pop_dept_no, a.m_pop_line_no), (a.pop_plant, a.pop_dept_no),(a.pop_plant))            ");

//        query.append("ORDER BY 1");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * pt grid find
     * @author  kim21017
     * @version $Id: MaNstLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstLineListDTO
     * @return List
     */
    public List findDayList(MaNstLineListDTO maNstLineListDTO)
    {
    	QueryBuffer query = new QueryBuffer();
        String[] dateArr = maNstLineListDTO.getDateArrStr().split(",");
        String[] typeArr = {"N","T"};
        
        query.append("SELECT            ");
        query.append("        GROUPING(pop_line_no)||GROUPING(m_pop_line_no)||GROUPING(pop_dept_no)||GROUPING(pop_plant)  groupId           ");
        query.append("        ,SFAPLANTTODESC('100', pop_plant) plant        ");
        query.append("        ,(SELECT description FROM TADEPT WHERE dept_no = a.pop_dept_no) dept      ");
        query.append("        ,CASE GROUPING(pop_line_no)||GROUPING(m_pop_line_no)||GROUPING(pop_dept_no)||GROUPING(pop_plant)      ");
        query.append("           WHEN '0000' THEN pop_line_no       ");
        query.append("           WHEN '1000' THEN NVL(m_pop_line_no,'대표라인지정안됨')     ");
        query.append("           WHEN '1100' THEN (SELECT description FROM TADEPT WHERE dept_no = a.pop_dept_no)||' 소계'     ");
        query.append("           WHEN '1110' THEN SFAPLANTTODESC('100', pop_plant) ||' 소계'      ");
        query.append("         --   WHEN '111' THEN NVL2(MAX(m_line_rate), MAX(m_line_rate)||'%', '')       ");
        query.append("        END popLineNo     ");
        query.append("        ,CASE GROUPING(pop_line_no)||GROUPING(m_pop_line_no)||GROUPING(pop_dept_no)||GROUPING(pop_plant)      ");
        query.append("            WHEN '0000' THEN NVL2(MAX(line_rate), MAX(line_rate)||'%', '')      ");
        query.append("            WHEN '1000' THEN NVL2(MAX(m_line_rate), MAX(m_line_rate)||'%', '')        ");
        query.append("            WHEN '1100' THEN NVL2(MAX(gw_rate), MAX(gw_rate)||'%', '')        ");
        query.append("            WHEN '1110' THEN NVL2(MAX(plant_rate), MAX(plant_rate)||'%', '')      ");
        query.append("         --   WHEN '111' THEN NVL2(MAX(m_line_rate), MAX(m_line_rate)||'%', '')       ");
        query.append("         END goal         ");
      
        String temDate = CommonUtil.convertDate(dateArr[1]);
        String lastDate = temDate.substring(4,6);
        if(lastDate == "01") 
        {
            String _year = (Integer.parseInt(temDate.substring(0, 4))-1)+"";
            lastDate = _year+"12";
        }
        else
        {
            String _year = temDate.substring(0, 4)+"";
            int _month= Integer.parseInt(temDate.substring(4,6)) - 1;
            String _mon = _month+"";
            if(_month < 10) _mon = "0"+_month;
            lastDate = _year+_mon;
        }
        
        query.append(",ROUND(((SUM(DECODE(SUBSTR(work_date,0,6), '"+lastDate+"' , totCnt, 0)) - SUM(DECODE(SUBSTR(work_date,0,6), '"+lastDate+"' , stopCnt,0)))         ");
        query.append(" / DECODE(SUM(DECODE(SUBSTR(work_date,0,6), '"+lastDate+"', totCnt, 0)),0,1, SUM(DECODE(SUBSTR(work_date,0,6), '"+lastDate+"', totCnt, 0) )))*100,1) AS \"LASTRATE\"      ");
        
        for (int i = 1; i < dateArr.length; i++) {
        	String date = CommonUtil.convertDate(dateArr[i]);
        	
        	query.append(",SUM(DECODE(work_date, '"+date+"' , totCnt, '')) AS \""+typeArr[0]+dateArr[i]+"\" ");
        	query.append(",SUM(DECODE(work_date, '"+date+"' , totCnt, '')) - SUM(DECODE(work_date, '"+date+"' , stopCnt, 0)) AS \""+typeArr[1]+dateArr[i]+"\" ");
        }
        query.append(" ,GROUPING(pop_dept_no) AS GROUPING_ID            ");
        query.append(" ,GROUPING_ID (pop_plant, pop_dept_no, m_pop_line_no) AS GROUPING_ID      ");
        query.append("FROM (                                                                                        ");
        query.append("      SELECT                                                                                  ");
        query.append("          x.pop_plant                                                                         ");
        query.append("          ,SFAPLANTTODESC('100',x.pop_plant) plant                               ");
        query.append("          ,x.pop_dept_no                                                                      ");
        query.append("          ,(SELECT description FROM TADEPT WHERE dept_no = x.pop_dept_no) deptdesc            ");
        query.append("          ,x.pop_line_no      ");
        query.append("          ,x.work_date work_date      ");
        query.append("          ,DECODE((SELECT COUNT(1)        ");
        query.append("                   FROM  TAPOPLNBMLIST a      ");
        query.append("                   WHERE a.pop_line_no = x.pop_line_no        ");
        query.append("                     AND  a.work_date = x.work_date       ");
        query.append("                     AND x.pop_plant = a.pop_plant        ");
        query.append("                     AND x.pop_dept_no = a.pop_dept_no        ");
        query.append("                     AND a.is_lnbm = 'Y'      ");
        query.append("                  ),0, 0, 1) stopcnt      ");
//        query.append("           ,DECODE((SELECT COUNT(1)       ");
//        query.append("                   FROM  TAPOPLNBMLIST a      ");
//        query.append("                   WHERE a.pop_line_no = x.pop_line_no        ");
//        query.append("                     AND  a.work_date = x.work_date       ");
//        query.append("                     AND x.pop_plant = a.pop_plant        ");
//        query.append("                     AND x.pop_dept_no = a.pop_dept_no        ");
//        query.append("                  ),0, 0, 1) totcnt       ");
        query.append("          ,1 totcnt       ");
        query.append("          ,y.m_pop_line_no        ");
        query.append("          ,MIN(plant_rate) plant_rate                 ");
        query.append("          ,MIN(gw_rate) gw_rate               ");
        query.append("          ,MIN(line_rate) line_rate               ");
        query.append("          ,MIN(m_line_rate) m_line_rate               ");
        query.append("      FROM TAPOPLNRUNLIST x, TAPOPLINE y, TAPOPLNRUNRATE z                ");
        query.append("         WHERE x.pop_plant= y.pop_plant               ");
        query.append("             AND x.pop_dept_no = y.pop_dept_no                ");
        query.append("             AND x.pop_line_no = y.pop_line_no                ");
        query.append("             AND y.pop_plant = z.pop_plant(+)             ");
        query.append("             AND y.pop_dept_no = z.pop_dept_no(+)             ");
        query.append("             AND y.pop_line_no = z.pop_line_no(+)             ");
        query.append("             AND z.yyyy(+) = '"+dateArr[1].substring(0,4)+"'               ");
        query.append(getWhere(maNstLineListDTO));
        query.append("         GROUP BY  x.work_date, x.pop_plant, x.pop_dept_no, y.m_pop_line_no, x.pop_line_no        ");
        query.append("         ) a      ");
        query.append("GROUP BY GROUPING SETS ((a.pop_plant, a.pop_dept_no, a.m_pop_line_no, a.pop_line_no), (a.pop_plant, a.pop_dept_no,a.m_pop_line_no),(a.pop_plant, a.pop_dept_no),(a.pop_plant))        ");


        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaNstLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstLineListDTO
     * @param dateColName
     * @return
     * @throws Exception
     */
    private String getWhere(MaNstLineListDTO maNstLineListDTO)
    {        
    	String temDate = maNstLineListDTO.getFilterStartDate();
        String lastDate = temDate.substring(4,6);
        if(lastDate == "01") 
        {
            String _year = (Integer.parseInt(temDate.substring(0, 4))-1)+"";
            lastDate = _year+"1201";
        }
        else
        {
            String _year = temDate.substring(0, 4)+"";
            int _month= Integer.parseInt(temDate.substring(4,6)) - 1;
            String _mon = _month+"";
            if(_month < 10) _mon = "0"+_month;
            lastDate = _year+_mon+"01";
        }
        
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", maNstLineListDTO.getCompNo());
        query.getAndDateQuery("x.work_date", lastDate, maNstLineListDTO.getFilterEndDate());
      //담당부서
       // query.getDeptLevelQuery("x.dept_id", maNstLineListDTO.getFilterDeptId(), maNstLineListDTO.getFilterDeptDesc(), maNstLineListDTO.getCompNo());
        return query.toString();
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