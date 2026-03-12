package enhance.kac.edu.trplan.job.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class EduTrplanJobSchedListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduTrplanJobSchedListDAO
{
    public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                ");
        query.append("      ''                        AS isDelCheck         ");
        query.append("      ,''                       AS seqNo              ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.description                           ");
        query.append("        FROM  TAEDUCOURSELIST a                       ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.comp_no = x.comp_no                   ");
        query.append("        AND   a.courselist_id = x.courselist_id       ");
        query.append("      )                         AS courseListDesc     ");
        query.append("      ,x.list_start_date        AS listStartDate      ");
        query.append("      ,x.list_end_date          AS listEndDate        ");
        query.append("      ,x.edu_total_time         AS eduTotalTime       ");
        query.append("      ,SFACODE_TO_DESC(x.speciallist_status,'SPECIAL_STATUS','SYS','','"+loginUser.getLangId()+"') AS specialListStatusDesc   ");
        query.append("      ,x.speciallist_status     AS specialListStatus  ");
        query.append("      ,x.courselist_id          AS courseListId       ");
        query.append("      ,x.eduspecial_id          AS eduSpecialId       ");
        query.append("      ,x.eduspeciallist_id      AS eduSpecialListId   ");
        query.append("FROM  TAEDUSPECIALLIST x                              ");
        query.append("WHERE 1=1                                             ");
        query.append(this.getWhere(eduTrplanJobCommonDTO,eduTrplanJobSchedListDTO,loginUser));
        query.append("ORDER BY x.eduspeciallist_id                          ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                    ");
        query.append("      COUNT(1)            ");
        query.append("FROM  TAEDUSPECIALLIST x  ");
        query.append("WHERE 1=1                 ");
        query.append(this.getWhere(eduTrplanJobCommonDTO,eduTrplanJobSchedListDTO,loginUser)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    public int deleteList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("DELETE                               ");
    	query.append("FROM  TAEDUSPECIALLIST               ");
    	query.append("WHERE 1=1                            ");
    	query.append("AND   comp_no = '"+compNo+"'         ");
    	query.append("AND   eduspeciallist_id = '"+id+"'   ");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	query.getAndQuery("x.eduspecial_id", eduTrplanJobCommonDTO.getEduSpecialId());
    	
    	if (!"".equals(eduTrplanJobSchedListDTO.getEduSpecialListId()))
        {
            query.getAndQuery("x.eduspeciallist_id", eduTrplanJobSchedListDTO.getEduSpecialListId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}