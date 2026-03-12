package enhance.kac.edu.yearplan.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.yearplan.dao.EduYearPlanCrsListDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsListDTO;

/**
 * 교육훈련계획 리스트 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduYearPlanCrsListDAOTarget"
 * @spring.txbn id="eduYearPlanCrsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduYearPlanCrsListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduYearPlanCrsListDAO
{
    public List findStdPointList(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCrsListDTO eduYearPlanCrsListDTO, User loginUser)
    { 
        QueryBuffer query = new QueryBuffer(); 
       
        query.append("SELECT                                    ");
        query.append("      ''                AS isDelCheck     ");
        query.append("      ,''               AS seqNo          ");
        query.append("      ,x.educrslst_no   AS eduCrslstNo    ");
        query.append("      ,x.description    AS eduCrslstDesc  ");
        query.append("      ,SFACODE_TO_DESC(x.educrslst_type,'EDUCRSLST_TYPE','SYS','','"+loginUser.getLangId()+"') AS eduCrslstTypeDesc      ");
        query.append("      ,x.assign_time    AS assignTime     ");
        query.append("      ,x.edu_inst       AS eduInst        ");
        query.append("      ,x.REMARK         AS REMARK         ");
        query.append("      ,x.educrslst_id   AS eduCrslstId    ");
        query.append("FROM  TAEDUCRSLST x                       ");
        query.append("WHERE 1=1                                 ");
        query.append("AND   x.is_use = 'Y'                      ");
        query.append(this.getWhere(eduYearPlanCommonDTO,eduYearPlanCrsListDTO,loginUser));
        query.append("ORDER BY x.educrslst_type                 ");

//        query.append(" SELECT       ");
//        query.append("        ''                             seqNo                                      ");
//        query.append("        ,''                             isDelCheck        ");
//        query.append("        ,y.description crsDesc        ");
//        query.append("        ,SFACODE_TO_DESC(y.educrslst_type,'EDUCRSLST_TYPE','SYS','','"+loginUser.getLangId()+"') crsType  ");
//        query.append("        ,x.start_date startDate       ");
//        query.append("        ,x.end_date endDate       ");
//        query.append("        ,x.duration duration      ");
//        query.append("        ,x.remark remark              ");
//        query.append("        ,x.eduyearplan_id  eduId      ");
//        query.append("        ,x.eduyearplancrs_id  crsId                           ");
//        query.append(" FROM TAEDUYEARPLANCRS x, TAEDUCRSLST y       ");
//        query.append(" WHERE x.educrslst_id=y.educrslst_id      ");
//        query.append(" AND x.comp_no=y.comp_no      ");
//        query.append("ORDER by x.eduyearplancrs_id										");
         
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCrsListDTO eduYearPlanCrsListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                    ");
        query.append("      COUNT(1)            ");
        query.append("FROM  TAEDUCRSLST x                       ");
        query.append("WHERE 1=1                                 ");
        query.append("AND   x.is_use = 'Y'                      ");
        query.append(this.getWhere(eduYearPlanCommonDTO,eduYearPlanCrsListDTO,loginUser));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    private String getWhere(EduYearPlanCommonDTO eduYearPlanCommonDTO,EduYearPlanCrsListDTO eduYearPlanCrsListDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", user.getCompNo());
        /*
        query.getAndQuery("x.eduyearplan_id", eduYearPlanCommonDTO.getEduId()); 
     // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(eduYearPlanCrsListDTO.getEduCrsId()))
        {
            query.getAndQuery("x.eduyearplancrs_id", eduYearPlanCrsListDTO.getEduCrsId());
            return query.toString();
        }
        */
        return query.toString();
    }
    
    public int deleteList(String id, User loginUser)
    {
        return 0;
//        QueryBuffer query = new QueryBuffer();
//        
//        query.append("DELETE TAEDUYEARPLANCRS                             ");
//        query.append("WHERE  comp_no         = ?                      ");
//        query.append("  AND  eduyearplancrs_id  = ?                      ");
//
//        Object[] objects = new Object[] {   
//        		loginUser.getCompNo(),
//                id
//                };
//        
//        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}