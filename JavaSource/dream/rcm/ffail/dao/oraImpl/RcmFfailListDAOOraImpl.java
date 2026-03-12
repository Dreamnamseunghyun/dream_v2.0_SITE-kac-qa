package dream.rcm.ffail.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.rcm.ffail.dao.RcmFfailListDAO;
import dream.rcm.ffail.dto.RcmFfailCommonDTO;

/**
 * 질의 dao
 * @author  kim21017
 * @version $Id: RcmFfailListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="rcmFfailListDAOTarget"
 * @spring.txbn id="rcmFfailListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmFfailListDAOOraImpl extends BaseJdbcDaoSupportOra implements RcmFfailListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RcmFfailListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFfailCommonDTO
     * @return List
     */
    public List findQnaList(RcmFfailCommonDTO rcmFfailCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append(" SELECT		");
        query.append("        ''                                                            seqNo,        		");
        query.append("        ''                                                            isDelCheck,    		");
        query.append("        y.rcmlist_no rcmListNo,		");
        query.append("        y.description rcmDesc,		");
        query.append("        x.rcmfunc_no funcNo,		");
        query.append("        x.description funcName,		");
        query.append("        x.remark remark,		");
        query.append("        x.rcmfunc_id rcmFuncId		");
        query.append(" FROM TARCMFUNC x,  TARCMLIST y		");
        query.append(" WHERE x.rcmlist_id= y.rcmlist_id		");
        query.append(this.getWhere(rcmFfailCommonDTO));
        query.append("ORDER by y.rcmlist_no desc , x.rcmfunc_no asc					");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: RcmFfailListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFfailCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(RcmFfailCommonDTO rcmFfailCommonDTO)
    {        
        QueryBuffer query = new QueryBuffer();
        if (!"".equals(rcmFfailCommonDTO.getRcmFuncId()))
        {
            query.getAndQuery("x.rcmfunc_id", rcmFfailCommonDTO.getRcmFuncId());
            return query.toString();
        }
        query.getAndQuery("y.rcmlist_id", rcmFfailCommonDTO.getFilterRcmListId());

        
        
        
        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: RcmFfailListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteQna(String id, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	String rcmFuncId = id;
    	
    	query.append("DELETE FROM TARCMFUNC			");
    	query.append("WHERE rcmfunc_id = '"+rcmFuncId+"'	");
    	query.getAndQuery("comp_no", user.getCompNo());
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	

    	return rtnValue;
    }
}