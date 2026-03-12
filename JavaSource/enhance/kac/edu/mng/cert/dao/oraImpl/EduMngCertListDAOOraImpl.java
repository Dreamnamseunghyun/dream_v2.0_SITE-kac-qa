package enhance.kac.edu.mng.cert.dao.oraImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.cert.dao.EduMngCertListDAO;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;

/**
 * 자격증관리 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduMngCertListDAOTarget"
 * @spring.txbn id="eduMngCertListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngCertListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduMngCertListDAO
{
    public List findList(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException
    { 
        QueryBuffer query = new QueryBuffer(); 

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
        query.append("      ,(SELECT                                                            ");
        query.append("              aa.emp_no	                                                ");
        query.append("        FROM  TAEMP aa                                                    ");
        query.append("        WHERE 1=1                                                         ");
        query.append("        AND   aa.comp_no = x.comp_no                                      ");
        query.append("        AND   aa.emp_id = x.emp_id                                        ");
        query.append("      )                         AS empNo	                                ");
        query.append("      ,(SELECT                                                            ");
        query.append("              aa.position	                                                ");
        query.append("        FROM  TAEMP aa                                                    ");
        query.append("        WHERE 1=1                                                         ");
        query.append("        AND   aa.comp_no = x.comp_no                                      ");
        query.append("        AND   aa.emp_id = x.emp_id                                        ");
        query.append("      )                         AS position                               ");
        query.append("      ,y.cert_eq_num 			  AS certEqNum      						");
        query.append("      ,x.educertserial_id 	  AS eduCertSerialId      					");
        query.append("      ,x.remark	 	          											");
        query.append("      ,y.educert_no             AS eduCertNo                              ");
        query.append("      ,y.description            AS eduCertDesc                            ");
        query.append("      ,y.cert_eq_desc           AS certEqDesc                             ");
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
        query.append("      ,x.exp_date_backup        AS expDateBackup                          ");
        query.append("FROM  TAEDUUSRCERT x                                                      ");
        query.append("      ,TAEDUCERT y                                                        ");
        query.append("WHERE 1=1                                                                 ");
        query.append("AND   x.comp_no = y.comp_no                                               ");
        query.append("AND   x.educert_id = y.educert_id                                         ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append(this.getWhere(eduMngCertCommonDTO, user));
        query.getOrderByQuery("x.eduusrcert_id", eduMngCertCommonDTO.getOrderBy(), eduMngCertCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduMngCertCommonDTO.getIsLoadMaxCount(),eduMngCertCommonDTO.getFirstRow()));
    } 
    
    public String findTotalCount(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                            ");
        query.append("      count(1)                    ");
        query.append("FROM  TAEDUUSRCERT x              ");
        query.append("      ,TAEDUCERT y                ");
        query.append("WHERE 1=1                         ");
        query.append("AND   x.comp_no = y.comp_no       ");
        query.append("AND   x.educert_id = y.educert_id ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduMngCertCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    private String getWhere(EduMngCertCommonDTO eduMngCertCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        if (!"".equals(eduMngCertCommonDTO.getEduUsrCertId()))
        {
            query.getAndQuery("x.eduusrcert_id", eduMngCertCommonDTO.getEduUsrCertId());
            return query.toString();
        }
        
        //부서
        if(!"".equals(eduMngCertCommonDTO.getFilterDeptId()) && eduMngCertCommonDTO.getFilterDeptId() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.dept_id = '" + eduMngCertCommonDTO.getFilterDeptId() + "'  ");
            query.append("                 )                                                                    ");
        }
        else if(!"".equals(eduMngCertCommonDTO.getFilterDeptDesc()) && eduMngCertCommonDTO.getFilterDeptDesc() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                        ,TADEPT dd                                                    ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.comp_no = dd.comp_no                                        ");
            query.append("                  AND   d.dept_id = dd.dept_id                                        ");
            query.append("                  AND   UPPER(dd.description) LIKE UPPER('%" + eduMngCertCommonDTO.getFilterDeptDesc() + "%')    ");
            query.append("                 )                                                                    ");
            query.append("");
        }
        //성명
        query.getCodeLikeQuery("x.emp_id","(SELECT y.emp_name "
                + "FROM TAEMP y "
                + "WHERE y.comp_no=x.comp_no "
                + "AND y.emp_id=x.emp_id)", eduMngCertCommonDTO.getFilterEmpId(), eduMngCertCommonDTO.getFilterEmpName());
        //자격증
        query.getAndQuery("x.educert_id", eduMngCertCommonDTO.getFilterEduCertId());
        //취득일자
        query.getAndDateQuery("x.issue_date", eduMngCertCommonDTO.getFilterIssueStartDate(), eduMngCertCommonDTO.getFilterIssueEndDate());
        //유효일자
        query.getAndDateQuery("x.exp_date", eduMngCertCommonDTO.getFilterExpStartDate(), eduMngCertCommonDTO.getFilterExpEndDate());
        //자격증상태
        query.getCodeLikeQuery("x.eduusrcert_status","SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')",eduMngCertCommonDTO.getFilterEduUsrCertStatus(),eduMngCertCommonDTO.getFilterEduUsrCertStatusDesc());

        return query.toString();
    }
    
    public int deleteList(String id, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        int rntValue=0;
        
        query.append("DELETE TAEDUUSRCERT                            ");
        query.append("WHERE  comp_no         = ?                     ");
        query.append("  AND  eduusrcert_id  = ?                      ");
        
        Object[] objects = new Object[] 
        		{ 
        		  loginUser.getCompNo()
        		 ,id
                };
        
        rntValue=this.getJdbcTemplate().update(query.toString(), objects);
        
        return rntValue;
    }
}
