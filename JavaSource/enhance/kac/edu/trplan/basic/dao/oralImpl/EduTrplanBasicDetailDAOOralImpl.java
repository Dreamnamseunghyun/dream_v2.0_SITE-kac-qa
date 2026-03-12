package enhance.kac.edu.trplan.basic.dao.oralImpl;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.trplan.basic.dao.EduTrplanBasicDetailDAO;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicCommonDTO;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicDetailDTO;

/**
 * 초기교육훈련 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduTrplanBasicDetailDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduTrplanBasicDetailDAOTarget"
 * @spring.txbn id="eduTrplanBasicDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanBasicDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduTrplanBasicDetailDAO
{
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param eduTrplanBasicCommonDTO
     * @return
     */
    public EduTrplanBasicDetailDTO findDetail(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        

        query.append("SELECT                                                                        ");
        query.append("         x.comp_no                                    compNo                  ");             
        query.append("        ,x.eduusrplan_id                              eduUsrPlanId            ");
        query.append("        ,x.educrslst_id                               eduCrsLstId             ");
        query.append("        ,x.description                                description             ");
        query.append("        ,x.emp_id                                     empId                   ");
        query.append("        ,(SELECT a.emp_name                                                   ");
        query.append("        FROM TAEMP a                                                          ");
        query.append("        WHERE a.comp_no=x.comp_no                                             ");
        query.append("        AND   a.emp_id=x.emp_id)                      empName                 ");
        query.append("        ,(SELECT a.dept_id                                                    ");
        query.append("        FROM TAEMP a                                                          ");
        query.append("        WHERE a.comp_no=x.comp_no                                             ");
        query.append("        AND a.emp_id=x.emp_id)                        deptId                  ");
        query.append("        ,(SELECT a.description                                                ");
        query.append("        FROM TADEPT a                                                         ");
        query.append("        WHERE a.comp_no=x.comp_no                                             ");
        query.append("        AND a.dept_id=(SELECT b.dept_id                                       ");
        query.append("                       FROM TAEMP b                                           ");
        query.append("                       WHERE b.comp_no=x.comp_no                              ");
        query.append("                       AND   b.emp_id=x.emp_id))     deptDesc                 ");
        query.append("       ,x.educrslst_type                             eduCrsLstType            ");
        query.append("       ,SFACODE_TO_DESC(x.educrslst_type,'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    eduCrsLstTypeDesc");
        query.append("       ,x.remark                                     remark                  ");
        query.append("FROM TAEDUUSRPLAN x                                                           ");
        query.append("WHERE 1=1 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.eduusrplan_id", eduTrplanBasicCommonDTO.getEduUsrPlanId());
        
        EduTrplanBasicDetailDTO eduTrplanBasicDetailDTO = 
        		(EduTrplanBasicDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduTrplanBasicDetailDTO()));
        
        return eduTrplanBasicDetailDTO;
    }
    
   
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanBasicDetailDTO
     * @param loginUser
     * @return
     */
    public int updateDetail(EduTrplanBasicDetailDTO eduTrplanBasicDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        query.append("UPDATE TAEDUUSRPLAN SET               ");
        query.append("     remark                =?         ");
        query.append("WHERE 1=1                             ");                       
        query.append("AND comp_no                =?         ");
        query.append("AND eduusrplan_id          =?         ");


        Object[] objects = new Object[] {
            eduTrplanBasicDetailDTO.getRemark()
           ,compNo
           ,eduTrplanBasicDetailDTO.getEduUsrPlanId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}