package enhance.kac.edu.course.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.EduCourseManualListDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련과정 교범 - 목록 dao
 * @author  hyosung
 * @version EduCourseManualListDAOImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduCourseManualListDAOTarget"
 * @spring.txbn id="eduCourseManualListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCourseManualListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduCourseManualListDAO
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
        query.append("       ''                                                 isDelCheck              ");
        query.append("       ,''                                                seqNo                   ");
        query.append("       ,x.educrslst_id                                    eduCrsLstId             ");
        query.append("       ,x.edumanual_id                                    eduManualId             ");
        query.append("       ,x.description                                     description             ");
        query.append("       ,SFACODE_TO_DESC(x.edumanual_status,'WODAYLIST_STATUS','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    eduManualStatus    ");
        query.append("       ,x.changes                                         changes                 ");
        query.append("       ,x.remark                                          remark                  ");
        query.append("FROM TAEDUMANUAL x                                                                ");
        query.append("WHERE 1=1                                                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId()); 
        query.getAndQuery("x.edumanual_id", eduCourseCommonDTO.getEduManualId());
      
        query.getOrderByQuery("x.edumanual_id DESC", eduCourseCommonDTO.getOrderBy(), eduCourseCommonDTO.getDirection());
        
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
    	
    	query.append("DELETE FROM TAEDUMANUAL		  	           ");
    	query.append("WHERE  comp_no             =  '"+compNo+"'   ");
    	query.append("  AND  edumanual_id        =   '"+id+"'      ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    public int deleteApp(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        String apprType="EDUMANUAL";
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TAAPPRLIST                             ");
        query.append("WHERE  comp_no             =  '"+compNo+"'         ");
        query.append("  AND  appr_type           =   '"+apprType+"'      ");
        query.append("  AND  object_id IN   (SELECT a.edumanual_id         ");
        query.append("                           FROM TAEDUMANUAL a     ");
        query.append("                           WHERE a.comp_no='' ");
        query.append("                           AND a.educrslst_id='"+id+"') ");
        

        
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
        query.append("FROM   TAEDUMANUAL x                                  ");
        query.append("WHERE  1 = 1                                          ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId());

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

   
}