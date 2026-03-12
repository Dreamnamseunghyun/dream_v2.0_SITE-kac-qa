package enhance.dymos.magkpi.mastock.dao.sqlImpl;

import java.io.IOException;
import java.util.List;

import common.bean.MwareConfig;
import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.CommonUtil;
import common.util.QuerySqlBuffer;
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
public class MaGlStockListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaGlStockListDAO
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
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("SELECT ''                                     seqNo,      ");
        query.append("       ''                                     isDelCheck, ");
        query.append("       x.comp_no                              compNo,     ");
        query.append("       x.comp_name                            compName,   "); 
        query.append("       x.wcode                                wcode,      "); 
        query.append("       x.wname                                wname,      "); 
        query.append("       x.part_no                              partNo,     "); 
        query.append("       x.description+', '+x.pt_size         partDesc,   "); 
        query.append("       x.astock_qty                           astockQty,  "); 
        query.append("       x.bstock_qty                           bstockQty   "); 
        query.append("FROM   TXGLSTOCK x                                        ");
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getLikeQuery("x.description+x.pt_size", maGlStockCommonDTO.getFilterPartNameSize());
        query.getCodeLikeQuery("x.comp_no", "dbo.SFACODE_TO_DESC(x.comp_no,'COMP_NO','SYS','','"+user.getLangId()+"')", maGlStockCommonDTO.getFilterCompId(), maGlStockCommonDTO.getFilterCompDesc());
        
        return query.toString();
    }

}