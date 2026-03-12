package enhance.kac.kpi.locinfo.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.kac.kpi.locinfo.dao.KacLocInfoDAO;
import enhance.kac.kpi.locinfo.dto.KacLocInfoDTO;

/**
 * 현장개요 DAO
 * @author  euna0207
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacLocInfoDAOTarget"
 * @spring.txbn id="kacLocInfoDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacLocInfoDAOSqlImpl extends BaseJdbcDaoSupportSql implements KacLocInfoDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacLocInfoDTO
     * @return List
     */
    public List findList(KacLocInfoDTO kacLocInfoDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT  										");
        query.append("      '' 					seqNo 				");
        query.append("FROM dual x	                                ");
        query.append("WHERE 1=1 									");
        query.append(this.getWhere(kacLocInfoDTO, user));
        query.getOrderByQuery("1", kacLocInfoDTO.getOrderBy(), kacLocInfoDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacLocInfoDTO.getIsLoadMaxCount(), kacLocInfoDTO.getFirstRow()));

    }
    
    /**
     * Filter 조건
     * @author  euna0207
     * @version $Id$
     * @since   1.0
     * 
     * @param kacLocInfoDTO
     * @return
     * @throws Exception
     */
    private String getWhere(KacLocInfoDTO kacLocInfoDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
//        query.getAndQuery("x.comp_no", user.getCompNo());
        
        return query.toString();
    }

	public String findTotalCount(KacLocInfoDTO kacLocInfoDTO, User user) throws Exception 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT                           				");
        query.append("       COUNT(1)                  				");
        query.append("FROM dual x                   				");
        query.append("WHERE 1=1 									");
        query.append(this.getWhere(kacLocInfoDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.listToString(resultList);
	}
}