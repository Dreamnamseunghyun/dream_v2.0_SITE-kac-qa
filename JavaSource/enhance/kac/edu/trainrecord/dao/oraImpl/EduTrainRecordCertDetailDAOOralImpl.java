package enhance.kac.edu.trainrecord.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordCertDetailDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertDetailDTO;

/**
 * 교육훈련기록부 - 자격 상세 dao
 * @author hyosung
 * @version $Id: EduTrainRecordCertDetailDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduTrainRecordCertDetailDAOTarget"
 * @spring.txbn id="eduTrainRecordCertDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrainRecordCertDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduTrainRecordCertDetailDAO
{
    public EduTrainRecordCertDetailDTO findDetail(EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      y.description             AS eduUsrCertDesc ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+user.getLangId()+"') AS eduUsrCertTypeDesc         ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','','"+user.getLangId()+"')   AS eduUsrCertStatusDesc ");
        query.append("      ,x.issue_date             AS issueDate      ");
        query.append("      ,x.exp_date               AS expDate        ");
        query.append("      ,x.issue_auth             AS issueAuth      ");
        query.append("      ,x.remark                 AS remark         ");
        query.append("      ,x.emp_id                 AS empId          ");
        query.append("      ,x.eduusrcert_id          AS eduUsrCertId   ");
        query.append("FROM  TAEDUUSRCERT x                              ");
        query.append("      ,TAEDUCERT y                                ");
        query.append("WHERE 1=1                                         ");
        query.append("AND   x.comp_no = y.comp_no                       ");
        query.append("AND   x.educert_id = y.educert_id                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.eduusrcert_id", eduTrainRecordCertCommonDTO.getEduUsrCertId());
  
        EduTrainRecordCertDetailDTO eduTrainRecordCertDetailDTO = 
        		(EduTrainRecordCertDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduTrainRecordCertDetailDTO()));
        
        return eduTrainRecordCertDetailDTO;
    }
}
