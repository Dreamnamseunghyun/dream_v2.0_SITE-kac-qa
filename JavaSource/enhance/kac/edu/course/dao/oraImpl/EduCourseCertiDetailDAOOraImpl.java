package enhance.kac.edu.course.dao.oraImpl;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.EduCourseCertiDetailDAO;
import enhance.kac.edu.course.dto.EduCourseCertiCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCertiDetailDTO;

/**
 * 교육훈련과정 자격증 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduCourseCertiDetailDAOOraImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduCourseCertiDetailDAOTarget"
 * @spring.txbn id="eduCourseCertiDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCourseCertiDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduCourseCertiDetailDAO
{
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param eduCourseCertiCommonDTO
     * @return
     */
    public EduCourseCertiDetailDTO findDetail(EduCourseCertiCommonDTO eduCourseCertiCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                                                                ");
        query.append("       x.comp_no                          compNo                      ");
        query.append("       ,x.educrslst_id                    eduCrsLstId                 ");
        query.append("       ,x.educrscert_id                   eduCrsCertId                ");
        query.append("       ,x.description                     description                 ");
        query.append("       ,x.remark                          remark                      ");
        query.append("FROM TAEDUCRSCERT x                                                   ");
        query.append("WHERE 1=1                                                             ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.educrscert_id", eduCourseCertiCommonDTO.getEduCrsCertId());
   
        EduCourseCertiDetailDTO eduCourseCertiDetailDTO = 
        		(EduCourseCertiDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduCourseCertiDetailDTO()));
        
        return eduCourseCertiDetailDTO;
    }
    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCertiDetailDTO
     * @return
     */
    public int insertDetail(EduCourseCertiDetailDTO eduCourseCertiDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        query.append("INSERT INTO TAEDUCRSCERT(                               ");
        query.append("        comp_no               ,educrscert_id           ");
        query.append("        ,educrslst_id         ,description             ");
        query.append("        ,remark                                        ");
        query.append(")VALUES(                                               ");
        query.append("         ?                    ,?                       ");
        query.append("        ,?                    ,?                       ");
        query.append("        ,?                                             ");
        query.append(") ");
            
        objects = new Object[] {
                 compNo
                 ,eduCourseCertiDetailDTO.getEduCrsCertId()
                 ,eduCourseCertiDetailDTO.getEduCrsLstId()
                 ,eduCourseCertiDetailDTO.getDescription()
                 ,eduCourseCertiDetailDTO.getRemark()
                
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCertiDetailDTO
     * @param loginUser
     * @return
     */
    public int updateDetail(EduCourseCertiDetailDTO eduCourseCertiDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        query.append("UPDATE TAEDUCRSCERT SET                 ");
        query.append("        description    =  ?             ");
        query.append("       ,remark         =  ?             ");
        query.append("WHERE 1=1                               ");
        query.append("AND   comp_no          =  ?             ");
        query.append("AND   educrscert_id    =  ?             ");

        Object[] objects = new Object[] {
                   eduCourseCertiDetailDTO.getDescription()
                   ,eduCourseCertiDetailDTO.getRemark()
                   ,compNo
                   ,eduCourseCertiDetailDTO.getEduCrsCertId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
        
    }

    
}