package enhance.kac.edu.user.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.user.dao.EduUserPlanListDAO;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;

/**
 * 개인별훈련계획 목록 DAOOraImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduUserPlanListDAOTarget"
 * @spring.txbn id="eduUserPlanListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduUserPlanListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduUserPlanListDAO
{
    public List findList(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      ''                        AS isDelCheck             ");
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
        query.append("              aa.emp_name                                 ");
        query.append("        FROM  TAEMP aa                                    ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   aa.comp_no = x.comp_no                      ");
        query.append("        AND   aa.emp_id = x.emp_id                        ");
        query.append("      )                         AS empName                ");
        query.append("      ,x.description            AS eduUserPlanDesc        ");
        query.append("      ,(SELECT                                            ");
        query.append("              b.description                               ");
        query.append("        FROM  TAEDUCRSLST b                               ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   b.comp_no = x.comp_no                       ");
        query.append("        AND   b.educrslst_id = x.educrslst_id             ");
        query.append("      )                         AS eduCourseDesc          ");
        query.append("      ,(SELECT                                            ");
        query.append("              a.description                               ");
        query.append("        FROM  TACDSYSD a                                  ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   a.list_type = 'EDUCRSLST_TYPE'              ");
        query.append("        AND   a.cdsysd_no = (SELECT                       ");
        query.append("                                   b.educrslst_type       ");
        query.append("                             FROM  TAEDUCRSLST b          ");
        query.append("                             WHERE 1=1                    ");
        query.append("                             AND   b.comp_no = x.comp_no  ");
        query.append("                             AND   b.educrslst_id = x.educrslst_id        ");
        query.append("                            )                             ");
        query.append("      )                         AS eduCrslstTypeDesc      ");
        query.append("      ,SFACODE_TO_DESC(x.edu_status,'EDU_PLAN_STATUS','SYS','','"+user.getLangId()+"')    AS eduStatusDesc");
        query.append("      ,x.plan_start_date        AS planStartDate          ");
        query.append("      ,x.plan_end_date          AS planEndDate            ");
        query.append("      ,x.result_start_date      AS resultStartDate        ");
        query.append("      ,x.result_end_date        AS resultEndDate          ");
        query.append("      ,x.emp_id                 AS empId                  ");
        query.append("      ,x.educrslst_id           AS eduCrslstId            ");
        query.append("      ,x.edu_status             AS eduStatus              ");
        query.append("      ,x.eduuserplan_id         AS eduUserPlanId          ");
        query.append("FROM  TAEDUUSERPLAN x                                     ");
        query.append("WHERE 1=1                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduUserPlanCommonDTO, user)); 
        query.append("ORDER BY x.eduuserplan_id DESC, x.plan_start_date NULLS FIRST, x.result_start_date NULLS FIRST        ");
//        query.getOrderByQuery("x.eduuserplan_id", eduUserPlanCommonDTO.getOrderBy(), eduUserPlanCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduUserPlanCommonDTO.getIsLoadMaxCount(),eduUserPlanCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduUserPlanCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM  TAEDUUSERPLAN x                                     ");
        query.append("WHERE 1=1                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduUserPlanCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    private String getWhere(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        if(!"".equals(eduUserPlanCommonDTO.getEduUserPlanId()) && eduUserPlanCommonDTO.getEduUserPlanId() != null)
        {
            query.getAndQuery("x.eduuserplan_id", eduUserPlanCommonDTO.getEduUserPlanId());
            return query.toString();
        }
        
        if("NOTICE".equals(eduUserPlanCommonDTO.getFilterMainNotice()) && eduUserPlanCommonDTO.getFilterMainNotice() != null)
        {
            query.getAndQuery("x.emp_id", user.getEmpId());
            query.append("AND   x.edu_status IN ('A', 'B')                  ");
            //훈련계획시작일정
            query.getAndDateQuery("x.plan_start_date", eduUserPlanCommonDTO.getFilterPlanStartDate(), eduUserPlanCommonDTO.getFilterPlanEndDate());
            //훈련계획종료일정
            query.getAndDateQuery("x.plan_end_date", eduUserPlanCommonDTO.getFilterPlanStartDate2(), eduUserPlanCommonDTO.getFilterPlanEndDate2());
            return query.toString();
        }

        //부서
        if(!"".equals(eduUserPlanCommonDTO.getFilterDeptId()) && eduUserPlanCommonDTO.getFilterDeptId() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.dept_id = '" + eduUserPlanCommonDTO.getFilterDeptId() + "'  ");
            query.append("                 )                                                                    ");
        }
        else if(!"".equals(eduUserPlanCommonDTO.getFilterDeptDesc()) && eduUserPlanCommonDTO.getFilterDeptDesc() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                        ,TADEPT dd                                                    ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.comp_no = dd.comp_no                                        ");
            query.append("                  AND   d.dept_id = dd.dept_id                                        ");
            query.append("                  AND   UPPER(dd.description) LIKE UPPER('%" + eduUserPlanCommonDTO.getFilterDeptDesc() + "%')    ");
            query.append("                 )                                                                    ");
            query.append("");
        }
        //성명
        query.getCodeLikeQuery("x.emp_id","(SELECT y.emp_name "
                + "FROM TAEMP y "
                + "WHERE y.comp_no=x.comp_no "
                + "AND y.emp_id=x.emp_id)", eduUserPlanCommonDTO.getFilterEmpId(), eduUserPlanCommonDTO.getFilterEmpName());
        //훈련과정
        if(!"".equals(eduUserPlanCommonDTO.getFilterEduCrslstId()) && eduUserPlanCommonDTO.getFilterEduCrslstId() != null)
        {
            query.getAndQuery("x.educrslst_id", eduUserPlanCommonDTO.getFilterEduCrslstId());
        }
        else if(!"".equals(eduUserPlanCommonDTO.getFilterEduCrslstDesc()) && eduUserPlanCommonDTO.getFilterEduCrslstDesc() != null)
        {
            query.append("AND  x.educrslst_id IN (SELECT                                                            ");
            query.append("                              f.educrslst_id                                              ");
            query.append("                        FROM  TAEDUCRSLST f                                               ");
            query.append("                        WHERE 1=1                                                         ");
            query.append("                        AND   f.comp_no = x.comp_no                                       ");
            query.append("                        AND   f.is_last_version = 'Y'                                     ");
            query.append("                        AND   UPPER(f.description) LIKE UPPER('%" + eduUserPlanCommonDTO.getFilterEduCrslstDesc() + "%')  ");
            query.append("                       )                                                                  ");
        }
        //훈련계획시작일정
        query.getAndDateQuery("x.plan_start_date", eduUserPlanCommonDTO.getFilterPlanStartDate(), eduUserPlanCommonDTO.getFilterPlanEndDate());
        //훈련계획종료일정
        query.getAndDateQuery("x.plan_end_date", eduUserPlanCommonDTO.getFilterPlanStartDate2(), eduUserPlanCommonDTO.getFilterPlanEndDate2());
        //훈련실행시작일정
        query.getAndDateQuery("x.result_start_date", eduUserPlanCommonDTO.getFilterResultStartDate(), eduUserPlanCommonDTO.getFilterResultEndDate());
        //훈련실행종료일정
        query.getAndDateQuery("x.result_end_date", eduUserPlanCommonDTO.getFilterResultStartDate2(), eduUserPlanCommonDTO.getFilterResultEndDate2());
        //훈련계획상태
        query.getCodeLikeQuery("x.edu_status", "SFACODE_TO_DESC(x.edu_status,'EDU_PLAN_STATUS','SYS','','"+user.getLangId()+"')", eduUserPlanCommonDTO.getFilterEduStatus(), eduUserPlanCommonDTO.getFilterEduStatusDesc());
        //훈련계획명
        query.getLikeQuery("x.description", eduUserPlanCommonDTO.getFilterEduUserPlanDesc());
        return query.toString();
    }

    public int deleteList(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TAEDUUSERPLAN                      ");
        query.append("WHERE  1=1                                     ");
        query.append("AND    comp_no               =   '"+compNo+"'  ");
        query.append("AND    eduuserplan_id        =   '"+id+"'      ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;
    }
}