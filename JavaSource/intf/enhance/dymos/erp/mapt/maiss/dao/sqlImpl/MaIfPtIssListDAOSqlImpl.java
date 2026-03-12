package intf.enhance.dymos.erp.mapt.maiss.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.erp.mapt.maiss.dao.MaIfPtIssListDAO;
import intf.enhance.dymos.erp.mapt.maiss.dto.MaIfPtIssCommonDTO;

/**
 * 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maIfPtIssListDAOTarget"
 * @spring.txbn id="maIfPtIssListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaIfPtIssListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaIfPtIssListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtIssCommonDTO
     * @return List
     */
    public List findEmpList(MaIfPtIssCommonDTO maIfPtIssCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("SELECT                                            ");
        query.append("        '' seqNo,                                 ");
        query.append("        (SELECT b.part_no                         ");
        query.append("         FROM   TAPARTS b                         ");
        query.append("         WHERE  b.part_id = x.part_id) partNo,    ");
        query.append("        (SELECT b.description                     ");
        query.append("         FROM   TAPARTS b                         ");
        query.append("         WHERE  b.part_id = x.part_id) partDesc,  ");
        query.append("        (SELECT a.wo_no                           ");
        query.append("         FROM   TAWORKORDER a                     ");
        query.append("         WHERE  a.wkor_id = x.wkor_id) woNo,      ");
        query.append("        (SELECT a.description                     ");
        query.append("         FROM   TAWORKORDER a                     ");
        query.append("         WHERE  a.wkor_id = x.wkor_id) woDesc,    ");
        query.getDate("y.budat", "budat1,");
        query.append("        y.*,                                      ");
        query.append("        z.*                                       ");
        query.append("FROM TAPTISSLIST x, TXERPISSSND y, TXERPISSSNDLOG z       ");
        query.append("WHERE x.ptisslist_id = y.ptisslist_id             ");
        query.append("     AND y.erpisssnd_id = z.erpisssnd_id          ");
        query.append(this.getWhere(maIfPtIssCommonDTO));
        query.append("ORDER by 6 desc                                   ");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtIssCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaIfPtIssCommonDTO maIfPtIssCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndDateQuery("y.budat", maIfPtIssCommonDTO.getBudatFrom(), maIfPtIssCommonDTO.getBudatTo());
        
        return query.toString();
    }

}