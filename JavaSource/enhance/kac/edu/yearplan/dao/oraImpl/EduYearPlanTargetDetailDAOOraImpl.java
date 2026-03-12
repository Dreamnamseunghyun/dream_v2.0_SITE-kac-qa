package enhance.kac.edu.yearplan.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.yearplan.dao.EduYearPlanTargetDetailDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetListDTO;

/**
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="eduYearPlanTargetDetailDAOTarget"
 * @spring.txbn id="eduYearPlanTargetDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduYearPlanTargetDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduYearPlanTargetDetailDAO
{
    public EduYearPlanTargetDetailDTO findDetail(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=  loginUser.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      (SELECT                                             ");
        query.append("             a.description                                ");
        query.append("       FROM  TAEDUCRSLST a                                ");
        query.append("       WHERE 1=1                                          ");
        query.append("       AND   a.comp_no = x.comp_no                        ");
        query.append("       AND   a.educrslst_id = x.educrslst_id              ");
        query.append("      )                         AS eduCrslstDesc          ");
        query.append("      ,(SELECT                                            ");
        query.append("              SFACODE_TO_DESC(a.educrslst_type,'EDUCRSLST_TYPE','SYS','" + compNo + "','" + loginUser.getLang() + "')    ");
        query.append("        FROM  TAEDUCRSLST a                               ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   a.comp_no = x.comp_no                       ");
        query.append("        AND   a.educrslst_id = x.educrslst_id             ");
        query.append("      )                         AS eduCrslstTypeDesc      ");
        query.append("      ,x.edu_target             AS eduTarget              ");
        query.append("      ,x.edu_num_people         AS eduNumPeople           ");
        query.append("      ,x.edu_num_time           AS eduNumTime             ");
        query.append("      ,REMARK                   AS REMARK                 ");
        query.append("      ,x.educrslst_id           AS eduCrslstId            ");
        query.append("      ,x.eduyearplan_id         AS eduYearPlanId          ");
        query.append("      ,x.eduyearplantarget_id   AS eduYearPlanTargetId    ");
        query.append("FROM  TAEDUYEARPLANTARGET x                               ");
        query.append("WHERE 1=1                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.eduyearplan_id", eduYearPlanCommonDTO.getEduId());
        query.getAndQuery("x.eduyearplantarget_id", eduYearPlanTargetListDTO.getEduYearPlanTargetId());
    
        EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO = 
        		(EduYearPlanTargetDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduYearPlanTargetDetailDTO()));
        
        return eduYearPlanTargetDetailDTO;
    }

    public int insertDetail(EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO, EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEDUYEARPLANTARGET (    ");
    	query.append("    comp_no                          ");
    	query.append("    ,eduyearplan_id                  ");
    	query.append("    ,eduyearplantarget_id            ");
    	query.append("    ,educrslst_id                    ");
    	query.append("    ,edu_target                      ");
    	query.append("    ,edu_num_people                  ");
    	query.append("    ,edu_num_time                    ");
    	query.append("    ,REMARK                          ");
    	query.append(") VALUES (                           ");
    	query.append("    ?                                ");
    	query.append("    ,?                               ");
    	query.append("    ,?                               ");
    	query.append("    ,?                               ");
    	query.append("    ,?                               ");
    	query.append("    ,?                               ");
    	query.append("    ,?                               ");
    	query.append("    ,?                               ");
    	query.append(")                                    ");
    	
    	Object[] objects = new Object[] {
    			loginUser.getCompNo()
    			,eduYearPlanTargetDetailDTO.getEduYearPlanId()
    			,eduYearPlanTargetDetailDTO.getEduYearPlanTargetId()
    			,eduYearPlanTargetDetailDTO.getEduCrslstId()
    			,eduYearPlanTargetDetailDTO.getEduTarget()
    			,eduYearPlanTargetDetailDTO.getEduNumPeople()
    			,eduYearPlanTargetDetailDTO.getEduNumTime()
    			,eduYearPlanTargetDetailDTO.getRemark()
    			

    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO,EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;

    	query.append("UPDATE                           ");
    	query.append("      TAEDUYEARPLANTARGET        ");
    	query.append("SET                              ");
    	query.append("      educrslst_id          = ?  ");
    	query.append("      ,edu_target           = ?  ");
    	query.append("      ,edu_num_people       = ?  ");
    	query.append("      ,edu_num_time         = ?  ");
    	query.append("      ,REMARK               = ?  ");
    	query.append("WHERE 1=1                        ");
    	query.append("AND   comp_no               = ?  ");
    	query.append("AND   eduyearplan_id        = ?  ");
    	query.append("AND   eduyearplantarget_id  = ?  ");
    	
    	objects = new Object[] {
    			eduYearPlanTargetDetailDTO.getEduCrslstId()
    			,eduYearPlanTargetDetailDTO.getEduTarget()
    			,eduYearPlanTargetDetailDTO.getEduNumPeople()
    			,eduYearPlanTargetDetailDTO.getEduNumTime()
    			,eduYearPlanTargetDetailDTO.getRemark()
    			,loginUser.getCompNo()
    			,eduYearPlanTargetDetailDTO.getEduYearPlanId()
    			,eduYearPlanTargetDetailDTO.getEduYearPlanTargetId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}
