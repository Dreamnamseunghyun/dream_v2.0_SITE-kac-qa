package enhance.kac.edu.trplan.job.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedPlanListDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanListDTO;

/**
 * 직무교육훈련 교과목  dao
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedPlanListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduTrplanJobSchedPlanListDAOTarget"
 * @spring.txbn id="eduTrplanJobSchedPlanListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanJobSchedPlanListDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduTrplanJobSchedPlanListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: EduTrplanJobSchedPlanListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduTrplanJobCommonDTO
     * @param loginUser
     * @return List
     */
    public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT												");
        query.append("       '' 							seqNo,			");
        query.append("       '' 							isDelCheck,		");
        query.append("       x.rcmfunc_no 					rcmFuncNo,		");
        query.append("       x.description 					description,	");
        query.append("       x.remark 						remark,			");
        query.append("       x.rcmfunc_id 					rcmFuncId		");
        query.append("FROM   TARCMFUNC x	 								");
        query.append("WHERE 1=1												");
        query.append(this.getWhere(eduTrplanJobCommonDTO,eduTrplanJobSchedListDTO,loginUser));
        query.append("ORDER BY x.rcmfunc_id									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: EduTrplanJobSchedPlanListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("DELETE FROM TARCMFUNC							");
    	query.append("WHERE  rcmfunc_id 	= '"+id+"'				");
    	query.append("  AND  comp_no		= '"+compNo+"'			");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.getAndQuery("x.rcmlist_id", eduTrplanJobCommonDTO.getEduSpecialId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	
    	return query.toString();
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedPlanListDAO#findTotalCount(enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO, enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO, enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanListDTO, common.bean.User)
     */
    @Override
    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO,
            EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO,
            EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO,
            User loginUser)
    {
        // TODO Auto-generated method stub
        return null;
    }
}