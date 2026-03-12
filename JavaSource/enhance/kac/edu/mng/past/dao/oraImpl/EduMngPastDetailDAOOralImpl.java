package enhance.kac.edu.mng.past.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.past.dao.EduMngPastDetailDAO;
import enhance.kac.edu.mng.past.dto.EduMngPastCommonDTO;
import enhance.kac.edu.mng.past.dto.EduMngPastDetailDTO;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduMngPastDetailDAOTarget"
 * @spring.txbn id="eduMngPastDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngPastDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduMngPastDetailDAO
{
    public EduMngPastDetailDTO findDetail(EduMngPastCommonDTO eduMngPastCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      x.description             AS description    ");
        query.append("      ,x.work_start_date        AS workStartDate  ");
        query.append("      ,x.work_end_date          AS workEndDate    ");
        query.append("      ,x.work_date              AS workDate       ");
        query.append("      ,x.work_time              AS workTime       ");
        query.append("      ,x.emp_id                 AS empId          ");
        query.append("      ,(SELECT                                    ");
        query.append("              a.emp_name                          ");
        query.append("        FROM  TAEMP a                             ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   a.comp_no = x.comp_no               ");
        query.append("        AND   a.emp_id = x.emp_id                 ");
        query.append("      )                         AS empName        ");
        query.append("      ,x.eqctg_id               AS eqCtgId        ");
        query.append("      ,(SELECT                                    ");
        query.append("              b.description                       ");
        query.append("        FROM  TAEQCTG b                           ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   b.comp_no = x.comp_no               ");
        query.append("        AND   b.eqctg_id = x.eqctg_id             ");
        query.append("      )                         AS eqCtgDesc      ");
        query.append("      ,(SELECT                                    ");
        query.append("              b.full_desc                         ");
        query.append("        FROM  TAEQCTG b                           ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   b.comp_no = x.comp_no               ");
        query.append("        AND   b.eqctg_id = x.eqctg_id             ");
        query.append("      )                         AS eqCtgFullDesc  ");
        query.append("      ,(SELECT                                            ");
        query.append("              b.description                               ");
        query.append("        FROM  TADEPT b                                    ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   b.comp_no = x.comp_no                       ");
        query.append("        AND   b.dept_id = (SELECT                         ");
        query.append("                                 a.dept_id                ");
        query.append("                           FROM  TAEMP a                  ");
        query.append("                           WHERE 1=1                      ");
        query.append("                           AND   a.comp_no = x.comp_no    ");
        query.append("                           AND   a.emp_id = x.emp_id      ");
        query.append("                          )                               ");
        query.append("      )                         AS deptDesc       ");
        query.append("      ,x.remark                 AS remark         ");
        query.append("      ,x.workhisttime_id        AS workHistTimeId ");
        query.append("FROM  TAEDUWORKHISTTIME x                         ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.workhisttime_id", eduMngPastCommonDTO.getWorkHistTimeId());
        
        EduMngPastDetailDTO eduMngPastDetailDTO = 
        		(EduMngPastDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduMngPastDetailDTO()));
        
        return eduMngPastDetailDTO;
    }
    
    public int insertDetail(EduMngPastDetailDTO eduMngPastDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        
        query.append("INSERT INTO TAEDUWORKHISTTIME (   ");
        query.append("        comp_no                   ");
        query.append("        ,description              ");
        query.append("        ,work_start_date          ");
        query.append("        ,work_end_date            ");
        query.append("        ,work_date                ");
        query.append("        ,work_time                ");
        query.append("        ,emp_id                   ");
        query.append("        ,eqctg_id                 ");
        query.append("        ,remark                   ");
        query.append("        ,workhisttime_id          ");
        query.append(")VALUES(                          ");
        query.append("        ?                         ");
        query.append("        ,?                        ");
        query.append("        ,?                        ");
        query.append("        ,?                        ");
        query.append("        ,?                        ");
        query.append("        ,?                        ");
        query.append("        ,?                        ");
        query.append("        ,?                        ");
        query.append("        ,?                        ");
        query.append("        ,?                        ");
        query.append(")                                 ");

        objects = new Object[] {
                compNo
                ,eduMngPastDetailDTO.getDescription()
                ,eduMngPastDetailDTO.getWorkStartDate()
                ,eduMngPastDetailDTO.getWorkEndDate()
                ,eduMngPastDetailDTO.getWorkDate()
                ,eduMngPastDetailDTO.getWorkTime()
                ,eduMngPastDetailDTO.getEmpId()
                ,eduMngPastDetailDTO.getEqCtgId()
                ,eduMngPastDetailDTO.getRemark()
                ,eduMngPastDetailDTO.getWorkHistTimeId()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduMngPastDetailDTO eduMngPastDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                        ");
        query.append("      TAEDUWORKHISTTIME       ");
        query.append("SET                           ");
        query.append("      emp_id            =   ? ");
        query.append("      ,eqctg_id         =   ? ");
        query.append("      ,description      =   ? ");
        query.append("      ,work_start_date  =   ? ");
        query.append("      ,work_end_date    =   ? ");
        query.append("      ,work_date        =   ? ");
        query.append("      ,work_time        =   ? ");
        query.append("      ,remark           =   ? ");
        query.append("WHERE 1=1                     ");
        query.append("AND   comp_no           =   ? ");
        query.append("AND   workhisttime_id   =   ? ");

        Object[] objects = new Object[] {
                eduMngPastDetailDTO.getEmpId()
                ,eduMngPastDetailDTO.getEqCtgId()
                ,eduMngPastDetailDTO.getDescription()
                ,eduMngPastDetailDTO.getWorkStartDate()
                ,eduMngPastDetailDTO.getWorkEndDate()
                ,eduMngPastDetailDTO.getWorkDate()
                ,eduMngPastDetailDTO.getWorkTime()
                ,eduMngPastDetailDTO.getRemark()
                ,compNo
                ,eduMngPastDetailDTO.getWorkHistTimeId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}
