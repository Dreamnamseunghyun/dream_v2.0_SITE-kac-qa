package enhance.dymos.makpi.mamonlocdn.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.mamonlocdn.dao.MaMonLocDnChartDAO;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnChartDTO;

/**
 * 월간보전지표 DAO
 * @author  kim21017
 * @version $Id: MaMonLocDnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maMonLocDnChartDAOTarget"
 * @spring.txbn id="maMonLocDnChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMonLocDnChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaMonLocDnChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonLocDnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonLocDnChartDTO
     * @return List
     */
    public List findList(MaMonLocDnChartDTO maMonLocDnChartDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT x.comp_no compNo,					");
        query.append("		x.plant plant,						");
        query.append("		x.yyyymm yyyymm,					");
        query.append("		x.kpi_mpoint kpiMpoint,				");
        query.append("		ISNULL(dbo.SFACODE_TO_DESC(x.kpi_mpoint,'MTLNPOINT','SYS','','"+user.getLangId()+"'),dbo.SFACODE_TO_DESC(x.kpi_mpoint,'KPI_MPOINT','SYS','','"+user.getLangId()+"')) kpiMpointDesc,	");
        query.getNumber("x.m_plan","actPlan,");
//        query.append("		x.m_plan actPlan,					");
//        query.append("		x.m_actual actActual,				");
        query.getNumber("x.m_actual","actActual,");
//        query.append("		x.m_diff actDiff,					");
        query.getNumber("x.m_diff","actDiff,");
//        query.append("		x.m_ach actAch,						");
        query.getNumber("x.m_ach","actAch,");
//        query.append("		x.acm_plan accPlan,					");
        query.getNumber("x.acm_plan","accPlan,");
//        query.append("		x.acm_actual accActual,				");
        query.getNumber("x.acm_actual","accActual,");
//        query.append("		x.acm_diff accDiff,					");
        query.getNumber("x.acm_diff","accDiff,");
//        query.append("		x.acm_ach accAch,					");
        query.getNumber("x.acm_ach","accAch,");
//        query.append("		x.next_plan nextPlan,				");
        query.getNumber("x.next_plan","nextPlan,");
        query.append("		x.remark remark						");
        query.append("FROM TAKPIMMPOINT x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maMonLocDnChartDTO));
        query.append("ORDER bY x.kpi_mpoint						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건1
     * @author  kim21017
     * @version $Id: MaMonLocDnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonLocDnChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaMonLocDnChartDTO maMonLocDnChartDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndQuery("x.comp_no", maMonLocDnChartDTO.getCompNo());
        query.getAndQuery("x.yyyymm", maMonLocDnChartDTO.getFilterWrkDate());
       // 공장 
        query.getPlantCdQuery("x.plant", maMonLocDnChartDTO.getFilterPlantId(), maMonLocDnChartDTO.getFilterPlantDesc(), maMonLocDnChartDTO.getCompNo());
        return query.toString();
    }
}