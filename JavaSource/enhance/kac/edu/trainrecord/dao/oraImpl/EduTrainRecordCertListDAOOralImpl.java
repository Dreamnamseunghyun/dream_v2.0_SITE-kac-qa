package enhance.kac.edu.trainrecord.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordCertListDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertCommonDTO;

/**
 * 교육훈련기록부 - 자격 목록 dao
 * @author  hyosung
 * @version EduTrainRecordCertListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduTrainRecordCertListDAOTarget"
 * @spring.txbn id="eduTrainRecordCertListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrainRecordCertListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduTrainRecordCertListDAO
{
    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      ''                        AS isDelCheck     ");
        query.append("      ,''                       AS seqNo          ");
        query.append("      ,y.description            AS eduUsrCertDesc ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+user.getLangId()+"') AS eduUsrCertTypeDesc         ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','','"+user.getLangId()+"')   AS eduUsrCertStatusDesc ");
        query.append("      ,x.issue_date             AS issueDate      ");
        query.append("      ,x.exp_date               AS expDate        ");
        query.append("      ,x.issue_auth             AS issueAuth      ");
        query.append("      ,x.emp_id                 AS empId          ");
        query.append("      ,x.eduusrcert_id          AS eduUsrCertId   ");
        query.append("FROM  TAEDUUSRCERT x                              ");
        query.append("      ,TAEDUCERT y                                ");
        query.append("WHERE 1=1                                         ");
        query.append("AND   x.comp_no = y.comp_no                       ");
        query.append("AND   x.educert_id = y.educert_id                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.emp_id", eduTrainRecordCommonDTO.getEmpId());

        return getJdbcTemplate().queryForList(query.toString(eduTrainRecordCertCommonDTO.getIsLoadMaxCount(),eduTrainRecordCertCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduTrainRecordCertCommonDTO.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      COUNT(*)                                    ");
        query.append("FROM  TAEDUUSRCERT x                              ");
        query.append("      ,TAEDUCERT y                                ");
        query.append("WHERE 1=1                                         ");
        query.append("AND   x.comp_no = y.comp_no                       ");
        query.append("AND   x.educert_id = y.educert_id                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.emp_id", eduTrainRecordCommonDTO.getEmpId());
    
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
