package enhance.kac.edu.mng.tch.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.tch.dao.EduMngTchListDAO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;

/**
 * 교관관리 - 목록 dao
 * @author  hyosung
 * @version EduMngTchListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduMngTchListDAOTarget"
 * @spring.txbn id="eduMngTchListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngTchListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduMngTchListDAO
{
    public List findList(EduMngTchCommonDTO eduMngTchCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("      ''                        AS isDelCheck         ");
        query.append("      ,''                       AS seqNo              ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.description                           ");
        query.append("        FROM  TADEPT a                                ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.comp_no = y.comp_no                   ");
        query.append("        AND   a.dept_id = y.dept_id                   ");
        query.append("      )                         AS deptDesc           ");
        query.append("      ,y.emp_name               AS empName            ");
        query.append("      ,SFACODE_TO_DESC(x.tch_type,'TCH_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')  AS tchTypeDesc ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.educert_no                            ");
        query.append("        FROM  TAEDUCERT a                             ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.comp_no = x.comp_no                   ");
        query.append("        AND   a.educert_id = x.educert_id             ");
        query.append("      )                         AS eduCertNo          ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.description                           ");
        query.append("        FROM  TAEDUCERT a                             ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.comp_no = x.comp_no                   ");
        query.append("        AND   a.educert_id = x.educert_id             ");
        query.append("      )                         AS eduCertDesc        ");
        query.append("      ,y.grade                  AS grade              ");
        query.append("      ,y.position               AS position           ");
        query.append("      ,y.occ_affil              AS occAffil           ");
        query.append("      ,y.occ_group              AS occGroup           ");
        query.append("      ,x.is_use                 AS isUse              ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.description                           ");
        query.append("        FROM  TAEDUEQTYPE a                           ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.comp_no = x.comp_no                   ");
        query.append("        AND   a.edueqtype_id = x.edueqtype_id         ");
        query.append("      )                         AS eduEqTypeDesc      ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.print_desc                            ");
        query.append("        FROM  TAEDUEQTYPE a                           ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.comp_no = x.comp_no                   ");
        query.append("        AND   a.edueqtype_id = x.edueqtype_id         ");
        query.append("      )                         AS eduEqTypePrintDesc ");
        query.append("      ,x.educert_id             AS eduCertId          ");
        query.append("      ,x.emp_id                 AS empId              ");
        query.append("      ,x.edutch_id              AS eduTchId           ");
        query.append("FROM  TAEDUTCH x                                      ");
        query.append("      ,TAEMP y                                        ");
        query.append("WHERE 1=1                                             ");
        query.append("AND   x.comp_no = y.comp_no                           ");
        query.append("AND   x.emp_id = y.emp_id                             ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduMngTchCommonDTO, user)); 
        query.append("ORDER BY x.edutch_id                          ");
        
        return getJdbcTemplate().queryForList(query.toString(eduMngTchCommonDTO.getIsLoadMaxCount(),eduMngTchCommonDTO.getFirstRow()));
    }
    
    private String getWhere(EduMngTchCommonDTO eduMngTchCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        if(!"".equals(eduMngTchCommonDTO.getEduTchId()))
        {
            query.getAndQuery("x.edutch_id", eduMngTchCommonDTO.getEduTchId());
            return query.toString();
        }

        //부서
        if(!"".equals(eduMngTchCommonDTO.getFilterDeptId()) && eduMngTchCommonDTO.getFilterDeptId() != null)
        {
            query.getAndQuery("y.dept_id", eduMngTchCommonDTO.getFilterDeptId());
        }
        else if(!"".equals(eduMngTchCommonDTO.getFilterDeptDesc()) && eduMngTchCommonDTO.getFilterDeptDesc() != null)
        {
            query.append("AND  y.dept_id IN (SELECT                         ");
            query.append("                         d.dept_id                ");
            query.append("                   FROM  TADEPT d                 ");
            query.append("                   WHERE 1=1                      ");
            query.append("                   AND   d.comp_no = y.comp_no    ");
            query.getLikeQuery("d.description", eduMngTchCommonDTO.getFilterDeptDesc());
            query.append("                  )                               ");
        }
        
        query.getAndQuery("x.emp_id", eduMngTchCommonDTO.getFilterEmpId());
        query.getLikeQuery("y.emp_name", eduMngTchCommonDTO.getFilterEmpName());
        
        query.getAndQuery("x.educert_id", eduMngTchCommonDTO.getFilterEduCertId());
        
        if(eduMngTchCommonDTO.getFilterEduCertDesc() != null && !"".equals(eduMngTchCommonDTO.getFilterEduCertDesc()))
        {
            query.append("AND   x.educert_id IN (SELECT             ");
            query.append("                             a.educert_id ");
            query.append("                       FROM  TAEDUCERT a  ");
            query.append("                       WHERE 1=1          ");
            query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.getLikeQuery("a.description", eduMngTchCommonDTO.getFilterEduCertDesc());
            query.append("                      )                   ");
        }
        
        return query.toString();
    }
    
    public String  findTotalCount(EduMngTchCommonDTO eduMngTchCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduMngTchCommonDTO.getCompNo();
        
        query.append("SELECT                                        ");
        query.append("      COUNT(1)                                ");
        query.append("FROM  TAEDUTCH x                              ");
        query.append("      ,TAEMP y                                ");
        query.append("WHERE 1=1                                     ");
        query.append("AND   x.comp_no = y.comp_no                   ");
        query.append("AND   x.emp_id = y.emp_id                     ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduMngTchCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    public int deleteList(String id, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("DELETE FROM TAEDUTCH           	");
        query.append("WHERE edutch_id     = "+id+"		");
        query.append("  AND comp_no  = '"+compNo+"'     ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;

    }
}
