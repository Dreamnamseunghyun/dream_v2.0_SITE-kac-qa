package enhance.kac.edu.course.dao.oraImpl;


import java.sql.Types;

import org.springframework.jdbc.core.support.SqlLobValue;
import org.springframework.jdbc.support.lob.DefaultLobHandler;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.EduCourseDetailDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.dto.EduCourseDetailDTO;

/**
 * 교육훈련과정 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduCourseDetailDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduCourseDetailDAOTarget"
 * @spring.txbn id="eduCourseDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCourseDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduCourseDetailDAO
{
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param eduCourseCommonDTO
     * @return
     */
    public EduCourseDetailDTO findDetail(EduCourseCommonDTO eduCourseCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        query.append("SELECT                                                                ");
        query.append("       x.comp_no                          compNo                      ");
        query.append("       ,x.educrslst_id                    eduCrsLstId                 ");
        query.append("       ,x.educrslst_no                    eduCrsLstNo                 ");
        query.append("       ,x.description                     description                 ");
        query.append("       ,SFACODE_TO_DESC(x.educrslst_kind,'EDUCRSLST_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    trTypeDesc    ");
        query.append("       ,SFACODE_TO_DESC(x.educrslst_type,'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    eduCrsTypeDesc");
        query.append("       ,x.educrslst_kind                  trType                      ");
        query.append("       ,x.edu_inst                        trainAgency                 ");
        query.append("       ,x.educrslst_type                  eduCrsLstType               ");
        query.append("       ,x.goal                            goal                        ");
        query.append("       ,x.edu_method                      eduMethod                   ");
        query.append("       ,x.is_use                          isUse                       ");
        query.append("       ,SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')  revisionStatusDesc");
        query.append("       ,x.revision_status                 revisionStatus              ");
        query.append("       ,x.revisionhist_id                 revisionhistId              ");
        query.append("       ,x.is_last_version                 isLastVersion               ");
        query.append("       ,x.remark                          remark                      ");
        query.append("       ,x.educert_id                      eduCertId                   ");
        query.append("       ,(SELECT                                                       ");
        query.append("               a.description                                          ");
        query.append("         FROM  TAEDUCERT a                                            ");
        query.append("         WHERE 1=1                                                    ");
        query.append("         AND   a.comp_no = x.comp_no                                  ");
        query.append("         AND   a.educert_id = x.educert_id                            ");
        query.append("       )                                  eduCertDesc                 ");
        query.append("       ,x.assign_time                     assignTime                  ");
        query.append("FROM TAEDUCRSLST x                                                    ");
        query.append("WHERE 1=1 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId());
   
        EduCourseDetailDTO eduCourseDetailDTO = 
        		(EduCourseDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduCourseDetailDTO()));
        
        return eduCourseDetailDTO;
    }
    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseDetailDTO
     * @return
     */
    public int insertDetail(EduCourseDetailDTO eduCourseDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        query.append("INSERT INTO TAEDUCRSLST(                                  ");
        query.append("        comp_no               ,educrslst_id               ");
        query.append("        ,educrslst_no         ,educrslst_type             ");
        query.append("        ,description          ,educrslst_kind             ");
        query.append("        ,edu_inst             ,goal                       ");
        query.append("        ,edu_method           ,is_use                     ");
        query.append("        ,is_last_version      ,revisionhist_id            ");
        query.append("        ,revision_status      ,remark                     ");
        query.append("        ,educert_id           ,assign_time                ");
        query.append(")VALUES(  ");
        query.append("         ?                    ,?                          ");
        query.append("        ,?                    ,?                          ");
        query.append("        ,?                    ,?                          ");
        query.append("        ,?                    ,?                          ");
        query.append("        ,?                    ,?                          ");
        query.append("        ,'Y'                  ,''                         ");
        query.append("        ,'C'                  ,?                          ");
        query.append("        ,?                    ,?                          ");
        query.append(") ");
       
        objects = new Object[] {
                    compNo 
                    ,eduCourseDetailDTO.getEduCrsLstId()
                    ,eduCourseDetailDTO.getEduCrsLstNo()
                    ,eduCourseDetailDTO.getEduCrsLstType()
                    ,eduCourseDetailDTO.getDescription()
                    ,eduCourseDetailDTO.getTrType()
                    ,eduCourseDetailDTO.getTrainAgency()
                    ,eduCourseDetailDTO.getGoal()
                    ,eduCourseDetailDTO.getEduMethod()
                    ,eduCourseDetailDTO.getIsUse()
//                    ,eduCourseDetailDTO.getIsLastVersion()
//                    ,eduCourseDetailDTO.getRevisionHistId()
//                    ,eduCourseDetailDTO.getRevisionStatus()
                    ,eduCourseDetailDTO.getRemark()
                    ,eduCourseDetailDTO.getEduCertId()
                    ,eduCourseDetailDTO.getAssignTime()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduCourseDetailDTO eduCourseDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        query.append("UPDATE TAEDUCRSLST SET                                                     ");
        query.append("        description            =?           ");
        query.append("        ,educrslst_kind        =?     ,edu_inst               =?           ");
        query.append("        ,goal                  =?     ,edu_method             =?           ");
        query.append("        ,is_use                =?     ,remark                 =?           "); 
        query.append("        ,assign_time           =?     ,educrslst_no           =?           ");
        query.append("        ,educert_id            =?                                          ");
        query.append("WHERE 1=1                                                                  ");
        query.append("AND comp_no                    =?                                          ");
        query.append("AND educrslst_id               =?                                          ");
        
        Object[] objects = new Object[] {
                eduCourseDetailDTO.getDescription()
                ,eduCourseDetailDTO.getTrType()
                ,eduCourseDetailDTO.getTrainAgency()
//                ,eduCourseDetailDTO.getGoal()
                ,new SqlLobValue(eduCourseDetailDTO.getGoal(), new DefaultLobHandler())
                ,eduCourseDetailDTO.getEduMethod()
                ,eduCourseDetailDTO.getIsUse()
                ,eduCourseDetailDTO.getRemark()
                ,eduCourseDetailDTO.getAssignTime()
                ,eduCourseDetailDTO.getEduCrsLstNo()
                ,eduCourseDetailDTO.getEduCertId()
                ,compNo
                ,eduCourseDetailDTO.getEduCrsLstId()
        };

        return getJdbcTemplate().update(query.toString(), objects, new int[] {
        		Types.VARCHAR,
        		Types.VARCHAR,
        		Types.VARCHAR,
        		Types.CLOB,
        		Types.VARCHAR,
        		Types.VARCHAR,
        		Types.VARCHAR,
        		Types.VARCHAR,
        		Types.VARCHAR,
        		Types.VARCHAR,
        		Types.VARCHAR,
        		Types.VARCHAR});
        
    }

    
}