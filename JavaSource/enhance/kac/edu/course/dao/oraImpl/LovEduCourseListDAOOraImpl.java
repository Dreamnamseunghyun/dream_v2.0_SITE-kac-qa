package enhance.kac.edu.course.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.LovEduCourseListDAO;
import enhance.kac.edu.course.dto.LovEduCourseListDTO;

/**
 * 교육훈련과정 - LOV dao
 * @author  hyosung
 * @version LovEduCourseListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovEduCourseListDAOTarget"
 * @spring.txbn id="lovEduCourseListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEduCourseListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEduCourseListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovEduCourseListDTO
     * @return List
     */
    public List findList(LovEduCourseListDTO lovEduCourseListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                    ");
        query.append("      x.educrslst_no            AS eduCrsLstNo                            ");
        query.append("      ,x.description            AS description                ");
        query.append("      ,x.educrslst_kind         AS trType                     ");
        query.append("      ,SFACODE_TO_DESC(x.educrslst_kind,'EDUCRSLST_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"') AS trTypeDesc              ");
        query.append("      ,x.educrslst_type         AS eduCrsType                 ");
        query.append("      ,SFACODE_TO_DESC(x.educrslst_type,'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"') AS eduCrsTypeDesc          ");
        query.append("      ,(SELECT        ");
        query.append("              a.description       ");
        query.append("        FROM  TAEDUCERT a     ");
        query.append("        WHERE 1=1     ");
        query.append("        AND   a.comp_no = x.comp_no       ");
        query.append("        AND   a.educert_id = x.educert_id     ");
        query.append("      )                         AS eduCertDesc            ");
        query.append("      ,x.edu_inst               AS trainAgency        ");
        query.append("      ,x.educert_id             AS eduCertId          ");
        query.append("      ,x.educrslst_id           AS eduCrsLstId                    ");
        query.append("      ,SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','"+user.getCompNo()+"','"+user.getLangId()+"') AS revisionStatusDesc        ");
        query.append("      ,x.revision_status                                                              ");
        query.append("      ,x.is_last_version                                                              ");
        query.append("FROM  TAEDUCRSLST x                                                                       ");
        query.append("WHERE 1=1         ");
        query.getLikeQuery("x.description", lovEduCourseListDTO.getDescription());
        query.getAndQuery("x.comp_no", conditionMap);
        query.getAndQuery("x.educrslst_id", conditionMap);
        //B:초기교육 L:정기교육 M:직무교육
        if(!"".equals(String.valueOf(conditionMap.get("educrslst_type"))) && String.valueOf(conditionMap.get("educrslst_type")) != null)
        {
            String eduCrslstType = String.valueOf(conditionMap.get("educrslst_type"));
            if("BL".equals(eduCrslstType) || "LB".equals(eduCrslstType))
            {
                query.append("AND    x.educrslst_type NOT IN ('B', 'L')   ");
            }
            else if("BM".equals(eduCrslstType) || "MB".equals(eduCrslstType))
            {
                query.append("AND    x.educrslst_type NOT IN ('B', 'M')   ");
            }
            else if("LM".equals(eduCrslstType) || "ML".equals(eduCrslstType))
            {
                query.append("AND    x.educrslst_type NOT IN ('L', 'M')   ");
            }
            else
            {
                query.append("AND    x.educrslst_type != '" + String.valueOf(conditionMap.get("educrslst_type")) + "'");
            }
        }
        query.append("AND    x.is_last_version = 'Y'                                                    ");
        query.append("AND    x.is_use = 'Y'                                                             ");
        
      
        //교육구분
        query.getCodeLikeQuery("x.educrslst_kind","SFACODE_TO_DESC(x.educrslst_kind,'EDUCRSLST_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')",lovEduCourseListDTO.getTrType(),lovEduCourseListDTO.getTrTypeDesc());
        //교육종류
        query.getCodeLikeQuery("x.educrslst_type","SFACODE_TO_DESC(x.educrslst_type,'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')",lovEduCourseListDTO.getEduCrsLstType(),lovEduCourseListDTO.getEduCrsTypeDesc());
        //교육기관
        query.getLikeQuery("x.edu_inst", lovEduCourseListDTO.getTrainAgency());
        
        query.append("ORDER BY x.educrslst_type DESC, x.educrslst_no");
        
        //return getJdbcTemplate().queryForList(query.toString(lovEduCourseListDTO.getIsLoadMaxCount(),lovEduCourseListDTO.getFirstRow()));
        return getJdbcTemplate().queryForList(query.toString());
    }

    public String  findTotalCount(LovEduCourseListDTO lovEduCourseListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                ");
        query.append("      count(1)                                        ");
        query.append("FROM   TAEDUCRSLST x                                  ");
        query.append("WHERE  1 = 1                                          ");
        query.getAndQuery("x.comp_no", lovEduCourseListDTO.getCompNo());
        query.getAndQuery("x.educrslst_id", lovEduCourseListDTO.getEduCrsLstId());
        query.getLikeQuery("x.description", lovEduCourseListDTO.getDescription());    
        
        //B:초기교육 L:정기교육 M:직무교육
        if(!"".equals(String.valueOf(conditionMap.get("educrslst_type"))) && String.valueOf(conditionMap.get("educrslst_type")) != null)
        {
            String eduCrslstType = String.valueOf(conditionMap.get("educrslst_type"));
            if("BL".equals(eduCrslstType) || "LB".equals(eduCrslstType))
            {
                query.append("AND    x.educrslst_type NOT IN ('B', 'L')   ");
            }
            else if("BM".equals(eduCrslstType) || "MB".equals(eduCrslstType))
            {
                query.append("AND    x.educrslst_type NOT IN ('B', 'M')   ");
            }
            else if("LM".equals(eduCrslstType) || "ML".equals(eduCrslstType))
            {
                query.append("AND    x.educrslst_type NOT IN ('L', 'M')   ");
            }
            else
            {
                query.append("AND    x.educrslst_type != '" + String.valueOf(conditionMap.get("educrslst_type")) + "'");
            }
        }
        query.append("AND    x.is_last_version = 'Y'                                                    ");
        query.append("AND    x.is_use = 'Y'                                                             ");
        
      
        //교육구분
        query.getCodeLikeQuery("x.educrslst_kind","SFACODE_TO_DESC(x.educrslst_kind,'EDUCRSLST_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')",lovEduCourseListDTO.getTrType(),lovEduCourseListDTO.getTrTypeDesc());
        //교육종류
        query.getCodeLikeQuery("x.educrslst_type","SFACODE_TO_DESC(x.educrslst_type,'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')",lovEduCourseListDTO.getEduCrsLstType(),lovEduCourseListDTO.getEduCrsTypeDesc());
        //교육기관
        query.getLikeQuery("x.edu_inst", lovEduCourseListDTO.getTrainAgency());

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
