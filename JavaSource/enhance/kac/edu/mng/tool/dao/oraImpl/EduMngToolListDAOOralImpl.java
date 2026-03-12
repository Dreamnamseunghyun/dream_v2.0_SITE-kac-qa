package enhance.kac.edu.mng.tool.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.tool.dao.EduMngToolListDAO;
import enhance.kac.edu.mng.tool.dto.EduMngToolCommonDTO;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduMngToolListDAOTarget"
 * @spring.txbn id="eduMngToolListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngToolListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduMngToolListDAO
{
    public List findList(EduMngToolCommonDTO eduMngToolCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      ''                        AS isDelCheck     ");
        query.append("      ,''                       AS seqNo          ");
        query.append("      ,x.description            AS toolDesc       ");
        query.append("      ,SFACODE_TO_DESC(x.tool_type,'EDU_TOOL','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    AS toolTypeDesc ");
        query.append("      ,x.airport                AS airport        ");
        query.append("      ,x.tool_type              AS toolType       ");
        query.append("      ,x.edutool_id             AS eduToolId      ");
        query.append("FROM  TAEDUTOOL x                                 ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduMngToolCommonDTO, user)); 
        query.getOrderByQuery("x.edutool_id", eduMngToolCommonDTO.getOrderBy(), eduMngToolCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduMngToolCommonDTO.getIsLoadMaxCount(),eduMngToolCommonDTO.getFirstRow()));
    }
    
    public int deleteList(String id,String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAEDUTOOL		  	                 ");
    	query.append("WHERE  comp_no               =  '"+compNo+"'   ");
    	query.append("  AND  edutool_id            =   '"+id+"'      ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    private String getWhere(EduMngToolCommonDTO eduMngToolCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        if(!"".equals(eduMngToolCommonDTO.getEduToolId())&&eduMngToolCommonDTO.getEduToolId()!=null)
        {
            query.getAndQuery("x.edutool_id", eduMngToolCommonDTO.getEduToolId());
            return query.toString();
        }
        
        query.getLikeQuery("x.description", eduMngToolCommonDTO.getFilterToolDesc());
        query.getLikeQuery("x.airport", eduMngToolCommonDTO.getFilterAirport());
        query.getCodeLikeQuery("x.tool_type","SFACODE_TO_DESC(x.tool_type,'EDU_TOOL','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')",eduMngToolCommonDTO.getFilterToolType(),eduMngToolCommonDTO.getFilterToolTypeDesc());
        
        return query.toString();
    }

    public String  findTotalCount(EduMngToolCommonDTO eduMngToolCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduMngToolCommonDTO.getCompNo();
        
        query.append("SELECT                    ");
        query.append("      COUNT(1)            ");
        query.append("FROM  TAEDUTOOL x         ");
        query.append("WHERE 1=1                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduMngToolCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
