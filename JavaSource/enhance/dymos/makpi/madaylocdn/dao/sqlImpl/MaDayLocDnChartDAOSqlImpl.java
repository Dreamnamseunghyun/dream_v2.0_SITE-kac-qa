package enhance.dymos.makpi.madaylocdn.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.madaylocdn.dao.MaDayLocDnChartDAO;
import enhance.dymos.makpi.madaylocdn.dto.MaDayLocDnChartDTO;

/**
 * 일일보전지표 DAO
 * @author  kim21017
 * @version $Id: MaDayLocDnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maDayLocDnChartDAOTarget"
 * @spring.txbn id="maDayLocDnChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaDayLocDnChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaDayLocDnChartDAO
{
    /**
     * ln grid find
     * @author  kim21017
     * @version $Id: MaDayLocDnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maDayLocDnChartDTO
     * @return List
     */
    public List findLnList(MaDayLocDnChartDTO maDayLocDnChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT x.eqloc_id eqlocId,				");
        query.append("		(SELECT description					");
        query.append("		  FROM TAEQLOC						");
        query.append("		WHERE eqloc_id = x.eqloc_id			");
        query.append("		AND comp_no = x.comp_no) eqLocDesc,	");
        query.append("		x.d_worktime_ds workTimeDs,			");
        query.append("		x.d_worktime_ns workTimeNs,			");
        query.append("		x.d_worktime_es workTimeEs,			");
        query.append("		x.d_worktime dWorkTime,				");
        query.append("		x.d_stoptime dStopTime,				");
        query.append("		x.d_repairtime dRepairTime,			");
        query.append("		x.d_stopfreq dStopFreq,				");
        query.append("		x.d_repairfreq dRepairFreq,			");
        query.append("		x.m_worktime mWorkTime,				");
        query.append("		x.m_stoptime mStopTime,				");
        query.append("		x.m_repairtime mRepairTime,			");
        query.append("		x.m_stopfreq mStopFreq,				");
        query.append("		x.m_repairfreq mRepairFreq,			");
        query.append("		x.mtbf mtbf,						");
        query.append("		x.mttr mttr,						");
        query.append("		x.mtba mtba,						");
        query.append("		x.ratio ratio						");
        query.append("FROM TAKPIDLOCDN x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maDayLocDnChartDTO));
        query.append("ORDER bY x.eqloc_id						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * eq grid find
     * @author  kim21017
     * @version $Id: MaDayLocDnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maDayLocDnChartDTO
     * @return List
     */
    public List findEqList(MaDayLocDnChartDTO maDayLocDnChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT x.eqloc_id eqlocId,				");
        query.append("		(SELECT description					");
        query.append("		  FROM TAEQLOC						");
        query.append("		WHERE eqloc_id = x.eqloc_id			");
        query.append("		AND comp_no = x.comp_no) eqLocDesc,	");
        query.append("		x.eqctg_id eqctgId,					");
        query.append("		(SELECT description					");
        query.append("		  FROM TAEQCTG						");
        query.append("		WHERE eqctg_id = x.eqctg_id			");
        query.append("		AND comp_no = x.comp_no) eqCtgDesc,	");
        query.append("		x.d_stoptime_ds dStopTimeDs,		");
        query.append("		x.d_stopfreq_ds dStopFreqDs,		");
        query.append("		x.d_stoptime_ns dStopTimeNs,		");
        query.append("		x.d_stopfreq_ns dStopFreqNs,		");
        query.append("		x.d_stoptime_es dStopTimeEs,		");
        query.append("		x.d_stopfreq_es dStopFreqEs,		");
        query.append("		x.d_stoptime dStopTime,				");
        query.append("		x.d_repairtime_ds dRepairTimeDs,	");
        query.append("		x.d_repairfreq_ds dRepairFreqDs,	");
        query.append("		x.d_repairtime_ns dRepairTimeNs,	");
        query.append("		x.d_repairfreq_ns dRepairFreqNs,	");
        query.append("		x.d_repairtime_es dRepairTimeEs,	");
        query.append("		x.d_repairfreq_es dRepairFreqEs,	");
        query.append("		x.d_repairtime dRepairTime,			");
        query.append("		x.m_stoptime mStopTime,				");
        query.append("		x.m_repairtime mRepairTime,			");
        query.append("		x.m_stopfreq mStopFreq,				");
        query.append("		x.m_repairfreq mRepairFreq,			");
        query.append("		x.mtbf mtbf,						");
        query.append("		x.mttr mttr,						");
        query.append("		x.mtba mtba,						");
        query.append("		x.ratio ratio						");
        query.append("FROM TAKPIDLOCCTGDN x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maDayLocDnChartDTO));
        query.append("ORDER bY x.eqloc_id, x.eqctg_id			");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건1
     * @author  kim21017
     * @version $Id: MaDayLocDnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maDayLocDnChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaDayLocDnChartDTO maDayLocDnChartDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", maDayLocDnChartDTO.getCompNo());
        query.getAndQuery("x.wrk_date", maDayLocDnChartDTO.getFilterWrkDate());
       // 공장 
        query.getPlantCdQuery("x.plant", maDayLocDnChartDTO.getFilterPlantId(), maDayLocDnChartDTO.getFilterPlantDesc(), maDayLocDnChartDTO.getCompNo());
        return query.toString();
    }
}