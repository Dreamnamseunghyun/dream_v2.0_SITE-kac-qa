package enhance.kac.edu.treval.job.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.treval.job.dao.EduTrevalJobPracDetailDAO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracDetailDTO;

/**
 * 직무교육훈련실기 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduTrevalJobPracDetailDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduTrevalJobPracDetailDAOTarget"
 * @spring.txbn id="eduTrevalJobPracDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrevalJobPracDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduTrevalJobPracDetailDAO
{
    public EduTrevalJobPracDetailDTO findDetail(EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      x.description             AS eduPracticalListDesc   ");
        query.append("      ,x.list_points            AS listPoints             ");
        query.append("      ,x.list_score             AS listScore              ");
        query.append("      ,x.remark                 AS remark                 ");
        query.append("      ,x.edupractical_id        AS eduPracticalId         ");
        query.append("      ,x.edupracticallist_id    AS eduPracticalListId     ");
        query.append("FROM  TAEDUPRACTICALLIST x                                ");
        query.append("WHERE 1=1                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.edupracticallist_id", eduTrevalJobPracCommonDTO.getEduPracticalListId());
        
        EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO = 
        		(EduTrevalJobPracDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduTrevalJobPracDetailDTO()));
        
        return eduTrevalJobPracDetailDTO;
    }
    
    public int insertDetail(EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
       
        query.append("INSERT INTO TAEDUPRACTICALLIST (  ");
        query.append("    comp_no                       ");
        query.append("    ,edupracticallist_id          ");
        query.append("    ,edupractical_id              ");
        query.append("    ,description                  ");
        query.append("    ,list_points                  ");
        query.append("    ,list_score                   ");
        query.append("    ,REMARK                       ");
        query.append(") VALUES (                        ");
        query.append("    ?                             ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append("    ,?                            ");
        query.append(")                                 ");

        Object[]  objects = new Object[] {
                compNo
                ,eduTrevalJobPracDetailDTO.getEduPracticalListId()
                ,eduTrevalJobPracDetailDTO.getEduPracticalId()
                ,eduTrevalJobPracDetailDTO.getEduPracticalListDesc()
                ,eduTrevalJobPracDetailDTO.getListPoints()
                ,eduTrevalJobPracDetailDTO.getListScore()
                ,eduTrevalJobPracDetailDTO.getRemark()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
     
        query.append("UPDATE                                ");
        query.append("      TAEDUPRACTICALLIST              ");
        query.append("SET                                   ");
        query.append("      description           = ?       ");
        query.append("      ,list_points          = ?       ");
        query.append("      ,list_score           = ?       ");
        query.append("      ,REMARK               = ?       ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no               = ?       ");
        query.append("AND   edupracticallist_id   = ?       ");

        Object[] objects = new Object[] {
                eduTrevalJobPracDetailDTO.getEduPracticalListDesc()
                ,eduTrevalJobPracDetailDTO.getListPoints()
                ,eduTrevalJobPracDetailDTO.getListScore()
                ,eduTrevalJobPracDetailDTO.getRemark()
                ,compNo
                ,eduTrevalJobPracDetailDTO.getEduPracticalListId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int updateJobDetail(EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                                                    ");
        query.append("      TAEDUPRACTICAL                                      ");
        query.append("SET                                                       ");
        query.append("      total_score = NVL((SELECT                           ");
        query.append("                               SUM(list_points)           ");
        query.append("                         FROM  TAEDUPRACTICALLIST         ");
        query.append("                         WHERE 1=1                        ");
        query.append("                         AND   comp_no         = ?        ");
        query.append("                         AND   edupractical_id = ?        ");
        query.append("                        ), 0)                             ");
        query.append("      ,practical_score = NVL((SELECT                      ");
        query.append("                                    SUM(list_score)       ");
        query.append("                              FROM  TAEDUPRACTICALLIST    ");
        query.append("                              WHERE 1=1                   ");
        query.append("                              AND   comp_no         = ?   ");
        query.append("                              AND   edupractical_id = ?   ");
        query.append("                             ), 0)                        ");
        query.append("WHERE 1=1                                                 ");
        query.append("AND   comp_no               = ?                           ");
        query.append("AND   edupractical_id       = ?                           ");
        
        Object[] objects = new Object[] {
                compNo
                ,eduTrevalJobPracDetailDTO.getEduPracticalId()
                ,compNo
                ,eduTrevalJobPracDetailDTO.getEduPracticalId()
                ,compNo
                ,eduTrevalJobPracDetailDTO.getEduPracticalId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}
