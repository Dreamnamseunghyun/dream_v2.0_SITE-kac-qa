package dream.mgr.cccd.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.mgr.cccd.dao.LovCtCtrListDAO;
import dream.mgr.cccd.dto.LovCtCtrListDTO;

/**
 * CP검색 팝업
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovCtCtrListDAOTarget"
 * @spring.txbn id="lovCtCtrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovCtCtrListDAOSqlImpl extends BaseJdbcDaoSupportSql implements LovCtCtrListDAO
{
    /**
     * CP 검색
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovCtCtrListDTO
     * @return
     */
    public List findCtCtrList(LovCtCtrListDTO lovCtCtrListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT												");
        query.append("		ctctr_id		AS ctctrId,						");
        query.append("		ctctr_no		AS ctctrNo,						");
        query.append("		description		AS ctctrDesc					");
        query.append("FROM TACTCTR											");
        query.append("WHERE 1=1												");
        query.getAndQuery("comp_no", loginUser.getCompNo());
        query.getAndQuery("ctctr_no", lovCtCtrListDTO.getCtCtrNo());
        query.getLikeQuery("description", lovCtCtrListDTO.getCtCtrDesc());
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    @Override
    public List findCtCtrACList(LovCtCtrListDTO lovCtCtrListDTO, User user, Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                ");
        query.append("      ctctr_id                                          ");
        query.append("      ,ctctr_no                                        ");
        query.append("      ,description                                     ");
        query.append("FROM TACTCTR                                      ");
        query.append("WHERE 1=1                                           ");
        query.getAndQuery("comp_no", conditionMap);
        query.getLikeQuery("ctctr_no", lovCtCtrListDTO.getCtCtrNo());
        query.getLikeQuery("description", lovCtCtrListDTO.getCtCtrDesc());
        query.append("ORDER BY description                              ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}