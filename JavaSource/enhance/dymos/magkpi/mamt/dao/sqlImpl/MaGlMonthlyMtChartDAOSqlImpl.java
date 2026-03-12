package enhance.dymos.magkpi.mamt.dao.sqlImpl;

import java.io.IOException;
import java.util.List;

import common.bean.MwareConfig;
import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.CommonUtil;
import common.util.QuerySqlBuffer;
import enhance.dymos.magkpi.mamt.dao.MaGlMonthlyMtChartDAO;
import enhance.dymos.magkpi.mamt.dto.MaGlMonthlyMtChartDTO;

/**
 * 글로벌 월간보전지표 DAO
 * @author  kim21017
 * @version $Id: MaGlMonthlyMtChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maGlMonthlyMtChartDAOTarget"
 * @spring.txbn id="maGlMonthlyMtChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */ 
public class MaGlMonthlyMtChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaGlMonthlyMtChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaGlMonthlyMtChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maGlMonthlyMtChartDTO
     * @return List
     * @throws IOException 
     */
    public List findList(MaGlMonthlyMtChartDTO maGlMonthlyMtChartDTO, User user) throws IOException
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT x.comp_name plant					");
        query.append("		,ISNULL(x.bd_rate_plan,0) bdplan		");
        query.append("		,ISNULL(x.bd_rate_actual,0) bdactual	");
        query.append("		,ISNULL(x.mtbf_plan,0) mtbfplan		");
        query.append("		,ISNULL(x.mtbf_actual,0) mtbfactual	");
        query.append("		,ISNULL(x.mttr_plan,0) mttrplan		");
        query.append("		,ISNULL(x.mttr_actual,0) mttractual	");
        query.append("		,ISNULL(x.pmi_plan,0) pmiplan			");
        query.append("		,ISNULL(x.pmi_actual,0) pmiactual		");
        query.append("		,ISNULL(x.pmi_rate,0) pmirate			");
        query.append("		,ISNULL(x.pmw_plan,0) pmwplan			");
        query.append("		,ISNULL(x.pmw_actual,0) pmwactual		");
        query.append("		,ISNULL(x.pmw_rate,0) pmwrate			");
        query.append("FROM TXGLKPI x							");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maGlMonthlyMtChartDTO));
        query.append("ORDER bY x.comp_no						");

        return CommonUtil.jdbcConnForList(MwareConfig.getGlobalDriveName(), MwareConfig.getGlobalUrl(), 
                MwareConfig.getGlobalUserName(), MwareConfig.getGlobalPassword(), query.toString()); 

        
       // return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건1
     * @author  kim21017
     * @version $Id: MaGlMonthlyMtChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maGlMonthlyMtChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaGlMonthlyMtChartDTO maGlMonthlyMtChartDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndQuery("x.yyyymm", maGlMonthlyMtChartDTO.getFilterYyyymm());
        query.getAndQuery("x.comp_no", maGlMonthlyMtChartDTO.getCompNo());
        return query.toString();
    }
}