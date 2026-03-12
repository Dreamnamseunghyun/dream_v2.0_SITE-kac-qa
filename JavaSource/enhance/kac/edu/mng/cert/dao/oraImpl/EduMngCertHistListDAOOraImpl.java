package enhance.kac.edu.mng.cert.dao.oraImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.cert.dao.EduMngCertHistListDAO;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;

/**
 * 자격증관리 이력  dao
 * @author  kim21017
 * @version $Id: EduMngCertHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduMngCertHistListDAOTarget"
 * @spring.txbn id="eduMngCertHistListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngCertHistListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduMngCertHistListDAO
{
    public List findList(EduMngCertCommonDTO eduMngCertCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = loginUser.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      ''                            AS isDelCheck         ");
        query.append("      ,''                           AS seqNo              ");
        query.append("      ,(SELECT                                            ");
        query.append("              a.description                               ");
        query.append("        FROM  TAEDUCERT a                                 ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   a.comp_no = y.comp_no                       ");
        query.append("        AND   a.educert_id = y.educert_id                 ");
        query.append("      )                             AS eduCertDesc        ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+loginUser.getLangId()+"')   AS eduUsrCertTypeDesc          ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_H_STATUS','SYS','','"+loginUser.getLangId()+"') AS eduUsrCertStatusDesc    ");
        query.append("      ,y.issue_auth                 AS issueAuth          ");
        query.append("      ,x.issue_date                 AS issueDate          ");
        query.append("      ,x.exp_date                   AS expDate            ");
        query.append("      ,x.eduusrcert_type            AS eduUsrCertType     ");
        query.append("      ,x.eduusrcert_status          AS eduUsrCertStatus   ");
        query.append("      ,y.educert_id                 AS eduCertId          ");
        query.append("      ,x.eduusrcert_id              AS eduUsrCertId       ");
        query.append("      ,x.eduusrcerthist_id          AS eduUsrCertHistId   ");
        query.append("FROM  TAEDUUSRCERTHIST x                                  ");
        query.append("      ,TAEDUUSRCERT y                                     ");
        query.append("WHERE 1=1                                                 ");
        query.append("AND   x.eduusrcert_id = y.eduusrcert_id                   ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.eduusrcert_id", eduMngCertCommonDTO.getEduUsrCertId());
        query.append("ORDER BY x.eduusrcerthist_id DESC						    ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public String findTotalCount(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM  TAEDUUSRCERTHIST x                                  ");
        query.append("      ,TAEDUUSRCERT y                                     ");
        query.append("WHERE 1=1                                                 ");
        query.append("AND   x.eduusrcert_id = y.eduusrcert_id                   ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.eduusrcert_id", eduMngCertCommonDTO.getEduUsrCertId());
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    @Override
    public int deleteList(String eduUsrCertHistId, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        int rntValue=0;
        
        query.append("DELETE TAEDUUSRCERTHIST         ");
        query.append(" WHERE  comp_no          = ?    ");
        query.append("  AND  eduusrcerthist_id = ?    ");
        
        Object[] objects = new Object[] { 
                  loginUser.getCompNo()
                 ,eduUsrCertHistId
        };
        
        rntValue=this.getJdbcTemplate().update(query.toString(), objects);
        
        return rntValue;
    }
}
