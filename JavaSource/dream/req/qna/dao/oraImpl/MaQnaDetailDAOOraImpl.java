package dream.req.qna.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.req.qna.dao.MaQnaDetailDAO;
import dream.req.qna.dto.MaQnaCommonDTO;
import dream.req.qna.dto.MaQnaDetailDTO;

/**
 * 질의 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaQnaDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maQnaDetailDAOTarget"
 * @spring.txbn id="maQnaDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaQnaDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaQnaDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaQnaDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maQnaCommonDTO
     * @return
     */
    public MaQnaDetailDTO findDetail(MaQnaCommonDTO maQnaCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                   								");
        query.append("       x.question_id AS questionId,					");
        query.append("       x.question_no AS questionNo,					");
        query.append("       x.title AS questionTitle,						");
        query.append("       x.description AS questionDesc,					");
        query.append("       x.dept_id AS deptId,							");
        query.append("       (SELECT description 							");
        query.append("          FROM TADEPT a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.dept_id = x.dept_id) deptDesc,		");
        query.append("       x.user_id AS userId,							");
        query.append("       (SELECT emp_name 								");
        query.append("          FROM TAEMP a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.emp_id = x.user_id) userDesc,		");
        query.append("		x.reg_date AS regDate,							");
        query.append("		NVL(x.is_top,'N') AS isTop, 					");
        query.append("      x.user_id AS questionUserId,                    ");
        query.append("      x.question_type AS questionType                 ");
        query.append("FROM   TAQUESTION x        							");
        query.append("WHERE  x.comp_no = '"+maQnaCommonDTO.getCompNo()+"' 	");
        query.append("  AND  x.question_id = "+maQnaCommonDTO.getQuestionId()+"");
    
        MaQnaDetailDTO maQnaDetailDTO = 
        		(MaQnaDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaQnaDetailDTO()));
        
        return maQnaDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaQnaDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maQnaDetailDTO
     * @return
     */
    public int insertDetail(MaQnaDetailDTO maQnaDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAQUESTION							");
    	query.append("	(comp_no,		question_id,	question_no,	");
    	query.append("	 reg_date,		dept_id,		user_id,		");
    	query.append("	 title,			description,    is_top,   		");
    	query.append("   question_type                                  ");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,              ?,   			");
    	query.append("   ?                                              ");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			maQnaDetailDTO.getCompNo(),
    			maQnaDetailDTO.getQuestionId(),
    			maQnaDetailDTO.getQuestionNo(),
    			maQnaDetailDTO.getRegDate(),
    			maQnaDetailDTO.getDeptId(),
    			maQnaDetailDTO.getUserId(),
    			maQnaDetailDTO.getQuestionTitle(),
    			maQnaDetailDTO.getQuestionDesc(),
    			"N".equals(maQnaDetailDTO.getIsTop())?"":maQnaDetailDTO.getIsTop(),
    			maQnaDetailDTO.getQuestionType()        
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaQnaDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maQnaDetailDTO
     * @return
     */
    public int updateDetail(MaQnaDetailDTO maQnaDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAQUESTION SET			");
    	query.append("	title				= ?,	");
    	query.append("	is_top				= ?,	");
    	query.append("	description			= ?		");
    	query.append("WHERE question_id		= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	Object[] objects = new Object[] {
    			maQnaDetailDTO.getQuestionTitle(),
    			"N".equals(maQnaDetailDTO.getIsTop())?"":maQnaDetailDTO.getIsTop(),
    			maQnaDetailDTO.getQuestionDesc(),
    			maQnaDetailDTO.getQuestionId(),
    			maQnaDetailDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: MaQnaDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maQnaDetailDTO
     * @return
     */
    public int confirmDetail(MaQnaDetailDTO maQnaDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("");
    	
    	Object[] objects = new Object[] {
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}