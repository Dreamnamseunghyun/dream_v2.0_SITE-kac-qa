package enhance.dymos.makpi.mabmyear.dao.oraImpl;

import java.util.ArrayList;
import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class MaBmYearChartDAOOraImpl extends BaseJdbcDaoSupportOra implements MaBmYearChartDAO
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
        QueryBuffer query = new QueryBuffer();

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
        query.append("(SELECT description                                            		");
        query.append("           FROM TAEQLOC                                               ");
        query.append("          WHERE comp_no = x.comp_no                                   ");
        query.append("            AND eqloc_id = x.eqloc_id)eqLocDesc,						");
        query.append("            DECODE(substr(x.yyyymm,-2),'01',ma_stoptime)january,		");
        query.append("            DECODE(substr(x.yyyymm,-2),'02',ma_stoptime)february,		");
        query.append("            DECODE(substr(x.yyyymm,-2),'03',ma_stoptime)march,		");
        query.append("            DECODE(substr(x.yyyymm,-2),'04',ma_stoptime)april,		");
        query.append("            DECODE(substr(x.yyyymm,-2),'05',ma_stoptime)may,			");
        query.append("            DECODE(substr(x.yyyymm,-2),'06',ma_stoptime)june,			");
        query.append("            DECODE(substr(x.yyyymm,-2),'07',ma_stoptime)july,			");
        query.append("            DECODE(substr(x.yyyymm,-2),'08',ma_stoptime)august,		");
        query.append("            DECODE(substr(x.yyyymm,-2),'09',ma_stoptime)september,	");
        query.append("            DECODE(substr(x.yyyymm,-2),'10',ma_stoptime)october,		");
        query.append("            DECODE(substr(x.yyyymm,-2),'11',ma_stoptime)november,		");
        query.append("            DECODE(substr(x.yyyymm,-2),'12',ma_stoptime)december,		");
        query.append("            x.eqloc_id		");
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
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT");
        query.append("'Result' as type");
        
        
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
        
        for(int i=0; i<12; i++)
        {
            query.append(",NVL(");
            query.append("(");
            query.append("SELECT m_actual ");
            query.append("FROM TAKPIMMPOINT x");
            query.append("WHERE x.comp_no='"+maBmYearChartDTO.getCompNo()+"'");
            query.append("AND (substr(x.yyyymm,0,4))='"+maBmYearChartDTO.getFilterYyyy()+"'");
            query.append("AND x.KPI_MPOINT='BD'");
            query.append("AND x.plant='"+maBmYearChartDTO.getFilterPlantId()+"'");
            query.append("AND (substr(x.yyyymm,-2))='"+listMonth2.get(i).toString()+"'");
            query.append("),'0')||'%'"+listMonth.get(i).toString()+"");
        }

        query.append("FROM dual");
        query.append("UNION ALL");
        query.append("SELECT");
        query.append("'Target' as type");
        for(int i=0; i<12; i++)
        {
            query.append(",NVL(");
            query.append("(");
            query.append("SELECT m_plan ");
            query.append("FROM TAKPIMMPOINT x");
            query.append("WHERE x.comp_no='"+maBmYearChartDTO.getCompNo()+"'");
            query.append("AND (substr(x.yyyymm,0,4))='"+maBmYearChartDTO.getFilterYyyy()+"'");
            query.append("AND x.KPI_MPOINT='BD'");
            query.append("AND x.plant='"+maBmYearChartDTO.getFilterPlantId()+"'");
            query.append("AND (substr(x.yyyymm,-2))='"+listMonth2.get(i).toString()+"'");
            query.append("),'0')||'%'"+listMonth.get(i).toString()+"");
        }
        query.append("FROM dual");
            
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
        
        QueryBuffer query = new QueryBuffer();

        for(int i=0; i<12; i++)
        {
        	query.append("SELECT ");
        	query.append("'"+i+1+"'AS ID");
        	query.append(",'"+listMonth.get(i).toString()+"'month");
        	query.append(",NVL((");
        	query.append("SELECT m_actual  ");
        	query.append("FROM TAKPIMMPOINT x");
            query.append("WHERE x.comp_no='"+maBmYearChartDTO.getCompNo()+"'");
            query.append("AND (substr(x.yyyymm,0,4))='"+maBmYearChartDTO.getFilterYyyy()+"'");
            query.append("AND x.KPI_MPOINT='BD'");
            query.append("AND x.plant='"+maBmYearChartDTO.getFilterPlantId()+"'");
            query.append("AND (substr(x.yyyymm,-2))='"+listMonth2.get(i).toString()+"'");
        	query.append("),'0')result");
        	query.append(",NVL((");
        	query.append("SELECT m_plan ");
        	query.append("FROM TAKPIMMPOINT x");
            query.append("WHERE x.comp_no='"+maBmYearChartDTO.getCompNo()+"'");
            query.append("AND (substr(x.yyyymm,0,4))='"+maBmYearChartDTO.getFilterYyyy()+"'");
            query.append("AND x.KPI_MPOINT='BD'");
            query.append("AND x.plant='"+maBmYearChartDTO.getFilterPlantId()+"'");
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
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", maBmYearChartDTO.getCompNo());
        query.getAndQuery("x.plant", maBmYearChartDTO.getFilterPlantId());
        query.getAndQuery("(substr(x.yyyymm,0,4))", maBmYearChartDTO.getFilterYyyy());

        return query.toString();
    }
    
}