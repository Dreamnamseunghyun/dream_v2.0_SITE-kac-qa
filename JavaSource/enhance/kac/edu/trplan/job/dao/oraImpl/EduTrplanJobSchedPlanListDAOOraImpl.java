package enhance.kac.edu.trplan.job.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class EduTrplanJobSchedPlanListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduTrplanJobSchedPlanListDAO
{
    public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                ");
        query.append("      ''                        AS isDelCheck         ");
        query.append("      ,''                       AS seqNo              ");
        query.append("      ,x.detail_start_date      AS detailStartDate    ");
        query.append("      ,x.detail_start_time      AS detailStartTime    ");
        query.append("      ,x.detail_end_date        AS detailEndDate      ");
        query.append("      ,x.detail_end_time        AS detailEndTime      ");
        query.append("      ,x.detail_edu_time        AS detailEduTime      ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.emp_name                              ");
        query.append("        FROM  TAEMP a                                 ");
        query.append("              ,TAEDUTCH b                             ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.comp_no = b.comp_no                   ");
        query.append("        AND   a.emp_id = b.emp_id                     ");
        query.append("        AND   b.comp_no = x.comp_no                   ");
        query.append("        AND   b.edutch_id = x.edutch_id               ");
        query.append("      )                         AS eduTchDesc         ");
        query.append("      ,x.edutch_id              AS eduTchId           ");
        query.append("      ,x.eduspecial_id          AS eduSpecialId       ");
        query.append("      ,x.eduspeciallist_id      AS eduSpecialListId   ");
        query.append("      ,x.eduspecialdetail_id    AS eduSpecialDetailId ");
        query.append("FROM  TAEDUSPECIALDETAIL x                            ");
        query.append("WHERE 1=1                                             ");
        query.append(this.getWhere(eduTrplanJobCommonDTO, eduTrplanJobSchedListDTO, eduTrplanJobSchedPlanListDTO, loginUser));
        query.append("ORDER BY x.eduspecialdetail_id						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                    ");
        query.append("      COUNT(1)            ");
        query.append("FROM  TAEDUSPECIALDETAIL x");
        query.append("WHERE 1=1                 ");
        query.append(this.getWhere(eduTrplanJobCommonDTO, eduTrplanJobSchedListDTO, eduTrplanJobSchedPlanListDTO, loginUser));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);        
    }
    
    public int deleteList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("DELETE                               ");
    	query.append("FROM  TAEDUSPECIALDETAIL             ");
    	query.append("WHERE 1=1                            ");
    	query.append("AND   eduspecialdetail_id = '"+id+"' ");
    	query.append("AND   comp_no = '"+compNo+"'         ");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	query.getAndQuery("x.eduspeciallist_id", eduTrplanJobSchedListDTO.getEduSpecialListId());
    	
    	if (!"".equals(eduTrplanJobSchedPlanListDTO.getEduSpecialDetailId()))
        {
            query.getAndQuery("x.eduspecialdetail_id", eduTrplanJobSchedPlanListDTO.getEduSpecialDetailId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}
