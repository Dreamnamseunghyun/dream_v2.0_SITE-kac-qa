package enhance.kac.edu.yearplan.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.yearplan.dao.EduYearPlanTargetListDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetListDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduYearPlanTargetListDAOTarget"
 * @spring.txbn id="eduYearPlanTargetListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduYearPlanTargetListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduYearPlanTargetListDAO
{
    public List findStdPointList(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User loginUser)
    { 
        QueryBuffer query = new QueryBuffer(); 
       
        query.append("SELECT                                                    ");
        query.append("      ''                        AS isDelCheck             ");
        query.append("      ,''                       AS seqNo                  ");
        query.append("      ,(SELECT                                            ");
        query.append("              a.description                               ");
        query.append("        FROM  TAEDUCRSLST a                               ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   a.comp_no = x.comp_no                       ");
        query.append("        AND   a.educrslst_id = x.educrslst_id             ");
        query.append("      )                         AS eduCrslstDesc          ");
        query.append("      ,(SELECT                                            ");
        query.append("              SFACODE_TO_DESC(a.educrslst_type,'EDUCRSLST_TYPE','SYS','" + loginUser.getCompNo() + "','" + loginUser.getLang() + "')    ");
        query.append("        FROM  TAEDUCRSLST a                               ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   a.comp_no = x.comp_no                       ");
        query.append("        AND   a.educrslst_id = x.educrslst_id             ");
        query.append("      )                         AS eduCrslstTypeDesc      ");
        query.append("      ,x.edu_target             AS eduTarget              ");
        query.append("      ,x.edu_num_people         AS eduNumPeople           ");
        query.append("      ,x.edu_num_time           AS eduNumTime             ");
        query.append("      ,REMARK                   AS REMARK                 ");
        query.append("      ,x.eduyearplan_id         AS eduYearPlanId          ");
        query.append("      ,x.eduyearplantarget_id   AS eduYearPlanTargetId    ");
        query.append("FROM  TAEDUYEARPLANTARGET x                               ");
        query.append("WHERE 1=1                                                 ");
        query.append(this.getWhere(eduYearPlanCommonDTO,eduYearPlanTargetListDTO,loginUser));
        query.append("ORDER BY x.eduyearplantarget_id                           ");

        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                        ");
        query.append("      COUNT(1)                ");
        query.append("FROM  TAEDUYEARPLANTARGET x   ");
        query.append("WHERE 1=1                     ");
        query.append(this.getWhere(eduYearPlanCommonDTO,eduYearPlanTargetListDTO,loginUser));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    private String getWhere(EduYearPlanCommonDTO eduYearPlanCommonDTO,EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.eduyearplan_id", eduYearPlanCommonDTO.getEduId()); 
     // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(eduYearPlanTargetListDTO.getEduYearPlanTargetId()))
        {
            query.getAndQuery("x.eduyearplantarget_id", eduYearPlanTargetListDTO.getEduYearPlanTargetId());
            return query.toString();
        }
        return query.toString();
    }
    
    public int deleteList(String id, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TAEDUYEARPLANTARGET        ");
        query.append("WHERE  comp_no         = ?        ");
        query.append("  AND  eduyearplantarget_id  = ?  ");

        Object[] objects = new Object[] {   
        		loginUser.getCompNo(),
                id
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}
