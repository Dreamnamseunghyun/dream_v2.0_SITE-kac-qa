package dream.consult.program.config.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.consult.program.config.dao.MaConfigListDAO;
import dream.consult.program.config.dto.MaConfigCommonDTO;

/**
 * 시스템환경변수 - 목록 dao
 * @author  kim21017
 * @version $Id: MaConfigListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maConfigListDAOTarget"
 * @spring.txbn id="maConfigListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaConfigListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaConfigListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaConfigListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maConfigCommonDTO
     * @return List
     */
    public List findConfigList(MaConfigCommonDTO maConfigCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT													");
        query.append("       '' seqNo											");
        query.append("		 ,'' isDelCheck										");
        query.append("       ,x.comp_no compNo									");
        query.append("       ,(select aa.description from tacomp aa where x.comp_no = aa.comp_no) as compDesc	");
        query.append("       ,x.config_id configId								");
        query.append("       ,x.name configName									");
        query.append("       ,x.value$ configValue								");
        query.append("       ,x.description configDesc							");
        query.append("		 ,x.is_system isSystem								");
        query.append("FROM   TACONFIG x											");
        query.append("WHERE  1=1												");
        query.append(this.getWhere(maConfigCommonDTO));
        query.append("ORDER by x.name											");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaConfigListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maConfigCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaConfigCommonDTO maConfigCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        if (!"".equals(maConfigCommonDTO.getConfigId()) && !"".equals(maConfigCommonDTO.getCompNo()))
        {
            query.getAndQuery("x.comp_no", maConfigCommonDTO.getCompNo());
            query.getAndQuery("x.config_id", maConfigCommonDTO.getConfigId());
            return query.toString();
        }
        query.getLikeQuery("x.description", maConfigCommonDTO.getFilterDesc());
        query.getAndQuery("x.comp_no", maConfigCommonDTO.getCompNo());
        
        return query.toString();
    }
    /**
     * delete
     * @author kim21017
     * @version $Id: MaConfigListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteConfig(String configId, String compNo, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TACONFIG					");
    	query.append("WHERE config_id 	= '"+configId+"'	");
    	query.append("  AND comp_no = '"+compNo+"'			");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
}