package enhance.kac.edu.course.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.EduCourseCertiListDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련자격증 - 목록 dao
 * @author  hyosung
 * @version EduCourseCertiListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduCourseCertiListDAOTarget"
 * @spring.txbn id="eduCourseCertiListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCourseCertiListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduCourseCertiListDAO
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
      
        query.append("SELECT                                                                            ");
        query.append("        ''                                                isDelCheck              ");
        query.append("       ,''                                                seqNo                   ");
        query.append("       ,x.educrslst_id                                    eduCrsLstId             ");
        query.append("       ,x.educrscert_id                                   eduCrsCertId            ");
        query.append("       ,x.description                                     description             ");
        query.append("       ,x.remark                                          remark                  ");
        query.append("FROM TAEDUCRSCERT x                                                               ");
        query.append("WHERE 1=1                                                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId()); 
        query.getAndQuery("x.educrscert_id", eduCourseCommonDTO.getEduCrsCertId());
      
        query.getOrderByQuery("x.educrscert_id DESC", eduCourseCommonDTO.getOrderBy(), eduCourseCommonDTO.getDirection());
        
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
    	
    	query.append("DELETE FROM TAEDUCRSCERT	    	            ");
    	query.append("WHERE  comp_no              =  '"+compNo+"'   ");
    	query.append("  AND  educrscert_id        =   '"+id+"'      ");
    	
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
        query.append("      count(1)                                        ");
        query.append("FROM   TAEDUCRSCERT x                                  ");
        query.append("WHERE  1 = 1                                          ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId());
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

   
}