package enhance.kac.edu.course.dao.oraImpl;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.EduCourseEqDetailDAO;
import enhance.kac.edu.course.dto.EduCourseEqCommonDTO;
import enhance.kac.edu.course.dto.EduCourseEqDetailDTO;

/**
 * 교육훈련 설비 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduCourseEqDetailDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduCourseEqDetailDAOTarget"
 * @spring.txbn id="eduCourseEqDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCourseEqDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduCourseEqDetailDAO
{
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param eduCourseEqCommonDTO
     * @return
     */
    public EduCourseEqDetailDTO findDetail(EduCourseEqCommonDTO eduCourseEqCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                                                                            ");
        query.append("       x.educrslst_id                                     eduCrsLstId             ");
        query.append("       ,x.educrseq_id                                     eduCrsEqId              ");
        query.append("       ,''                                                eduCrsCertId            ");
        query.append("       ,x.eqctg_id                                        eqCtgId                 ");
        query.append("       ,(SELECT a.description                                                     ");
        query.append("         FROM TAEQCTG a                                                           ");
        query.append("         WHERE x.comp_no=a.comp_no                                                ");
        query.append("         AND     a.eqctg_id =x.eqctg_id)                  eqCtgDesc               ");
        query.append("       ,''                                                eduCrsCertDesc          ");
        query.append("       ,x.remark                                          remark                  ");
        query.append("FROM TAEDUCRSEQ x                                                                 ");
        query.append("WHERE 1=1                                                                         ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.educrseq_id", eduCourseEqCommonDTO.getEduCrsEqId());
        
   
        EduCourseEqDetailDTO eduCourseEqDetailDTO = 
        		(EduCourseEqDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduCourseEqDetailDTO()));
        
        return eduCourseEqDetailDTO;
    }
    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseEqDetailDTO
     * @return
     */
    public int insertDetail(EduCourseEqDetailDTO eduCourseEqDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        query.append("INSERT INTO TAEDUCRSEQ(                               ");
        query.append("        comp_no               ,educrseq_id            ");
        query.append("        ,educrslst_id         ,eqctg_id               ");
        query.append("                ,remark                 ");
        query.append(")VALUES(  ");
        query.append("         ?                    ,?                       ");
        query.append("        ,?                    ,?                       ");
        query.append("                            ,?                       ");
        query.append(") ");
            
        objects = new Object[] {
                 compNo
                 ,eduCourseEqDetailDTO.getEduCrsEqId()
                 ,eduCourseEqDetailDTO.getEduCrsLstId()
                 ,eduCourseEqDetailDTO.getEqCtgId()
                 ,eduCourseEqDetailDTO.getRemark()
            
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    

    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseEqDetailDTO
     * @param loginUser
     * @return
     */
    public int updateDetail(EduCourseEqDetailDTO eduCourseEqDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        query.append("UPDATE TAEDUCRSEQ SET                     ");
        query.append("        eqctg_id           =       ?      ");
        query.append("       ,remark             =       ?      ");
        query.append("WHERE  comp_no             =       ?      ");
        query.append("AND    educrseq_id         =       ?      ");


        Object[] objects = new Object[] {
                    eduCourseEqDetailDTO.getEqCtgId()
                    ,eduCourseEqDetailDTO.getRemark()
                    ,compNo
                    ,eduCourseEqDetailDTO.getEduCrsEqId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
        
    }

    
}