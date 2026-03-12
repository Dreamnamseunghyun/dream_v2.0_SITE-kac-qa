package enhance.kac.edu.course.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.LovEduCourseCertListDAO;
import enhance.kac.edu.course.dto.LovEduCourseCertListDTO;

/**
 * 교육훈련자격증 - LOV dao
 * @author  hyosung
 * @version LovEduCourseCertListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovEduCourseCertListDAOTarget"
 * @spring.txbn id="lovEduCourseCertListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEduCourseCertListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEduCourseCertListDAO
{
    public List findList(LovEduCourseCertListDTO lovEduCourseCertListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
      
        query.append("SELECT                                        ");
        query.append("      x.educert_id          AS eduCertId      ");
        query.append("      ,x.educert_no         AS eduCertNo      ");
        query.append("      ,x.description        AS eduCertDesc    ");
        query.append("      ,x.validity_year      AS validityYear   ");
        query.append("      ,x.validity_time      AS validityTime   ");
        query.append("      ,x.issue_auth         AS issueAuth      ");
        query.append("      ,x.cert_eq_desc       AS certEqDesc     ");
        query.append("      ,x.cert_create_date   AS certCreateDate ");
        query.append("FROM  TAEDUCERT x                             ");
        query.append("WHERE 1=1                                     ");
        query.getAndQuery("x.comp_no", compNo);
        query.getLikeQuery("x.description", lovEduCourseCertListDTO.getDescription());
        query.getLikeQuery("x.issue_auth", lovEduCourseCertListDTO.getIssueAuth());
        query.getOrderByQuery("x.educert_id", lovEduCourseCertListDTO.getOrderBy(), lovEduCourseCertListDTO.getDirection());
        //return getJdbcTemplate().queryForList(query.toString(lovEduCourseCertListDTO.getIsLoadMaxCount(),lovEduCourseCertListDTO.getFirstRow()));
        return getJdbcTemplate().queryForList(query.toString());
    }
   
    public String  findTotalCount(LovEduCourseCertListDTO lovEduCourseCertListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = lovEduCourseCertListDTO.getCompNo();
        
        query.append("SELECT                                                 ");
        query.append("      count(1)                                         ");
        query.append("FROM  TAEDUCERT x                             ");
        query.append("WHERE 1=1                                     ");
        query.getAndQuery("x.comp_no", compNo);
        query.getLikeQuery("x.description", lovEduCourseCertListDTO.getDescription());
        query.getLikeQuery("x.issue_auth", lovEduCourseCertListDTO.getIssueAuth());

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}