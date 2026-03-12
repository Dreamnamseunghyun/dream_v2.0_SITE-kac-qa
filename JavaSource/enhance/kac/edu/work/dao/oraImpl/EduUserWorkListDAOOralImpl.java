package enhance.kac.edu.work.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.edu.work.dao.EduUserWorkListDAO;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;

/**
 * 개인별근무표 목록 DAOOraImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduUserWorkListDAOTarget"
 * @spring.txbn id="eduUserWorkListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduUserWorkListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduUserWorkListDAO
{
    public List findList(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                            ");
        query.append("      ''                        AS isDelCheck                     ");
        query.append("      ,''                       AS seqNo                          ");
        query.append("      ,(SELECT                                                    ");
        query.append("              a.description                                       ");
        query.append("        FROM  TADEPT a                                            ");
        query.append("        WHERE 1=1                                                 ");
        query.append("        AND   a.comp_no = x.comp_no                               ");
        query.append("        AND   a.dept_id = (SELECT                                 ");
        query.append("                                 aa.dept_id                       ");
        query.append("                           FROM  TAEMP aa                         ");
        query.append("                           WHERE 1=1                              ");
        query.append("                           AND   aa.comp_no = x.comp_no           ");
        query.append("                           AND   aa.emp_id = x.emp_id             ");
        query.append("                          )                                       ");
        query.append("      )                         AS deptDesc                       ");
        query.append("      ,(SELECT                                                    ");
        query.append("              aa.emp_name                                         ");
        query.append("        FROM  TAEMP aa                                            ");
        query.append("        WHERE 1=1                                                 ");
        query.append("        AND   aa.comp_no = x.comp_no                              ");
        query.append("        AND   aa.emp_id = x.emp_id                                ");
        query.append("      )                         AS empName                        ");
        query.append("      ,x.first_assign_date      AS firstAssignDate                ");
        query.append("      ,x.work_start_date        AS workStartDate                  ");
        query.append("      ,x.work_end_date          AS workEndDate                    ");
        query.append("      ,(SELECT                                                    ");
        query.append("              a.full_desc                                         ");
        query.append("        FROM  TAEQLOC a                                           ");
        query.append("        WHERE 1=1                                                 ");
        query.append("        AND   a.comp_no = x.comp_no                               ");
        query.append("        AND   a.eqloc_id = x.eqloc_id                             ");
        query.append("      )                         AS eqLocDesc                      ");
        query.append("      ,SFACODE_TO_DESC(x.work_group,'WORK_GROUP','SYS','','"+user.getLangId()+"')   AS workGroupDesc  ");
        query.append("      ,SFACODE_TO_DESC(x.work_team,'WORK_TEAM','SYS','','"+user.getLangId()+"')     AS workTeamDesc   ");
        query.append("      ,x.total_work_time        AS totalWorkTime                  ");
        query.append("      ,x.emp_id                 AS empId                          ");
        query.append("      ,x.eqloc_id               AS eqLocId                        ");
        query.append("      ,x.work_group             AS workGroup                      ");
        query.append("      ,x.work_team              AS workTeam                       ");
        query.append("      ,x.worktable_id           AS workTableId                    ");
        query.append("      ,x.assign_type            AS assignType                     ");
        query.append("FROM  TAEDUWORKTABLE x                                            ");
        query.append("WHERE 1=1                                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduUserWorkCommonDTO, user)); 
        query.getOrderByQuery("x.worktable_id", eduUserWorkCommonDTO.getOrderBy(), eduUserWorkCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduUserWorkCommonDTO.getIsLoadMaxCount(),eduUserWorkCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduUserWorkCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM  TAEDUWORKTABLE x                                    ");
        query.append("WHERE 1=1                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduUserWorkCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    private String getWhere(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        //개인별근무표 ID
        if(!"".equals(eduUserWorkCommonDTO.getWorkTableId()))
        {
            query.getAndQuery("x.worktable_id", eduUserWorkCommonDTO.getWorkTableId());
            return query.toString();
        }
        
        //부서
        if(!"".equals(eduUserWorkCommonDTO.getFilterDeptId()) && eduUserWorkCommonDTO.getFilterDeptId() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.dept_id = '" + eduUserWorkCommonDTO.getFilterDeptId() + "'  ");
            query.append("                 )                                                                    ");
        }
        else if(!"".equals(eduUserWorkCommonDTO.getFilterDeptDesc()) && eduUserWorkCommonDTO.getFilterDeptDesc() != null)
        {
            query.append("AND  x.emp_id IN (SELECT                                                              ");
            query.append("                        d.emp_id                                                      ");
            query.append("                  FROM  TAEMP d                                                       ");
            query.append("                        ,TADEPT dd                                                    ");
            query.append("                  WHERE 1=1                                                           ");
            query.append("                  AND   d.comp_no = x.comp_no                                         ");
            query.append("                  AND   d.comp_no = dd.comp_no                                        ");
            query.append("                  AND   d.dept_id = dd.dept_id                                        ");
            query.append("                  AND   UPPER(dd.description) LIKE UPPER('%" + eduUserWorkCommonDTO.getFilterDeptDesc() + "%')    ");
            query.append("                 )                                                                    ");
            query.append("");
        }
        //성명
        query.getCodeLikeQuery("x.emp_id","(SELECT y.emp_name "
                + "FROM TAEMP y "
                + "WHERE y.comp_no=x.comp_no "
                + "AND y.emp_id=x.emp_id)", eduUserWorkCommonDTO.getFilterEmpId(), eduUserWorkCommonDTO.getFilterEmpName());
        //위치
        query.getEqLocLevelQuery("x.eqloc_id", eduUserWorkCommonDTO.getFilterEqLocId(), eduUserWorkCommonDTO.getFilterEqLocDesc(), user.getCompNo());
        //최초배정일
        query.getAndDateQuery("x.first_assign_date", eduUserWorkCommonDTO.getFilterFirstStartDate(), eduUserWorkCommonDTO.getFilterFirstEndDate());
        //배정일
        query.getAndDateQuery("x.work_start_date", eduUserWorkCommonDTO.getFilterWorkStartDate(), eduUserWorkCommonDTO.getFilterWorkEndDate());
        //근무그룹
        query.getCodeLikeQuery("x.work_group", "SFACODE_TO_DESC(x.work_group,'WORK_GROUP','SYS','','"+user.getLangId()+"')", eduUserWorkCommonDTO.getFilterWorkGroup(), eduUserWorkCommonDTO.getFilterWorkGroupDesc());
        //근무조
        query.getCodeLikeQuery("x.work_team", "SFACODE_TO_DESC(x.work_team,'WORK_TEAM','SYS','','"+user.getLangId()+"')", eduUserWorkCommonDTO.getFilterWorkTeam(), eduUserWorkCommonDTO.getFilterWorkTeamDesc());
        
        // 근무종료일
        if (!CommonUtil.isNullCheck(eduUserWorkCommonDTO.getFilterWorkEndDateNull()))
        {
        	query.append("AND  x.work_end_date  IS NULL");
		}
        return query.toString();
    }

    public int deleteList(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TAEDUWORKTABLE        ");
        query.append("WHERE  1=1                        ");
        query.append("AND    comp_no = '"+compNo+"'     ");
        query.append("AND    worktable_id = '"+id+"'    ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;
    }
    
    public int deleteDailyList(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TADAILYWORKTABLE      ");
        query.append("WHERE  1=1                        ");
        query.append("AND    comp_no = '"+compNo+"'     ");
        query.append("AND    worktable_id = '"+id+"'    ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;
    }
    
    public int deleteDailyEqTypeList(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TADAILYEQTYPETABLE                                ");
        query.append("WHERE  1=1                                                    ");
        query.append("AND    comp_no               =   '"+compNo+"'                 ");
        query.append("AND    dailyworktable_id IN (SELECT                           ");
        query.append("                                   dailyworktable_id          ");
        query.append("                             FROM  TADAILYWORKTABLE           ");
        query.append("                             WHERE 1=1                        ");
        query.append("                             AND   comp_no = '" + compNo + "' ");
        query.append("                             AND   worktable_id = '"+id+"'    ");
        query.append("                            )");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;
    }
}