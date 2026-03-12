package enhance.kac.edu.trplan.job.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedPlanDetailDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanListDTO;

/**
 * 직무교육훈련 교과목 상세 dao
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedPlanDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduTrplanJobSchedPlanDetailDAOTarget"
 * @spring.txbn id="eduTrplanJobSchedPlanDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanJobSchedPlanDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduTrplanJobSchedPlanDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: EduTrplanJobSchedPlanDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public EduTrplanJobSchedPlanDetailDTO findDetail(EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("SELECT												");
        query.append("       x.rcmfunc_no					rcmFuncNo,		");
        query.append("       x.description 					description,	");
        query.append("       x.remark 						remark,			");
        query.append("       x.rcmfunc_id 					rcmFuncId		");
        query.append("FROM   TARCMFUNC x	    							");
    
        EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO = 
        		(EduTrplanJobSchedPlanDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduTrplanJobSchedPlanDetailDTO()));
        
        return eduTrplanJobSchedPlanDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: EduTrplanJobSchedPlanDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduTrplanJobSchedPlanDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     */
    public int updateDetail(EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TARCMFUNC SET				");
    	query.append("	rcmfunc_no				= ?,	");
    	query.append("	description				= ?,	");
    	query.append("	remark					= ?		");
    	query.append("WHERE rcmfunc_id		    = ?	    ");
    	query.append("  AND comp_no			    = ?		");
    	
    	Object[] objects = new Object[] {
    	        user.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: EduTrplanJobSchedPlanDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduTrplanJobSchedPlanDetailDTO
     * @param maPmMstrCommonDTO
     * @return
     */
    public int insertDetail(EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TARCMFUNC							");
    	query.append("	(comp_no,		rcmlist_id,		rcmfunc_id,	");
    	query.append("	 rcmfunc_no,	description,	remark		");
    	query.append("	)VALUES										");
    	query.append("	(?,				?,			?,				");
    	query.append("	 ?,				?,			?				");
    	query.append("	)											");
    	
    	Object[] objects = new Object[] {
    			eduTrplanJobSchedPlanDetailDTO.getRemark()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}