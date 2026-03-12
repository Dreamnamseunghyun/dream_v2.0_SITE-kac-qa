package enhance.dymos.makpi.mabmmonthline.dao.oraImpl;

import java.util.ArrayList;
import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.dymos.makpi.mabmmonthline.dao.MaBmMonthLineChartDAO;
import enhance.dymos.makpi.mabmmonthline.dto.MaBmMonthLineChartDTO;

/**
 * 월간BD DAO
 * @author  kim21017
 * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maBmMonthLineChartDAOTarget"
 * @spring.txbn id="maBmMonthLineChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaBmMonthLineChartDAOOraImpl extends BaseJdbcDaoSupportOra implements MaBmMonthLineChartDAO
{
    /**
     * 월간BD find grid
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return List
     */
    public List findPmList(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT");
        query.append("        (SELECT description FROM TAEQLOC y where x.eqloc_id=y.eqloc_id)description,");
        query.append("        NVL(x.ma_worktime,0) workTime,");
        query.append("        NVL(x.ma_repairtime,0) repairTime,");
        query.append("        NVL(x.ma_stoptime,0) stopTime,");
        query.append("        NVL(x.ma_repairfreq,0) repairfreqTime,");
        query.append("        NVL(x.ma_stopfreq,0) stopfreqTime,");
        query.append("        x.comp_no compNo,");
        query.append("        x.plant plant,");
        query.append("        x.eqloc_id eqlocId");

        query.append(" FROM TAKPIMLOCDN x");
        query.append(" WHERE 1=1");

        query.append(this.getWhere(maBmMonthLineChartDTO));
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 월간BD find chartwfww
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return List
     */
    public List findPmChart(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {
    	List listMonth = new ArrayList();
	    listMonth.add("january");
	    listMonth.add("february");
	    listMonth.add("march");
	    listMonth.add("april");
	    listMonth.add("may");
	    listMonth.add("june");
	    listMonth.add("july");
	    listMonth.add("august");
	    listMonth.add("september");
	    listMonth.add("october");
	    listMonth.add("november");
	    listMonth.add("december");
	    
	    List listMonth2 = new ArrayList();
	    listMonth2.add("01");
	    listMonth2.add("02");
	    listMonth2.add("03");
	    listMonth2.add("04");
	    listMonth2.add("05");
	    listMonth2.add("06");
	    listMonth2.add("07");
	    listMonth2.add("08");
	    listMonth2.add("09");
	    listMonth2.add("10");
	    listMonth2.add("11");
	    listMonth2.add("12");
	    
	    QueryBuffer query = new QueryBuffer();
	
	    for(int i=0; i<12; i++)
	    {
	    	query.append("SELECT ");
	    	query.append("'"+i+1+"'AS ID");
	    	query.append(",'"+listMonth.get(i).toString()+"'month");
	    	query.append(",NVL((");
	    	query.append("SELECT ma_stoptime  ");
	    	query.append("FROM TAKPIMLOCDN x");
	        query.append("WHERE x.comp_no='"+maBmMonthLineChartDTO.getCompNo()+"'");
	        query.append("AND (substr(x.yyyymm,0,4))='"+maBmMonthLineChartDTO.getFilterWrkDate().substring(0, 4)+"'");
	        query.append("AND x.plant='"+maBmMonthLineChartDTO.getFilterPlantId()+"'");
	        query.append("AND (substr(x.yyyymm,-2))='"+listMonth2.get(i).toString()+"'");
	        query.append("AND x.eqloc_id='"+maBmMonthLineChartDTO.getEqlocId()+"'");
	    	query.append("),'0')result");
	    	query.append(",NVL((");
	    	query.append("SELECT ma_bd_rate ");
	    	query.append("FROM TAKPIMLOCDN x");
	        query.append("WHERE x.comp_no='"+maBmMonthLineChartDTO.getCompNo()+"'");
	        query.append("AND (substr(x.yyyymm,0,4))='"+maBmMonthLineChartDTO.getFilterWrkDate().substring(0, 4)+"'");
	        query.append("AND x.plant='"+maBmMonthLineChartDTO.getFilterPlantId()+"'");
	        query.append("AND (substr(x.yyyymm,-2))='"+listMonth2.get(i).toString()+"'");
	        query.append("AND x.eqloc_id='"+maBmMonthLineChartDTO.getEqlocId()+"'");
	    	query.append("),'0')target");
	    	query.append("from dual");
	    	
	    	if(i!=11)
	    	{
	    		query.append("UNION ALL");
	    	}
	    	
	
    }
    return getJdbcTemplate().queryForList(query.toString());

    }
    
    /**
     * 월간BD find chartwfww
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return List
     */
    public List findDailyChart(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {	    
	    List listMonth = new ArrayList();
	    listMonth.add("01");
	    listMonth.add("02");
	    listMonth.add("03");
	    listMonth.add("04");
	    listMonth.add("05");
	    listMonth.add("06");
	    listMonth.add("07");
	    listMonth.add("08");
	    listMonth.add("09");

	    
	    QueryBuffer query = new QueryBuffer();
	
	    for(int i=0; i<30; i++)
	    {
	    	int z = i+1;

	    	query.append("SELECT ");
	    	query.append("'"+z+"'AS ID");
	    	if(i<9)
	    	{
	    		query.append(",'"+listMonth.get(i).toString()+"'day");
	    	}
	    	else
	    	{
	    		query.append(",'"+z+"'day");
	    	}
	    	query.append(",NVL((");
	    	query.append("SELECT d_stoptime  ");
	    	query.append("FROM TAKPIDLOCDN  x");
	        query.append("WHERE x.comp_no='"+maBmMonthLineChartDTO.getCompNo()+"'");
	        query.append("AND (substr(x.wrk_date,0,6))='"+maBmMonthLineChartDTO.getFilterWrkDate()+"'");
	        query.append("AND x.plant='"+maBmMonthLineChartDTO.getFilterPlantId()+"'");
	        if(i<9)
	        {
	        	query.append("AND (substr(x.wrk_date,-2))='"+listMonth.get(i).toString()+"'");
	        }
	        else
	        {
	        	query.append("AND (substr(x.wrk_date,-2))='"+z+"'");
	        }
	        query.append("AND x.eqloc_id='"+maBmMonthLineChartDTO.getEqlocId()+"'");
	    	query.append("),'0')result");
	    	query.append("from dual");
	    	
	    	if(i!=29)
	    	{
	    		query.append("UNION ALL");
	    	}
	    	
	
    }
    return getJdbcTemplate().queryForList(query.toString());

    }
    /**
     * 연간BD find chartwfww
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return List
     */
    public List findYearChart(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {
    	QueryBuffer query = new QueryBuffer();

  
    	query.append("SELECT ");
    	query.append("'01'AS ID");
    	query.append(",'Actual'month");
    	query.append(",NVL((");
    	query.append("SELECT y_actual  ");
    	query.append("FROM TAKPIMLOCDN x");
        query.append("WHERE x.comp_no='"+maBmMonthLineChartDTO.getCompNo()+"'");
        query.append("AND x.yyyymm='"+maBmMonthLineChartDTO.getFilterWrkDate()+"'");
        query.append("AND x.KPI_MPOINT='BD'");
        query.append("AND x.plant='"+maBmMonthLineChartDTO.getFilterPlantId()+"'");
    	query.append("),'0')result");
    	query.append("from dual");
    	query.append("UNION ALL");
  
    	query.append("SELECT ");
    	query.append("'02'AS ID");
    	query.append(",'Plan'month");
    	query.append(",NVL((");
    	query.append("SELECT y_plan  ");
    	query.append("FROM TAKPIMLOCDN x");
        query.append("WHERE x.comp_no='"+maBmMonthLineChartDTO.getCompNo()+"'");
        query.append("AND x.yyyymm='"+maBmMonthLineChartDTO.getFilterWrkDate()+"'");
        query.append("AND x.KPI_MPOINT='BD'");
        query.append("AND x.plant='"+maBmMonthLineChartDTO.getFilterPlantId()+"'");
    	query.append("),'0')result");
    	query.append("from dual");

    return getJdbcTemplate().queryForList(query.toString());

    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", maBmMonthLineChartDTO.getCompNo());
        query.getAndQuery("x.yyyymm", maBmMonthLineChartDTO.getFilterWrkDate());
        query.getAndQuery("x.plant", maBmMonthLineChartDTO.getFilterPlantId());
        
        return query.toString();
    }
    
    /**
     * 월간BD find grid
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return List
     */
    public List findDetailList(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT ");
        query.append("       (SELECT y.description FROM TAEQCTG y where x.eqctg_id=y.eqctg_id)description,");
        query.append("       NVL(x.m_stoptime,0) time,");
        query.append("       NVL(x.m_stopfreq,0) freq,");
        query.append("       NVL(x.ratio,0) bdrate");
        query.append("FROM TAKPIMLOCCTGDN x");

        query.append(" WHERE 1=1");
        query.append("AND x.eqloc_id='"+maBmMonthLineChartDTO.getEqlocId()+"'");
        query.append(this.getWhere(maBmMonthLineChartDTO));
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 월간BD find grid
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return List
     */
    public List findDailyList(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String lang = maBmMonthLineChartDTO.getUserLang();

        query.append("SELECT");
        query.append("       ROWNUM,");
        query.append("       location,");
        query.append("       equipment,");
        query.append("       title,");
        query.append("       cause,");
        query.append("       remedy,");
        query.append("       minusTime");
        query.append("FROM");
        query.append("(");
        query.append("     SELECT ");
        query.append("     (SELECT TO_CHAR(WM_CONCAT((SELECT aa.description FROM TAEQLOC aa WHERE aa.comp_no = a.comp_no AND aa.eqloc_id = b.eqloc_id)))                                ");
        query.append("                 FROM TAWOEQUIP a, TAEQUIPMENT b                                        ");
        query.append("                 WHERE a.comp_no = b.comp_no                                            ");
        query.append("                     AND a.equip_id = b.equip_id                                        ");
        query.append("                     AND a.wkor_id = x.wkor_id                                        ");
        query.append("                     AND a.comp_no = x.comp_no                                        ");
        query.append("                 GROUP By a.comp_no, a.wkor_id    )                     AS location,");
        query.append("     (SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)                               ");
        query.append("                 FROM TAWOEQUIP a, TAEQUIPMENT b                                        ");
        query.append("                 WHERE a.comp_no = b.comp_no                                            ");
        query.append("                     AND a.equip_id = b.equip_id                                        ");
        query.append("                     AND a.wkor_id = x.wkor_id                                        ");
        query.append("                     AND a.comp_no = x.comp_no                                        ");
        query.append("                 GROUP By a.comp_no, a.wkor_id    )                     AS equipment,");
        query.append("                 x.description title,");
        query.append("                 (SELECT (SELECT 																																");
        query.append("       						(select b.key_name																												");
        query.append("            						from talang b																												");
        query.append("            						where  b.lang = '"+lang+"'																									");
        query.append("            						and c1.key_type = b.key_type																								");
        query.append("            						and c1.key_no   = b.key_no)	description																						");
        query.append("							FROM TAFAILURE c1 WHERE c1.failure_id=c.mo_cd) FROM TAWOFAIL c WHERE x.comp_no=c.comp_no AND x.wkor_id = c.wkor_id ) cause,			");
        query.append("                 (SELECT (SELECT 																																");
        query.append("       						(select b.key_name																												");
        query.append("            						from talang b																												");
        query.append("            						where  b.lang = '"+lang+"'																									");
        query.append("            						and c1.key_type = b.key_type																								");
        query.append("            						and c1.key_no   = b.key_no)	description																						");
        query.append("							FROM TAFAILURE c1 WHERE c1.failure_id=c.re_cd) FROM TAWOFAIL c WHERE x.comp_no=c.comp_no AND x.wkor_id = c.wkor_id ) remedy,		");
        query.append("                y.lndn_work_time minusTime		");
        query.append("      FROM TAWORKORDER x, TAWOFAIL y				");
        query.append("      WHERE x.wkor_id= y.wkor_id					");
        query.append("      AND x.comp_no = y.comp_no					");
        query.append("      AND y.lndn_work_time is not null			");
        query.append("      AND x.comp_no='"+maBmMonthLineChartDTO.getCompNo()+"'");
        query.append("		AND x.wkor_id in (SELECT a.wkor_id			");
        query.append("				FROM TAWOEQUIP a, TAEQUIPMENT b 	");
        query.append("				WHERE a.comp_no = b.comp_no			");
        query.append("				AND a.equip_id = b.equip_id			");
        query.append("				AND a.comp_no = x.comp_no			");
        query.getEqLocLevelQuery("b.eqloc_id", maBmMonthLineChartDTO.getEqlocId(), "", maBmMonthLineChartDTO.getCompNo());
        query.append("						)							");
//        query.getEqLocLevelQuery("x.eqloc_id", maBmMonthLineChartDTO.getEqlocId(), "", maBmMonthLineChartDTO.getCompNo());
//        query.append("      AND x.eqloc_id='"+maBmMonthLineChartDTO.getEqlocId()+"'");
        query.append("      ORDER BY y.lndn_work_time desc");
        query.append(")b ");
        query.append("WHERE rownum<=5");


        
        return getJdbcTemplate().queryForList(query.toString());
    }
}