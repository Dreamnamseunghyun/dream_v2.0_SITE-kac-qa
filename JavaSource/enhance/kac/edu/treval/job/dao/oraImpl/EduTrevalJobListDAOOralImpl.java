package enhance.kac.edu.treval.job.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.treval.job.dao.EduTrevalJobListDAO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;

/**
 * 직무교육훈련실기 - 목록 dao
 * @author  hyosung
 * @version EduTrevalJobListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduTrevalJobListDAOTarget"
 * @spring.txbn id="eduTrevalJobListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrevalJobListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduTrevalJobListDAO
{
    public List findList(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                    ");
        query.append("      ''                        AS isDelCehck             ");
        query.append("      ,''                       AS seqNo                  ");
        query.append("      ,(SELECT                                            ");
        query.append("              a.description                               ");
        query.append("        FROM  TADEPT a                                    ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   a.comp_no = x.comp_no                       ");
        query.append("        AND   a.dept_id = (SELECT                         ");
        query.append("                                 aa.dept_id               ");
        query.append("                           FROM  TAEMP aa                 ");
        query.append("                           WHERE 1=1                      ");
        query.append("                           AND   aa.comp_no = x.comp_no   ");
        query.append("                           AND   aa.emp_id = x.emp_id     ");
        query.append("                          )                               ");
        query.append("      )                         AS deptDesc               ");
        query.append("      ,(SELECT                                            ");
        query.append("              b.emp_name                                  ");
        query.append("        FROM  TAEMP b                                     ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   b.comp_no = x.comp_no                       ");
        query.append("        AND   b.emp_id = x.emp_id                         ");
        query.append("      )                         AS userName               ");
        query.append("      ,(SELECT                                            ");
        query.append("              c.description                               ");
        query.append("        FROM  TAEDUSPECIAL c                              ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   c.comp_no = x.comp_no                       ");
        query.append("        AND   c.eduspecial_id = x.eduspecial_id           ");
        query.append("      )                         AS eduSpecialDesc         ");
        query.append("      ,x.description            AS eduPracticalDesc       ");
        query.append("      ,SFACODE_TO_DESC(x.note_exam_status,'EXAM_STATUS','SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') AS noteExamStatusDesc    ");
        query.append("      ,SFACODE_TO_DESC(x.work_exam_status,'EXAM_STATUS','SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') AS workExamStatusDesc    ");
        query.append("      ,x.practical_start_date   AS practicalStartDate     ");
        query.append("      ,x.practical_end_date     AS practicalEndDate       ");
        query.append("      ,(SELECT                                            ");
        query.append("              b.emp_name                                  ");
        query.append("        FROM  TAEMP b                                     ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   b.comp_no = x.comp_no                       ");
        query.append("        AND   b.emp_id = (SELECT                          ");
        query.append("                                d.emp_id                  ");
        query.append("                          FROM  TAEDUPROF d               ");
        query.append("                          WHERE 1=1                       ");
        query.append("                          AND   d.comp_no = x.comp_no     ");
        query.append("                          AND   d.eduprof_id = x.eduprof_id   ");
        query.append("                         )                                ");
        query.append("      )                         AS eduProfName            ");
        query.append("      ,x.is_cert_issue          AS isCertIssue            ");
        query.append("      ,x.emp_id                 AS empId                  ");
        query.append("      ,x.note_exam_status       AS noteExamStatus         ");
        query.append("      ,x.work_exam_status       AS workExamStatus         ");
        query.append("      ,x.eduprof_id             AS eduProfId              ");
        query.append("      ,x.eduspecial_id          AS eduSpecialId           ");
        query.append("      ,x.edupractical_id        AS eduPracticalId         ");
        query.append("FROM  TAEDUPRACTICAL x                                    ");
        query.append("WHERE 1=1                                                 ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.append(this.getWhere(eduTrevalJobCommonDTO, user)); 
        
        query.getOrderByQuery("x.edupractical_id", eduTrevalJobCommonDTO.getOrderBy(), eduTrevalJobCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduTrevalJobCommonDTO.getIsLoadMaxCount(),eduTrevalJobCommonDTO.getFirstRow()));
    }
    
    public int deleteList(String id,String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE                           ");
    	query.append("FROM  TAEDUPRACTICAL		  	   ");
    	query.append("WHERE 1=1                        ");
    	query.append("AND   comp_no = '"+compNo+"'     ");
    	query.append("AND   edupractical_id = '"+id+"' ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    private String getWhere(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        if(!"".equals(eduTrevalJobCommonDTO.getEduPracticalId())&&eduTrevalJobCommonDTO.getEduPracticalId()!=null)
        {
            query.getAndQuery("x.edupractical_id", eduTrevalJobCommonDTO.getEduPracticalId());
            return query.toString();
        }
        
        query.getAndQuery("x.emp_id", eduTrevalJobCommonDTO.getFilterEmpId());
        if(!"".equals(eduTrevalJobCommonDTO.getFilterEmpName()) && eduTrevalJobCommonDTO.getFilterEmpName() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   UPPER(d.emp_name) LIKE UPPER('%" + eduTrevalJobCommonDTO.getFilterEmpName() + "%')    ");
            query.append("                 )                                                                    ");
        }
        
        if(!"".equals(eduTrevalJobCommonDTO.getFilterDeptId()) && eduTrevalJobCommonDTO.getFilterDeptId() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.dept_id = '" + eduTrevalJobCommonDTO.getFilterDeptId() + "' ");
            query.append("                 )                                                                    ");
        }
        else if(!"".equals(eduTrevalJobCommonDTO.getFilterDeptDesc()) && eduTrevalJobCommonDTO.getFilterDeptDesc() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                        ,TADEPT dd                                                    ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.comp_no = dd.comp_no                                        ");
            query.append("                  AND   d.dept_id = dd.dept_id                                        ");
            query.append("                  AND   UPPER(dd.description) LIKE UPPER('%" + eduTrevalJobCommonDTO.getFilterDeptDesc() + "%')    ");
            query.append("                 )                                                                    ");
        }
        
        query.getAndQuery("x.description", eduTrevalJobCommonDTO.getFilterEduPracticalDesc());
        
        query.getAndQuery("x.eduspecial_id", eduTrevalJobCommonDTO.getFilterEduSpecialId());
        if(!"".equals(eduTrevalJobCommonDTO.getFilterEduSpecialDesc()) && eduTrevalJobCommonDTO.getFilterEduSpecialDesc() != null)
        {
            query.append("AND  x.eduspecial_id IN (SELECT                                                              ");
            query.append("                               c.eduspecial_id                                               ");
            query.append("                         FROM  TAEDUSPECIAL c                                                ");
            query.append("                         WHERE 1=1                                                           ");
            query.append("                         AND   c.comp_no = x.comp_no                                         ");
            query.append("                         AND   UPPER(c.description) LIKE UPPER('%" + eduTrevalJobCommonDTO.getFilterEduSpecialDesc() + "%')   ");
            query.append("                        )                                                                    ");
        }
        
        query.getDateToDateQuery("x.practical_start_date", "x.practical_end_date", eduTrevalJobCommonDTO.getFilterStartDate(), eduTrevalJobCommonDTO.getFilterEndDate());

        query.getAndQuery("x.eduprof_id", eduTrevalJobCommonDTO.getFilterProfId());
        if(!"".equals(eduTrevalJobCommonDTO.getFilterProfName()) && eduTrevalJobCommonDTO.getFilterProfName() != null)
        {
            query.append("AND  x.eduprof_id IN (SELECT                                                              ");
            query.append("                            d.eduprof_id                                                  ");
            query.append("                      FROM  TAEDUPROF d                                                   ");
            query.append("                            ,TAEMP dd                                                     ");
            query.append("                      WHERE 1=1                                                           ");
            query.append("                      AND   d.comp_no = dd.comp_no                                        ");
            query.append("                      AND   d.emp_id = x.emp_id                                           ");
            query.append("                      AND   d.comp_no = x.comp_no                                         ");
            query.append("                      AND   UPPER(dd.emp_name) LIKE UPPER('%" + eduTrevalJobCommonDTO.getFilterProfName() + "%')  ");
            query.append("                     )                                                                    ");
        }
        
        return query.toString();
    }

    public String  findTotalCount(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduTrevalJobCommonDTO.getCompNo();
        
        query.append("SELECT                    ");
        query.append("      COUNT(1)            ");
        query.append("FROM  TAEDUPRACTICAL x    ");
        query.append("WHERE 1=1                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduTrevalJobCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
