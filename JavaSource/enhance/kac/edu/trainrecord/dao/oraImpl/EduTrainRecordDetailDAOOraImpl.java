package enhance.kac.edu.trainrecord.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordDetailDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordDetailDTO;

/**
 * 교육훈련기록부 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduTrainRecordDetailDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduTrainRecordDetailDAOTarget"
 * @spring.txbn id="eduTrainRecordDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrainRecordDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduTrainRecordDetailDAO
{
    public EduTrainRecordDetailDTO findDetail(EduTrainRecordCommonDTO eduTrainRecordCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        
        query.append("SELECT                                    ");
        query.append("      (SELECT                             ");
        query.append("             a.description                ");
        query.append("       FROM  TADEPT a                     ");
        query.append("       WHERE 1=1                          ");
        query.append("       AND   a.comp_no = x.comp_no        ");
        query.append("       AND   a.dept_id = x.dept_id        ");
        query.append("      )                     AS deptDesc   ");
        query.append("      ,x.emp_name           AS empName    ");
        query.append("      ,x.grade              AS grade      ");
        query.append("      ,x.position           AS position   ");
        query.append("      ,x.hire_date          AS hireDate   ");
        query.append("      ,x.emp_id             AS empId      ");
        query.append("FROM  TAEMP x                             ");
        query.append("WHERE 1=1                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.emp_id", eduTrainRecordCommonDTO.getEmpId());
   
        EduTrainRecordDetailDTO eduTrainRecordDetailDTO = 
        		(EduTrainRecordDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduTrainRecordDetailDTO()));
        
        return eduTrainRecordDetailDTO;
    }
    
    public String findUserId(EduTrainRecordCommonDTO eduTrainRecordCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                    				");
        query.append("       min(user_id)                       				");
        query.append("FROM   TAUSER			                     				");
        query.append("WHERE  emp_id = '"+eduTrainRecordCommonDTO.getEmpId()+"'	");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
}
