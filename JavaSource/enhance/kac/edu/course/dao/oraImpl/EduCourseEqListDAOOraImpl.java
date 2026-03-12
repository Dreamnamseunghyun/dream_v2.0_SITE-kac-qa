package enhance.kac.edu.course.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.EduCourseEqListDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련 설비 - 목록 dao
 * @author  hyosung
 * @version EduCourseEqListDAOImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduCourseEqListDAOTarget"
 * @spring.txbn id="eduCourseEqListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCourseEqListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduCourseEqListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @return List
     */
    public List findList(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        query.append("SELECT                                                                                    ");
        query.append("       ''                                                 isDelCheck                      ");
        query.append("       ,''                                                seqNo                           ");
        query.append("       ,x.educrslst_id                                    eduCrsLstId                     ");
        query.append("       ,x.educrseq_id                                     eduCrsEqId                      ");
        query.append("       ,''                                                eduCrsCertId                    ");
        query.append("       ,x.eqctg_id                                        eqCtgId                         ");
        query.append("       ,y.description                                     eqCtg                           ");
        query.append("       ,y.lvl     ");
        query.append("       ,CASE WHEN y.lvl = 4 THEN y.description        ");
        query.append("             WHEN y.lvl = 5 THEN (SELECT      ");
        query.append("                                        a.description     ");
        query.append("                                  FROM  TAEQCTG a     ");
        query.append("                                  WHERE 1=1       ");
        query.append("                                  AND   a.comp_no = y.comp_no     ");
        query.append("                                  AND   a.eqctg_id = y.p_eqctg_id     ");
        query.append("                                 )        ");
        query.append("             WHEN y.lvl = 6 THEN (SELECT      ");
        query.append("                                        a.description     ");
        query.append("                                  FROM  TAEQCTG a     ");
        query.append("                                  WHERE 1=1       ");
        query.append("                                  AND   a.comp_no = y.comp_no     ");
        query.append("                                  AND   a.eqctg_id = (SELECT      ");
        query.append("                                                            aa.p_eqctg_id     ");
        query.append("                                                      FROM  TAEQCTG aa        ");
        query.append("                                                      WHERE 1=1       ");
        query.append("                                                      AND   aa.comp_no = y.comp_no        ");
        query.append("                                                      AND   aa.eqctg_id = y.p_eqctg_id        ");
        query.append("                                                     )        ");
        query.append("                                 )        ");
        query.append("              ELSE ''     ");
        query.append("       END                                                AS lvl4desc                        ");
        query.append("       ,CASE WHEN y.lvl = 5 THEN y.description        ");
        query.append("             WHEN y.lvl = 6 THEN (SELECT      ");
        query.append("                                        a.description     ");
        query.append("                                  FROM  TAEQCTG a     ");
        query.append("                                  WHERE 1=1       ");
        query.append("                                  AND   a.comp_no = y.comp_no     ");
        query.append("                                  AND   a.eqctg_id = y.p_eqctg_id     ");
        query.append("                                 )        ");
        query.append("              ELSE ''     ");
        query.append("       END AS lvl5desc                        ");
        query.append("       ,CASE y.lvl WHEN 6 THEN y.description      ");
        query.append("                   ELSE ''        ");
        query.append("       END AS lvl6desc                                ");
        query.append("       ,''                                                description                     ");
        query.append("        ,x.REMARK                                         REMARK                          ");
        query.append("FROM  TAEDUCRSEQ x                                                                        ");
        query.append("      ,TAEQCTG y      ");
        query.append("WHERE 1=1                                                                                 ");
        query.append("AND   x.comp_no = y.comp_no       ");
        query.append("AND   x.eqctg_id = y.eqctg_id     ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId()); 
        query.getAndQuery("x.educrseq_id", eduCourseCommonDTO.getEduCrsEqId());
        
        query.getOrderByQuery("x.educrseq_id DESC", eduCourseCommonDTO.getOrderBy(), eduCourseCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduCourseCommonDTO.getIsLoadMaxCount(),eduCourseCommonDTO.getFirstRow()));
    }
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id,String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAEDUCRSEQ		  	           ");
    	query.append("WHERE  comp_no             =  '"+compNo+"'   ");
    	query.append("  AND  educrseq_id        =   '"+id+"'      ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }

    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String  findTotalCount(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduCourseCommonDTO.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("       count(1)                                        ");
        query.append("FROM  TAEDUCRSEQ x                                                                        ");
        query.append("      ,TAEQCTG y      ");
        query.append("WHERE 1=1                                                                                 ");
        query.append("AND   x.comp_no = y.comp_no       ");
        query.append("AND   x.eqctg_id = y.eqctg_id     ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId()); 
        query.getAndQuery("x.educrseq_id", eduCourseCommonDTO.getEduCrsEqId());

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

   
}