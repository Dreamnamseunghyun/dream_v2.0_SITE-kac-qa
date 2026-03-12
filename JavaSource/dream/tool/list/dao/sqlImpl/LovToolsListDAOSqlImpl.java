package dream.tool.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.tool.list.dao.LovToolsListDAO;
import dream.tool.list.dto.LovToolsListDTO;

/**
 * 자재검색 팝업
 * @author  kim21017
 * @version $Id: LovToolsListDAO.java,v 1.0 2016/01/18 00:16:44 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="lovToolsListDAOTarget"
 * @spring.txbn id="lovToolsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovToolsListDAOSqlImpl extends BaseJdbcDaoSupportSql implements LovToolsListDAO
{
    /**
     * 자재 검색
     * @author  kim21017
     * @version $Id: LovToolsListDAO.java,v 1.0 2016/01/18 00:16:44 kim21017 Exp $
     * @since   1.0
     * 
     * @param lovToolsListDTO
     * @param loginUser
     * @return
     */
    public List findPartsList(LovToolsListDTO lovToolsListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT															");
        query.append("       part_id partId,											");
        query.append("       part_no partNo,											");
        query.append("       description+', '+pt_size partDesc,						");
        query.append("       maker maker,												");
        query.append("       model model,												");
        query.append("       plf_type plfType,											");
        query.append("       dbo.SFACODE_TO_DESC(plf_type,'PLF_TYPE','SYS','','"+loginUser.getLangId()+"') plfTypeDesc	");
        query.append("FROM TAPARTS														");
        query.append("WHERE 1=1															");
        query.getAndQuery("part_categ", "TOOL");
        query.getAndQuery("comp_no", loginUser.getCompNo());
        if(!"".equals(lovToolsListDTO.getDeptId())||!"".equals(lovToolsListDTO.getDeptDesc())){
        	query.append("AND part_id IN (SELECT part_id 										");
        	query.append("					FROM TAPTUSEDDEPT									");
        	query.append("					WHERE 1=1											");
        	query.getAndQuery("comp_no", loginUser.getCompNo());
        	query.getDeptLevelQuery("dept_id", lovToolsListDTO.getDeptId(),lovToolsListDTO.getDeptDesc(), loginUser.getCompNo());
        	query.append("					)													");
        }
        query.getLikeQuery("part_no", lovToolsListDTO.getPartNo());
        query.getLikeQuery("full_desc", lovToolsListDTO.getPartDesc());
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}