package enhance.kac.edu.course.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.EduCourseChildListDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련 과정 입교가능 - 목록 dao
 * @author  hyosung
 * @version EduCourseChildListDAOImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduCourseChildListDAOTarget"
 * @spring.txbn id="eduCourseChildListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCourseChildListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduCourseChildListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseChildCommonDTO
     * @return List
     */
    public List findList(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
       
        query.append("SELECT                ");
        query.append("       ''                                                 isDelCheck                  ");
        query.append("       ,''                                                seqNo                       ");
        query.append("       ,x.educrslst_id                                    eduCrsLstId                 ");
        query.append("       ,x.educrsmap_id                                    eduCrsMapId                 ");
        query.append("       ,x.p_educrslst_id                                  cEduCrsLstId                ");
        query.append("       ,(SELECT a.description                                                         ");
        query.append("       FROM TAEDUCRSLST a                                                             ");
        query.append("       WHERE a.comp_no=x.comp_no                                                      ");
        query.append("       AND  a.educrslst_id =x.p_educrslst_id)             description                 ");
        query.append("       ,SFACODE_TO_DESC((SELECT a.educrslst_kind                                      ");
        query.append("                                        FROM TAEDUCRSLST a                            ");
        query.append("                                        WHERE a.comp_no=x.comp_no                     ");
        query.append("                                        AND a.educrslst_id=x.p_educrslst_id),'EDUCRSLST_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    trTypeDesc     ");
        query.append("       ,SFACODE_TO_DESC((SELECT a.educrslst_type                                      ");
        query.append("                                        FROM TAEDUCRSLST a                            ");
        query.append("                                        WHERE a.comp_no=x.comp_no                     ");
        query.append("                                        AND a.educrslst_id=x.p_educrslst_id),'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    eduCrsTypeDesc ");
        query.append("      ,(SELECT a.edu_inst                                                             ");
        query.append("       FROM TAEDUCRSLST a                                                             ");
        query.append("       WHERE a.comp_no=x.comp_no                                                      ");
        query.append("       AND  a.educrslst_id =x.p_educrslst_id)             trainAgency                ");
        query.append("       ,(SELECT a.educrslst_type                                                      ");
        query.append("       FROM TAEDUCRSLST a                                                             ");
        query.append("       WHERE a.comp_no=x.comp_no                                                      ");
        query.append("       AND  a.educrslst_id =x.p_educrslst_id)             eduCrsType                  ");
        query.append("       ,(SELECT a.educrslst_kind                                                      ");
        query.append("       FROM TAEDUCRSLST a                                                             ");
        query.append("       WHERE a.comp_no=x.comp_no                                                      ");
        query.append("       AND  a.educrslst_id =x.p_educrslst_id)             trType                      ");
        query.append("FROM TAEDUCRSMAP x                                                                    ");
        query.append("WHERE 1=1                                                                             ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId()); 
        query.getAndQuery("x.educrsmap_id", eduCourseCommonDTO.getEduCrsMapId());
        
      
        query.getOrderByQuery("x.educrsmap_id DESC", eduCourseCommonDTO.getOrderBy(), eduCourseCommonDTO.getDirection());
        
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
    	
    	query.append("DELETE FROM TAEDUCRSMAP		  	           ");
    	query.append("WHERE  comp_no             =  '"+compNo+"'   ");
    	query.append("  AND  educrsmap_id        =   '"+id+"'      ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }

    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseChildCommonDTO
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
        query.append("FROM   TAEDUCRSMAP x                                  ");
        query.append("WHERE  1 = 1                                          ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId());

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

   
}