package enhance.dymos.makpi.mabmyear.dao.sqlImpl;

import java.util.ArrayList;
import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.mabmyear.dao.MaBmYearChartDAO;
import enhance.dymos.makpi.mabmyear.dto.MaBmYearChartDTO;

/**
 * 예방점검경향분석 DAO
 * @author  kim21017
 * @version $Id: MaBmYearChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maBmYearChartDAOTarget"
 * @spring.txbn id="maBmYearChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaBmYearChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaBmYearChartDAO
{
    /**
     * B/D Time find grid
     * @author  kim21017
     * @version $Id: MaBmYearChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmYearChartDTO
     * @return List
     */
    public List findPmList(MaBmYearChartDTO maBmYearChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT					");
        query.append("    eqLocDesc type,		");
        query.append("    SUM(january)january,	");
        query.append("    SUM(february)february,");
        query.append("    SUM(march)march,		");
        query.append("    SUM(april)april,		");
        query.append("    SUM(may)may,			");
        query.append("    SUM(june)june,		");
        query.append("    SUM(july)july,		");
        query.append("    SUM(august)august,	");
        query.append("    SUM(september)september,	");
        query.append("    SUM(october)october,		");
        query.append("    SUM(november)november,	");
        query.append("    SUM(december)december		");
        query.append("FROM			");
        query.append("(				");
        query.append("SELECT		");
        query.append("		(SELECT description                                            		");
        query.append("         FROM TAEQLOC                                               		");
        query.append("        WHERE comp_no = x.comp_no                                   		");
        query.append("          AND eqloc_id = x.eqloc_id) eqLocDesc,							");
        query.append("      CASE RIGHT(x.yyyymm,2) WHEN '01' THEN ma_stoptime END january,		");
        query.append("      CASE RIGHT(x.yyyymm,2) WHEN '02' THEN ma_stoptime END february,		");
        query.append("      CASE RIGHT(x.yyyymm,2) WHEN '03' THEN ma_stoptime END march,		");
        query.append("      CASE RIGHT(x.yyyymm,2) WHEN '04' THEN ma_stoptime END april,		");
        query.append("      CASE RIGHT(x.yyyymm,2) WHEN '05' THEN ma_stoptime END may,			");
        query.append("      CASE RIGHT(x.yyyymm,2) WHEN '06' THEN ma_stoptime END june,			");
        query.append("      CASE RIGHT(x.yyyymm,2) WHEN '07' THEN ma_stoptime END july,			");
        query.append("      CASE RIGHT(x.yyyymm,2) WHEN '08' THEN ma_stoptime END august,		");
        query.append("      CASE RIGHT(x.yyyymm,2) WHEN '09' THEN ma_stoptime END september,	");
        query.append("      CASE RIGHT(x.yyyymm,2) WHEN '10' THEN ma_stoptime END october,		");
        query.append("      CASE RIGHT(x.yyyymm,2) WHEN '11' THEN ma_stoptime END november,		");
        query.append("      CASE RIGHT(x.yyyymm,2) WHEN '12' THEN ma_stoptime END december,		");
        query.append("      x.eqloc_id				");
        query.append("FROM TAKPIMLOCDN x			");
        query.append("WHERE 1=1						");
        query.append(this.getWhere(maBmYearChartDTO));
        query.append(")b							");
        query.append("GROUP BY b.eqlocdesc			");
        query.append("ORDER BY eqlocdesc asc		");


      
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    
    /**
     * B/D Rate find grid
     * @author  kim21017
     * @version $Id: MaBmYearChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmYearChartDTO
     * @return List
     */
    public List findRateList(MaBmYearChartDTO maBmYearChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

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
        
        query.append("SELECT");
        query.append("'Result' as type");
        for(int i=0; i<12; i++)
        {
            query.append(",ISNULL(																		");
            query.append("	(SELECT m_actual															");
            query.append("	   FROM TAKPIMMPOINT x														");
            query.append("	  WHERE x.comp_no ='"+maBmYearChartDTO.getCompNo()+"'						");
            query.append("		AND (SUBSTRING(x.yyyymm,1,4)) ='"+maBmYearChartDTO.getFilterYyyy()+"'	");
            query.append("		AND x.KPI_MPOINT ='BD'													");
            query.append("		AND x.plant ='"+maBmYearChartDTO.getFilterPlantId()+"'					");
            query.append("		AND (RIGHT(x.yyyymm,2)) ='"+listMonth2.get(i).toString()+"'				");
            query.append("	),'0')+'%'"+listMonth.get(i).toString()+"									");
        }
        query.append("UNION ALL");
        query.append("SELECT");
        query.append("'Target' as type");
        for(int i=0; i<12; i++)
        {
            query.append(",ISNULL(																		");
            query.append("	(SELECT m_plan																");
            query.append("	   FROM TAKPIMMPOINT x														");
            query.append("	  WHERE x.comp_no ='"+maBmYearChartDTO.getCompNo()+"'						");
            query.append("		AND (SUBSTRING(x.yyyymm,1,4)) ='"+maBmYearChartDTO.getFilterYyyy()+"'	");
            query.append("		AND x.KPI_MPOINT ='BD'													");
            query.append("		AND x.plant ='"+maBmYearChartDTO.getFilterPlantId()+"'					");
            query.append("		AND (RIGHT(x.yyyymm,2)) ='"+listMonth2.get(i).toString()+"'				");
            query.append("	),'0')+'%'"+listMonth.get(i).toString()+"									");
        }
            
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * 예방점검경향분석 find chartwfww
     * @author  kim21017
     * @version $Id: MaBmYearChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmYearChartDTO
     * @return List
     */
    public List findPmChart(MaBmYearChartDTO maBmYearChartDTO)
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
        
        QuerySqlBuffer query = new QuerySqlBuffer();

        for(int i=0; i<12; i++)
        {
        	query.append("SELECT ");
        	query.append("	'"+i+1+"'AS ID																		");
        	query.append("	,'"+listMonth.get(i).toString()+"'month												");
        	query.append("	,ISNULL((																			");
        	query.append("			SELECT m_actual  															");
        	query.append("			  FROM TAKPIMMPOINT x														");
            query.append("			 WHERE x.comp_no ='"+maBmYearChartDTO.getCompNo()+"'						");
            query.append("			   AND (SUBSTRING(x.yyyymm,1,4)) ='"+maBmYearChartDTO.getFilterYyyy()+"'	");
            query.append("			   AND x.KPI_MPOINT ='BD'													");
            query.append("			   AND x.plant ='"+maBmYearChartDTO.getFilterPlantId()+"'					");
            query.append("			   AND (RIGHT(x.yyyymm,2)) ='"+listMonth2.get(i).toString()+"'				");
        	query.append("			),'0')result																");
        	query.append("	,ISNULL((																			");
        	query.append("			SELECT m_plan 																");
        	query.append("			  FROM TAKPIMMPOINT x														");
            query.append("			 WHERE x.comp_no ='"+maBmYearChartDTO.getCompNo()+"'						");
            query.append("			   AND (SUBSTRING(x.yyyymm,1,4)) ='"+maBmYearChartDTO.getFilterYyyy()+"'	");
            query.append("			   AND x.KPI_MPOINT ='BD'													");
            query.append("			   AND x.plant ='"+maBmYearChartDTO.getFilterPlantId()+"'					");
            query.append("			   AND (RIGHT(x.yyyymm,2)) ='"+listMonth2.get(i).toString()+"'				");
        	query.append("	),'0')target																		");
        	
        	if(i!=11)
        	{
        		query.append("UNION ALL");
        	}
        	

        }
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaBmYearChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmYearChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaBmYearChartDTO maBmYearChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", maBmYearChartDTO.getCompNo());
        query.getAndQuery("x.plant", maBmYearChartDTO.getFilterPlantId());
        query.getAndQuery("(SUBSTRING(x.yyyymm,1,4))", maBmYearChartDTO.getFilterYyyy());

        return query.toString();
    }
    
}