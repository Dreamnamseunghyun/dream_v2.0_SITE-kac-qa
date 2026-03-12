package dream.asset.loc.time.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.loc.time.dao.MaLineTimeDetailDAO;
import dream.asset.loc.time.dto.MaLineTimeDetailDTO;

/**
 * 가동시간설정 - 상세
 * 
 * @author kim21017
 * @version $Id: MaLineTimeDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maLineTimeDetailDAOTarget"
 * @spring.txbn id="maLineTimeDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaLineTimeDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaLineTimeDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaLineTimeDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqLocId
     * @param compNo
     * @return
     */
    public MaLineTimeDetailDTO findDetail(String eqLocId, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT																				");
        query.append("		x.eqloc_id													AS eqLocId,			");
        query.append("		x.eqloc_no													AS eqLocNo,			");
        query.append("		x.description												AS eqLocDesc,		");
        query.append("       x.is_operation										    	AS isOperation,   	");
        query.append("       x.dtime													AS dayRunTime,		");
        query.append("       x.ntime													AS nightRunTime,	");
        query.append("       x.etime													AS extraRunTime		");
        query.append("FROM   TAEQLOC x																		");
        query.append("WHERE  1=1																			");
        query.append("  AND  x.eqloc_id = ?																	");
        query.append("  AND  x.comp_no  = ?																	");

        Object[] objects = new Object[] {
        		eqLocId,
        		user.getCompNo()
    	};
        
        MaLineTimeDetailDTO maLineTimeDetailDTO = 
        		(MaLineTimeDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaLineTimeDetailDTO()));
        
        return maLineTimeDetailDTO;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaLineTimeDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maLineTimeDetailDTO
     * @return
     */
    public int updateDetail(MaLineTimeDetailDTO maLineTimeDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAEQLOC SET		");
    	query.append("	is_operation	= ?,	");
    	query.append("	dtime	= ?,	        ");
    	query.append("	ntime	= ?,	        ");
    	query.append("	etime	= ?		        ");
    	query.append("WHERE eqloc_id = ?		");
    	query.append("  AND comp_no  = ?		");
    	
    	Object[] objects = new Object[] {
    			maLineTimeDetailDTO.getIsOperation(),
    			maLineTimeDetailDTO.getDayRunTime(),
    			maLineTimeDetailDTO.getNightRunTime(),
    			maLineTimeDetailDTO.getExtraRunTime(),
    			maLineTimeDetailDTO.getEqLocId(),
    			maLineTimeDetailDTO.getCompNo()
    	};
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString(), objects);
    	
    	query = new QueryBuffer();
    	query.append(" UPDATE TALNWRKTIME x ");
    	query.append(" set x.dtime = NVL((SELECT y.dtime FROM TAEQLOC y where y.comp_no='"+maLineTimeDetailDTO.getCompNo()+"' AND y.eqloc_id="+maLineTimeDetailDTO.getEqLocId()+    "),'0'), ");
    	query.append("      x.ntime = NVL((SELECT y.ntime FROM TAEQLOC y where y.comp_no='"+maLineTimeDetailDTO.getCompNo()+"' AND y.eqloc_id="+maLineTimeDetailDTO.getEqLocId()+    "),'0'), ");
    	query.append("      x.etime= NVL((SELECT y.etime FROM TAEQLOC y where y.comp_no='"+maLineTimeDetailDTO.getCompNo()+"' AND y.eqloc_id="+maLineTimeDetailDTO.getEqLocId()+    "),'0') ");
    	query.append("where eqloc_id="+maLineTimeDetailDTO.getEqLocId()+" and wrk_date >= TO_CHAR(SYSDATE,'YYYYMMDD') AND x.comp_no='"+maLineTimeDetailDTO.getCompNo()+"' ");

    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
}