package enhance.kac.edu.trainrecord.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordCrsListDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsCommonDTO;

/**
 * 교육훈련기록부 - 교육과정 목록 dao
 * @author  hyosung
 * @version EduTrainRecordCrsListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduTrainRecordCrsListDAOTarget"
 * @spring.txbn id="eduTrainRecordCrsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrainRecordCrsListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduTrainRecordCrsListDAO
{
    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      ''                    AS isDelCheck         ");
        query.append("      ,''                   AS seqNo              ");
        query.append("      ,SFACODE_TO_DESC(y.educrslst_type,'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    eduCrslstTypeDesc");
        query.append("      ,x.description        AS eduUserPlanDesc    ");
        query.append("      ,y.edu_inst           AS eduInst            ");
        query.append("      ,x.result_start_date  AS resultStartDate    ");
        query.append("      ,x.result_end_date    AS resultEndDate      ");
        query.append("      ,y.description        AS eduCrslstDesc      ");
        query.append("      ,x.eduuserplan_id     AS eduUserPlanId      ");
        query.append("      ,x.educrslst_id       AS eduCrslstId        ");
        query.append("FROM  TAEDUUSERPLAN x                             ");
        query.append("      ,TAEDUCRSLST y                              ");
        query.append("WHERE 1=1                                         ");
        query.append("AND   x.comp_no = y.comp_no                       ");
        query.append("AND   x.educrslst_id = y.educrslst_id             ");
        query.append("AND   x.edu_status IN ('C', 'D')                  ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.emp_id", eduTrainRecordCommonDTO.getEmpId());
        query.append("ORDER BY x.eduuserplan_id                         ");
        
        return getJdbcTemplate().queryForList(query.toString(eduTrainRecordCrsCommonDTO.getIsLoadMaxCount(),eduTrainRecordCrsCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduTrainRecordCrsCommonDTO.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      COUNT(*)                                    ");
        query.append("FROM  TAEDUUSERPLAN x                             ");
        query.append("      ,TAEDUCRSLST y                              ");
        query.append("WHERE 1=1                                         ");
        query.append("AND   x.comp_no = y.comp_no                       ");
        query.append("AND   x.educrslst_id = y.educrslst_id             ");
        query.append("AND   x.edu_status IN ('C', 'D')                  ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.emp_id", eduTrainRecordCommonDTO.getEmpId());
    
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
