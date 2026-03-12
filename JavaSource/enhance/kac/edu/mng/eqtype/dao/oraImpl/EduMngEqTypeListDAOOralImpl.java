package enhance.kac.edu.mng.eqtype.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.eqtype.dao.EduMngEqTypeListDAO;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeCommonDTO;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduMngEqTypeListDAOTarget"
 * @spring.txbn id="eduMngEqTypeListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngEqTypeListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduMngEqTypeListDAO
{
    public List findList(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      ''                        AS isDelCheck     ");
        query.append("      ,''                       AS seqNo          ");
        query.append("      ,x.edueqtype_no           AS eduEqTypeNo    ");
        query.append("      ,x.description            AS eduEqTypeDesc  ");
        query.append("      ,x.is_use                 AS isUse          ");
        query.append("      ,x.edueqtype_id           AS eduEqTypeId    ");
        query.append("FROM  TAEDUEQTYPE x                               ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduMngEqTypeCommonDTO, user)); 
        query.getOrderByQuery("x.edueqtype_id", eduMngEqTypeCommonDTO.getOrderBy(), eduMngEqTypeCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduMngEqTypeCommonDTO.getIsLoadMaxCount(),eduMngEqTypeCommonDTO.getFirstRow()));
    }
    
    public int deleteList(String id,String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAEDUEQTYPE   		  	         ");
    	query.append("WHERE  comp_no               =  '"+compNo+"'   ");
    	query.append("  AND  edueqtype_id          =   '"+id+"'      ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    private String getWhere(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        if(!"".equals(eduMngEqTypeCommonDTO.getEduEqTypeId())&&eduMngEqTypeCommonDTO.getEduEqTypeId()!=null)
        {
            query.getAndQuery("x.edueqtype_id", eduMngEqTypeCommonDTO.getEduEqTypeId());
            return query.toString();
        }
        
        query.getAndQuery("x.edueqtype_no", eduMngEqTypeCommonDTO.getFilterEduEqTypeNo());
        query.getAndQuery("x.description", eduMngEqTypeCommonDTO.getFilterEduEqTypeDesc());
     
        return query.toString();
    }

    public String  findTotalCount(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduMngEqTypeCommonDTO.getCompNo();
        
        query.append("SELECT                    ");
        query.append("      COUNT(1)            ");
        query.append("FROM  TAEDUEQTYPE x       ");
        query.append("WHERE 1=1                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduMngEqTypeCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
