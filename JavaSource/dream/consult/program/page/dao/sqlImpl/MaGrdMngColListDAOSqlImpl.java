package dream.consult.program.page.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.consult.program.page.dao.MaGrdMngColListDAO;
import dream.consult.program.page.dto.MaGrdMngCommonDTO;

/**
 * 칼럼 목록 dao
 * @author  jung7126
 * @version $Id: MaGrdMngColListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="maGrdMngColListDAOTarget"
 * @spring.txbn id="maGrdMngColListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaGrdMngColListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaGrdMngColListDAO
{
    /**
     * grid find
     * @author  jung7126
     * @version $Id: MaGrdMngColListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maGrdMngCommonDTO
     * @param user 
     * @return List
     */
    public List findColList(MaGrdMngCommonDTO maGrdMngCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                                        ");
        query.append("       '' seqNo,                                                              ");
        query.append("       '' isDelCheck,                                                         ");
        query.append("       column_id columnId,                                                    ");
        query.append("       (SELECT a.key_name                                                     ");
        query.append("        FROM   TALANG a                                                       ");
        query.append("        WHERE  a.key_type = 'LABEL'                                           ");
        query.append("          AND  a.lang = '"+user.getLangId()+"'                                ");
        query.append("          AND  a.key_no = x.key_no) columnDesc,                               ");
        query.append("       dbo.SFACODE_TO_DESC(x.type,'COLUMN_TYPE','SYS','','"+user.getLangId()+"') type,	");
        query.append("       x.width,                                                               ");
        query.append("       x.ord_no ordNo,                                                        ");
        query.append("       CASE x.hidden WHEN 'true' THEN 'Y' ELSE 'N' END as hidden,             ");
        query.append("       x.pggridcol_id pggridcolId                                             ");
        query.append("FROM   TAPGGRIDCOL x                                                          ");
        query.append("WHERE  1=1													                ");
        query.append(this.getWhere(maGrdMngCommonDTO, user));
        query.append("ORDER BY x.ord_no                 							                ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaGrdMngColListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteColList(String id)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	String grdColId=id;
    	
    	query.append("DELETE FROM TAPGGRIDCOL					    ");
    	query.append("WHERE  pggridcol_id 	= '"+grdColId+"'		");
    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaGrdMngCommonDTO maGrdMngCommonDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	query.getAndQuery("x.pggrid_id", maGrdMngCommonDTO.getPgGridId());
    	if (!"".equals(maGrdMngCommonDTO.getPgGridColId()))
        {
            query.getAndQuery("x.pggridcol_id", maGrdMngCommonDTO.getPgGridColId());
            return query.toString();
        }
    	
    	return query.toString();
    }
    
}