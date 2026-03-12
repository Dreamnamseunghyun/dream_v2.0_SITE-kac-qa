package enhance.kac.edu.trplan.job.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedDetailDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;

/**
 * 직무교육훈련 교과목 상세 dao
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduTrplanJobSchedDetailDAOTarget"
 * @spring.txbn id="eduTrplanJobSchedDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanJobSchedDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduTrplanJobSchedDetailDAO
{
    public EduTrplanJobSchedDetailDTO findDetail(EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                ");
        query.append("      (SELECT                                         ");
        query.append("             a.description                            ");
        query.append("       FROM  TAEDUCOURSELIST a                        ");
        query.append("       WHERE 1=1                                      ");
        query.append("       AND   a.comp_no = x.comp_no                    ");
        query.append("       AND   a.courselist_id = x.courselist_id        ");
        query.append("      )                         AS courseListDesc     ");
        query.append("      ,x.list_start_date        AS listStartDate      ");
        query.append("      ,x.list_end_date          AS listEndDate        ");
        query.append("      ,x.edu_total_time         AS eduTotalTime       ");
        query.append("      ,SFACODE_TO_DESC(x.speciallist_status,'SPECIAL_STATUS','SYS','','"+user.getLangId()+"') AS specialListStatusDesc   ");
        query.append("      ,x.edu_contents           AS eduContents        ");
        query.append("      ,x.edu_place              AS eduPlace           ");
        query.append("      ,x.remark                 AS remark             ");
        query.append("      ,x.speciallist_status     AS specialListStatus  ");
        query.append("      ,x.courselist_id          AS courseListId       ");
        query.append("      ,x.eduspecial_id          AS eduSpecialId       ");
        query.append("      ,x.eduspeciallist_id      AS eduSpecialListId   ");
        query.append("FROM  TAEDUSPECIALLIST x                              ");
        query.append("WHERE 1=1                                             ");
        query.append("AND   x.comp_no = '"+user.getCompNo()+"'              ");
        query.getAndQuery("x.eduspeciallist_id", eduTrplanJobSchedListDTO.getEduSpecialListId());

        EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO = 
        		(EduTrplanJobSchedDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduTrplanJobSchedDetailDTO()));
        
        return eduTrplanJobSchedDetailDTO;
    }
    
    public int insertDetail(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEDUSPECIALLIST (   ");
    	query.append("    comp_no                      ");
    	query.append("    ,eduspeciallist_id           ");
    	query.append("    ,eduspecial_id               ");
    	query.append("    ,courselist_id               ");
    	query.append("    ,speciallist_status          ");
    	query.append("    ,list_start_date             ");
    	query.append("    ,list_end_date               ");
    	query.append("    ,edu_contents                ");
    	query.append("    ,REMARK                      ");
    	query.append("    ,edu_total_time              ");
    	query.append("    ,edu_place                   ");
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
    	query.append(")                                ");

    	Object[] objects = new Object[] {
    	        user.getCompNo()
    			,eduTrplanJobSchedDetailDTO.getEduSpecialListId()
    			,eduTrplanJobSchedDetailDTO.getEduSpecialId()
    			,eduTrplanJobSchedDetailDTO.getCourseListId()
    			,eduTrplanJobSchedDetailDTO.getSpecialListStatus()
    			,eduTrplanJobSchedDetailDTO.getListStartDate()
    			,eduTrplanJobSchedDetailDTO.getListEndDate()
    			,eduTrplanJobSchedDetailDTO.getEduContents()
    			,eduTrplanJobSchedDetailDTO.getRemark()
    			,eduTrplanJobSchedDetailDTO.getEduTotalTime()
    			,eduTrplanJobSchedDetailDTO.getEduPlace()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE                                ");
        query.append("      TAEDUSPECIALLIST                ");
        query.append("SET                                   ");
        query.append("      speciallist_status    = ?       ");
        query.append("      ,courselist_id        = ?       ");
        query.append("      ,list_start_date      = ?       ");
        query.append("      ,list_end_date        = ?       ");
        query.append("      ,edu_contents         = ?       ");
        query.append("      ,REMARK               = ?       ");
        query.append("      ,edu_total_time       = ?       ");
        query.append("      ,edu_place            = ?       ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no               = ?       ");
        query.append("AND   eduspeciallist_id     = ?       ");

        Object[] objects = new Object[] {
                eduTrplanJobSchedDetailDTO.getSpecialListStatus()
                ,eduTrplanJobSchedDetailDTO.getCourseListId()
                ,eduTrplanJobSchedDetailDTO.getListStartDate()
                ,eduTrplanJobSchedDetailDTO.getListEndDate()
                ,eduTrplanJobSchedDetailDTO.getEduContents()
                ,eduTrplanJobSchedDetailDTO.getRemark()
                ,eduTrplanJobSchedDetailDTO.getEduTotalTime()
                ,eduTrplanJobSchedDetailDTO.getEduPlace()
                ,user.getCompNo()
                ,eduTrplanJobSchedDetailDTO.getEduSpecialListId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int completeDetail(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE                                ");
        query.append("      TAEDUSPECIALLIST                ");
        query.append("SET                                   ");
        query.append("      speciallist_status    = ?       ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no               = ?       ");
        query.append("AND   eduspeciallist_id     = ?       ");
        
        Object[] objects = new Object[] {
                "C"
                ,user.getCompNo()
                ,eduTrplanJobSchedDetailDTO.getEduSpecialListId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int checkSpecialDetail(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int resultValue = 0;
        query.append("SELECT                                                                        ");
        query.append("      SUM(CASE WHEN x.speciallist_status = 'C' THEN 0 ELSE 1 END) checkStatus ");
        query.append("FROM  TAEDUSPECIALLIST x                                                      ");
        query.append("WHERE 1=1                                                                     ");
        query.append("AND   x.comp_no = '"+user.getCompNo()+"'                                      ");
        query.getAndQuery("x.eduspecial_id", eduTrplanJobCommonDTO.getEduSpecialId());
        
        String checkVal = QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
        
        if(Integer.parseInt(checkVal) == 0)
        {
            query = new QueryBuffer();
            
            query.append("UPDATE                            ");
            query.append("      TAEDUSPECIAL                ");
            query.append("SET                               ");
            query.append("      special_status    = ?       ");
            query.append("      ,comp_date = TO_CHAR(SYSDATE, 'YYYYMMDD')   ");
            query.append("WHERE 1=1                         ");
            query.append("AND   comp_no           = ?       ");
            query.append("AND   eduspecial_id     = ?       ");
            
            Object[] objects = new Object[] {
                    "C"
                    ,user.getCompNo()
                    ,eduTrplanJobCommonDTO.getEduSpecialId()
            };
            
            resultValue = getJdbcTemplate().update(query.toString(), objects);
        }
        else
        {
            resultValue = 0;
        }
        
        return resultValue;
    }
}
