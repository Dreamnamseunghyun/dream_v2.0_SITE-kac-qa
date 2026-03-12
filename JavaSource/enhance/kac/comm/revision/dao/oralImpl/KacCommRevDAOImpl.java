package enhance.kac.comm.revision.dao.oralImpl;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.comm.revision.dto.CommRevCommonDTO;
import enhance.kac.comm.revision.dao.KacCommRevDAO;


/**
 * 제정 및 개정 Freq DAO - 상세 dao
 * 
 * @author hyosung
 * @version $Id: KacCommRevDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="kacCommRevDAOTarget"
 * @spring.txbn id="kacCommRevDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacCommRevDAOImpl extends BaseJdbcDaoSupportOra implements KacCommRevDAO
{
    /*
     * 무선설비
     */   
    /**
     * insertFreq 
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param commRevCommonDTO
     * @return
     */
    public int insertFreq(CommRevCommonDTO commRevCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TAEQFREQ                              ");
        query.append("  (comp_no,       equip_id                        ");
        query.append("  )   VALUES                                      ");
        query.append("  (?,             ?                               ");
        query.append("  )                                               ");
        
        Object[] objects = new Object[] {
                commRevCommonDTO.getCompNo()
                ,commRevCommonDTO.getObjectId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * insertCopyEqFreq
     * @author hyosung
     * @version $Id: KacCommRevDAOImpl.java,v 1.0 20155/12/02 08:25:47 hyosung Exp $
     * @since   1.0
     * 
     * @param newId
     * @param oldId
     * @param user
     * @return
     */
    public int insertCopyEqFreq(String newId, String oldId, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO TAEQFREQ                                                      ");
        query.append("  (comp_no      ,equip_id   ,permit_no  ,permit_date  ,freq_form          ");
        query.append("   ,antena_form ,frequence  ,output     ,freq_type    ,call_sign          ");
        query.append("   ,year_no  ,latitude      ,longigude  ,distance_th  ,distance_cl        ");
        query.append("  ) SELECT                                                                ");
        query.append("   comp_no      , ?         , permit_no ,permit_date  ,freq_form          ");
        query.append("   ,antena_form ,frequence  ,output     ,freq_type    ,call_sign          ");
        query.append("   ,year_no     ,latitude   ,longigude  ,distance_th  ,distance_cl        ");
        query.append("  FROM TAEQFREQ                                                           ");
        query.append("  WHERE 1=1                                                               ");
        query.append("  AND comp_no = ?                                                         ");
        query.append("  AND equip_id= ?                                                         ");
        
        Object[] objects = new Object[] {
                newId,
                user.getCompNo(),
                oldId
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
   
    
    /*
     * 장애물
    */
    /**
     * insertBlock 
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param commRevCommonDTO
     * @return
     */
    public int insertBlock(CommRevCommonDTO commRevCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TAEQBLOCK                             ");
        query.append("  (comp_no,       equip_id                        ");
        query.append("  )   VALUES                                      ");
        query.append("  (?,             ?                               ");
        query.append("  )                                               ");
        
        Object[] objects = new Object[] {
                commRevCommonDTO.getCompNo()
                ,commRevCommonDTO.getObjectId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * insertCopyEqBlock
     * @author hyosung
     * @version $Id: KacCommRevDAOImpl.java,v 1.0 20155/12/02 08:25:47 hyosung Exp $
     * @since   1.0
     * 
     * @param newId
     * @param oldId
     * @param user
     * @return
     */
    public int insertCopyEqBlock(String newId, String oldId, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO TAEQBLOCK                                                  ");
        query.append("  (comp_no           ,equip_id        ,eqloc_desc                      ");
        query.append("   ,block_height     ,block_spec      ,flag_light                      ");
        query.append("  ) SELECT                                                             ");
        query.append("    comp_no          , ?              ,eqloc_desc                      ");
        query.append("   ,block_height     ,block_spec      ,flag_light                      ");
        query.append("  FROM TAEQBLOCK                                                       ");
        query.append("  WHERE 1=1                                                            ");
        query.append("  AND comp_no = ?                                                      ");
        query.append("  AND equip_id= ?                                                      ");
        
        Object[] objects = new Object[] {
                newId,
                user.getCompNo(),
                oldId
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
}