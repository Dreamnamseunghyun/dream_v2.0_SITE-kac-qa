package enhance.kac.edu.trplan.job.dao.oraImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobListDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;

/**
 * 직무교육훈련 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduTrplanJobListDAOTarget"
 * @spring.txbn id="eduTrplanJobListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanJobListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduTrplanJobListDAO
{
    public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user) throws IOException
    { 
        QueryBuffer query = new QueryBuffer(); 
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                                    ");
        query.append("      ''                        AS isDelCheck                             ");
        query.append("      ,''                       AS seqNo                                  ");
        query.append("      ,(SELECT                                                            ");
        query.append("              a.description                                               ");
        query.append("        FROM  TADEPT a                                                    ");
        query.append("        WHERE 1=1                                                         ");
        query.append("        AND   a.comp_no = x.comp_no                                       ");
        query.append("        AND   a.dept_id = (SELECT                                         ");
        query.append("                                 aa.dept_id                               ");
        query.append("                           FROM  TAEMP aa                                 ");
        query.append("                           WHERE 1=1                                      ");
        query.append("                           AND   aa.comp_no = x.comp_no                   ");
        query.append("                           AND   aa.emp_id = x.emp_id                     ");
        query.append("                          )                                               ");
        query.append("      )                         AS deptDesc                               ");
        query.append("      ,(SELECT                                                            ");
        query.append("              aa.emp_name                                                 ");
        query.append("        FROM  TAEMP aa                                                    ");
        query.append("        WHERE 1=1                                                         ");
        query.append("        AND   aa.comp_no = x.comp_no                                      ");
        query.append("        AND   aa.emp_id = x.emp_id                                        ");
        query.append("      )                         AS empName                                ");
        query.append("      ,x.description            AS specialDesc                            ");
        query.append("      ,(SELECT                                                            ");
        query.append("              b.description                                               ");
        query.append("        FROM  TAEDUCRSLST b                                               ");
        query.append("        WHERE 1=1                                                         ");
        query.append("        AND   b.comp_no = x.comp_no                                       ");
        query.append("        AND   b.educrslst_id = x.educrslst_id                             ");
        query.append("      )                         AS eduCrslstDesc                          ");
        query.append("      ,SFACODE_TO_DESC(x.special_status,'SPECIAL_STATUS','SYS','','"+user.getLangId()+"') AS specialStatusDesc    ");
        query.append("      ,x.edu_start_date         AS eduStartDate                           ");
        query.append("      ,x.edu_end_date           AS eduEndDate                             ");
        query.append("      ,x.comp_date              AS compDate                               ");
        query.append("      ,(SELECT                                                            ");
        query.append("              c.description                                               ");
        query.append("        FROM  TAEDUCERT c                                                 ");
        query.append("        WHERE 1=1                                                         ");
        query.append("        AND   c.comp_no = x.comp_no                                       ");
        query.append("        AND   c.educert_id = x.educert_id                                 ");
        query.append("      )                         AS eduCertDesc                            ");
        query.append("      ,x.special_status         AS specialStatus                          ");
        query.append("      ,x.emp_id                 AS empId                                  ");
        query.append("      ,x.educrslst_id           AS eduCrslstId                            ");
        query.append("      ,x.educert_id             AS eduCertId                              ");
        query.append("      ,x.eduspecial_id          AS eduSpecialId                           ");
        query.append("FROM  TAEDUSPECIAL x                                                      ");
        query.append("WHERE 1=1                                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduTrplanJobCommonDTO, user)); 
        query.getOrderByQuery("x.eduspecial_id", eduTrplanJobCommonDTO.getOrderBy(), eduTrplanJobCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduTrplanJobCommonDTO.getIsLoadMaxCount(),eduTrplanJobCommonDTO.getFirstRow()));
    } 
    
    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduTrplanJobCommonDTO.getCompNo();
        
        query.append("SELECT                    ");
        query.append("      COUNT(1)            ");
        query.append("FROM  TAEDUSPECIAL x      ");
        query.append("WHERE 1=1                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduTrplanJobCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    private String getWhere(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        if(eduTrplanJobCommonDTO.getEduSpecialId() != null && !"".equals(eduTrplanJobCommonDTO.getEduSpecialId()))
        {
            query.getAndQuery("x.eduspecial_id", eduTrplanJobCommonDTO.getEduSpecialId());
            return query.toString();
        }
        
        if("NOTICE".equals(eduTrplanJobCommonDTO.getFilterMainNotice()) && eduTrplanJobCommonDTO.getFilterMainNotice() != null)
        {
            query.getAndQuery("x.emp_id", user.getEmpId());
            query.append("AND   x.special_status IN ('A', 'B', 'F')         ");
            //교육일정
            query.getDateToDateQuery("x.edu_start_date", "x.edu_end_date", eduTrplanJobCommonDTO.getFilterEduStartDate(), eduTrplanJobCommonDTO.getFilterEduEndDate());
            return query.toString();
        }
        
        //부서
        if(!"".equals(eduTrplanJobCommonDTO.getFilterDeptId()) && eduTrplanJobCommonDTO.getFilterDeptId() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.dept_id = '" + eduTrplanJobCommonDTO.getFilterDeptId() + "'  ");
            query.append("                 )                                                                    ");
        }
        else if(!"".equals(eduTrplanJobCommonDTO.getFilterDeptDesc()) && eduTrplanJobCommonDTO.getFilterDeptDesc() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                        ,TADEPT dd                                                    ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.comp_no = dd.comp_no                                        ");
            query.append("                  AND   d.dept_id = dd.dept_id                                        ");
            query.append("                  AND   UPPER(dd.description) LIKE UPPER('%" + eduTrplanJobCommonDTO.getFilterDeptDesc() + "%')    ");
            query.append("                 )                                                                    ");
            query.append("");
        }
        //성명
        query.getCodeLikeQuery("x.emp_id","(SELECT y.emp_name "
                + "FROM TAEMP y "
                + "WHERE y.comp_no=x.comp_no "
                + "AND y.emp_id=x.emp_id)", eduTrplanJobCommonDTO.getFilterEmpId(), eduTrplanJobCommonDTO.getFilterEmpName());
        //훈련과정
        if(!"".equals(eduTrplanJobCommonDTO.getFilterEduCrslstId()) && eduTrplanJobCommonDTO.getFilterEduCrslstId() != null)
        {
            query.getAndQuery("x.educrslst_id", eduTrplanJobCommonDTO.getFilterEduCrslstId());
        }
        else if(!"".equals(eduTrplanJobCommonDTO.getFilterEduCrslstDesc()) && eduTrplanJobCommonDTO.getFilterEduCrslstDesc() != null)
        {
            query.append("AND  x.educrslst_id IN (SELECT                                                            ");
            query.append("                              f.educrslst_id                                              ");
            query.append("                        FROM  TAEDUCRSLST f                                               ");
            query.append("                        WHERE 1=1                                                         ");
            query.append("                        AND   f.comp_no = x.comp_no                                       ");
            query.append("                        AND   f.is_last_version = 'Y'                                     ");
            query.append("                        AND   UPPER(f.description) LIKE UPPER('%" + eduTrplanJobCommonDTO.getFilterEduCrslstDesc() + "%')  ");
            query.append("                       )                                                                  ");
        }
        //훈련상태
        query.getCodeLikeQuery("x.special_status", "SFACODE_TO_DESC(x.special_status,'SPECIAL_STATUS','SYS','','"+user.getLangId()+"')", eduTrplanJobCommonDTO.getFilterSpecialStatus(), eduTrplanJobCommonDTO.getFilterSpecialStatusDesc());
        //교육일정
        query.getDateToDateQuery("x.edu_start_date", "x.edu_end_date", eduTrplanJobCommonDTO.getFilterEduStartDate(), eduTrplanJobCommonDTO.getFilterEduEndDate());
        //교육수료일
        query.getAndDateQuery("x.comp_date", eduTrplanJobCommonDTO.getFilterCompStartDate(), eduTrplanJobCommonDTO.getFilterCompEndDate());
        
        return query.toString();
    }
}
