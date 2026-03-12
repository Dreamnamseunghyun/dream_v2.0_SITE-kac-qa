package enhance.dymos.magkpi.mastock.dao.oraImpl;

import java.io.IOException;
import java.util.List;

import common.bean.MwareConfig;
import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.dymos.magkpi.mastock.dao.MaGlStockListDAO;
import enhance.dymos.magkpi.mastock.dto.MaGlStockCommonDTO;

/**
 * 공장별 현재고 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maGlStockListDAOTarget"
 * @spring.txbn id="maGlStockListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaGlStockListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaGlStockListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maGlStockCommonDTO
     * @return List
     * @throws IOException 
     */
    public List findGlStockList(MaGlStockCommonDTO maGlStockCommonDTO, User user) throws IOException
    { 
        QueryBuffer query = new QueryBuffer(); 

        query.append("SELECT ''                                     SEQNO,      ");
        query.append("       ''                                     ISDELCHECK, ");
        query.append("       x.comp_no                              COMPNO,     ");
        query.append("       x.comp_name                            COMPNAME,   "); 
        query.append("       x.wcode                                WCODE,      "); 
        query.append("       x.wname                                WNAME,      "); 
        query.append("       x.part_no                              PARTNO,     "); 
        query.append("       x.description+', '+x.pt_size           PARTDESC,   "); 
        query.append("       x.astock_qty                           ASTOCKQTY,  "); 
        query.append("       x.bstock_qty                           BSTOCKQTY   "); 
        query.append("FROM   SEIS_IF_TXGLSTOCK x                                ");
        query.append("WHERE  1=1                                                "); 
        
        query.append(this.getWhere(maGlStockCommonDTO, user));
        query.append("ORDER by comp_no                                          ");
        
//        return getJdbcTemplate().queryForList(query.toString());
        return CommonUtil.jdbcConnForList(MwareConfig.getGlobalDriveName(), MwareConfig.getGlobalUrl(), 
                MwareConfig.getGlobalUserName(), MwareConfig.getGlobalPassword(), query.toString()); 
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maGlStockCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaGlStockCommonDTO maGlStockCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getLikeQuery("x.description+x.pt_size", maGlStockCommonDTO.getFilterPartNameSize());
//        query.getLikeQuery("x.comp_name", maGlStockCommonDTO.getFilterCompDesc());
        query.getCodeLikeQuery("comp_no", "comp_name", maGlStockCommonDTO.getFilterCompId(), maGlStockCommonDTO.getFilterCompDesc());
        
        return query.toString();
    }

}