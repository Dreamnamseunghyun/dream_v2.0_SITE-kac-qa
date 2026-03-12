package enhance.dymos.magkpi.mamt.dao.oraImpl;

import java.io.IOException;
import java.util.List;

import common.bean.MwareConfig;
import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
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
public class MaGlMonthlyMtChartDAOOraImpl extends BaseJdbcDaoSupportOra implements MaGlMonthlyMtChartDAO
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
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT x.comp_name PLANT						");
        query.append("		,ISNULL(x.bd_rate_plan,0) BDPLAN		");
        query.append("		,ISNULL(x.bd_rate_actual,0) BDACTUAL	");
        query.append("		,ISNULL(x.mtbf_plan,0) MTBFPLAN			");
        query.append("		,ISNULL(x.mtbf_actual,0) MTBFACTUAL		");
        query.append("		,ISNULL(x.mttr_plan,0) MTTRPLAN			");
        query.append("		,ISNULL(x.mttr_actual,0) MTTRACTUAL		");
        query.append("		,ISNULL(x.pmi_plan,0) PMIPLAN			");
        query.append("		,ISNULL(x.pmi_actual,0) PMIACTUAL		");
        query.append("		,ISNULL(x.pmi_rate,0) PMIRATE			");
        query.append("		,ISNULL(x.pmw_plan,0) PMWPLAN			");
        query.append("		,ISNULL(x.pmw_actual,0) PMWACTUAL		");
        query.append("		,ISNULL(x.pmw_rate,0) PMWRATE			");
        query.append("FROM SEIS_IF_TXGLKPI x				    	");
        query.append("WHERE 1=1										");
        query.append(this.getWhere(maGlMonthlyMtChartDTO));
        query.append("ORDER bY x.comp_no							");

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
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.yyyymm", maGlMonthlyMtChartDTO.getFilterYyyymm());
//        query.getAndQuery("x.comp_name", maGlMonthlyMtChartDTO.getFilterCompDesc());
        query.getCodeLikeQuery("comp_no", "comp_name", maGlMonthlyMtChartDTO.getFilterCompNo(), maGlMonthlyMtChartDTO.getFilterCompDesc());
        
        return query.toString();
    }
}