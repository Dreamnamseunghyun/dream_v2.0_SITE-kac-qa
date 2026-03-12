package enhance.kac.edu.mng.prof.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.prof.dao.EduMngProfDetailDAO;
import enhance.kac.edu.mng.prof.dto.EduMngProfCommonDTO;
import enhance.kac.edu.mng.prof.dto.EduMngProfDetailDTO;

/**
 * 교수목록 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduMngProfDetailDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduMngProfDetailDAOTarget"
 * @spring.txbn id="eduMngProfDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngProfDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduMngProfDetailDAO
{
    public EduMngProfDetailDTO findDetail(EduMngProfCommonDTO eduMngProfCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      x.eduprof_id                  AS eduProfId  ");
        query.append("      ,x.emp_id                     AS empId      ");
        query.append("      ,x.edudept_id                 AS eduDeptId  ");
        query.append("      ,y.dept_id                    AS deptId     ");
        query.append("      ,y.emp_name                   AS empName    ");
        query.append("      ,(SELECT                                    ");
        query.append("              a.description                       ");
        query.append("        FROM  TADEPT a                            ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   a.comp_no = y.comp_no               ");
        query.append("        AND   a.dept_id = y.dept_id               ");
        query.append("      )                             AS deptDesc   ");
        query.append("      ,y.occ_affil                  AS occAffil   ");
        query.append("      ,y.occ_group                  AS occGroup   ");
        query.append("      ,y.position                   AS position   ");
        query.append("      ,(SELECT                                    ");
        query.append("              c.description                       ");
        query.append("        FROM  TAEDUDEPT c                         ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   c.comp_no = x.comp_no               ");
        query.append("        AND   c.edudept_id=x.edudept_id           ");
        query.append("      )                             AS eduDeptDesc");
        query.append("      ,x.insert_date                AS insertDate ");
        query.append("      ,x.recruit_date               AS recruitDate");
        query.append("      ,x.resp_work                  AS respWork   ");
        query.append("      ,x.REMARK                     AS REMARK     ");
        query.append("      ,x.is_charge                  AS isCharge   ");
        query.append("      ,SFACODE_TO_DESC(x.is_charge,'IS_USE','SYS', '"+compNo+"','"+user.getLangId()+"') AS isChargeDesc   ");
        query.append("      ,x.edu_field                  AS eduField   ");
        query.append("      ,SFACODE_TO_DESC(x.edu_field,'EDU_FIELD','SYS', '"+compNo+"','"+user.getLangId()+"') AS eduFieldDesc");
        query.append("FROM  TAEDUPROF x                                 ");
        query.append("      ,TAEMP y                                    ");
        query.append("WHERE 1=1                                         ");
        query.append("AND   x.comp_no = y.comp_no                       ");
        query.append("AND   x.emp_id = y.emp_id                         ");
        query.getAndQuery("x.eduprof_id", eduMngProfCommonDTO.getEduProfId());
        
        EduMngProfDetailDTO eduMngProfDetailDTO = 
        		(EduMngProfDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduMngProfDetailDTO()));
        
        return eduMngProfDetailDTO;
    }
    
    public int insertDetail(EduMngProfDetailDTO eduMngProfDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        
        query.append("INSERT INTO TAEDUPROF(                ");
        query.append("        comp_no                       ");
        query.append("        ,eduprof_id                   ");
        query.append("        ,eduprof_no                   ");
        query.append("        ,emp_id                       ");
        query.append("        ,edudept_id                   ");
        query.append("        ,resp_work                    ");
        query.append("        ,remark                       ");
        query.append("        ,is_charge                    ");
        query.append("        ,insert_date                  ");
        query.append("        ,recruit_date                 ");
        query.append("        ,edu_field                    ");
        query.append(")VALUES(                              ");
        query.append("        ?                             ");
        query.append("        ,?                            ");
        query.append("        ,?                            ");
        query.append("        ,?                            ");
        query.append("        ,?                            ");
        query.append("        ,?                            ");
        query.append("        ,?                            ");
        query.append("        ,?                            ");
        query.append("        ,?                            ");
        query.append("        ,?                            ");
        query.append("        ,?                            ");
        query.append(")                                     ");

        objects = new Object[] {
                    compNo
                   ,eduMngProfDetailDTO.getEduProfId()
                   ,eduMngProfDetailDTO.getCompNo()
                   ,eduMngProfDetailDTO.getEmpId()
                   ,eduMngProfDetailDTO.getEduDeptId()
                   ,eduMngProfDetailDTO.getRespWork()
                   ,eduMngProfDetailDTO.getRemark()
                   ,eduMngProfDetailDTO.getIsCharge()
                   ,eduMngProfDetailDTO.getInsertDate()
                   ,eduMngProfDetailDTO.getRecruitDate()
                   ,eduMngProfDetailDTO.getEduField()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduMngProfDetailDTO eduMngProfDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        query.append("UPDATE TAEDUPROF SET                  ");
        query.append("         emp_id           =   ?       ");
        query.append("        ,edudept_id       =   ?       ");
        query.append("        ,resp_work        =   ?       ");
        query.append("        ,remark           =   ?       ");
        query.append("        ,is_charge        =   ?       ");
        query.append("        ,insert_date      =   ?       ");
        query.append("        ,recruit_date     =   ?       ");
        query.append("        ,edu_field        =   ?       ");
        query.append("WHERE 1=1                             ");
        query.append("AND     comp_no           =   ?       ");
        query.append("AND     eduprof_id        =   ?       ");

        Object[] objects = new Object[] {
                 eduMngProfDetailDTO.getEmpId()
                ,eduMngProfDetailDTO.getEduDeptId()
                ,eduMngProfDetailDTO.getRespWork()
                ,eduMngProfDetailDTO.getRemark()
                ,eduMngProfDetailDTO.getIsCharge()
                ,eduMngProfDetailDTO.getInsertDate()
                ,eduMngProfDetailDTO.getRecruitDate()
                ,eduMngProfDetailDTO.getEduField()
                ,compNo
                ,eduMngProfDetailDTO.getEduProfId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int updateChargeDetail(EduMngProfDetailDTO eduMngProfDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        query.append("UPDATE TAEDUPROF SET                  ");
        query.append("        is_charge         =   ?       ");
        query.append("WHERE 1=1                             ");
        query.append("AND     comp_no           =   ?       ");
        
        Object[] objects = new Object[] {
                "N"
                ,compNo
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}
