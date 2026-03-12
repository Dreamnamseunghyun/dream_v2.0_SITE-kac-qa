package enhance.kac.edu.trainrecord.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordWorkListDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkCommonDTO;

/**
 * 교육훈련기록부 - 업무이력 목록 dao
 * @author  hyosung
 * @version EduTrainRecordWorkListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduTrainRecordWorkListDAOTarget"
 * @spring.txbn id="eduTrainRecordWorkListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrainRecordWorkListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduTrainRecordWorkListDAO
{
    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        //해당 쿼리는 추후 과거업무이력 데이터를 받은뒤 과거업무이력만 있는 테이블과 union all로 조회할것이라 아래와 같이 미리 만듬
        query.append("SELECT                                                    ");
        query.append("      ''                        AS isDelCheck             ");
        query.append("      ,''                       AS seqNo                  ");
        query.append("      ,x.workHistDesc           AS workHistDesc           ");
        query.append("      ,x.workStartDate          AS workStartDate          ");
        query.append("      ,x.workEndDate            AS workEndDate            ");
        query.append("      ,x.empId                  AS empId                  ");
        query.append("      ,x.workTableId            AS workTableId            ");
        query.append("FROM  (SELECT                                             ");
        query.append("             (SELECT                                      ");
        query.append("                    a.full_desc                           ");
        query.append("              FROM  TAEQLOC a                             ");
        query.append("              WHERE 1=1                                   ");
        query.append("              AND   a.comp_no = z.comp_no                 ");
        query.append("              AND   a.eqloc_id = z.eqloc_id               ");
        query.append("             )                         AS workHistDesc    ");
        query.append("             ,z.work_start_date        AS workStartDate   ");
        query.append("             ,z.work_end_date          AS workEndDate     ");
        query.append("             ,z.emp_id                 AS empId           ");
        query.append("             ,z.worktable_id           AS workTableId     ");
        query.append("       FROM  TAEDUWORKTABLE z                             ");
        query.append("       WHERE 1=1                                          ");
        query.getAndQuery("z.comp_no", compNo);
        query.getAndQuery("z.emp_id", eduTrainRecordCommonDTO.getEmpId());
        query.append("       UNION ALL                                          ");
        query.append("       SELECT                                             ");
        query.append("             y.description             AS workHistDesc    ");
        query.append("             ,y.work_start_date        AS workStartDate   ");
        query.append("             ,y.work_end_date          AS workEndDate     ");
        query.append("             ,y.emp_id                 AS empId           ");
        query.append("             ,y.workhisttime_id        AS workTableId     ");
//        query.append("       FROM  TAEDUWORKHIST y                              ");
        query.append("       FROM  TAEDUWORKHISTTIME y                          ");
        query.append("       WHERE 1=1                                          ");
        query.getAndQuery("y.comp_no", compNo);
        query.getAndQuery("y.emp_id", eduTrainRecordCommonDTO.getEmpId());
        query.append("      ) x                                                 ");
        query.append("WHERE 1=1                                                 ");
        query.append("ORDER BY x.workStartDate DESC                             ");

        return getJdbcTemplate().queryForList(query.toString(eduTrainRecordWorkCommonDTO.getIsLoadMaxCount(),eduTrainRecordWorkCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduTrainRecordWorkCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      COUNT(*)                                            ");
        query.append("FROM  (SELECT                                             ");
        query.append("             (SELECT                                      ");
        query.append("                    a.full_desc                           ");
        query.append("              FROM  TAEQLOC a                             ");
        query.append("              WHERE 1=1                                   ");
        query.append("              AND   a.comp_no = z.comp_no                 ");
        query.append("              AND   a.eqloc_id = z.eqloc_id               ");
        query.append("             )                         AS workHistDesc    ");
        query.append("             ,z.work_start_date        AS workStartDate   ");
        query.append("             ,z.work_end_date          AS workEndDate     ");
        query.append("             ,z.emp_id                 AS empId           ");
        query.append("             ,z.worktable_id           AS workTableId     ");
        query.append("       FROM  TAEDUWORKTABLE z                             ");
        query.append("       WHERE 1=1                                          ");
        query.getAndQuery("z.comp_no", compNo);
        query.getAndQuery("z.emp_id", eduTrainRecordCommonDTO.getEmpId());
        query.append("       UNION ALL                                          ");
        query.append("       SELECT                                             ");
        query.append("             y.description             AS workHistDesc    ");
        query.append("             ,y.work_start_date        AS workStartDate   ");
        query.append("             ,y.work_end_date          AS workEndDate     ");
        query.append("             ,y.emp_id                 AS empId           ");
        query.append("             ,y.workhisttime_id        AS workTableId     ");
//        query.append("       FROM  TAEDUWORKHIST y                              ");
        query.append("       FROM  TAEDUWORKHISTTIME y                          ");
        query.append("       WHERE 1=1                                          ");
        query.getAndQuery("y.comp_no", compNo);
        query.getAndQuery("y.emp_id", eduTrainRecordCommonDTO.getEmpId());
        query.append("      ) x                                                 ");
    
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
