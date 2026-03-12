package dream.rcm.crity.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.rcm.crity.dao.RcmCrityValLovDAO;
import dream.rcm.crity.dto.RcmCrityCommonDTO;

/**
 * Criticality Matrix Page - List DAO implements
 * @author kim21017
 * @version $Id: RcmCrityValLovDAOSqlImpl.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="rcmCrityValLovDAOTarget"
 * @spring.txbn id="rcmCrityValLovDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmCrityValLovDAOSqlImpl extends BaseJdbcDaoSupportSql implements RcmCrityValLovDAO
{
	public List findList(RcmCrityCommonDTO rcmCrityCommonDTO, User user) throws Exception
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append("SELECT																			");
        query.append("		''														AS seqNo			");
        query.append("		,''														AS isDelCheck		");
        query.append("		,x.critylist_id											AS crityListId		");
        query.append("		,x.critylist_no											AS crityListNo		");
        query.append("		,x.description											AS crityListDesc	");
        query.append("		,x.is_use												AS isUseId			");
        query.append("		,dbo.SFACODE_TO_DESC(x.is_use,'IS_USE','SYS',''								");
        query.append("							,'"+user.getLangId()+"') 			AS isUseDesc		");
        query.append("		,x.reg_date												AS regDate			");
        query.append("		,x.remark												AS remark			");
        query.append("FROM TACRITYLIST x																");
    	query.append("WHERE  1=1																		");
    	query.append(this.getWhere(rcmCrityCommonDTO, user));
        query.append("ORDER BY x.reg_date desc															");
        
        
        return getJdbcTemplate().queryForList(query.toString());
    } 

	private String getWhere(RcmCrityCommonDTO rcmCrityCommonDTO, User user)
    {        
		QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        if(!"".equals(rcmCrityCommonDTO.getCrityListId())){
        	query.getAndQuery("x.critylist_id", rcmCrityCommonDTO.getCrityListId());
        	return query.toString();
        }
        //Criticality 리스트 명
        query.getLikeQuery("x.description", rcmCrityCommonDTO.getFilterCrityListDesc());

    	return query.toString();
    }

	@Override
	public List findList(RcmCrityCommonDTO rcmCrityCommonDTO, User user, Map<String, String> columnMap,
			Map<String, String> conditionMap) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

}