package enhance.kac.edu.course.dao.oraImpl;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.EduCourseContDetailDAO;
import enhance.kac.edu.course.dto.EduCourseContCommonDTO;
import enhance.kac.edu.course.dto.EduCourseContDetailDTO;

/**
 * 교육훈련과정 교과목 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduCourseContDetailDAOOraImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduCourseContDetailDAOTarget"
 * @spring.txbn id="eduCourseContDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCourseContDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduCourseContDetailDAO
{
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param eduCourseContCommonDTO
     * @return
     */
    
    public EduCourseContDetailDTO findDetail(EduCourseContCommonDTO eduCourseContCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                   ");
        query.append("        x.educrscont_id                   eduCrsContId   ");
        query.append("       ,x.educrslst_id                    eduCrsLstId    ");
        query.append("       ,x.step_num                        stepNum        ");
        query.append("       ,x.description                     description    ");
        query.append("       ,x.assiagn_time                    assignTime     ");
        query.append("       ,x.remark                          remark         ");
        query.append("FROM TAEDUCRSCONT x                                      ");
        query.append("WHERE 1=1                                                ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.educrscont_id", eduCourseContCommonDTO.getEduCrsContId());
        
   
        EduCourseContDetailDTO eduCourseContDetailDTO = 
        		(EduCourseContDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduCourseContDetailDTO()));
        
        return eduCourseContDetailDTO;
    }
    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseContDetailDTO
     * @return
     */
    public int insertDetail(EduCourseContDetailDTO eduCourseContDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        query.append("INSERT INTO TAEDUCRSCONT(                              ");
        query.append("        comp_no               ,educrscont_id           ");
        query.append("        ,educrslst_id         ,step_num                ");
        query.append("        ,description          ,assiagn_time            ");
        query.append("        ,remark                                        ");
        query.append(")VALUES(                                               ");
        query.append("         ?                    ,?                       ");
        query.append("        ,?                    ,?                       ");
        query.append("        ,?                    ,?                       ");
        query.append("        ,?                                             ");
        query.append(") ");
            
        objects = new Object[] {
                 compNo
                 ,eduCourseContDetailDTO.getEduCrsContId()
                 ,eduCourseContDetailDTO.getEduCrsLstId()
                 ,eduCourseContDetailDTO.getStepNum()
                 ,eduCourseContDetailDTO.getDescription()
                 ,eduCourseContDetailDTO.getAssignTime()
                 ,eduCourseContDetailDTO.getRemark()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    

    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseContDetailDTO
     * @param loginUser
     * @return
     */
    public int updateDetail(EduCourseContDetailDTO eduCourseContDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
 
        query.append("UPDATE TAEDUCRSCONT SET                       ");
        query.append("        step_num            =       ?         ");
        query.append("       ,description         =       ?         ");
        query.append("       ,assiagn_time        =       ?         ");
        query.append("       ,remark              =       ?         ");
        query.append("WHERE  comp_no              =       ?         ");
        query.append("AND    educrscont_id        =       ?         ");


        Object[] objects = new Object[] {
              eduCourseContDetailDTO.getStepNum()
              ,eduCourseContDetailDTO.getDescription()
              ,eduCourseContDetailDTO.getAssignTime()
              ,eduCourseContDetailDTO.getRemark()
              ,compNo
              ,eduCourseContDetailDTO.getEduCrsContId()
              
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
        
    }

    
}