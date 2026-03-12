package enhance.kac.edu.course.dao.oraImpl;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.kac.edu.course.dao.EduCourseManualDetailDAO;
import enhance.kac.edu.course.dto.EduCourseManualCommonDTO;
import enhance.kac.edu.course.dto.EduCourseManualDetailDTO;

/**
 * 교육훈련과정 교범 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduCourseManualDetailDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduCourseManualDetailDAOTarget"
 * @spring.txbn id="eduCourseManualDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCourseManualDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduCourseManualDetailDAO
{
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param eduCourseManualCommonDTO
     * @return
     */
    public EduCourseManualDetailDTO findDetail(EduCourseManualCommonDTO eduCourseManualCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                                                                            ");
        query.append("       x.educrslst_id                                     eduCrsLstId             ");
        query.append("       ,x.edumanual_id                                    eduManualId             ");
        query.append("       ,x.description                                     description             ");
        query.append("       ,x.edumanual_status                                eduManualStatus             ");
        query.append("       ,SFACODE_TO_DESC(x.edumanual_status,'WODAYLIST_STATUS','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    eduManualStatusDesc    ");
        query.append("       ,x.changes                                         changes                 ");
        query.append("       ,x.remark                                          remark                  ");
        query.append("       ,x.cre_by                                          creBy                   ");
        query.append("       ,(SELECT a.emp_name                                                        ");
        query.append("        FROM TAEMP a                                                              ");
        query.append("        WHERE a.emp_id=x.cre_by AND a.comp_no=x.comp_no)  creDesc                 ");
        query.append("       ,x.cre_date                                        creDate                 ");
        query.append("FROM TAEDUMANUAL x                                                                ");
        query.append("WHERE 1=1                                                                         ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.edumanual_id", eduCourseManualCommonDTO.getEduManualId());
   
        EduCourseManualDetailDTO eduCourseManualDetailDTO = 
        		(EduCourseManualDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduCourseManualDetailDTO()));
        
        return eduCourseManualDetailDTO;
    }
    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseManualDetailDTO
     * @return
     */
    public int insertDetail(EduCourseManualDetailDTO eduCourseManualDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        query.append("INSERT INTO TAEDUMANUAL(                               ");
        query.append("         comp_no                 ,edumanual_id         ");
        query.append("        ,educrslst_id            ,description          ");
        query.append("        ,edumanual_status        ,changes              ");
        query.append("        ,remark                  ,cre_by               ");
        query.append("        ,cre_date                                      ");
        query.append(")VALUES(                                               ");
        query.append("         ?                       ,?                    ");
        query.append("        ,?                       ,?                    ");
        query.append("        ,?                       ,?                    ");
        query.append("        ,?                       ,?                    ");
        query.append("        ,?                                             ");
        query.append(")                                                      ");

            
        objects = new Object[] {
                 compNo
                 ,eduCourseManualDetailDTO.getEduManualId()
                 ,eduCourseManualDetailDTO.getEduCrsLstId()
                 ,eduCourseManualDetailDTO.getDescription()
                 ,eduCourseManualDetailDTO.getEduManualStatus()
                 ,eduCourseManualDetailDTO.getChanges()
                 ,eduCourseManualDetailDTO.getRemark()
                 ,eduCourseManualDetailDTO.getCreBy()
                 ,eduCourseManualDetailDTO.getCreDate()
              
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    

    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseManualDetailDTO
     * @param loginUser
     * @return
     */
    public int updateDetail(EduCourseManualDetailDTO eduCourseManualDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        query.append("UPDATE TAEDUMANUAL SET                          ");
        query.append("        description                 =      ?    ");
        query.append("        ,edumanual_status           =      ?    ");
        query.append("        ,changes                    =      ?    ");
        query.append("        ,remark                     =      ?    ");
        query.append("        ,cre_by                     =      ?    ");
        query.append("        ,cre_date                   =      ?    ");
        query.append("WHERE   comp_no                     =      ?    ");
        query.append("AND     edumanual_id                =      ?    ");

        Object[] objects = new Object[] {
              eduCourseManualDetailDTO.getDescription()
              ,eduCourseManualDetailDTO.getEduManualStatus()
              ,eduCourseManualDetailDTO.getChanges()
              ,eduCourseManualDetailDTO.getRemark()
              ,eduCourseManualDetailDTO.getCreBy()
              ,eduCourseManualDetailDTO.getCreDate()
              ,compNo
              ,eduCourseManualDetailDTO.getEduManualId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
        
    }


    /**
     * appProcess
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param appReqDetailDTO
     * @return
     */
    public int appProcess(AppReqDetailDTO appReqDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAEDUMANUAL SET                    ");
        query.append("       edumanual_status   = ?             ");
        query.append("WHERE  edumanual_id       = ?             ");
        
        Object[] objects = new Object[] {
                appReqDetailDTO.getApprStatus(),
                appReqDetailDTO.getObjectId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
}