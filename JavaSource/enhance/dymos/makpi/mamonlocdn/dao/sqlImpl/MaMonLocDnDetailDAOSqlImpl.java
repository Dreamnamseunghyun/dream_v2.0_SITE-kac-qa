package enhance.dymos.makpi.mamonlocdn.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.mamonlocdn.dao.MaMonLocDnDetailDAO;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnChartDTO;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnDetailDTO;

/**
 * 월간보전지표 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaMonLocDnDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maMonLocDnDetailDAOTarget"
 * @spring.txbn id="maMonLocDnDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMonLocDnDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaMonLocDnDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaMonLocDnDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonLocDnChartDTO
     * @param user
     * @return
     */
    public MaMonLocDnDetailDTO findDetail(MaMonLocDnChartDTO maMonLocDnChartDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT								");
        query.append("	rtrim(to_char(x.m_plan, 'FM99999999990D999'), '.')	plan,		");
        query.append("	rtrim(to_char(x.m_actual, 'FM99999999990D999'), '.') actual,	");
        query.append("	x.remark				remark,		");
        query.append("	x.comp_no				compNo,		");
        query.append("	x.yyyymm				yyyymm,		");
        query.append("	x.plant					plant,		");
        query.append("	x.kpi_mpoint			kpiMpoint,	");
        query.append("	dbo.SFACODE_TO_DESC(x.kpi_mpoint,'KPI_MPOINT','SYS','','"+user.getLangId()+"') classification	");
        query.append("FROM  TAKPIMMPOINT x					");
        query.append("WHERE 1=1								");
        query.getAndQuery("x.comp_no", maMonLocDnChartDTO.getCompNo());
        query.getAndQuery("x.yyyymm", maMonLocDnChartDTO.getYyyymm());
        query.getAndQuery("x.plant", maMonLocDnChartDTO.getPlant());
        query.getAndQuery("x.kpi_mpoint", maMonLocDnChartDTO.getKpiMpoint());
    
        MaMonLocDnDetailDTO maMonLocDnDetailDTO = 
        		(MaMonLocDnDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaMonLocDnDetailDTO()));
        
        return maMonLocDnDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaMonLocDnDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonLocDnDetailDTO
     * @param user
     * @return
     */
    public int updateDetail(MaMonLocDnDetailDTO maMonLocDnDetailDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("UPDATE TAKPIMMPOINT x										");
    	query.append("SET x.remark = '"+maMonLocDnDetailDTO.getRemark()+"'		");
    	query.append("WHERE 1=1													");
        query.getAndQuery("x.comp_no", maMonLocDnDetailDTO.getCompNo());
        query.getAndQuery("x.yyyymm", maMonLocDnDetailDTO.getYyyymm());
        query.getAndQuery("x.plant", maMonLocDnDetailDTO.getPlant());
        query.getAndQuery("x.kpi_mpoint", maMonLocDnDetailDTO.getKpiMpoint());
    	
    	return getJdbcTemplate().update(query.toString());
    }
}