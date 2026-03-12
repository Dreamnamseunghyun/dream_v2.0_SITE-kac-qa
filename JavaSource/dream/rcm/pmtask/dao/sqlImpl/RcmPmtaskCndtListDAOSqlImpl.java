package dream.rcm.pmtask.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.rcm.pmtask.dao.RcmPmtaskCndtListDAO;
import dream.rcm.pmtask.dto.RcmPmtaskCndtListDTO;
import dream.rcm.pmtask.dto.RcmPmtaskCommonDTO;

/**
 * 목록 dao
 * @author  kim21017
 * @version $Id: RcmPmtaskCndtListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="rcmPmtaskCndtListDAOTarget"
 * @spring.txbn id="rcmPmtaskCndtListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmPmtaskCndtListDAOSqlImpl extends BaseJdbcDaoSupportSql implements RcmPmtaskCndtListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RcmPmtaskCndtListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmPmtaskCommonDTO
     * @param rcmPmtaskCndtListDTO
     * @return List
     */
    public List findList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskCndtListDTO rcmPmtaskCndtListDTO)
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
        query.append(this.getWhere(rcmPmtaskCommonDTO,rcmPmtaskCndtListDTO));
        query.append("ORDER BY x.answer_no									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    
    private String getWhere(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskCndtListDTO rcmPmtaskCndtListDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
//    	query.getAndQuery("x.question_id", rcmPmtaskCommonDTO.getQuestionId());
//    	if (!"".equals(rcmPmtaskCndtListDTO.getAnswerId()))
//        {
//            query.getAndQuery("x.answer_id", rcmPmtaskCndtListDTO.getAnswerId());
//            return query.toString();
//        }
    	
    	return query.toString();
    }

	@Override
	public int deleteList(String string) {
		// TODO Auto-generated method stub
		return 0;
	}

}