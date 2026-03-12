package enhance.dymos.makpi.mamonitoring.dao.oraImpl;

import java.util.ArrayList;
import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.DateUtil;
import common.util.QueryBuffer;
import enhance.dymos.makpi.mamonitoring.dao.MaMonitoringDAO;
import enhance.dymos.makpi.mamonitoring.dto.MaMonitoringCommonDTO;

/**
 * 체코 레포트 DAO
 * @author  kim21017
 * @version $Id: MaMonitoringDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maMonitoringDAOTarget"
 * @spring.txbn id="maMonitoringDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMonitoringDAOOraImpl extends BaseJdbcDaoSupportOra implements MaMonitoringDAO
{
	/**
     * 월간BD find grid
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findPmList(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {	
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT");
        query.append(" x.kpi_mpoint type,");
        query.append(" x.y_actual yearResult,");
        query.append(" x.y_plan yearPlan,");
        query.append(" x.m_plan monthPlan,");
        query.append(" x.m_actual monthResult,");
        query.append(" x.m_diff monthGap,");
        query.append(" x.acm_plan sumPlan,");
        query.append(" x.acm_actual sumResult,");
        query.append(" x.acm_diff sumGap");
        query.append(" FROM TAKPIMMPOINT x");
        query.append(" WHERE 1=1");
        query.append(" AND kpi_mpoint='BD'");

        query.append(this.getWhere(maMonitoringCommonDTO));
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 월간BD find chartwfww
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findPmChart(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {List listMonth = new ArrayList();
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
    	query.append("SELECT m_actual  ");
    	query.append("FROM TAKPIMMPOINT x");
        query.append("WHERE x.comp_no='"+maMonitoringCommonDTO.getCompNo()+"'");
        query.append("AND (substr(x.yyyymm,0,4))='"+DateUtil.getYear()+DateUtil.getMonth()+"'");
        query.append("AND x.KPI_MPOINT='BD'");
        query.append("AND x.plant='"+maMonitoringCommonDTO.getFilterPlantId()+"'");
        query.append("AND (substr(x.yyyymm,-2))='"+listMonth2.get(i).toString()+"'");
    	query.append("),'0')result");
    	query.append(",NVL((");
    	query.append("SELECT m_plan ");
    	query.append("FROM TAKPIMMPOINT x");
        query.append("WHERE x.comp_no='"+maMonitoringCommonDTO.getCompNo()+"'");
        query.append("AND (substr(x.yyyymm,0,4))='"+DateUtil.getYear()+DateUtil.getMonth()+"'");
        query.append("AND x.KPI_MPOINT='BD'");
        query.append("AND x.plant='"+maMonitoringCommonDTO.getFilterPlantId()+"'");
        query.append("AND (substr(x.yyyymm,-2))='"+listMonth2.get(i).toString()+"'");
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
     * 연간BD find chartwfww
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findYearChart(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

  
    	query.append("SELECT ");
    	query.append("'01'AS ID");
    	query.append(",'Actual'month");
    	query.append(",NVL((");
    	query.append("SELECT y_actual  ");
    	query.append("FROM TAKPIMMPOINT x");
        query.append("WHERE x.comp_no='"+maMonitoringCommonDTO.getCompNo()+"'");
        query.append("AND x.yyyymm='"+DateUtil.getYear()+DateUtil.getMonth().replace("-", "") +"'");
        query.append("AND x.KPI_MPOINT='BD'");
        query.append("AND x.plant='"+maMonitoringCommonDTO.getFilterPlantId()+"'");
    	query.append("),'0')result");
    	query.append("from dual");
    	query.append("UNION ALL");
  
    	query.append("SELECT ");
    	query.append("'02'AS ID");
    	query.append(",'Plan'month");
    	query.append(",NVL((");
    	query.append("SELECT y_plan  ");
    	query.append("FROM TAKPIMMPOINT x");
        query.append("WHERE x.comp_no='"+maMonitoringCommonDTO.getCompNo()+"'");
        query.append("AND x.yyyymm='"+DateUtil.getYear()+DateUtil.getMonth().replace("-", "")+"'");
        query.append("AND x.KPI_MPOINT='BD'");
        query.append("AND x.plant='"+maMonitoringCommonDTO.getFilterPlantId()+"'");
    	query.append("),'0')result");
    	query.append("from dual");

    return getJdbcTemplate().queryForList(query.toString());

    }
    
    /**
     * 월간BD find grid
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findDetailList(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT  ");
        query.append("''                                            seqNo,     ");
        query.append("       MAX(y.description)line, ");
        query.append("       NVL(SUM(x.m_stoptime),'0')bdtime, ");
        query.append("       NVL(SUM(x.m_stopfreq),'0')||'%' bdrate ");
        query.append("FROM  TAKPIMLOCCTGDN x, TAEQLOC y ");
        query.append("WHERE x.eqloc_id(+)=y.eqloc_id ");
        query.append(this.getWhere(maMonitoringCommonDTO));
        query.append("group by x.eqloc_id ");


        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findList(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT x.comp_no compNo,					");
        query.append("		x.yyyymm yyyymm,					");
        query.append("		x.plant plant,						");
        query.append("		x.eqloc_id eqlocId,					");
        query.append("		(SELECT description					");
        query.append("		  FROM TAEQLOC						");
        query.append("		WHERE eqloc_id = x.eqloc_id			");
        query.append("		AND comp_no = x.comp_no) eqLocDesc,	");
        query.append("		x.ma_worktime workHour,				");
        query.append("		x.ma_repairfreq bdFreqTotal,		");
        query.append("		x.ma_stopfreq bdFreqStop,			");
        query.append("		x.ma_repairtime bdTimeTotal,		");
        query.append("		x.mtbf mtbf,						");
        query.append("		x.mttr mttr,						");
        query.append("		x.mtba mtba							");
        query.append("FROM TAKPIMLOCDN x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maMonitoringCommonDTO));
        query.append("ORDER bY x.eqloc_id						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     * @throws Exception 
     */
    public List findList3(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception
    {
    	String year  = DateUtil.getDate().substring(0, 4);
        String month = DateUtil.getDate().substring(4, 6);   
        
        String lastDay = DateUtil.getLastDayOfMonth(year, month);
        

        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT ");
        query.append("       'Inspection'separation , ");
        query.append("       b.monthplan,  ");
        query.append("       b.monthresult,  ");
        query.append("       ROUND((NVL( monthresult / NULLIF( monthplan, 0 ), 0 ))*100,2)||'%' monthach,  ");
        query.append("       b.weekplan,  ");
        query.append("       b.weekresult,  ");
        query.append("       ROUND((NVL(weekresult / NULLIF( weekplan, 0 ), 0 ))*100,2)||'%' weekach,  ");
        query.append("       b.dayplan,  ");
        query.append("       b.dayresult,  ");
        query.append("       ROUND((NVL(dayresult / NULLIF( dayplan, 0 ), 0 ))*100,2)||'%' dayach ");
        query.append("from ( ");
        query.append("       select ");
        query.append("             ( ");
        query.append("             select count(*) From TAWORKORDER  ");
        query.append("             where wo_type='PMI'  ");
        query.append("             and wkor_date >="+DateUtil.getDate().substring(0, 6)+"01 ");
        query.append("             and wkor_date <= "+DateUtil.getDate().substring(0, 6)+lastDay+" ");
        query.append("             ) monthPlan, ");
        query.append("             ( ");
        query.append("             select count(*) From TAWORKORDER  ");
        query.append("             where wo_type='PMI'  ");
        query.append("             and wkor_date >="+DateUtil.getDate().substring(0, 6)+"01 ");
        query.append("             and wkor_date <= "+DateUtil.getDate().substring(0, 6)+lastDay+" ");
        query.append("             and wo_status='C' ");
        query.append("             ) monthResult, ");
        query.append("             ( ");
        query.append("             select count(*) From TAWORKORDER  ");
        query.append("             where wo_type='PMI'  ");
        query.append("             and wkor_date >=to_char( sysdate-( (select to_char(sysdate,'D') from dual) -2 ), 'yyyymmdd'    ) ");
        query.append("             and wkor_date <= to_char( sysdate-( (select to_char(sysdate,'D') from dual) -2 )+4, 'yyyymmdd'    ) ");
        query.append("             ) weekPlan, ");
        query.append("             ( ");
        query.append("             select count(*) From TAWORKORDER  ");
        query.append("             where wo_type='PMI'  ");
        query.append("             and wkor_date >=to_char( sysdate-( (select to_char(sysdate,'D') from dual) -2 ), 'yyyymmdd'    ) ");
        query.append("             and wkor_date <= to_char( sysdate-( (select to_char(sysdate,'D') from dual) -2 )+4, 'yyyymmdd'    ) ");
        query.append("             and wo_status='C' ");
        query.append("             ) weekResult, ");
        query.append("             ( ");
        query.append("             select count(*) From TAWORKORDER  ");
        query.append("             where wo_type='PMI'  ");
        query.append("             and wkor_date ="+DateUtil.getDate()+" ");
        query.append("             ) dayPlan, ");
        query.append("             ( ");
        query.append("             select count(*) From TAWORKORDER  ");
        query.append("             where wo_type='PMI'  ");
        query.append("             and wkor_date ="+DateUtil.getDate()+" ");
        query.append("             and wo_status='C' ");
        query.append("             ) dayResult ");
        query.append("from dual ");
        query.append(")b ");

        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     * @throws Exception 
     */
    public List findPmwList(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception
    {
    	String year  = DateUtil.getDate().substring(0, 4);
        String month = DateUtil.getDate().substring(4, 6);   
        
        String lastDay = DateUtil.getLastDayOfMonth(year, month);
        

        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT ");
        query.append("       'Work'separation , ");
        query.append("       b.yearplan,  ");
        query.append("       b.yearresult,  ");
        query.append("       ROUND((NVL( yearresult / NULLIF( yearplan, 0 ), 0 ))*100,2)||'%' yearach,  ");
        query.append("       b.monthplan,  ");
        query.append("       b.monthresult,  ");
        query.append("       ROUND((NVL( monthresult / NULLIF( monthplan, 0 ), 0 ))*100,2)||'%' monthach,  ");
        query.append("       b.weekplan,  ");
        query.append("       b.weekresult,  ");
        query.append("       ROUND((NVL(weekresult / NULLIF( weekplan, 0 ), 0 ))*100,2)||'%' weekach  ");
        query.append("from ( ");
        query.append("       select ");
        query.append("             ( ");
        query.append("             select count(*) From TAWORKORDER  ");
        query.append("             where wo_type='PMW'  ");
        query.append("             and wkor_date >="+DateUtil.getYear()+"0101 ");
        query.append("             and wkor_date <= "+DateUtil.getYear()+"1231 ");
        query.append("             ) yearPlan, ");
        query.append("             ( ");
        query.append("             select count(*) From TAWORKORDER  ");
        query.append("             where wo_type='PMW'  ");
        query.append("             and wkor_date >="+DateUtil.getYear()+"0101 ");
        query.append("             and wkor_date <= "+DateUtil.getYear()+"1231 ");
        query.append("             and wo_status='C' ");
        query.append("             ) yearResult, ");
        query.append("             ( ");
        query.append("             select count(*) From TAWORKORDER  ");
        query.append("             where wo_type='PMW'  ");
        query.append("             and wkor_date >="+DateUtil.getDate().substring(0, 6)+"01 ");
        query.append("             and wkor_date <= "+DateUtil.getDate().substring(0, 6)+lastDay+" ");
        query.append("             ) monthPlan, ");
        query.append("             ( ");
        query.append("             select count(*) From TAWORKORDER  ");
        query.append("             where wo_type='PMW'  ");
        query.append("             and wkor_date >="+DateUtil.getDate().substring(0, 6)+"01 ");
        query.append("             and wkor_date <= "+DateUtil.getDate().substring(0, 6)+lastDay+" ");
        query.append("             and wo_status='C' ");
        query.append("             ) monthResult, ");
        query.append("             ( ");
        query.append("             select count(*) From TAWORKORDER  ");
        query.append("             where wo_type='PMW'  ");
        query.append("             and wkor_date >=to_char( sysdate-( (select to_char(sysdate,'D') from dual) -2 ), 'yyyymmdd'    ) ");
        query.append("             and wkor_date <= to_char( sysdate-( (select to_char(sysdate,'D') from dual) -2 )+4, 'yyyymmdd'    ) ");
        query.append("             ) weekPlan, ");
        query.append("             ( ");
        query.append("             select count(*) From TAWORKORDER  ");
        query.append("             where wo_type='PMW'  ");
        query.append("             and wkor_date >=to_char( sysdate-( (select to_char(sysdate,'D') from dual) -2 ), 'yyyymmdd'    ) ");
        query.append("             and wkor_date <= to_char( sysdate-( (select to_char(sysdate,'D') from dual) -2 )+4, 'yyyymmdd'    ) ");
        query.append("             and wo_status='C' ");
        query.append("             ) weekResult ");
        query.append("from dual ");
        query.append(")b ");

        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * mttr  find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findMttrChart(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT									");
        query.append("		NVL(x.mttr,0) cnt,					");
        query.append("		(SELECT description					");
        query.append("		  FROM TAEQLOC						");
        query.append("		WHERE eqloc_id = x.eqloc_id			");
        query.append("		AND comp_no = x.comp_no) eqLoc		");
        query.append("FROM TAKPIMLOCDN x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maMonitoringCommonDTO));
        query.append("ORDER bY x.eqloc_id						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * mtbf find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findMtbfChart(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT									");
        query.append("		NVL(x.mtbf,0) cnt,					");
        query.append("		(SELECT description					");
        query.append("		  FROM TAEQLOC						");
        query.append("		WHERE eqloc_id = x.eqloc_id			");
        query.append("		AND comp_no = x.comp_no) eqLoc		");
        query.append("FROM TAKPIMLOCDN x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maMonitoringCommonDTO));
        query.append("ORDER bY x.eqloc_id						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * mtbf find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     * @throws Exception 
     */
    public List findDinspChart(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        for(int i=1; i<=Integer.parseInt(DateUtil.getLastDayOfMonth(DateUtil.getYear(), DateUtil.getMonth())) ; i++)
        {
        	String date="";
        	if(i<10)
        	{
        		date = "0"+ String.valueOf(i);
        	}
        	else
        	{
        		date = String.valueOf(i);
        	}
        	String today = DateUtil.getYear()+DateUtil.getMonth()+date;
        	query.append("SELECT ");
        	query.append("'"+date+"'YYYYMMDD, ");
        	query.append("'100'dayPlan, ");
        	query.append("ROUND((NVL(dayresult / NULLIF( dayplan, 0 ), 0 ))*100,2)dayResult ");
        	query.append("FROM ");
        	query.append("( ");
        	query.append("select COUNT(*) dayPlan ");
        	query.append("FROM TAWORKORDER x ");
        	query.append("WHERE x.wkor_date='"+today+"' ");
        	query.append("  AND x.wo_type='PMI'  ");
        	query.append("), ");
        	query.append("( ");
        	query.append("select COUNT(*) dayResult ");
        	query.append("FROM TAWORKORDER x ");
        	query.append("WHERE x.wkor_date='"+today+"' ");
        	query.append("AND x.wo_status='C' ");
        	query.append("  AND x.wo_type='PMI'  ");
        	query.append(") ");

        	if(Integer.parseInt(DateUtil.getLastDayOfMonth(DateUtil.getYear(), DateUtil.getMonth()))!=i)
        	{
        		query.append("UNION ALL ");

        	}
        }

        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * mtbf find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     * @throws Exception 
     */
    public List findPmwChart(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        for(int i=1; i<=12 ; i++)
        {
        	String month="";
        	if(i<10)
        	{
        		month = "0"+ String.valueOf(i);
        	}
        	else
        	{
        		month = String.valueOf(i);
        	}
        	String today = DateUtil.getYear()+month;
        	query.append("SELECT ");
        	query.append("'"+month+"'YYYYMM, ");
        	query.append("monthplan monthplan, ");
        	query.append("monthresult monthResult ");
        	query.append("FROM ");
        	query.append("( ");
        	query.append("select COUNT(*) monthPlan ");
        	query.append("FROM TAWORKORDER x ");
        	query.append("WHERE x.wkor_date>='"+today+"01' ");
        	query.append("  AND x.wkor_date<='"+today+DateUtil.getLastDayOfMonth(DateUtil.getYear(), month)+"' ");
        	query.append("  AND x.wo_type='PMW'  ");
        	query.append("), ");
        	query.append("( ");
        	query.append("select COUNT(*) monthResult ");
        	query.append("FROM TAWORKORDER x ");
        	query.append("WHERE x.wkor_date>='"+today+"01' ");
        	query.append("  AND x.wkor_date<='"+today+DateUtil.getLastDayOfMonth(DateUtil.getYear(), month)+"'");
        	query.append("AND x.wo_status='C' ");
        	query.append("  AND x.wo_type='PMW'  ");
        	query.append(") ");

        	if(12!=i)
        	{
        		query.append("UNION ALL ");

        	}
        }

        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    
    /**
     * find Schedule
     * @author  kim21017
     * @version $Id: MaWoMonthWoListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoMonthWoCommonDTO
     * @return List
     */
    public String[][] findSchedule(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        String total   = "T";
        String completed = "C";
        String incomplete = "P";

        query.append("SELECT x.tday 								day,						");
        query.append("		 CEIL((TO_NUMBER(SUBSTRB(x.tday, -2, 2)) + 7						");
        query.append("		 - to_number(TO_CHAR(TO_DATE(x.tday,'YYYYMMDD'),'D')))/7) week,		");
        query.append("		 x.dow 									dow,						");
        query.append("		 SUM(DECODE(y.woStatus,'"+total+"',1,0)) 		tCnt,				");
        query.append("		 SUM(DECODE(y.woStatus,'"+completed+"',1,0)) 	cCnt,				");
        query.append("		 SUM(DECODE(y.woStatus,'"+incomplete+"',1,0)) 	pCnt				");
        query.append(" FROM TADAY x, (															");
        query.append("					SELECT x.wkor_date				startDate,				");
        query.append("							'"+total+"'				woStatus				");
        query.append("					FROM TAWORKORDER x										");
        query.append("					WHERE 1=1												");
        query.append("  AND substr(x.wkor_date,0,6) = '"+DateUtil.getYear()+DateUtil.getMonth()+"'									");
        query.append("					UNION ALL												");
        query.append("					SELECT x.wkor_date				startDate,				");
        query.append("							'"+completed+"'			woStatus				");
        query.append("					FROM TAWORKORDER x										");
        query.append("					WHERE 1=1												");
        query.append("  AND substr(x.wkor_date,0,6) = '"+DateUtil.getYear()+DateUtil.getMonth()+"'									");
        query.append("  AND  x.wo_status = 'C' ");

        query.append("					UNION ALL												");
        query.append("					SELECT x.wkor_date				startDate,				");
        query.append("							'"+incomplete+"'		woStatus				");
        query.append("					FROM TAWORKORDER x										");
        query.append("					WHERE 1=1												");
        query.append("  AND substr(x.wkor_date,0,6) = '"+DateUtil.getYear()+DateUtil.getMonth()+"'									");
        query.append("  AND  x.wo_status = 'P' ");

        query.append("				) y															");
        query.append("WHERE x.tday = y.startDate(+)												");
        query.append("  AND substr(x.tday,0,6) = '"+DateUtil.getYear()+DateUtil.getMonth()+"'									");
        query.append("GROUP BY x.tday, x.week,x.dow												");
        query.append("ORDER BY x.tday															");
        
        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.toStringArray(resultList);
    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", maMonitoringCommonDTO.getCompNo());
        query.getAndQuery("x.yyyymm", DateUtil.getYear()+DateUtil.getMonth().replace("-", "")) ;
        query.getAndQuery("x.plant", maMonitoringCommonDTO.getFilterPlantId());
        
        return query.toString();
    }
}