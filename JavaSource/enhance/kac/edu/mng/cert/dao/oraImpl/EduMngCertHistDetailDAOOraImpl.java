package enhance.kac.edu.mng.cert.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.cert.dao.EduMngCertHistDetailDAO;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistDetailDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistListDTO;

/**
 * 자격증관리 이력 상세 dao
 * @author  kim21017
 * @version $Id: EduMngCertHistDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduMngCertHistDetailDAOTarget"
 * @spring.txbn id="eduMngCertHistDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngCertHistDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduMngCertHistDetailDAO
{
    public EduMngCertHistDetailDTO findDetail(EduMngCertHistListDTO eduMngCertHistListDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
        query.append("SELECT                                                    ");
        query.append("      (SELECT                                             ");
        query.append("             a.description                                ");
        query.append("       FROM  TAEDUCERT a                                  ");
        query.append("       WHERE 1=1                                          ");
        query.append("       AND   a.comp_no = y.comp_no                        ");
        query.append("       AND   a.educert_id = y.educert_id                  ");
        query.append("      )                             AS eduCertDesc        ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+user.getLangId()+"')   AS eduUsrCertTypeDesc       ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_H_STATUS','SYS','','"+user.getLangId()+"') AS eduUsrCertStatusDesc ");
        query.append("      ,y.issue_auth                 AS issueAuth          ");
        query.append("      ,x.issue_date                 AS issueDate          ");
        query.append("      ,x.exp_date                   AS expDate            ");
        query.append("      ,''                           AS stopDate           ");
        query.append("      ,x.remark                     AS remark             ");
        query.append("      ,x.eduusrcert_type            AS eduUsrCertType     ");
        query.append("      ,x.eduusrcert_status          AS eduUsrCertStatus   ");
        query.append("      ,y.educert_id                 AS eduCertId          ");
        query.append("      ,x.eduusrcert_id              AS eduUsrCertId       ");
        query.append("      ,x.eduusrcerthist_id          AS eduUsrCertHistId   ");
        query.append("FROM  TAEDUUSRCERTHIST x                                  ");
        query.append("      ,TAEDUUSRCERT y                                     ");
        query.append("WHERE 1=1                                                 ");
        query.append("AND   x.eduusrcert_id = y.eduusrcert_id                   ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.eduusrcerthist_id", eduMngCertHistListDTO.getEduUsrCertHistId());
        
        EduMngCertHistDetailDTO eduMngCertHistDetailDTO = 
        		(EduMngCertHistDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduMngCertHistDetailDTO()));
        
        return eduMngCertHistDetailDTO;
    }

    @Override
    public int update(EduMngCertHistDetailDTO eduMngCertHistDetailDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAEDUUSRCERTHIST SET       ");
        query.append("     eduusrcert_type       = ?    ");
        query.append("    ,eduusrcert_status     = ?    ");
        query.append("    ,issue_date            = ?    ");
        query.append("    ,exp_date              = ?    ");
        query.append("    ,remark                = ?    ");
        query.append("WHERE comp_no              = ?    ");
        query.append("  AND eduusrcerthist_id    = ?    ");
        
        Object[] objects = new Object[] {
                eduMngCertHistDetailDTO.getEduUsrCertType()
                ,eduMngCertHistDetailDTO.getEduUsrCertStatus()
                ,eduMngCertHistDetailDTO.getIssueDate()
                ,eduMngCertHistDetailDTO.getExpDate()
                ,eduMngCertHistDetailDTO.getRemark()
                ,user.getCompNo()
                ,eduMngCertHistDetailDTO.getEduUsrCertHistId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}
