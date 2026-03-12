package enhance.dymos.makpi.mabmmonth.dao.sqlImpl;

import java.util.ArrayList;
import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.mabmmonth.dao.MaBmMonthChartDAO;
import enhance.dymos.makpi.mabmmonth.dto.MaBmMonthChartDTO;

/**
 * 월간BD DAO
 * @author  kim21017
 * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maBmMonthChartDAOTarget"
 * @spring.txbn id="maBmMonthChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaBmMonthChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaBmMonthChartDAO
{
    /**
     * 월간BD find grid
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthChartDTO
     * @return List
     */
    public List findPmList(MaBmMonthChartDTO maBmMonthChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT						");
        query.append(" 		x.kpi_mpoint type,		");
        query.append(" 		x.y_actual yearResult,	");
        query.append(" 		x.y_plan yearPlan,		");
        query.append(" 		x.m_plan monthPlan,		");
        query.append(" 		x.m_actual monthResult,	");
        query.append(" 		x.m_diff monthGap,		");
        query.append(" 		x.acm_plan sumPlan,		");
        query.append(" 		x.acm_actual sumResult,	");
        query.append(" 		x.acm_diff sumGap		");
        query.append("  FROM TAKPIMMPOINT x			");
        query.append(" WHERE 1=1					");
        query.append("   AND kpi_mpoint='BD'		");

        query.append(this.getWhere(maBmMonthChartDTO));
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 월간BD find chart
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthChartDTO
     * @return List
     */
    public List findPmChart(MaBmMonthChartDTO maBmMonthChartDTO)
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
    
    QuerySqlBuffer query = new QuerySqlBuffer();

    for(int i=0; i<12; i++)
    {
    	query.append("SELECT 																									");
    	query.append("		'"+i+1+"'AS ID																						");
    	query.append("		,'"+listMonth.get(i).toString()+"' month															");
    	query.append("		,ISNULL((																							");
    	query.append("				SELECT m_actual  																			");
    	query.append("				  FROM TAKPIMMPOINT x																		");
        query.append("				 WHERE x.comp_no='"+maBmMonthChartDTO.getCompNo()+"'										");
        query.append("				   AND SUBSTRING(x.yyyymm,1,4)='"+maBmMonthChartDTO.getFilterWrkDate().substring(0, 4)+"'	");
        query.append("				   AND x.KPI_MPOINT='BD'																	");
        query.append("				   AND x.plant='"+maBmMonthChartDTO.getFilterPlantId()+"'									");
        query.append("				   AND RIGHT(x.yyyymm,2)='"+listMonth2.get(i).toString()+"'									");
    	query.append("		),'0') result																						");
    	query.append("		,ISNULL((																							");
    	query.append("				SELECT m_plan 																				");
    	query.append("				  FROM TAKPIMMPOINT x																		");
        query.append("				 WHERE x.comp_no='"+maBmMonthChartDTO.getCompNo()+"'										");
        query.append("				   AND SUBSTRING(x.yyyymm,1,4)='"+maBmMonthChartDTO.getFilterWrkDate().substring(0, 4)+"'	");
        query.append("				   AND x.KPI_MPOINT='BD'																	");
        query.append("				   AND x.plant='"+maBmMonthChartDTO.getFilterPlantId()+"'									");
        query.append("				   AND RIGHT(x.yyyymm,2)='"+listMonth2.get(i).toString()+"'									");
    	query.append("		),'0') target");
    	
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
     * @param maBmMonthChartDTO
     * @return List
     */
    public List findYearChart(MaBmMonthChartDTO maBmMonthChartDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

  
    	query.append("SELECT 																	");
    	query.append("		'01'AS ID															");
    	query.append("		,'Actual' month														");
    	query.append("		,ISNULL((															");
    	query.append("				SELECT y_actual  											");
    	query.append("				  FROM TAKPIMMPOINT x										");
        query.append("				 WHERE x.comp_no='"+maBmMonthChartDTO.getCompNo()+"'		");
        query.append("				   AND x.yyyymm='"+maBmMonthChartDTO.getFilterWrkDate()+"'	");
        query.append("				   AND x.KPI_MPOINT='BD'									");
        query.append("				   AND x.plant='"+maBmMonthChartDTO.getFilterPlantId()+"'	");
    	query.append("		),'0') result														");
    	query.append("UNION ALL																	");
  
    	query.append("SELECT 																	");
    	query.append("		'02'AS ID															");
    	query.append("		,'Plan' month														");
    	query.append("		,ISNULL((															");
    	query.append("				SELECT y_plan  												");
    	query.append("				  FROM TAKPIMMPOINT x										");
        query.append("				 WHERE x.comp_no='"+maBmMonthChartDTO.getCompNo()+"'		");
        query.append("				   AND x.yyyymm='"+maBmMonthChartDTO.getFilterWrkDate()+"'	");
        query.append("				   AND x.KPI_MPOINT='BD'									");
        query.append("				   AND x.plant='"+maBmMonthChartDTO.getFilterPlantId()+"'	");
    	query.append("		),'0') result														");

    return getJdbcTemplate().queryForList(query.toString());

    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaBmMonthChartDTO maBmMonthChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", maBmMonthChartDTO.getCompNo());
        query.getAndQuery("x.yyyymm", maBmMonthChartDTO.getFilterWrkDate());
        query.getAndQuery("x.plant", maBmMonthChartDTO.getFilterPlantId());
        
        return query.toString();
    }
    
}