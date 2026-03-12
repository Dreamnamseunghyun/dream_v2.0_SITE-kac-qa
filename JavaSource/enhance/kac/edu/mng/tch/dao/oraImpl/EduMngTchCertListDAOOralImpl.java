package enhance.kac.edu.mng.tch.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.tch.dao.EduMngTchCertListDAO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCertCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;

/**
 * 교관관리 - 목록 dao
 * @author  hyosung
 * @version EduMngTchCertListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduMngTchCertListDAOTarget"
 * @spring.txbn id="eduMngTchCertListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngTchCertListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduMngTchCertListDAO
{
    public List findList(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchCertCommonDTO eduMngTchCertCommonDTO, User user)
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
        query.append("      ,y.description            AS eduCertDesc                            ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+user.getLangId()+"') AS eduUsrCertTypeDesc         ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','','"+user.getLangId()+"')   AS eduUsrCertStatusDesc ");
        query.append("      ,x.issue_auth             AS issueAuth                              ");
        query.append("      ,x.issue_date             AS issueDate                              ");
        query.append("      ,x.exp_date               AS expDate                                ");
        query.append("      ,x.emp_id                 AS empId                                  ");
        query.append("      ,x.educert_id             AS eduCertId                              ");
        query.append("      ,x.eduusrcert_type        AS eduUsrCertType                         ");
        query.append("      ,x.eduusrcert_status      AS eduUsrCertStatus                       ");
        query.append("      ,x.eduusrcert_id          AS eduUsrCertId                           ");
        query.append("FROM  TAEDUUSRCERT x                                                      ");
        query.append("      ,TAEDUCERT y                                                        ");
        query.append("WHERE 1=1                                                                 ");
        query.append("AND   x.comp_no = y.comp_no                                               ");
        query.append("AND   x.educert_id = y.educert_id                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.emp_id", eduMngTchCommonDTO.getEmpId());
        if(eduMngTchCommonDTO.getEmpId() == null || "".equals(eduMngTchCommonDTO.getEmpId()))
        {
            query.append("AND   x.emp_id IN (SELECT             ");
            query.append("                         aa.emp_id    ");
            query.append("                   FROM  TAEDUTCH aa  ");
            query.append("                   WHERE 1=1          ");
            query.getAndQuery("aa.comp_no", compNo);
            query.getAndQuery("aa.edutch_id", eduMngTchCommonDTO.getEduTchId());
            query.append("                  )                   ");
        }
        query.append("ORDER BY x.educert_id                                                     ");
        
        return getJdbcTemplate().queryForList(query.toString(eduMngTchCertCommonDTO.getIsLoadMaxCount(),eduMngTchCertCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchCertCommonDTO eduMngTchCertCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduMngTchCertCommonDTO.getCompNo();
        
        query.append("SELECT                                                            ");
        query.append("      COUNT(1)                                                    ");
        query.append("FROM  TAEDUUSRCERT x                                              ");
        query.append("      ,TAEDUCERT y                                                ");
        query.append("WHERE 1=1                                                         ");
        query.append("AND   x.comp_no = y.comp_no                                       ");
        query.append("AND   x.educert_id = y.educert_id                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.emp_id", eduMngTchCommonDTO.getEmpId());
        if(eduMngTchCommonDTO.getEmpId() == null || "".equals(eduMngTchCommonDTO.getEmpId()))
        {
            query.append("AND   x.emp_id IN (SELECT             ");
            query.append("                         aa.emp_id    ");
            query.append("                   FROM  TAEDUTCH aa  ");
            query.append("                   WHERE 1=1          ");
            query.getAndQuery("aa.comp_no", compNo);
            query.getAndQuery("aa.edutch_id", eduMngTchCommonDTO.getEduTchId());
            query.append("                  )                   ");
        }
    
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
