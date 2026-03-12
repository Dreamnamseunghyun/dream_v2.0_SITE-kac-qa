package enhance.kac.edu.mng.cert.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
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
public class EduMngCertHistDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduMngCertHistDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: EduMngCertHistDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public EduMngCertHistDetailDTO findDetail(EduMngCertHistListDTO eduMngCertHistListDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("SELECT												");
        query.append("       x.notice_no 				noticeNo			");
        query.append("      ,dbo.SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+user.getLangId()+"')    eduUsrcertType    ");
        query.append("      ,dbo.SFACODE_TO_DESC(x.eduusrcerth_status,'EDUUSRCERTH_STATUS','SYS','','"+user.getLangId()+"')    eduUsrcertHStatus    ");
        query.append("       ,x.issue_auth 				issueAuth			");
        query.append("       ,x.issue_date 				issueDate			");
        query.append("       ,x.exp_date 				expDate				");
        query.append("       ,x.remark 										");
        query.append("       ,x.eduusrcerthist_id 		eduUsrcertHistId	");
        query.append("FROM  TAEDUUSRCERTHIST x 								");
        query.append("WHERE	 x.comp_no 			= '"+user.getCompNo()+"'	");
        query.append("  AND  x.eduusrcerthist_id	= '"+eduMngCertHistListDTO.getEduUsrCertHistId()+"'");
    
        EduMngCertHistDetailDTO eduMngCertHistDetailDTO = 
        		(EduMngCertHistDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduMngCertHistDetailDTO()));
        
        return eduMngCertHistDetailDTO;
    }

    @Override
    public int update(EduMngCertHistDetailDTO eduMngCertHistDetailDTO, User user) throws Exception {
        // TODO Auto-generated method stub
        return 0;
    }
}
