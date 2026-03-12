package dream.consult.comp.warehouse.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.consult.comp.warehouse.dao.LovWhListDAO;
import dream.consult.comp.warehouse.dto.LovWhListDTO;

/**
 * 사용창고 팝업
 * @author  kim21017
 * @version $Id: LovWhListDAO.java,v 1.0 2016/01/18 00:16:44 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="lovWhListDAOTarget"
 * @spring.txbn id="lovWhListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovWhListDAOSqlImpl extends BaseJdbcDaoSupportSql implements LovWhListDAO
{
    /**
     * 사용창고 검색
     * @author  kim21017
     * @version $Id: LovWhListDAO.java,v 1.0 2016/01/18 00:16:44 kim21017 Exp $
     * @since   1.0
     * 
     * @param lovWhListDTO
     * @param loginUser
     * @return
     */
    public List findWhList(LovWhListDTO lovWhListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT															");
        query.append("       wcode_id AS wcodeId,										");
        query.append("       wcode AS wcode,											");
        query.append("       wname AS wname,											");
        query.append("       dbo.SFACODE_TO_DESC(wh_type,'WH_TYPE','SYS','','"+loginUser.getLangId()+"') AS whTypeDesc,	");
        query.append("       remark AS remark,											");
        query.append("       out_wcode outWcode,                                        ");
        query.append("       out_plant outPlant,                                         ");
        query.append("       wh_type whType                                             ");
        query.append("FROM TAWAREHOUSE													");
        query.append("WHERE 1=1															");
        query.getAndQuery("comp_no", loginUser.getCompNo());
        query.getAndQuery("wh_categ", "PART");
        query.getLikeQuery("wcode", lovWhListDTO.getWcode());
        query.getLikeQuery("wname", lovWhListDTO.getWname());
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    @Override
    public List findWhACList(LovWhListDTO lovWhListDTO, User user,
            Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                                                       ");
        query.append("       wcode_id AS wcode_id,                                                                                           ");
        query.append("       wcode AS wcode,                                                                                                   ");
        query.append("       wname AS wname,                                                                                                  ");
        query.append("       remark AS remark,                                                                                                   ");
        query.append("       wh_type wh_type                                                                                                    ");
        query.append("FROM TAWAREHOUSE                                                                                                      ");
        query.append("WHERE 1=1                                                                                                                   ");
        query.getAndQuery("comp_no", conditionMap);
        query.getAndQuery("wh_categ", conditionMap);
        query.getLikeQuery("wcode", lovWhListDTO.getWcode());
        query.getLikeQuery("wname", lovWhListDTO.getWname());
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}