package dream.pers.appln.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.pers.appln.dao.MaAppLineListDAO;
import dream.pers.appln.dto.MaAppLineCommonDTO;

/**
 * dao
 * @author  kim21017
 * @version $Id: MaAppLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maAppLineListDAOTarget"
 * @spring.txbn id="maAppLineListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaAppLineListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaAppLineListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaAppLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maAppLineCommonDTO
     * @return List
     */
    public List findQnaList(MaAppLineCommonDTO maAppLineCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                        ");
        query.append("       '' AS seqNo,                                           ");
        query.append("       '' AS isDelCheck,                                      ");
        query.append("       title,                                                 ");
        query.append("       remark,                                                ");
        query.append("       apprline_id apprlineId                                 ");
        query.append("FROM  TAAPPRLINE                                              ");
        query.append("WHERE 1 = 1                                                   ");
        query.append(this.getWhere(maAppLineCommonDTO));
        
        query.getOrderByQuery("apprline_id DESC", maAppLineCommonDTO.getOrderBy(), maAppLineCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maAppLineCommonDTO.getIsLoadMaxCount(), maAppLineCommonDTO.getFirstRow()));
    }
   
    public String  findTotalCount(MaAppLineCommonDTO maAppLineCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maAppLineCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM  TAAPPRLINE                                              ");
        query.append("WHERE 1 = 1                                                   ");
        query.append(this.getWhere(maAppLineCommonDTO));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaAppLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maAppLineCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaAppLineCommonDTO maAppLineCommonDTO)
    {        
        QueryBuffer query = new QueryBuffer();
        if (!"".equals(maAppLineCommonDTO.getApprlineId()))
        {
            query.getAndQuery("apprline_id", maAppLineCommonDTO.getApprlineId());
            return query.toString();
        }
        
        query.getLikeQuery("title", maAppLineCommonDTO.getTitle());
        query.getAndQuery("emp_id", maAppLineCommonDTO.getEnterBy());

        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaAppLineListDAO.java,v 1.0 2015   5/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteQna(String id, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	String qnaId = id;
    	
    	query.append("DELETE FROM TAAPPRLINE			");
    	query.append("WHERE apprline_id = '"+qnaId+"'	");

    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAAPPRLINEUSR				");
    	query.append("WHERE apprline_id = '"+qnaId+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }

    public int insertLine(MaAppLineCommonDTO maAppLineCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TAAPPRUSR                                     ");
        query.append("  (comp_no,       apprusr_id,    apprlist_id,             ");
        query.append("   appr_seq,        appr_by,    apprusr_action,           ");
        query.append("   apprusr_status                                         ");
        query.append("  )  SELECT                                               ");
        query.append("   comp_no,      SQAAPPRUSR_ID.NEXTVAL, ?,                ");
        query.append("   appr_seq,    appr_by,    ?,                            ");
        query.append("   ?                                                      ");
        query.append("   FROM TAAPPRLINEUSR                                     ");
        query.append("   WHERE apprline_id =  ?                                 ");

        
        Object[] objects = new Object[] {
                maAppLineCommonDTO.getApprlistId(),
                "Z",
                "Z",
                maAppLineCommonDTO.getApprlineId()
        };
        return getJdbcTemplate().update(query.toString(), objects);
    }
}