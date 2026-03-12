package enhance.kac.edu.trplan.job.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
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
public class EduTrplanJobSchedPlanDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduTrplanJobSchedPlanDetailDAO
{
    public EduTrplanJobSchedPlanDetailDTO findDetail(EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
        query.append("SELECT                                                ");
        query.append("      x.detail_start_date       AS detailStartDate    ");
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
        query.append("      ,x.detail_contents        AS detailContents     ");
        query.append("      ,x.remark                 AS remark             ");
        query.append("      ,x.eduspecial_id          AS eduSpecialId       ");
        query.append("      ,x.eduspeciallist_id      AS eduSpecialListId   ");
        query.append("      ,x.eduspecialdetail_id    AS eduSpecialDetailId ");
        query.append("FROM  TAEDUSPECIALDETAIL x                            ");
        query.append("WHERE 1=1                                             ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.eduspecialdetail_id", eduTrplanJobSchedPlanListDTO.getEduSpecialDetailId());
    
        EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO = 
        		(EduTrplanJobSchedPlanDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduTrplanJobSchedPlanDetailDTO()));
        
        return eduTrplanJobSchedPlanDetailDTO;
    }
    
    public int updateDetail(EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE                               ");
    	query.append("      TAEDUSPECIALDETAIL             ");
    	query.append("SET                                  ");
    	query.append("      detail_start_date     = ?      ");
    	query.append("      ,detail_start_time    = ?      ");
    	query.append("      ,detail_end_date      = ?      ");
    	query.append("      ,detail_end_time      = ?      ");
    	query.append("      ,detail_edu_time      = ?      ");
    	query.append("      ,edutch_id            = ?      ");
    	query.append("      ,detail_contents      = ?      ");
    	query.append("      ,REMARK               = ?      ");
    	query.append("WHERE 1=1                            ");
    	query.append("AND   comp_no               = ?      ");
    	query.append("AND   eduspecialdetail_id   = ?      ");
    	
    	Object[] objects = new Object[] {
    			eduTrplanJobSchedPlanDetailDTO.getDetailStartDate()
    			,eduTrplanJobSchedPlanDetailDTO.getDetailStartTime()
    			,eduTrplanJobSchedPlanDetailDTO.getDetailEndDate()
    			,eduTrplanJobSchedPlanDetailDTO.getDetailEndTime()
    			,eduTrplanJobSchedPlanDetailDTO.getDetailEduTime()
    			,eduTrplanJobSchedPlanDetailDTO.getEduTchId()
    			,eduTrplanJobSchedPlanDetailDTO.getDetailContents()
    			,eduTrplanJobSchedPlanDetailDTO.getRemark()
    			,user.getCompNo()
    			,eduTrplanJobSchedPlanDetailDTO.getEduSpecialDetailId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int insertDetail(EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAEDUSPECIALDETAIL ( ");
    	query.append("    comp_no                      ");
    	query.append("    ,eduspecialdetail_id         ");
    	query.append("    ,eduspeciallist_id           ");
    	query.append("    ,eduspecial_id               ");
    	query.append("    ,detail_start_date           ");
    	query.append("    ,detail_start_time           ");
    	query.append("    ,detail_end_date             ");
    	query.append("    ,detail_end_time             ");
    	query.append("    ,detail_edu_time             ");
    	query.append("    ,edutch_id                   ");
    	query.append("    ,detail_contents             ");
    	query.append("    ,REMARK                      ");
    	query.append(") VALUES (                       ");
    	query.append("    ?                            ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append("    ,?                           ");
    	query.append(")                                ");
    	
    	Object[] objects = new Object[] {
    	        user.getCompNo()
    	        ,eduTrplanJobSchedPlanDetailDTO.getEduSpecialDetailId()
    	        ,eduTrplanJobSchedPlanDetailDTO.getEduSpecialListId()
    	        ,eduTrplanJobSchedPlanDetailDTO.getEduSpecialId()
    	        ,eduTrplanJobSchedPlanDetailDTO.getDetailStartDate()
    	        ,eduTrplanJobSchedPlanDetailDTO.getDetailStartTime()
    	        ,eduTrplanJobSchedPlanDetailDTO.getDetailEndDate()
    	        ,eduTrplanJobSchedPlanDetailDTO.getDetailEndTime()
    	        ,eduTrplanJobSchedPlanDetailDTO.getDetailEduTime()
    	        ,eduTrplanJobSchedPlanDetailDTO.getEduTchId()
    	        ,eduTrplanJobSchedPlanDetailDTO.getDetailContents()
    	        ,eduTrplanJobSchedPlanDetailDTO.getRemark()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}
