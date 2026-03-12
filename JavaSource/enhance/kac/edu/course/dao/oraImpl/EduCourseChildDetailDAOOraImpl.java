package enhance.kac.edu.course.dao.oraImpl;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.EduCourseChildDetailDAO;
import enhance.kac.edu.course.dto.EduCourseChildCommonDTO;
import enhance.kac.edu.course.dto.EduCourseChildDetailDTO;

/**
 * 교육훈련과정 입교가능 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduCourseChildDetailDAOOraImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduCourseChildDetailDAOTarget"
 * @spring.txbn id="eduCourseChildDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCourseChildDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduCourseChildDetailDAO
{
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param eduCourseChildCommonDTO
     * @return
     */
    public EduCourseChildDetailDTO findDetail(EduCourseChildCommonDTO eduCourseChildCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                                                                                ");
        query.append("       x.comp_no                                          compNo                      ");
        query.append("       ,x.educrsmap_id                                    eduCrsMapId                 ");
        query.append("       ,x.educrslst_id                                    eduCrsLstId                 ");
        query.append("       ,x.p_educrslst_id                                  cEduCrsLstId                ");
        query.append("       ,(SELECT a.description                                                         ");
        query.append("       FROM TAEDUCRSLST a                                                             ");
        query.append("       WHERE a.comp_no=x.comp_no                                                      ");
        query.append("       AND  a.educrslst_id =x.p_educrslst_id)             description                 ");
        query.append("       ,SFACODE_TO_DESC((SELECT a.educrslst_kind                                      ");
        query.append("                                        FROM TAEDUCRSLST a                            ");
        query.append("                                        WHERE a.comp_no=x.comp_no                     ");
        query.append("                                        AND a.educrslst_id=x.p_educrslst_id),'EDUCRSLST_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    trTypeDesc         ");
        query.append("       ,SFACODE_TO_DESC((SELECT a.educrslst_type                                      ");
        query.append("                                        FROM TAEDUCRSLST a                            ");
        query.append("                                        WHERE a.comp_no=x.comp_no                     ");
        query.append("                                        AND a.educrslst_id=x.p_educrslst_id),'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    eduCrsTypeDesc  ");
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
        query.append("       ,x.remark                                          remark                      ");
        query.append("FROM TAEDUCRSMAP x                                                                    ");
        query.append("WHERE 1=1                                                                             ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.educrsmap_id", eduCourseChildCommonDTO.getEduCrsMapId());
        
   
        EduCourseChildDetailDTO eduCourseChildDetailDTO = 
        		(EduCourseChildDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduCourseChildDetailDTO()));
        
        return eduCourseChildDetailDTO;
    }
    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseChildDetailDTO
     * @return
     */
    public int insertDetail(EduCourseChildDetailDTO eduCourseChildDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        query.append("INSERT INTO TAEDUCRSMAP(                               ");
        query.append("        comp_no               ,educrsmap_id            ");
        query.append("        ,educrslst_id         ,p_educrslst_id          ");
        query.append("        ,remark                                        ");
        query.append(")VALUES(                                               ");
        query.append("         ?                    ,?                       ");
        query.append("        ,?                    ,?                       ");
        query.append("        ,?                                             ");
        query.append(") ");
            
        objects = new Object[] {
                 compNo
                 ,eduCourseChildDetailDTO.getEduCrsMapId()
                 ,eduCourseChildDetailDTO.getEduCrsLstId()
                 ,eduCourseChildDetailDTO.getcEduCrsLstId()
                 ,eduCourseChildDetailDTO.getRemark()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    

    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseChildDetailDTO
     * @param loginUser
     * @return
     */
    public int updateDetail(EduCourseChildDetailDTO eduCourseChildDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
 
        query.append("UPDATE TAEDUCRSMAP SET                        ");
        query.append("        p_educrslst_id      =       ?         ");
        query.append("       ,remark              =       ?         ");
        query.append("WHERE  comp_no              =       ?         ");
        query.append("AND    educrsmap_id         =       ?         ");


        Object[] objects = new Object[] {
               eduCourseChildDetailDTO.getcEduCrsLstId()
              ,eduCourseChildDetailDTO.getRemark()
              ,compNo
              ,eduCourseChildDetailDTO.getEduCrsMapId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
        
    }

    
}