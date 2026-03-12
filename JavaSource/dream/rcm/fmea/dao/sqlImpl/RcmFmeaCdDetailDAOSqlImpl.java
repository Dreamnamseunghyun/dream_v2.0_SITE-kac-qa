package dream.rcm.fmea.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.rcm.fmea.dao.RcmFmeaCdDetailDAO;
import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdDetailDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;

/**
 * 상세 dao
 * @author  kim21017
 * @version $Id: RcmFmeaCdDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="rcmFmeaCdDetailDAOTarget"
 * @spring.txbn id="rcmFmeaCdDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmFmeaCdDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements RcmFmeaCdDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: RcmFmeaCdDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdListDTO
     * @param rcmFmeaCommonDTO
     * @return
     */
    public RcmFmeaCdDetailDTO findDetail(RcmFmeaCdListDTO rcmFmeaCdListDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = rcmFmeaCommonDTO.getCompNo();
        
        query.append("SELECT												");
        query.append("       x.question_id			AS questionId,			");
        query.append("       x.answer_no			AS answerNo,			");
        query.append("       x.description			AS answerDesc,			");
        query.append("       x.dept_id				AS deptId,				");
        query.append("       (SELECT description 							");
        query.append("          FROM TADEPT a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.dept_id = x.dept_id) deptDesc,		");
        query.append("       x.user_id				AS userId,				");
        query.append("       (SELECT user_name 								");
        query.append("          FROM TAUSER a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.user_id = x.user_id) userDesc,		");
        query.append("       x.answer_id				AS answerId,		");
        query.append("		x.reg_date AS regDate							");
        query.append("FROM TAANSWER x										");
        query.append("WHERE x.comp_no = '"+compNo+"'						");
//        query.getAndQuery("x.answer_id",rcmFmeaCdListDTO.getAnswerId());
//        query.getAndQuery("x.question_id",rcmFmeaCommonDTO.getQuestionId());
//    
        RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO1 = 
        		(RcmFmeaCdDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new RcmFmeaCdDetailDTO()));
        
        return rcmFmeaCdDetailDTO1;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: RcmFmeaCdDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdDetailDTO
     * @param rcmFmeaCommonDTO
     * @return
     */
    public int updateDetail(RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAANSWER SET				");
    	query.append("	description				= ?		");
    	query.append("WHERE answer_id 			= ?		");
    	query.append("  AND question_id			= ? 	");
    	query.append("  AND comp_no				= ? 	");
    	
    	Object[] objects = new Object[] {
//    			rcmFmeaCdDetailDTO.getAnswerDesc(),
//    			rcmFmeaCdDetailDTO.getAnswerId(),
//    			rcmFmeaCommonDTO.getQuestionId(),
//    			rcmFmeaCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RcmFmeaCdDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmFmeaCdDetailDTO
     * @param rcmFmeaCommonDTO
     * @return
     */
    public int insertDetail(RcmFmeaCdDetailDTO rcmFmeaCdDetailDTO, RcmFmeaCommonDTO rcmFmeaCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAANSWER (								");
    	query.append("	comp_no,		answer_id,		question_id,		");
    	query.append("	description,	reg_date,		dept_id,			");
    	query.append("	user_id,		answer_no							");
    	query.append("	)	VALUES				(							");
    	query.append("	?,				?,					?,				");
    	query.append("	?,				?,					?,				");
    	query.append("	?,				?									");
    	query.append("	)													");
    	
    	Object[] objects = new Object[] {
//    			rcmFmeaCommonDTO.getCompNo(),
//    			rcmFmeaCdDetailDTO.getAnswerId(),
//    			rcmFmeaCommonDTO.getQuestionId(),
//    			rcmFmeaCdDetailDTO.getAnswerDesc(),
//    			rcmFmeaCdDetailDTO.getRegDate(),
//    			rcmFmeaCdDetailDTO.getDeptId(),
//    			rcmFmeaCdDetailDTO.getUserId(),
//    			rcmFmeaCdDetailDTO.getAnswerNo()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
}