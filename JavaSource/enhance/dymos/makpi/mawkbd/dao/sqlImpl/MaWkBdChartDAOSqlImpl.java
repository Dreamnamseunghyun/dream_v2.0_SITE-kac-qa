package enhance.dymos.makpi.mawkbd.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.mawkbd.dao.MaWkBdChartDAO;
import enhance.dymos.makpi.mawkbd.dto.MaWkBdChartDTO;

/**
 * 설비별 BD 현황 지표 DAO
 * @author  kim21017
 * @version $Id: MaWkBdChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWkBdChartDAOTarget"
 * @spring.txbn id="maWkBdChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWkBdChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWkBdChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWkBdChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWkBdChartDTO
     * @return List
     */
    public List findList(MaWkBdChartDTO maWkBdChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        int wkCntStart = Integer.parseInt(maWkBdChartDTO.getWkcntStart());
        int wkCntEnd = Integer.parseInt(maWkBdChartDTO.getWkcntEnd());
        
        query.append(" SELECT 'Actual' kpiMpoint         ");
        for(int i = wkCntStart; i <= wkCntEnd ; i++)
        {  
            query.append("     , MIN(CASE a.week WHEN "+i+" THEN w_actual END) AS \""+i+"\"      ");
        }
        query.append("  FROM TAKPIWMPOINT a     ");
        query.append("  WHERE  kpi_mpoint = 'BD'     ");
       
        query.append(this.getWhere(maWkBdChartDTO));
        query.append(" GROUP BY a.kpi_mpoint        ");
        query.append(" UNION ALL        ");
        query.append(" SELECT 'Plan' kpiMpoint     ");
        for(int i = wkCntStart; i<=wkCntEnd ; i++)
        {    
            query.append("     , MIN(CASE a.week WHEN "+i+" THEN w_plan END) AS \""+i+"\"      ");
        }
        query.append("  FROM TAKPIWMPOINT a     ");
        query.append("  WHERE kpi_mpoint = 'BD'      ");
        query.append(this.getWhere(maWkBdChartDTO));
        query.append(" GROUP BY a.kpi_mpoint        ");

        return getJdbcTemplate().queryForList(query.toString());
    }
   
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaWkBdChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWkBdChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaWkBdChartDTO maWkBdChartDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("SUBSTRING(yyyymm,1,4)", maWkBdChartDTO.getFilterYyyy());
        // 공장 
         if(!"".equals(maWkBdChartDTO.getFilterPlantId())||!"".equals(maWkBdChartDTO.getFilterPlantDesc())){

             query.getPlantCdQuery("plant", maWkBdChartDTO.getFilterPlantId(), maWkBdChartDTO.getFilterPlantDesc(), maWkBdChartDTO.getCompNo());
         
         }

         
         return query.toString();
    }

    public List findChartList(MaWkBdChartDTO maWkBdChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append(" SELECT                               ");
        query.append("        week,                         ");
        query.append("        MAX(w_plan) wPlan,            ");
        query.append("        MAX(w_actual) wActual         ");
        query.append(" FROM TAKPIWMPOINT                    ");
        query.append(" WHERE kpi_mpoint = 'BD'              ");
        query.getAndDateQuery("week", maWkBdChartDTO.getWkcntStart(), maWkBdChartDTO.getWkcntEnd());
        query.append(this.getWhere(maWkBdChartDTO));
        query.append(" GROUP BY week                        ");
        query.append(" ORDER BY week                        ");

        
        return getJdbcTemplate().queryForList(query.toString());
    }
}