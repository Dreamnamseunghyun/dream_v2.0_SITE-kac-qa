package enhance.kac.tech.pmi.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.tech.pmi.dao.KacTechPmiDAO;
import enhance.kac.tech.pmi.dto.KacTechPmiDTO;

/**
 * 성능점검일지 - DAO
 * @author  nhkim8548
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacTechPmiDAOTarget"
 * @spring.txbn id="kacTechPmiDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacTechPmiDAOOraImpl extends BaseJdbcDaoSupportOra implements KacTechPmiDAO
{
    public List findList(KacTechPmiDTO kacTechPmiDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        return getJdbcTemplate().queryForList(query.toString(kacTechPmiDTO.getIsLoadMaxCount(), kacTechPmiDTO.getFirstRow()));
    }
    
    private String getWhere(KacTechPmiDTO kacTechPmiDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();

        return query.toString();
    }

    public String findTotalCount(KacTechPmiDTO kacTechPmiDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}