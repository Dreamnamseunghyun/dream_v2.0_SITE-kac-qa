package common.mafinder.mamstr.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.mafinder.mamstr.dao.LovPageListDAO;
import common.mafinder.mamstr.dto.LovPageListDTO;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;

/**
 * 페이지 팝업
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovPageListDAOTarget"
 * @spring.txbn id="lovPageListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovPageListDAOSqlImpl extends BaseJdbcDaoSupportSql implements LovPageListDAO
{
    /**
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovPageListDTO
     * @param loginUser
     * @return
     */
    public List findPageList(LovPageListDTO lovPageListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT											");
        query.append("       page_id pageId,							");
        query.append("       file_name fileName,						");
        query.append("       description pageDesc						");
        query.append("FROM   TAPAGE										");
        query.append("WHERE  1=1										");
        query.getLikeQuery("file_name", lovPageListDTO.getFileName());
        query.getLikeQuery("description", lovPageListDTO.getPageDesc());
        query.append("ORDER BY page_id									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    @Override
    public List findDeptAcList(LovPageListDTO lovPageListDTO, User user,
            Map<String, String> columnMap, Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                     ");
        query.append("       page_id              ");
        query.append("       file_name            ");
        query.append("       description          ");
        query.append("FROM   TAPAGE           ");
        query.append("WHERE  1=1               ");
        query.getLikeQuery("file_name", lovPageListDTO.getFileName());
        query.getLikeQuery("description", lovPageListDTO.getPageDesc());
        query.append("ORDER BY page_id                                  ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}