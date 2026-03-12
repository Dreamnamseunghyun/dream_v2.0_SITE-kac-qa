package dream.part.pur.buy.dao.oraImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.pur.buy.dao.MaPtBuyReqListDAO;
import dream.part.pur.buy.dto.MaPtBuyReqHdrCommonDTO;
import dream.part.pur.buy.dto.MaPtBuyReqListDTO;

/**
 * 구매신청 item 목록 dao
 * @author  kim21017
 * @version $Id: MaPtBuyReqListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPtBuyReqListDAOTarget"
 * @spring.txbn id="maPtBuyReqListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtBuyReqListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtBuyReqListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaPtBuyReqListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBuyReqHdrCommonDTO
     * @param maPtBuyReqListDTO
     * @return List
     */
    public List findItemList(MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO, MaPtBuyReqListDTO maPtBuyReqListDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPtBuyReqHdrCommonDTO.getCompNo();
        query.append("SELECT												");
        query.append("       '' seqNo,										");
        query.append("       '' isDelCheck,									");
        query.append("       x.ptprlist_id			AS ptPrListId,			");
        query.append("       (SELECT part_no 								");
        query.append("          FROM TAPARTS a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.part_id = x.part_id) 	partNo,		");
        query.append("       (SELECT model	 								");
        query.append("          FROM TAPARTS a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.part_id = x.part_id) 	model,		");
        query.append("       (SELECT seller 								");
        query.append("          FROM TAPARTS a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.part_id = x.part_id) 	seller,		");
        query.append("       x.description			AS partDesc,			");
        query.append("       (SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = x.comp_no                         ");
        query.append("         AND   pt.part_id = (SELECT a.p_part_id FROM TAPARTS a WHERE a.part_id = x.part_id)      ");
        query.append("       )              AS parentPart,                           ");
        query.append("       x.pt_size				AS ptSize,				");
        query.append("       x.rec_qty				AS recQty,				");
        query.append("       x.remark				AS remark,				");
        query.append("       x.ptpritem_id			AS ptPrItemId			");
        query.append("FROM TAPTPRITEM x										");
        query.append("WHERE x.comp_no = '"+compNo+"'						");
        query.append(this.getWhere(maPtBuyReqHdrCommonDTO,maPtBuyReqListDTO));
        query.append("ORDER BY x.description								");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaPtBuyReqListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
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
    
    private String getWhere(MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO, MaPtBuyReqListDTO maPtBuyReqListDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.ptprlist_id", maPtBuyReqHdrCommonDTO.getPtPrListId());
    	if (!"".equals(maPtBuyReqListDTO.getPtPrItemId()))
        {
            query.getAndQuery("x.ptpritem_id", maPtBuyReqListDTO.getPtPrItemId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}