package enhance.kac.bd.safety.dao.oraImpl;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.bd.safety.dao.KacBdSafetyDetailDAO;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyDetailDTO;

/**
 * 안전컨설팅 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: KacBdSafetyDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="kacBdSafetyDetailDAOTarget"
 * @spring.txbn id="kacBdSafetyDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacBdSafetyDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements KacBdSafetyDetailDAO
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
    public KacBdSafetyDetailDTO findDetail(KacBdSafetyCommonDTO kacBdSafetyCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
            
        query.append("SELECT                                                                    ");
        query.append("       x.comp_no                                           compNo         ");
        query.append("       ,x.safeconslt_id                                    safeConsltId   ");
        query.append("       ,x.safeconslt_id                                    safeConsltNo   ");
        query.append("       ,x.description                                      description    ");
        query.append("       ,x.start_date                                       startDate      ");
        query.append("       ,x.start_time                                       startTime      ");
        query.append("       ,x.end_date                                         endDate        ");
        query.append("       ,x.end_time                                         endTime        ");
        query.append("       ,x.cause                                            cause          ");
        query.append("       ,x.result                                           result         ");
        query.append("       ,x.remark                                           remark         ");
        query.append("       ,x.cre_by                                           creBy          ");
        query.append("       ,(SELECT a.emp_name                                                ");
        query.append("        FROM TAEMP a                                                      ");
        query.append("        WHERE x.comp_no=a.comp_no                                         ");
        query.append("        AND x.cre_by=a.emp_id)                             creDesc        ");
        query.append("       ,x.dept_id                                          deptId         ");
        query.append("       , (SELECT a.description                                            ");
        query.append("        FROM TADEPT a                                                     ");
        query.append("        WHERE x.comp_no=a.comp_no                                         ");
        query.append("        AND x.dept_id=a.dept_id)                           deptName       ");
        query.append("FROM TASAFECONSLT x                                                       ");
        query.append("WHERE       1=1                                                           ");
        query.getAndQuery("x.comp_no", kacBdSafetyCommonDTO.getCompNo());
        query.getAndQuery("x.safeconslt_id", kacBdSafetyCommonDTO.getSafeConsltId());
        
        KacBdSafetyDetailDTO kacBdSafetyDetailDTO = 
        		(KacBdSafetyDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new KacBdSafetyDetailDTO()));
        
        return kacBdSafetyDetailDTO;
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
    public int insertDetail(KacBdSafetyDetailDTO kacBdSafetyDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        query.append("INSERT INTO TASAFECONSLT(                                           ");
        query.append("         comp_no          ,safeconslt_id           ,description     ");
        query.append("         ,start_date      ,start_time              ,end_date        ");
        query.append("         ,end_time        ,cause                   ,result          ");
        query.append("         ,remark          ,cre_by                  ,dept_id         ");
        query.append(")VALUES(                                                            ");
        query.append("         ?                ,?                       ,?               ");
        query.append("         ,?               ,?                       ,?               ");
        query.append("         ,?               ,?                       ,?               ");
        query.append("         ,?               ,?                       ,?               ");
        query.append(")                                                                   ");                                                              

        objects = new Object[] {
                compNo          
                ,kacBdSafetyDetailDTO.getSafeConsltId()         
                ,kacBdSafetyDetailDTO.getDescription()
                ,kacBdSafetyDetailDTO.getStartDate()
                ,kacBdSafetyDetailDTO.getStartTime()
                ,kacBdSafetyDetailDTO.getEndDate()
                ,kacBdSafetyDetailDTO.getEndTime()
                ,kacBdSafetyDetailDTO.getCause()
                ,kacBdSafetyDetailDTO.getResult()
                ,kacBdSafetyDetailDTO.getRemark()
                ,kacBdSafetyDetailDTO.getCreBy()
                ,kacBdSafetyDetailDTO.getDeptId()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    

    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyDetailDTO
     * @param loginUser
     * @return
     */
    public int updateDetail(KacBdSafetyDetailDTO kacBdSafetyDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        
        query.append("                                       ");
        query.append("UPDATE TASAFECONSLT SET                ");
        query.append("        description       =       ?    ");
        query.append("        ,start_date       =       ?    ");
        query.append("        ,start_time       =       ?    ");
        query.append("        ,end_date         =       ?    ");
        query.append("        ,end_time         =       ?    ");
        query.append("        ,cause            =       ?    ");
        query.append("        ,result           =       ?    ");
        query.append("        ,remark           =       ?    ");
        query.append("        ,cre_by           =       ?    ");
        query.append("        ,dept_id          =       ?    ");
        query.append("WHERE 1=1                              ");
        query.append("AND comp_no               =       ?    ");
        query.append("AND safeconslt_Id         =       ?    ");
                                                        
       
        
        Object[] objects = new Object[] {
                 kacBdSafetyDetailDTO.getDescription()
                ,kacBdSafetyDetailDTO.getStartDate()
                ,kacBdSafetyDetailDTO.getStartTime()
                ,kacBdSafetyDetailDTO.getEndDate()
                ,kacBdSafetyDetailDTO.getEndTime()
                ,kacBdSafetyDetailDTO.getCause()
                ,kacBdSafetyDetailDTO.getResult()
                ,kacBdSafetyDetailDTO.getRemark()
                ,kacBdSafetyDetailDTO.getCreBy()
                ,kacBdSafetyDetailDTO.getDeptId()
                ,compNo          
                ,kacBdSafetyDetailDTO.getSafeConsltId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
        
    }

    
}