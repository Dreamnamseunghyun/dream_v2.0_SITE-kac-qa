package dream.rcm.pmtask.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.rcm.pmtask.dao.RcmPmtaskListDAO;
import dream.rcm.pmtask.dto.RcmPmtaskCommonDTO;

/**
 * dao
 * @author  kim21017
 * @version $Id: RcmPmtaskListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="rcmPmtaskListDAOTarget"
 * @spring.txbn id="rcmPmtaskListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmPmtaskListDAOSqlImpl extends BaseJdbcDaoSupportSql implements RcmPmtaskListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RcmPmtaskListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmPmtaskCommonDTO
     * @return List
     */
    public List findList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT                   								");
        query.append("       '' AS seqNo,									");
        query.append("       '' AS isDelCheck,								");
        query.append("       x.question_id AS questionId,					");
        query.append("       x.question_no AS questionNo,					");
        query.append("       x.title AS questionTitle,						");
        query.append("       x.description AS questionDesc,					");
        query.append("       (SELECT count(1) 								");
        query.append("          FROM TAANSWER a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.question_id = x.question_id) ansCnt,	");
        query.append("       (SELECT description 							");
        query.append("          FROM TADEPT a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.dept_id = x.dept_id) regDept,		");
        query.append("       (SELECT user_name 								");
        query.append("          FROM TAUSER a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.user_id = x.user_id) regUser,		");
        query.getDate("x.reg_date", "regDate");
        query.append("FROM   TAQUESTION x        							");
        query.append("WHERE  1=1               								");
        query.append(this.getWhere(rcmPmtaskCommonDTO));
        query.append("ORDER by x.reg_date desc       						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: RcmPmtaskListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmPmtaskCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(RcmPmtaskCommonDTO rcmPmtaskCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
//        if (!"".equals(rcmPmtaskCommonDTO.getQuestionId()))
//        {
//            query.getAndQuery("x.question_id", rcmPmtaskCommonDTO.getQuestionId());
//            return query.toString();
//        }
//        query.getAndQuery("x.question_no", rcmPmtaskCommonDTO.getFilterQuestionNo());
//        query.getAndQuery("x.title", rcmPmtaskCommonDTO.getFilterQuestionTitle());
//        query.getAndDateQuery("x.reg_date", rcmPmtaskCommonDTO.getFilterStartRegDate(), rcmPmtaskCommonDTO.getFilterEndRegDate());
//        query.getCodeLikeQuery("x.user_id", "(SELECT a.user_name FROM  TAUSER a WHERE a.user_id = x.user_id AND a.comp_no='"+rcmPmtaskCommonDTO.getCompNo()+"')", 
//        		rcmPmtaskCommonDTO.getFilterUserId(), rcmPmtaskCommonDTO.getFilterUserDesc());
//        query.getDeptLevelQuery("x.dept_id", rcmPmtaskCommonDTO.getFilterDeptId(), rcmPmtaskCommonDTO.getFilterDeptDesc(), rcmPmtaskCommonDTO.getCompNo());
//        
        
        
        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: RcmPmtaskListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteList(String id, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	String qnaId = id;
    	
    	query.append("DELETE FROM TAQUESTION			");
    	query.append("WHERE question_id = '"+qnaId+"'	");
    	query.getAndQuery("comp_no", user.getCompNo());
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAANSWER				");
    	query.append("WHERE question_id = '"+qnaId+"'	");
    	query.getAndQuery("comp_no", user.getCompNo());
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }

	@Override
	public List findList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}
}