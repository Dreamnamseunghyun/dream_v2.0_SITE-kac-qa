package dream.part.pur.buy.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.part.pur.buy.dao.MaPtBuyReqDetailDAO;
import dream.part.pur.buy.dto.MaPtBuyReqDetailDTO;
import dream.part.pur.buy.dto.MaPtBuyReqHdrCommonDTO;
import dream.part.pur.buy.dto.MaPtBuyReqListDTO;

/**
 * 구매신청 item 상세 dao
 * @author  kim21017
 * @version $Id: MaPtBuyReqDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPtBuyReqDetailDAOTarget"
 * @spring.txbn id="maPtBuyReqDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtBuyReqDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtBuyReqDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaPtBuyReqDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBuyReqListDTO
     * @param maPtBuyReqHdrCommonDTO
     * @return
     */
    public MaPtBuyReqDetailDTO findDetail(MaPtBuyReqListDTO maPtBuyReqListDTO, MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPtBuyReqHdrCommonDTO.getCompNo();
        
        query.append("SELECT												");
        query.append("       x.ptprlist_id			AS ptPrListId,			");
        query.append("       x.description			AS partDesc,			");
        query.append("       x.pt_size				AS ptSize,				");
        query.append("       x.rec_qty				AS recQty,				");
        query.append("       x.remark				AS remark,				");
        query.append("       x.part_id				AS partId,				");
        query.append("       x.currency				AS curr,				");
        query.append("		 dbo.SFACODE_TO_DESC(x.currency,'CURRENCY','SYS','','"+maPtBuyReqHdrCommonDTO.getUserLang()+"') currDesc,");
        query.append("       ISNULL(x.unit_price,0)	AS unitPrice,			");
        query.append("       (SELECT part_no 								");
        query.append("          FROM TAPARTS a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.part_id = x.part_id) 	partNo,		");
        query.append("       x.ptpritem_id			AS ptPrItemId,			");
        query.append("       (SELECT part_no 								");
        query.append("          FROM TAPARTS a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.part_id = x.part_id)+', '+x.description+', '+x.pt_size 	partDescSize	");
        query.append("FROM TAPTPRITEM x										");
        query.append("WHERE x.comp_no = '"+compNo+"'						");
        query.getAndQuery("x.ptprlist_id", maPtBuyReqHdrCommonDTO.getPtPrListId());
        query.getAndQuery("x.ptpritem_id", maPtBuyReqListDTO.getPtPrItemId());
    
        MaPtBuyReqDetailDTO maPtBuyReqDetailDTO1 = 
        		(MaPtBuyReqDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaPtBuyReqDetailDTO()));
        
        return maPtBuyReqDetailDTO1;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaPtBuyReqDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBuyReqDetailDTO
     * @param maPtBuyReqHdrCommonDTO
     * @return
     */
    public int updateDetail(MaPtBuyReqDetailDTO maPtBuyReqDetailDTO, MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAPTPRITEM SET				");
    	query.append("	part_id					= ?	,	");
    	query.append("	description				= ?	,	");
    	query.append("	pt_size					= ?	,	");
    	query.append("	rec_qty					= ?	,	");
    	query.append("	unit_price				= ?	,	");
    	query.append("	currency				= ?	,	");
    	query.append("	remark					= ?		");
    	query.append("WHERE ptprlist_id 		= ?		");
    	query.append("  AND ptpritem_id			= ? 	");
    	query.append("  AND comp_no				= ? 	");
    	
    	Object[] objects = new Object[] {
    			maPtBuyReqDetailDTO.getPartId(),
    			maPtBuyReqDetailDTO.getPartDesc(),
    			maPtBuyReqDetailDTO.getPtSize(),
    			maPtBuyReqDetailDTO.getRecQty(),
    			maPtBuyReqDetailDTO.getUnitPrice(),
    			maPtBuyReqDetailDTO.getCurr(),
    			maPtBuyReqDetailDTO.getRemark(),
    			maPtBuyReqHdrCommonDTO.getPtPrListId(),
    			maPtBuyReqDetailDTO.getPtPrItemId(),
    			maPtBuyReqHdrCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaPtBuyReqDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBuyReqDetailDTO
     * @param maPtBuyReqHdrCommonDTO
     * @return
     */
    public int insertDetail(MaPtBuyReqDetailDTO maPtBuyReqDetailDTO, MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAPTPRITEM (								");
    	query.append("	comp_no,		ptpritem_id,	ptprlist_id,		");
    	query.append("	description,	part_id,		pt_size,			");
    	query.append("	rec_qty,		remark,			unit_price, 		");
    	query.append("	currency 											");
    	query.append("	)	VALUES				(							");
    	query.append("	?,				?,					?,				");
    	query.append("	?,				?,					?,				");
    	query.append("	CONVERT(FLOAT, ?),				?,					CONVERT(FLOAT, ?),				");
    	query.append("	?													");
    	query.append("	)													");
    	
    	Object[] objects = new Object[] {
    			maPtBuyReqHdrCommonDTO.getCompNo(),
    			maPtBuyReqDetailDTO.getPtPrItemId(),
    			maPtBuyReqHdrCommonDTO.getPtPrListId(),
    			maPtBuyReqDetailDTO.getPartDesc(),
    			maPtBuyReqDetailDTO.getPartId(),
    			maPtBuyReqDetailDTO.getPtSize(),
    			maPtBuyReqDetailDTO.getRecQty(),
    			maPtBuyReqDetailDTO.getRemark(),
    			maPtBuyReqDetailDTO.getUnitPrice(),
    			maPtBuyReqDetailDTO.getCurr()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), getObject(objects));
    	
    	return rtnValue;
    }
}