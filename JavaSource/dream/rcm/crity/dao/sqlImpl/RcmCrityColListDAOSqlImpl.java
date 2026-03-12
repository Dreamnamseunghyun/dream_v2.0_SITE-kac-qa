package dream.rcm.crity.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.rcm.crity.dao.RcmCrityColListDAO;
import dream.rcm.crity.dto.RcmCrityColListDTO;
import dream.rcm.crity.dto.RcmCrityCommonDTO;

/**
 * Criticality Matrix Col Page - List DAO implements
 * @author kim21017
 * @version $Id: RcmCrityColListDAOSqlImpl.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="rcmCrityColListDAOTarget"
 * @spring.txbn id="rcmCrityColListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmCrityColListDAOSqlImpl extends BaseJdbcDaoSupportSql implements RcmCrityColListDAO
{
	public List findList(RcmCrityCommonDTO rcmCrityCommonDTO, RcmCrityColListDTO rcmCrityColListDTO, User user) throws Exception
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT													");
        query.append("		''								AS seqNo			");
        query.append("		,''								AS isDelCheck		");
        query.append("		,x.critylist_id					AS crityListId		");
        query.append("		,x.critycol_id					AS crityColId		");
        query.append("		,x.col_name						AS crityColDesc		");
        query.append("		,x.ord_no						AS ordNo			");
        query.append("		,x.remark						AS remark			");
        query.append("FROM TACRITYCOL x											");
    	query.append("WHERE  1=1												");
    	query.getStringEqualQuery("x.comp_no", user.getCompNo());
    	query.getAndNumKeyQuery("x.critylist_id", rcmCrityCommonDTO.getCrityListId());
    	
    	if (!"".equals(rcmCrityColListDTO.getCrityColId()))
        {
            query.getAndQuery("x.critycol_id", rcmCrityColListDTO.getCrityColId());
        }
    	
        query.append("ORDER BY x.ord_no		 									");
        
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    public int deleteList(String id, User user) throws Exception
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TACRITYCOL		");
        query.append("WHERE  comp_no 		= ?		");
        query.append("  AND  critycol_id  	= ?		");
        
        Object[] objects = new Object[] {   
                user.getCompNo()
                ,id
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    public int deleteValList(String id, User user) throws Exception
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TACRITYVALUE		");
        query.append("WHERE  comp_no 		= ?		");
        query.append("  AND  critycol_id  	= ?		");
        
        Object[] objects = new Object[] {   
                user.getCompNo()
                ,id
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}