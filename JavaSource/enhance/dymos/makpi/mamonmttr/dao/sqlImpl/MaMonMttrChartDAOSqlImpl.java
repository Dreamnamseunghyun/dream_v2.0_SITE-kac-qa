package enhance.dymos.makpi.mamonmttr.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.mamonmttr.dao.MaMonMttrChartDAO;
import enhance.dymos.makpi.mamonmttr.dto.MaMonMttrChartDTO;

/**
 * 월간Mttr,Mtbf지표 DAO
 * @author  kim21017
 * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maMonMttrChartDAOTarget"
 * @spring.txbn id="maMonMttrChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMonMttrChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaMonMttrChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonMttrChartDTO
     * @return List
     */
    public List findList(MaMonMttrChartDTO maMonMttrChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT x.comp_no compNo,					");
        query.append("		x.yyyymm yyyymm,					");
        query.append("		x.plant plant,						");
        query.append("		x.eqloc_id eqlocId,					");
        query.append("		(SELECT description					");
        query.append("		  FROM TAEQLOC						");
        query.append("		WHERE eqloc_id = x.eqloc_id			");
        query.append("		AND comp_no = x.comp_no) eqLocDesc,	");
        query.append("		ISNULL(x.ma_worktime,0) workHour,		");
        query.append("		ISNULL(x.ma_repairfreq,0) bdFreqTotal,	");
        query.append("		ISNULL(x.ma_stopfreq,0) bdFreqStop,	");
        query.append("		ISNULL(x.ma_repairtime,0) bdTimeTotal,	");
        query.append("		ISNULL(x.ma_stoptime,0) bdTimeStop,	");
        query.append("		ISNULL(x.mtbf,0) mtbf,					");
        query.append("		ISNULL(x.mttr,0) mttr,					");
        query.append("		ISNULL(x.mtba,0) mtba					");
        query.append("FROM TAKPIMLOCDN x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maMonMttrChartDTO));
        query.append("ORDER bY x.eqloc_id						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * mttr  find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonMttrChartDTO
     * @return List
     */
    public List findMttrChart(MaMonMttrChartDTO maMonMttrChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT									");
        query.append("		ISNULL(x.mttr,0) cnt,					");
        query.append("		(SELECT description					");
        query.append("		  FROM TAEQLOC						");
        query.append("		WHERE eqloc_id = x.eqloc_id			");
        query.append("		AND comp_no = x.comp_no) eqLoc		");
        query.append("FROM TAKPIMLOCDN x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maMonMttrChartDTO));
        query.append("ORDER bY x.eqloc_id						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * mtbf find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonMttrChartDTO
     * @return List
     */
    public List findMtbfChart(MaMonMttrChartDTO maMonMttrChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT									");
        query.append("		ISNULL(x.mtbf,0) cnt,					");
        query.append("		(SELECT description					");
        query.append("		  FROM TAEQLOC						");
        query.append("		WHERE eqloc_id = x.eqloc_id			");
        query.append("		AND comp_no = x.comp_no) eqLoc		");
        query.append("FROM TAKPIMLOCDN x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maMonMttrChartDTO));
        query.append("ORDER bY x.eqloc_id						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonMttrChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaMonMttrChartDTO maMonMttrChartDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", maMonMttrChartDTO.getCompNo());
        query.getAndQuery("x.yyyymm", maMonMttrChartDTO.getFilterWrkDate());
       // 공장 
        query.getPlantCdQuery("x.plant", maMonMttrChartDTO.getFilterPlantId(), maMonMttrChartDTO.getFilterPlantDesc(), maMonMttrChartDTO.getCompNo());
        return query.toString();
    }
}