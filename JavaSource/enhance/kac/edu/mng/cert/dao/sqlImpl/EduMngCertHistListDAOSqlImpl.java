package enhance.kac.edu.mng.cert.dao.sqlImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.mng.cert.dao.EduMngCertHistListDAO;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistListDTO;

/**
 * 자격증관리 이력  dao
 * @author  kim21017
 * @version $Id: EduMngCertHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduMngCertHistListDAOTarget"
 * @spring.txbn id="eduMngCertHistListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngCertHistListDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduMngCertHistListDAO
{
    public List findList(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertHistListDTO eduMngCertHistListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT												");
        query.append("       '' 							isDelCheck		");
        query.append("      ,'' 							seqNo			");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+loginUser.getLangId()+"')    eduUsrcertType    ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','','"+loginUser.getLangId()+"')    eduUsrcertStatus    ");
        query.append("      ,x.issue_auth 					issueAuth		");
        query.append("      ,x.issue_date 					issueDate		");
        query.append("      ,x.exp_date 					issueDate		");
        query.append("      ,x.eduusrcert_id 				eduUsrcertId	");
        query.append("FROM  TAEDUUSRCERTHIST x								");
        query.append("WHERE 1=1												");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.eduusrcert_id", eduMngCertCommonDTO.getEduUsrCertId());
        query.append("ORDER BY x.eduusrcerthist_id DESC						");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.mng.cert.dao.EduMngCertHistListDAO#findList(enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO, common.bean.User)
     */
    @Override
    public List findList(EduMngCertCommonDTO eduMngCertCommonDTO,
            User loginUser)
    {
        // TODO Auto-generated method stub
        return null;
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.mng.cert.dao.EduMngCertHistListDAO#findTotalCount(enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO, common.bean.User)
     */
    @Override
    public String findTotalCount(EduMngCertCommonDTO eduMngCertCommonDTO,
            User user) throws IOException
    {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int deleteList(String id, User loginUser) {
        // TODO Auto-generated method stub
        return 0;
    }
}
