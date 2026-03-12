package dream.pers.priv.info.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.pers.priv.info.dao.MaChangePwDAO;
import dream.pers.priv.info.dto.MaChangePwDTO;

/**
 * 시스템코드-분류 dao
 * @author  kim21017
 * @version $Id: MaChangePwDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maChangePwDAOTarget"
 * @spring.txbn id="maChangePwDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaChangePwDAOOraImpl extends BaseJdbcDaoSupportOra implements MaChangePwDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaChangePwDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maChangePwDTO
     * @return
     */
    public MaChangePwDTO findDetail(MaChangePwDTO maChangePwDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT														");
        query.append("       x.user_id			userId,								");
        query.append("       x.user_no			userNo,								");
        query.append("       x.user_name		userName,							");
        query.append("       x.password			oldPwTemp							");
        query.append("FROM   TAUSER x												");
        query.append("WHERE  x.user_id 			= '"+maChangePwDTO.getUserId()+"'	");
        query.append("  AND  x.comp_no 			= '"+maChangePwDTO.getCompNo()+"'	");
    
        MaChangePwDTO maChangePwDTO1 = 
        		(MaChangePwDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaChangePwDTO()));
        
        return maChangePwDTO1;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaChangePwDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maChangePwDTO
     * @return
     */
    public int updateDetail(MaChangePwDTO maChangePwDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAUSER  SET	");
    	query.append("	password		= ?,");
    	query.append("	change_pwd_date  = TO_CHAR(SYSDATE,'YYYYMMDD')");
    	query.append("WHERE user_id 	= ?	");
    	query.append("  AND comp_no		= ?	");
    	
    	Object[] objects = new Object[] {
    			CommonUtil.aesEncodeString(maChangePwDTO.getNewPw()),
    			maChangePwDTO.getUserId(),
    			maChangePwDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}