package enhance.kac.edu.trainrecord.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordCrsDetailDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsDetailDTO;

/**
 * 교육훈련기록부 - 교육과정 상세 dao
 * @author hyosung
 * @version $Id: EduTrainRecordCrsDetailDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduTrainRecordCrsDetailDAOTarget"
 * @spring.txbn id="eduTrainRecordCrsDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrainRecordCrsDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduTrainRecordCrsDetailDAO
{
    public EduTrainRecordCrsDetailDTO findDetail(EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      SFACODE_TO_DESC(y.educrslst_type,'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    eduCrslstTypeDesc");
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
        query.getAndQuery("x.eduuserplan_id", eduTrainRecordCrsCommonDTO.getEduUserPlanId());
  
        EduTrainRecordCrsDetailDTO eduTrainRecordCrsDetailDTO = 
        		(EduTrainRecordCrsDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduTrainRecordCrsDetailDTO()));
        
        return eduTrainRecordCrsDetailDTO;
    }
}
