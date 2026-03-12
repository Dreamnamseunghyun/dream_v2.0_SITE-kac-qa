package dream.mgr.ptt.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.mgr.ptt.dao.MgrPttSubListDAO;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttSubListDTO;

/**
 * 파티션관리 파티션테이블 dao
 * @author  kim21017
 * @version $Id: MgrPttSubListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="mgrPttSubListDAOTarget"
 * @spring.txbn id="mgrPttSubListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrPttSubListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MgrPttSubListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MgrPttSubListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttCommonDTO
     * @param loginUser
     * @return List
     */
    public List findList(MgrPttCommonDTO mgrPttCommonDTO, MgrPttSubListDTO mgrPttSubListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT												");
        query.append("       '' 							isDelCheck		");
        query.append("      ,'' 							seqNo			");
        query.append("      ,x.description 					tableName		");
        query.append("      ,SFACODE_TO_DESC(x.ptt_type,'PTT_TYPE','SYS','','"+loginUser.getLangId()+"')    pttType    ");
        query.append("      ,x.is_use 						isUse			");
        query.append("      ,x.is_partitoned 				isPartitoned	");
        query.append("      ,x.remark 										");
        query.append("      ,x.tablepttsub_id 				tablePttSubId	");
        query.append("FROM  TATABLEPTTSUB x 								");
        query.append("WHERE 1=1												");
        query.append(this.getWhere(mgrPttCommonDTO,mgrPttSubListDTO,loginUser));
        query.append("ORDER BY x.tablepttsub_id DESC						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    private String getWhere(MgrPttCommonDTO mgrPttCommonDTO, MgrPttSubListDTO mgrPttSubListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.getAndQuery("x.tableptt_id", mgrPttCommonDTO.getTablePttId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	
    	if (!"".equals(mgrPttSubListDTO.getTablePttSubId()))
        {
            query.getAndQuery("x.tablepttsub_id", mgrPttSubListDTO.getTablePttSubId());
            return query.toString();
        }
    	
    	return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MgrPttSubListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("DELETE FROM TATABLEPTTSUB				");
    	query.append("WHERE  tablepttsub_id = '"+id+"'		");
    	query.append("  AND  comp_no		= '"+compNo+"'	");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
}