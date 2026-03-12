package enhance.kac.edu.hist.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.hist.dao.EduHistUsrplanDetailDAO;
import enhance.kac.edu.hist.dto.EduHistUsrplanDetailDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;

/**
 * 교육훈련기록 교육 상세 dao
 * @author  kim21017
 * @version $Id: EduHistUsrplanDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduHistUsrplanDetailDAOTarget"
 * @spring.txbn id="eduHistUsrplanDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduHistUsrplanDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduHistUsrplanDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: EduHistUsrplanDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public EduHistUsrplanDetailDTO findDetail(String eduUsrplanId, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("SELECT												");
        query.append("       x.description									");
        query.append("       ,SFACODE_TO_DESC(x.educrslst_type,'EDUCRSLST_TYPE','SYS','',?)    eduCrslstType    ");
        query.append("       ,x.edu_inst					eduInst			");
        query.append("       ,y.start_date 					startDate		");
        query.append("       ,y.end_date 					endDate			");
        query.append("       ,x.remark 										");
        query.append("       ,x.eduusrplan_id				eduUsrplanId 	");
        query.append("FROM   TAEDUUSRPLAN x LEFT OUTER JOIN TAEDUUSRSCHED Y	");
        query.append("		ON  x.comp_no = y.comp_no						");
        query.append("		AND x.eduusrplan_id = y.eduusrplan_id			");
        query.append("WHERE	 x.comp_no 			= ?							");
        query.append("  AND  x.eduusrplan_id	= ?							");
        
        Object[] objects = new Object[] {   
        		user.getLangId()
        		,user.getCompNo()
        		,eduUsrplanId
                };
    
        EduHistUsrplanDetailDTO eduHistUsrplanDetailDTO = 
        		(EduHistUsrplanDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new EduHistUsrplanDetailDTO()));
        
        return eduHistUsrplanDetailDTO;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: EduHistUsrplanDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrplanDetailDTO
     * @param eduHistCommonDTO
     * @return
     */
    public int updateDetail(EduHistUsrplanDetailDTO eduHistUsrplanDetailDTO, EduHistCommonDTO eduHistCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAEDUUSRPLAN SET			");
    	query.append("	remark					= ?,	");
    	query.append("WHERE eduusrplan_id		= ?	    ");
    	query.append("  AND comp_no			    = ?		");
    	
    	Object[] objects = new Object[] {
    			eduHistUsrplanDetailDTO.getRemark()
    			,eduHistUsrplanDetailDTO.getEduUsrplanId()
    			,eduHistCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}