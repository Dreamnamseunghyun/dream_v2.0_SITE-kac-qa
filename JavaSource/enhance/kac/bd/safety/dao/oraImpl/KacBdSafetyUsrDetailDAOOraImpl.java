package enhance.kac.bd.safety.dao.oraImpl;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.bd.safety.dao.KacBdSafetyUsrDetailDAO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrDetailDTO;

/**
 * 안전컨설팅 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: KacBdSafetyUsrDetailDAOOraImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="kacBdSafetyUsrDetailDAOTarget"
 * @spring.txbn id="kacBdSafetyUsrDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacBdSafetyUsrDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements KacBdSafetyUsrDetailDAO
{
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param kacBdSafetyCommonDTO
     * @return
     */
    public KacBdSafetyUsrDetailDTO findDetail(KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
            
        
        query.append("SELECT                                                                   ");
        query.append("       x.safeconsltusr_id                              safeConsltUsrId   ");
        query.append("       ,x.attemp_id                                    attempId          ");
        query.append("       ,(SELECT a.emp_name                                               ");
        query.append("            FROM TAEMP a                                                 ");
        query.append("         WHERE x.comp_no=a.comp_no                                       ");
        query.append("        AND x.attemp_id=a.emp_id)                     attempDesc         ");
        query.append("        ,x.remark                                     remark             ");
        query.append("        ,(SELECT b.description                                           ");
        query.append("        FROM TADEPT b                                                    ");
        query.append("        WHERE b.comp_no=x.comp_no                                        ");
        query.append("        AND b.dept_id=(SELECT a.dept_id                                  ");
        query.append("                         FROM TAEMP a                                    ");
        query.append("                         WHERE x.comp_no=a.comp_no                       ");
        query.append("                         AND x.attemp_id=a.emp_id) )   deptName          ");
        query.append("FROM TASAFECONSLTUSR x                                                   ");
        query.append("WHERE 1=1 ");
        query.getAndQuery("x.comp_no", kacBdSafetyUsrCommonDTO.getCompNo());
        query.getAndQuery("x.safeconsltusr_id", kacBdSafetyUsrCommonDTO.getSafeConsltUsrId());
        
        
        KacBdSafetyUsrDetailDTO KacBdSafetyUsrDetailDTO = 
        		(KacBdSafetyUsrDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new KacBdSafetyUsrDetailDTO()));
        
        return KacBdSafetyUsrDetailDTO;
    }
    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyDetailDTO
     * @return
     */
    public int insertDetail(KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        query.append("INSERT INTO TASAFECONSLTUSR(        ");
        query.append("        comp_no                     ");
        query.append("        ,safeconsltusr_id           ");
        query.append("        ,safeconslt_id              ");
        query.append("        ,attemp_id                  ");
        query.append("        ,remark                     ");
        query.append(")VALUES(                            ");
        query.append("        ?                           ");
        query.append("        ,?                          ");
        query.append("        ,?                          ");
        query.append("        ,?                          ");
        query.append("        ,?                          ");
        query.append(") ");                                               

        objects = new Object[] {
                compNo          
                ,kacBdSafetyUsrDetailDTO.getSafeConsltUsrId()
                ,kacBdSafetyUsrDetailDTO.getSafeConsltId()
                ,kacBdSafetyUsrDetailDTO.getAttempId()
                ,kacBdSafetyUsrDetailDTO.getRemark()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    

    
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyUsrDetailDTO
     * @param loginUser
     * @return
     */
    public int updateDetail(KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
      
        
        query.append("UPDATE TASAFECONSLTUSR SET              ");
        query.append("        attemp_id          =       ?    ");
        query.append("        ,remark            =       ?    ");
        query.append("WHERE 1=1                               ");
        query.append("AND comp_no                =       ?    ");
        query.append("AND safeconsltusr_Id       =       ?    ");
                                                        
       
        
        Object[] objects = new Object[] {
                kacBdSafetyUsrDetailDTO.getAttempId()
                ,kacBdSafetyUsrDetailDTO.getRemark()
                ,compNo
                ,kacBdSafetyUsrDetailDTO.getSafeConsltUsrId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
        
    }
  
}