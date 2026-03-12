package enhance.kac.kpi.equip.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.kac.kpi.equip.dao.KacKpiEquipDAO;
import enhance.kac.kpi.equip.dto.KacKpiEquipDTO;

/**
 * 시설목록 DAO
 * @author  euna0207
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacKpiEquipDAOTarget"
 * @spring.txbn id="kacKpiEquipDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacKpiEquipDAOSqlImpl extends BaseJdbcDaoSupportSql implements KacKpiEquipDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacKpiEquipDTO
     * @return List
     */
    public List findList(KacKpiEquipDTO kacKpiEquipDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT  										");
        query.append("      '' 					seqNo 				");
        query.append("FROM dual x	                                ");
        query.append("WHERE 1=1 									");
        query.append(this.getWhere(kacKpiEquipDTO, user));
        query.getOrderByQuery("1", kacKpiEquipDTO.getOrderBy(), kacKpiEquipDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacKpiEquipDTO.getIsLoadMaxCount(), kacKpiEquipDTO.getFirstRow()));

    }
    
    /**
     * Filter 조건
     * @author  euna0207
     * @version $Id$
     * @since   1.0
     * 
     * @param kacKpiEquipDTO
     * @return
     * @throws Exception
     */
    private String getWhere(KacKpiEquipDTO kacKpiEquipDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
//        query.getAndQuery("x.comp_no", user.getCompNo());
        
        return query.toString();
    }

	public String findTotalCount(KacKpiEquipDTO kacKpiEquipDTO, User user) throws Exception 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT                           				");
        query.append("       COUNT(1)                  				");
        query.append("FROM dual x                   				");
        query.append("WHERE 1=1 									");
        query.append(this.getWhere(kacKpiEquipDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.listToString(resultList);
	}

	@Override
	public KacKpiEquipDTO findDetail(KacKpiEquipDTO kacKpiEquipDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}
}