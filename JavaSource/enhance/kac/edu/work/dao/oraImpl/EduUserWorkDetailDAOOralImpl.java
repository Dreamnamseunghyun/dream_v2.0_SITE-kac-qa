package enhance.kac.edu.work.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.work.dao.EduUserWorkDetailDAO;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDetailDTO;

/**
 * 개인별근무표 상세 DAOOraImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduUserWorkDetailDAOTarget"
 * @spring.txbn id="eduUserWorkDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduUserWorkDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduUserWorkDetailDAO
{
    public EduUserWorkDetailDTO findDetail(EduUserWorkCommonDTO eduUserWorkCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();

        query.append("SELECT                                                            ");
        query.append("      (SELECT                                                     ");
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
        query.append("      ,x.remark                 AS remark                         ");
        query.append("      ,x.emp_id                 AS empId                          ");
        query.append("      ,x.eqloc_id               AS eqLocId                        ");
        query.append("      ,x.work_group             AS workGroup                      ");
        query.append("      ,x.work_team              AS workTeam                       ");
        query.append("      ,x.assign_type            AS assignType                     ");
        query.append("      ,x.worktable_id           AS workTableId                    ");
        query.append("FROM  TAEDUWORKTABLE x                                            ");
        query.append("WHERE 1=1                                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.worktable_id", eduUserWorkCommonDTO.getWorkTableId());
        
        EduUserWorkDetailDTO eduUserWorkDetailDTO = 
        		(EduUserWorkDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduUserWorkDetailDTO()));
        
        return eduUserWorkDetailDTO;
    }
    
    public int insertDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
    	String compNo = loginUser.getCompNo();
        Object[] objects = null;
        
        query.append("INSERT INTO TAEDUWORKTABLE (  ");
        query.append("    comp_no                   ");
        query.append("    ,worktable_id             ");
        query.append("    ,emp_id                   ");
        query.append("    ,first_assign_date        ");
        query.append("    ,work_start_date          ");
        query.append("    ,work_end_date            ");
        query.append("    ,eqloc_id                 ");
        query.append("    ,work_group               ");
        query.append("    ,work_team                ");
        query.append("    ,assign_type              ");
        query.append("    ,remark                   ");
        query.append(") VALUES (                    ");
        query.append("    ?                         ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append(")                             ");

        objects = new Object[] {
                compNo
                ,eduUserWorkDetailDTO.getWorkTableId()
                ,eduUserWorkDetailDTO.getEmpId()
                ,eduUserWorkDetailDTO.getFirstAssignDate()
                ,eduUserWorkDetailDTO.getWorkStartDate()
                ,eduUserWorkDetailDTO.getWorkEndDate()
                ,eduUserWorkDetailDTO.getEqLocId()
                ,eduUserWorkDetailDTO.getWorkGroup()
                ,eduUserWorkDetailDTO.getWorkTeam()
                ,eduUserWorkDetailDTO.getAssignType()
                ,eduUserWorkDetailDTO.getRemark()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                                ");
        query.append("      TAEDUWORKTABLE                  ");
        query.append("SET                                   ");
        query.append("      remark                = ?       ");
        query.append("      ,first_assign_date    = ?       ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no               = ?       ");
        query.append("AND   worktable_id          = ?       ");
        
        Object[] objects = new Object[] {
                eduUserWorkDetailDTO.getRemark()
                ,eduUserWorkDetailDTO.getFirstAssignDate()
                ,compNo
                ,eduUserWorkDetailDTO.getWorkTableId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int changeDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                                ");
        query.append("      TAEDUWORKTABLE                  ");
        query.append("SET                                   ");
        query.append("      work_group            = ?       ");
        query.append("      ,work_team            = ?       ");
        query.append("      ,remark               = ?       ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no               = ?       ");
        query.append("AND   worktable_id          = ?       ");
        
        Object[] objects = new Object[] {
                eduUserWorkDetailDTO.getWorkGroup()
                ,eduUserWorkDetailDTO.getWorkTeam()
                ,eduUserWorkDetailDTO.getRemark()
                ,compNo
                ,eduUserWorkDetailDTO.getWorkTableId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int makeWorkTable(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("BEGIN                                                             ");
        query.append("SP_EDU_MAKE_WORK_TABLE(                                           ");
        query.append("                  '"+eduUserWorkDetailDTO.getWorkTableId()+"'     ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getEmpId()+"'           ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getEqLocId()+"'         ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getWorkStartDate()+"'   ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getWorkEndDate()+"'     ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getWorkGroup()+"'       ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getWorkTeam()+"'        ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getAssignType()+"'      ");
        query.append("                 ,'"+loginUser.getCompNo()+"'                     ");
        query.append("                 );                                               ");
        query.append("END;                                                              ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }

    public int changeWorkTable(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("BEGIN                                                             ");
        query.append("SP_EDU_MAKE_WORK_TABLE(                                           ");
        query.append("                  '"+eduUserWorkDetailDTO.getWorkTableId()+"'     ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getEmpId()+"'           ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getEqLocId()+"'         ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getWorkChangeDate()+"'  ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getWorkEndDate()+"'     ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getWorkGroup()+"'       ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getWorkTeam()+"'        ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getAssignType()+"'      ");
        query.append("                 ,'"+loginUser.getCompNo()+"'                     ");
        query.append("                 );                                               ");
        query.append("END;                                                              ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }

    public int makeEduPlan(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("BEGIN                                                             ");
        query.append("SP_EDU_FIRST_WORK_TABLE(                                          ");
        query.append("                  '"+loginUser.getCompNo()+"'                     ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getEqLocId()+"'         ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getEmpId()+"'           ");
        query.append("                 );                                               ");
        query.append("END;                                                              ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }

    //기존 시설종류별을 일자별로 저장하던 부분을 현장배치 또는 파견시 해당 현장의 시설종류를 레벨에 상관없이 한번 저장하는 것으로 변경함
    //그로인해 해당 프로시저는 미사용으로 전환하며 만약 일자별 시설종류(+2)을 저장하길 바랄 경우를 위해 그냥 둠
    public int makeEduEqPlan(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("BEGIN                                                             ");
        query.append("SP_EDU_MAKE_WORK_EQCTG_ALL(                                       ");
        query.append("                  '"+loginUser.getCompNo()+"'                     ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getEmpId()+"'           ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getWorkTableId()+"'     ");
        query.append("                 );                                               ");
        query.append("END;                                                              ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    
    public int makeEduEqCtg(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("BEGIN                                                             ");
        query.append("SP_EDU_FIRST_WORK_EQCTG(                                          ");
        query.append("                  '"+loginUser.getCompNo()+"'                     ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getEmpId()+"'           ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getEqLocId()+"'         ");
        query.append("                 ,'"+eduUserWorkDetailDTO.getWorkTableId()+"'     ");
        query.append("                 );                                               ");
        query.append("END;                                                              ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    
    public int deleteNotUsedWorkTable(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("DELETE TAEDUWORKTABLE                                             ");
        query.append("WHERE 1=1                                                         ");
        query.append("AND   comp_no = ?                                                 ");
        query.append("AND   (worktable_id, emp_id) IN (SELECT                           ");
        query.append("                                       worktable_id               ");
        query.append("                                       ,emp_id                    ");
        query.append("                                 FROM  TAEDUWORKTABLE             ");
        query.append("                                 WHERE 1=1                        ");
        query.append("                                 AND   comp_no = ?                ");
        query.append("                                 AND   emp_id = ?                 ");
        query.append("                                 GROUP BY worktable_id, emp_id    ");
        query.append("                                 MINUS                            ");
        query.append("                                 SELECT                           ");
        query.append("                                       worktable_id               ");
        query.append("                                       ,emp_id                    ");
        query.append("                                 FROM  TADAILYWORKTABLE           ");
        query.append("                                 WHERE 1=1                        ");
        query.append("                                 AND   comp_no = ?                ");
        query.append("                                 AND   emp_id = ?                 ");
        query.append("                                 GROUP BY worktable_id, emp_id    ");
        query.append("                                )                                 ");
        
        Object[] objects = new Object[] {
                compNo
                ,compNo
                ,eduUserWorkDetailDTO.getEmpId()
                ,compNo
                ,eduUserWorkDetailDTO.getEmpId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int deleteNotUsedWorkEqctg(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("DELETE TAEDUWORKEQCTG                                             ");
        query.append("WHERE 1=1                                                         ");
        query.append("AND   comp_no = ?                                                 ");
        query.append("AND   (worktable_id, emp_id) IN (SELECT                           ");
        query.append("                                       worktable_id               ");
        query.append("                                       ,emp_id                    ");
        query.append("                                 FROM  TAEDUWORKTABLE             ");
        query.append("                                 WHERE 1=1                        ");
        query.append("                                 AND   comp_no = ?                ");
        query.append("                                 AND   emp_id = ?                 ");
        query.append("                                 GROUP BY worktable_id, emp_id    ");
        query.append("                                 MINUS                            ");
        query.append("                                 SELECT                           ");
        query.append("                                       worktable_id               ");
        query.append("                                       ,emp_id                    ");
        query.append("                                 FROM  TADAILYWORKTABLE           ");
        query.append("                                 WHERE 1=1                        ");
        query.append("                                 AND   comp_no = ?                ");
        query.append("                                 AND   emp_id = ?                 ");
        query.append("                                 GROUP BY worktable_id, emp_id    ");
        query.append("                                )                                 ");
        
        Object[] objects = new Object[] {
                compNo
                ,compNo
                ,eduUserWorkDetailDTO.getEmpId()
                ,compNo
                ,eduUserWorkDetailDTO.getEmpId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}