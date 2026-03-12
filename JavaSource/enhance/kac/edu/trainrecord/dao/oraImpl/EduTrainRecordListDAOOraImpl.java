package enhance.kac.edu.trainrecord.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.trainrecord.dao.EduTrainRecordListDAO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;

/**
 * 교육훈련기록부 - 목록 dao
 * @author  hyosung
 * @version EduTrainRecordListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduTrainRecordListDAOTarget"
 * @spring.txbn id="eduTrainRecordListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrainRecordListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduTrainRecordListDAO
{
    public List findList(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                    ");
        query.append("      ''                    AS isDelCheck ");
        query.append("      ,''                   AS seqNo      ");
        query.append("      ,(SELECT                            ");
        query.append("              a.description               ");
        query.append("        FROM  TADEPT a                    ");
        query.append("        WHERE 1=1                         ");
        query.append("        AND   a.comp_no = x.comp_no       ");
        query.append("        AND   a.dept_id = x.dept_id       ");
        query.append("      )                     AS deptDesc   ");
        query.append("      ,x.emp_name           AS empName    ");
        query.append("      ,x.grade              AS grade      ");
        query.append("      ,x.position           AS position   ");
        query.append("      ,x.hire_date          AS hireDate   ");
        query.append("      ,x.emp_id             AS empId      ");
        query.append("FROM  TAEMP x                             ");
        query.append("WHERE 1=1                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduTrainRecordCommonDTO, user)); 
        query.append("ORDER BY x.emp_id                         ");
        
        return getJdbcTemplate().queryForList(query.toString(eduTrainRecordCommonDTO.getIsLoadMaxCount(),eduTrainRecordCommonDTO.getFirstRow()));
    }
    
    private String getWhere(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        //부서
        if(!"".equals(eduTrainRecordCommonDTO.getFilterDeptId()) && eduTrainRecordCommonDTO.getFilterDeptId() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.dept_id = '" + eduTrainRecordCommonDTO.getFilterDeptId() + "'    ");
            query.append("                 )                                                                    ");
        }
        else if(!"".equals(eduTrainRecordCommonDTO.getFilterDeptDesc()) && eduTrainRecordCommonDTO.getFilterDeptDesc() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                        ,TADEPT dd                                                    ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.comp_no = dd.comp_no                                        ");
            query.append("                  AND   d.dept_id = dd.dept_id                                        ");
            query.append("                  AND   UPPER(dd.description) LIKE UPPER('%" + eduTrainRecordCommonDTO.getFilterDeptDesc() + "%')    ");
            query.append("                 )                                                                    ");
            query.append("");
        }
        
        //성명
        query.getCodeLikeQuery("x.emp_id","(SELECT y.emp_name "
                + "FROM TAEMP y "
                + "WHERE y.comp_no=x.comp_no "
                + "AND y.emp_id=x.emp_id)", eduTrainRecordCommonDTO.getFilterEmpId(), eduTrainRecordCommonDTO.getFilterEmpName());
            
        query.getLikeQuery("x.grade", eduTrainRecordCommonDTO.getFilterGrade());
        query.getLikeQuery("x.position", eduTrainRecordCommonDTO.getFilterPosition());
        
        return query.toString();
    }
    
    public String  findTotalCount(EduTrainRecordCommonDTO eduTrainRecordCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduTrainRecordCommonDTO.getCompNo();
        
        query.append("SELECT                                               ");
        query.append("      COUNT(1)                                       ");
        query.append("FROM  TAEMP x                                        ");
        query.append("WHERE 1=1                                            ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduTrainRecordCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
