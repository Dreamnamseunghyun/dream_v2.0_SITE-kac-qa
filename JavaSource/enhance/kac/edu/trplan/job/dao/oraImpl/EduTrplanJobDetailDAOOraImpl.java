package enhance.kac.edu.trplan.job.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobDetailDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobDetailDTO;

/**
 * 직무교육훈련- 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="eduTrplanJobDetailDAOTarget"
 * @spring.txbn id="eduTrplanJobDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanJobDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduTrplanJobDetailDAO
{
    public EduTrplanJobDetailDTO findDetail(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                                    ");
        query.append("      (SELECT                                                             ");
        query.append("             a.description                                                ");
        query.append("       FROM  TADEPT a                                                     ");
        query.append("       WHERE 1=1                                                          ");
        query.append("       AND   a.comp_no = x.comp_no                                        ");
        query.append("       AND   a.dept_id = (SELECT                                          ");
        query.append("                                aa.dept_id                                ");
        query.append("                          FROM  TAEMP aa                                  ");
        query.append("                          WHERE 1=1                                       ");
        query.append("                          AND   aa.comp_no = x.comp_no                    ");
        query.append("                          AND   aa.emp_id = x.emp_id                      ");
        query.append("                         )                                                ");
        query.append("      )                         AS deptDesc                               ");
        query.append("      ,(SELECT                                                            ");
        query.append("              aa.emp_name                                                 ");
        query.append("        FROM  TAEMP aa                                                    ");
        query.append("        WHERE 1=1                                                         ");
        query.append("        AND   aa.comp_no = x.comp_no                                      ");
        query.append("        AND   aa.emp_id = x.emp_id                                        ");
        query.append("      )                         AS empName                                ");
        query.append("      ,x.description            AS eduSpecialDesc                         ");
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
        query.append("      ,(SELECT                                                            ");
        query.append("              c.description                                               ");
        query.append("        FROM  TAEDUUSERPLAN c                                             ");
        query.append("        WHERE 1=1                                                         ");
        query.append("        AND   c.comp_no = x.comp_no                                       ");
        query.append("        AND   c.eduuserplan_id = x.eduuserplan_id                         ");
        query.append("        AND   c.edu_status IN ('C', 'D')                                  ");
        query.append("      )                         AS eduUserPlanDesc                        ");
        query.append("      ,(SELECT                                                            ");
        query.append("              c.description                                               ");
        query.append("        FROM  TAEDUUSERPLAN c                                             ");
        query.append("        WHERE 1=1                                                         ");
        query.append("        AND   c.comp_no = x.comp_no                                       ");
        query.append("        AND   c.eduuserplan_id = x.eduuserplansp_id                       ");
        query.append("        AND   c.edu_status NOT IN ('C', 'D')                              ");
        query.append("      )                         AS eduUserPlanSpDesc                      ");
        query.append("      ,x.remark                 AS remark                                 ");
        query.append("      ,x.special_status         AS specialStatus                          ");
        query.append("      ,x.is_prac_req            AS isPracReq                              ");
        query.append("      ,x.eduuserplan_id         AS eduUserPlanId                          ");
        query.append("      ,x.eduuserplansp_id       AS eduUserPlanSpId                        ");
        query.append("      ,x.emp_id                 AS empId                                  ");
        query.append("      ,x.educrslst_id           AS eduCrslstId                            ");
        query.append("      ,x.educert_id             AS eduCertId                              ");
        query.append("      ,x.eduspecial_id          AS eduSpecialId                           ");
        query.append("FROM  TAEDUSPECIAL x                                                      ");
        query.append("WHERE 1=1                                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.eduspecial_id", eduTrplanJobCommonDTO.getEduSpecialId());
    
        EduTrplanJobDetailDTO eduTrplanJobDetailDTO = 
        		(EduTrplanJobDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduTrplanJobDetailDTO()));

        return eduTrplanJobDetailDTO;
    }

    public int insertDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = user.getCompNo();

    	query.append("INSERT INTO TAEDUSPECIAL (   ");
    	query.append("    comp_no                  ");
    	query.append("    ,eduspecial_id           ");
    	query.append("    ,emp_id                  ");
    	query.append("    ,educrslst_id            ");
    	query.append("    ,educert_id              ");
    	query.append("    ,description             ");
    	query.append("    ,special_status          ");
    	query.append("    ,edu_start_date          ");
    	query.append("    ,edu_end_date            ");
    	query.append("    ,comp_date               ");
    	query.append("    ,remark                  ");
    	query.append("    ,eduuserplan_id          ");
    	query.append("    ,eduuserplansp_id        ");
    	query.append(") VALUES (                   ");
    	query.append("    ?                        ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append(")                            ");

    	Object[] objects = new Object[] {
    			compNo
    			,eduTrplanJobDetailDTO.getEduSpecialId()
    			,eduTrplanJobDetailDTO.getEmpId()
    			,eduTrplanJobDetailDTO.getEduCrslstId()
    			,eduTrplanJobDetailDTO.getEduCertId()
    			,eduTrplanJobDetailDTO.getEduSpecialDesc()
    			,eduTrplanJobDetailDTO.getSpecialStatus()
    			,eduTrplanJobDetailDTO.getEduStartDate()
    			,eduTrplanJobDetailDTO.getEduEndDate()
    			,eduTrplanJobDetailDTO.getCompDate()
    			,eduTrplanJobDetailDTO.getRemark()
    			,eduTrplanJobDetailDTO.getEduUserPlanId()
    			,eduTrplanJobDetailDTO.getEduUserPlanSpId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = user.getCompNo();

    	query.append("UPDATE                            ");
    	query.append("      TAEDUSPECIAL                ");
    	query.append("SET                               ");
    	query.append("	    description     = ?	        ");
    	query.append("	    ,special_status	= ?	        ");
    	query.append("	    ,edu_start_date	= ?	        ");
    	query.append("	    ,edu_end_date	= ?	        ");
    	query.append("	    ,comp_date	    = ?         ");
    	query.append("	    ,remark	  		= ?         ");
    	query.append("	    ,eduuserplan_id = ?         ");
    	query.append("	    ,eduuserplansp_id = ?       ");
    	query.append("WHERE 1=1                         ");
    	query.append("AND   comp_no      	= ?	        ");
    	query.append("AND   eduspecial_id   = ?	        ");
    	
    	Object[] objects = new Object[] {
    			eduTrplanJobDetailDTO.getEduSpecialDesc()
    			,eduTrplanJobDetailDTO.getSpecialStatus()
    			,eduTrplanJobDetailDTO.getEduStartDate()
    			,eduTrplanJobDetailDTO.getEduEndDate()
    			,eduTrplanJobDetailDTO.getCompDate()
    			,eduTrplanJobDetailDTO.getRemark()
    			,eduTrplanJobDetailDTO.getEduUserPlanId()
    			,eduTrplanJobDetailDTO.getEduUserPlanSpId()
    			,compNo
    			,eduTrplanJobDetailDTO.getEduSpecialId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertCourseDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("INSERT INTO TAEDUSPECIALLIST (        ");
        query.append("    comp_no                           ");
        query.append("    ,eduspeciallist_id                ");
        query.append("    ,eduspecial_id                    ");
        query.append("    ,courselist_id                    ");
        query.append("    ,speciallist_status               ");
        query.append("    ,list_start_date                  ");
        query.append("    ,list_end_date                    ");
        query.append("    ,edu_contents                     ");
        query.append("    ,REMARK                           ");
        query.append("    ,edu_total_time                   ");
        query.append(")                                     ");
        query.append("SELECT                                ");
        query.append("      comp_no AS comp_no              ");
        query.append("      ,sqaeduspeciallist_id.NEXTVAL AS eduspeciallist_id  ");
        query.append("      ,? AS eduspecial_id             ");
        query.append("      ,courselist_id AS courselist_id ");
        query.append("      ,? AS speciallist_status        ");
        query.append("      ,? AS list_start_date           ");
        query.append("      ,? AS list_end_date             ");
        query.append("      ,description AS edu_contents    ");
        query.append("      ,REMARK AS REMARK               ");
        query.append("      ,course_time AS edu_total_time  ");
        query.append("FROM  TAEDUCOURSELIST                 ");
        query.append("WHERE 1=1                             ");
        query.append("AND   is_use = 'Y'                    ");
        query.append("AND   comp_no = ?                     ");
        query.append("AND   educert_id = ?                  ");

        Object[] objects = new Object[] {
                eduTrplanJobDetailDTO.getEduSpecialId()
                ,eduTrplanJobDetailDTO.getSpecialStatus()
                ,eduTrplanJobDetailDTO.getEduStartDate()
                ,eduTrplanJobDetailDTO.getEduEndDate()
                ,compNo
                ,eduTrplanJobDetailDTO.getEduCertId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int compDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("UPDATE                            ");
        query.append("      TAEDUSPECIAL                ");
        query.append("SET                               ");
        query.append("	    special_status  = ?	        ");
        query.append("	    ,comp_date	    = TO_CHAR(SYSDATE, 'YYYYMMDD')    ");
        query.append("WHERE 1=1                         ");
        query.append("AND   comp_no      	= ?	        ");
        query.append("AND   eduspecial_id   = ?	        ");
        
        Object[] objects = new Object[] {
                eduTrplanJobDetailDTO.getSpecialStatus()
                ,compNo
                ,eduTrplanJobDetailDTO.getEduSpecialId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int confirmDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("UPDATE                            ");
        query.append("      TAEDUSPECIAL                ");
        query.append("SET                               ");
        query.append("      special_status  = ?         ");
        query.append("WHERE 1=1                         ");
        query.append("AND   comp_no         = ?         ");
        query.append("AND   eduspecial_id   = ?         ");
        
        Object[] objects = new Object[] {
                eduTrplanJobDetailDTO.getSpecialStatus()
                ,compNo
                ,eduTrplanJobDetailDTO.getEduSpecialId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int rejectDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("UPDATE                            ");
        query.append("      TAEDUSPECIAL                ");
        query.append("SET                               ");
        query.append("      special_status  = ?         ");
        query.append("      ,comp_date      = ''        ");
        query.append("WHERE 1=1                         ");
        query.append("AND   comp_no         = ?         ");
        query.append("AND   eduspecial_id   = ?         ");
        
        Object[] objects = new Object[] {
                eduTrplanJobDetailDTO.getSpecialStatus()
                ,compNo
                ,eduTrplanJobDetailDTO.getEduSpecialId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int pracReqDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("UPDATE                            ");
        query.append("      TAEDUSPECIAL                ");
        query.append("SET                               ");
        query.append("	    is_prac_req     = ?	        ");
        query.append("WHERE 1=1                         ");
        query.append("AND   comp_no      	= ?	        ");
        query.append("AND   eduspecial_id   = ?	        ");
        
        Object[] objects = new Object[] {
                eduTrplanJobDetailDTO.getIsPracReq()
                ,compNo
                ,eduTrplanJobDetailDTO.getEduSpecialId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    //직무교육훈련실기요청은 직무교육훈련에서 실기요청에 대한 건수만 표시 -> 교수값(eduprof_id)이 null이라 그것을 기본으로 조회하며 해당 로직 변경시 같이 변경해야함.
    //MaDbListDAOOraImpl.java - findDbList5 method 참조
    public int insertPracDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("INSERT INTO TAEDUPRACTICAL (  ");
        query.append("    comp_no                   ");
        query.append("    ,edupractical_id          ");
        query.append("    ,eduspecial_id            ");
        query.append("    ,emp_id                   ");
        query.append("    ,description              ");
        query.append("    ,is_reexam                ");
        query.append(") VALUES (                    ");
        query.append("    ?                         ");
        query.append("    ,SQAEDUPRACTICAL_ID.NEXTVAL   ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append(")                             ");
        
        Object[] objects = new Object[] {
                compNo
                ,eduTrplanJobDetailDTO.getEduSpecialId()
                ,eduTrplanJobDetailDTO.getEmpId()
                ,"[REQUEST PRACITCAL]" + eduTrplanJobDetailDTO.getEduSpecialDesc()
                ,"N"
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}
