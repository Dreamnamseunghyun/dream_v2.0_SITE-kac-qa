package dream.rcm.pmtask.dao.sqlImpl;

import java.util.List;

import com.fins.org.json.JSONObject;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.rcm.pmtask.dao.RcmPmtaskMapListDAO;
import dream.rcm.pmtask.dto.RcmPmtaskCommonDTO;
import dream.rcm.pmtask.dto.RcmPmtaskMapListDTO;

/**
 * 목록 dao
 * @author  kim21017
 * @version $Id: RcmPmtaskMapListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="rcmPmtaskMapListDAOTarget"
 * @spring.txbn id="rcmPmtaskMapListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmPmtaskMapListDAOSqlImpl extends BaseJdbcDaoSupportSql implements RcmPmtaskMapListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RcmPmtaskMapListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmPmtaskCommonDTO
     * @param rcmPmtaskMapListDTO
     * @return List
     */
    public List findList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskMapListDTO rcmPmtaskMapListDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = rcmPmtaskCommonDTO.getCompNo();
        query.append("SELECT												");
        query.append("       '' seqNo,										");
        query.append("       '' isDelCheck,									");
        query.append("       x.question_id			AS questionId,			");
        query.append("       x.answer_no			AS answerNo,			");
        query.append("       x.description			AS answerDesc,			");
        query.append("       (SELECT description 							");
        query.append("          FROM TADEPT a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.dept_id = x.dept_id) regDept,		");
        query.append("       (SELECT user_name 								");
        query.append("          FROM TAUSER a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.user_id = x.user_id) regUser,		");
        query.append("       x.answer_id				AS answerId,		");
        query.getDate("x.reg_date", "regDate");
        query.append("FROM TAANSWER x										");
        query.append("WHERE x.comp_no = '"+compNo+"'						");
        query.append(this.getWhere(rcmPmtaskCommonDTO,rcmPmtaskMapListDTO));
        query.append("ORDER BY x.answer_no									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: RcmPmtaskMapListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteList(String deleteRow, String deleteRowsExt)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	String question_id=deleteRow;
    	String answer_id=deleteRowsExt;
    	
    	query.append("DELETE FROM TAANSWER						");
    	query.append("WHERE question_id 	= '"+question_id+"'	");
    	query.append("  AND answer_id 	= '"+answer_id+"'		");
    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskMapListDTO rcmPmtaskMapListDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
//    	query.getAndQuery("x.question_id", rcmPmtaskCommonDTO.getQuestionId());
//    	if (!"".equals(rcmPmtaskMapListDTO.getAnswerId()))
//        {
//            query.getAndQuery("x.answer_id", rcmPmtaskMapListDTO.getAnswerId());
//            return query.toString();
//        }
    	
    	return query.toString();
    }

	@Override
	public List findQuestionList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskMapListDTO rcmPmtaskMapListDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void insertMapList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskMapListDTO rcmPmtaskMapListDTO,
			JSONObject json) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskMapListDTO rcmPmtaskMapListDTO) {
		// TODO Auto-generated method stub
		
	}
}