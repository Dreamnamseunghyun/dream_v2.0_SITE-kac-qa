package dream.rcm.fmea.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.rcm.fmea.dao.RcmFmeaCrityListDAO;
import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCrityListDTO;

/**
 * 목록 dao
 * @author  kim21017
 * @version $Id: RcmFmeaCrityListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="rcmFmeaCrityListDAOTarget"
 * @spring.txbn id="rcmFmeaCrityListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmFmeaCrityListDAOSqlImpl extends BaseJdbcDaoSupportSql implements RcmFmeaCrityListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RcmFmeaCrityListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCommonDTO
     * @param rcmFmeaCrityListDTO
     * @return List
     */
    public List findList(RcmFmeaCommonDTO rcmFmeaCommonDTO, RcmFmeaCrityListDTO rcmFmeaCrityListDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = rcmFmeaCommonDTO.getCompNo();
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
        query.append(this.getWhere(rcmFmeaCommonDTO,rcmFmeaCrityListDTO));
        query.append("ORDER BY x.answer_no									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: RcmFmeaCrityListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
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
    
    private String getWhere(RcmFmeaCommonDTO rcmFmeaCommonDTO, RcmFmeaCrityListDTO rcmFmeaCrityListDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
//    	query.getAndQuery("x.question_id", rcmFmeaCommonDTO.getQuestionId());
//    	if (!"".equals(rcmFmeaCrityListDTO.getAnswerId()))
//        {
//            query.getAndQuery("x.answer_id", rcmFmeaCrityListDTO.getAnswerId());
//            return query.toString();
//        }
    	
    	return query.toString();
    }

	@Override
	public int deleteList(String deleteRow) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void insertCrity(RcmFmeaCommonDTO rcmFmeaCommonDTO, RcmFmeaCrityListDTO rcmFmeaCrityListDTO) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteCrity(RcmFmeaCommonDTO rcmFmeaCommonDTO, RcmFmeaCrityListDTO rcmFmeaCrityListDTO) {
		// TODO Auto-generated method stub
		
	}
}