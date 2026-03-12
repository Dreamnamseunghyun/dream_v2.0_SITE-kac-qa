package dream.rcm.pmtask.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.rcm.pmtask.dao.RcmPmtaskDetailDAO;
import dream.rcm.pmtask.dto.RcmPmtaskCommonDTO;
import dream.rcm.pmtask.dto.RcmPmtaskDetailDTO;

/**
 * 상세 dao
 * 
 * @author kim21017
 * @version $Id: RcmPmtaskDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="rcmPmtaskDetailDAOTarget"
 * @spring.txbn id="rcmPmtaskDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmPmtaskDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements RcmPmtaskDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: RcmPmtaskDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmPmtaskCommonDTO
     * @return
     */
    public RcmPmtaskDetailDTO findDetail(RcmPmtaskCommonDTO rcmPmtaskCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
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
        query.append("       (SELECT user_name 								");
        query.append("          FROM TAUSER a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.user_id = x.user_id) userDesc,		");
        query.append("		x.reg_date AS regDate							");
        query.append("FROM   TAQUESTION x        							");
        query.append("WHERE  x.comp_no = '"+rcmPmtaskCommonDTO.getCompNo()+"' 	");
//        query.append("  AND  x.question_id = "+rcmPmtaskCommonDTO.getQuestionId()+"");
    
        RcmPmtaskDetailDTO rcmPmtaskDetailDTO = 
        		(RcmPmtaskDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new RcmPmtaskDetailDTO()));
        
        return rcmPmtaskDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RcmPmtaskDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmPmtaskDetailDTO
     * @return
     */
    public int insertDetail(RcmPmtaskDetailDTO rcmPmtaskDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAQUESTION							");
    	query.append("	(comp_no,		question_id,	question_no,	");
    	query.append("	 reg_date,		dept_id,		user_id,		");
    	query.append("	 title,			description						");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?								");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			rcmPmtaskDetailDTO.getCompNo(),
//    			rcmPmtaskDetailDTO.getQuestionId(),
//    			rcmPmtaskDetailDTO.getQuestionNo(),
//    			rcmPmtaskDetailDTO.getRegDate(),
//    			rcmPmtaskDetailDTO.getDeptId(),
//    			rcmPmtaskDetailDTO.getUserId(),
//    			rcmPmtaskDetailDTO.getQuestionTitle(),
//    			rcmPmtaskDetailDTO.getQuestionDesc()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: RcmPmtaskDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmPmtaskDetailDTO
     * @return
     */
    public int updateDetail(RcmPmtaskDetailDTO rcmPmtaskDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAQUESTION SET			");
    	query.append("	title				= ?,	");
    	query.append("	description			= ?		");
    	query.append("WHERE question_id		= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	Object[] objects = new Object[] {
//    			rcmPmtaskDetailDTO.getQuestionTitle(),
//    			rcmPmtaskDetailDTO.getQuestionDesc(),
//    			rcmPmtaskDetailDTO.getQuestionId(),
//    			rcmPmtaskDetailDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: RcmPmtaskDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmPmtaskDetailDTO
     * @return
     */
    public int confirmDetail(RcmPmtaskDetailDTO rcmPmtaskDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("");
    	
    	Object[] objects = new Object[] {
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}