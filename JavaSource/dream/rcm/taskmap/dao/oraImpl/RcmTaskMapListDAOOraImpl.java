package dream.rcm.taskmap.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.rcm.taskmap.dao.RcmTaskMapListDAO;
import dream.rcm.taskmap.dto.RcmTaskMapCommonDTO;

/**
 * 질의 dao
 * @author  kim21017
 * @version $Id: RcmTaskMapListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="rcmTaskMapListDAOTarget"
 * @spring.txbn id="rcmTaskMapListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmTaskMapListDAOOraImpl extends BaseJdbcDaoSupportOra implements RcmTaskMapListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RcmTaskMapListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmTaskMapCommonDTO
     * @return List
     */
    public List findQnaList(RcmTaskMapCommonDTO rcmTaskMapCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT		");
        query.append("    ''    seqNo        		");
        query.append("    ,''    isDelCheck          		");
        query.append("    ,pmtaskmaplist_no pmTaskmaplistNo		");
        query.append("    ,description description		");
        query.append("    ,is_use isUse		");
        query.append("    ,reg_date regDate		");
        query.append("    ,remark remark		");
        query.append("    ,pmtaskmaplist_id pmTaskmaplistId		");
        query.append("FROM TAPMTASKMAPLIST		");
        query.append("WHERE 1=1	");
        query.append(this.getWhere(rcmTaskMapCommonDTO));
        query.append("ORDER by pmtaskmaplist_no desc       						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: RcmTaskMapListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmTaskMapCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(RcmTaskMapCommonDTO rcmTaskMapCommonDTO)
    {        
        QueryBuffer query = new QueryBuffer();
        if (!"".equals(rcmTaskMapCommonDTO.getPmTaskMapListId()))
        {
            query.getAndQuery("pmtaskmaplist_id", rcmTaskMapCommonDTO.getPmTaskMapListId());
            return query.toString();
        }
        query.getAndQuery("description", rcmTaskMapCommonDTO.getFilterDesc());

        
        
        
        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: RcmTaskMapListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteQna(String id, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	String pmTaskMapListId = id;
    	
    	query.append("DELETE FROM TAPMTASKMAPLIST			");
    	query.append("WHERE pmtaskmaplist_id = '"+pmTaskMapListId+"'	");
    	query.getAndQuery("comp_no", user.getCompNo());
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	

    	return rtnValue;
    }
}