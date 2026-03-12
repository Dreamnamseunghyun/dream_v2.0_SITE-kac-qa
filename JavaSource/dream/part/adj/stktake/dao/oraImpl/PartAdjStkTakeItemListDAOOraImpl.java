package dream.part.adj.stktake.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.adj.stktake.dao.PartAdjStkTakeItemListDAO;
import dream.part.adj.stktake.dto.PartAdjStkTakeCommonDTO;
import dream.part.adj.stktake.dto.PartAdjStkTakeListDTO;

/**
 * 구매신청 item 목록 dao
 * @author  kim21017
 * @version $Id: PartAdjStkTakeListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="partAdjStkTakeItemListDAOTarget"
 * @spring.txbn id="partAdjStkTakeItemListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class PartAdjStkTakeItemListDAOOraImpl extends BaseJdbcDaoSupportOra implements PartAdjStkTakeItemListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: PartAdjStkTakeListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param partAdjStkTakeCommonDTO
     * @param partAdjStkTakeListDTO
     * @return List
     */
    public List findItemList(PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO, PartAdjStkTakeListDTO partAdjStkTakeListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = partAdjStkTakeCommonDTO.getCompNo();
        query.append("SELECT												");
        query.append("       '' seqNo,										");
        query.append("       '' isDelCheck,									");
        query.append("       y.part_no partNo, 								");
        query.append("       y.description partDesc, 								");
        query.append("       y.pt_size partSize, 								");
        query.append("       SFACODE_TO_DESC(x.part_grade,'PART_GRADE','SYS','','"+user.getLangId()+"') ptGrade, 								");
        query.append("       x.stock_qty stockQty, 								");
        query.append("       x.real_qty realQty, 								");
        query.append("       x.gap_qty gapQty, 								");
        query.append("       x.remark remark, 								");
        query.append("       x.part_id partId, 								");
        query.append("       x.ptstktakeitem_id ptStkTakeItemId 							");
        query.append("FROM TAPTSTKTAKEITEM x, TAPARTS y										");
        query.append("WHERE x.part_id=y.part_id									");
        query.append("  AND x.comp_no =y.comp_no								");
        query.append("  AND x.comp_no = '"+compNo+"'						");
        query.append(this.getWhere(partAdjStkTakeCommonDTO,partAdjStkTakeListDTO));
        query.append("ORDER BY x.ptstktakelist_id								");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: PartAdjStkTakeListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteItemList(String deleteRow, String deleteRowsExt)
    {
    	QueryBuffer query = new QueryBuffer();

    	String ptprlist_id=deleteRow;
    	String ptpritem_id=deleteRowsExt;
    	
    	query.append("DELETE FROM TAPTPRITEM						");
    	query.append("WHERE ptpritem_id 	= '"+ptpritem_id+"'		");
    	query.append("  AND ptprlist_id 	= '"+ptprlist_id+"'		");
    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO, PartAdjStkTakeListDTO partAdjStkTakeListDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.ptstktakelist_id", partAdjStkTakeCommonDTO.getPtStkTakeListId());
    	if (!"".equals(partAdjStkTakeListDTO.getPtStkTakeItemId()))
        {
            query.getAndQuery("x.ptstktakeitem_id", partAdjStkTakeListDTO.getPtStkTakeItemId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}
