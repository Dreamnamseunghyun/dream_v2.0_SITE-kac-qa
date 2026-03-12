package enhance.kac.edu.course.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.EduCourseContListDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련 과정 입교가능 - 목록 dao
 * @author  hyosung
 * @version EduCourseContListDAOImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduCourseContListDAOTarget"
 * @spring.txbn id="eduCourseContListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCourseContListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduCourseContListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseContCommonDTO
     * @return List
     */
    public List findList(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
       
        query.append("SELECT                                                   ");
        query.append("       ''                                 isDelCheck     ");
        query.append("       ,''                                seqNo          ");
        query.append("       ,x.educrscont_id                   eduCrsContId   ");
        query.append("       ,x.educrslst_id                    eduCrsLstId    ");
        query.append("       ,x.step_num                        stepNum        ");
        query.append("       ,x.description                     description    ");
        query.append("       ,x.assiagn_time                    assignTime     ");
        query.append("       ,x.remark                          remark         ");
        query.append("FROM TAEDUCRSCONT x                                      ");
        query.append("WHERE 1=1 ");                                                             
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId()); 
        query.getAndQuery("x.educrscont_id", eduCourseCommonDTO.getEduCrsContId());
        
      
        query.getOrderByQuery("x.step_num DESC", eduCourseCommonDTO.getOrderBy(), eduCourseCommonDTO.getDirection());
        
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
    	
    	query.append("DELETE FROM TAEDUCRSCONT		  	           ");
    	query.append("WHERE  comp_no             =  '"+compNo+"'   ");
    	query.append("  AND  educrscont_id       =   '"+id+"'      ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }

    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseContCommonDTO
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
        query.append("FROM   TAEDUCRSCONT x                                 ");
        query.append("WHERE  1 = 1                                          ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId());

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

   
}