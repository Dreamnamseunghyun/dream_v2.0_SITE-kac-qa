package enhance.kac.edu.trplan.job.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedListDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;

/**
 * 직무교육훈련 교과목  dao
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduTrplanJobSchedListDAOTarget"
 * @spring.txbn id="eduTrplanJobSchedListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanJobSchedListDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduTrplanJobSchedListDAO
{
    public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT												");
        query.append("       '' 							seqNo,			");
        query.append("       '' 							isDelCheck,		");
        query.append("       y.item_no 						itemNo,			");
        query.append("       y.description 					description,	");
        query.append("		(SELECT full_desc								");
        query.append("		   FROM TAEQCTG									");
        query.append("		  WHERE comp_no = y.comp_no						");
        query.append("		    AND eqctg_id = y.eqctg_id)	eqCtgDesc,		");
        query.append("		(SELECT full_desc								");
        query.append("		   FROM TAEQLOC									");
        query.append("		  WHERE comp_no = y.comp_no						");
        query.append("		    AND eqloc_id = y.eqloc_id)	eqLocDesc,		");
        query.append("       x.remark 						remark,			");
        query.append("       x.rcmeq_id 					rcmEqId			");
        query.append("FROM   TARCMEQ x INNER JOIN TAEQUIPMENT y	 			");
        query.append("	ON 	 x.comp_no = y.comp_no							");
        query.append(" AND 	 x.equip_id = y.equip_id						");
        query.append("WHERE 1=1												");
        query.append(this.getWhere(eduTrplanJobCommonDTO,eduTrplanJobSchedListDTO,loginUser));
        query.append("ORDER BY x.rcmeq_id									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public int deleteList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("DELETE FROM TARCMEQ						");
    	query.append("WHERE  rcmeq_id 	= '"+id+"'				");
    	query.append("  AND  comp_no	= '"+compNo+"'			");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	return query.toString();
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedListDAO#findTotalCount(enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO, enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO, common.bean.User)
     */
    @Override
    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO,
            EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User loginUser)
    {
        // TODO Auto-generated method stub
        return null;
    }
}