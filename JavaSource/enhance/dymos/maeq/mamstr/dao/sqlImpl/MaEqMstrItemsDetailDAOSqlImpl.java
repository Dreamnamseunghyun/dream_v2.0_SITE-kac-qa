package enhance.dymos.maeq.mamstr.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.dymos.maeq.mamstr.dao.MaEqMstrItemsDetailDAO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsDetailDTO;

/**
 * 설비(악세사리) 상세 dao
 * @author  kim21017
 * @version $Id: MaEqMstrItemsDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqMstrItemsDetailDAOTarget"
 * @spring.txbn id="maEqMstrItemsDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrItemsDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqMstrItemsDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrItemsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqItemsId
     * @param compNo
     * @return
     */
    public MaEqMstrItemsDetailDTO findDetail(String equipId, String eqItemsId, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
		query.append("SELECT										");
        query.append("       x.equip_id			equipId,			");
        query.append("       x.eqitem_id		eqItemsId,			");
        query.append("       x.item_name		itemName,			");
        query.append("       x.item_qty			itemQty,			");
        query.append("       x.remark			remark,				");
        query.append("       x.ord_no			ordNo				");
        query.append("FROM   TAEQITEMS x							");
        query.append("WHERE	 x.eqitem_id 		= '"+eqItemsId+"'	");
        query.append("  AND  x.comp_no			= '"+loginUser.getCompNo()+"'		");
    
        MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO = 
        		(MaEqMstrItemsDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaEqMstrItemsDetailDTO()));
        
        return maEqMstrItemsDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrItemsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrItemsDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAEQITEMS SET			");
    	query.append("	item_name			= ?,	");
    	query.append("	item_qty			= ?,	");
    	query.append("	remark				= ?,	");
    	query.append("	ord_no				= ?		");
    	query.append("WHERE eqitem_id		= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			maEqMstrItemsDetailDTO.getItemName(),
    			maEqMstrItemsDetailDTO.getItemQty(),
    			maEqMstrItemsDetailDTO.getRemark(),
    			maEqMstrItemsDetailDTO.getOrdNo(),
    			maEqMstrItemsDetailDTO.getEqItemsId(),
    			maEqMstrCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrItemsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrItemsDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEQITEMS				");
    	query.append("	(comp_no,		eqitem_id,		");
    	query.append("	 equip_id,		item_name,		");
    	query.append("	 item_qty,		remark,			");
    	query.append("	 ord_no							");
    	query.append("	)	VALUES						");
    	query.append("	(?,				?,				");
    	query.append("	 ?,				?,				");
    	query.append("	 ?,				?,				");
    	query.append("	 ?								");
    	query.append("	)								");
    	
    	Object[] objects = new Object[] {
    			maEqMstrCommonDTO.getCompNo(),
    			maEqMstrItemsDetailDTO.getEqItemsId(),
    			maEqMstrCommonDTO.getEquipId(),
    			maEqMstrItemsDetailDTO.getItemName(),
    			maEqMstrItemsDetailDTO.getItemQty(),
    			maEqMstrItemsDetailDTO.getRemark(),
    			maEqMstrItemsDetailDTO.getOrdNo()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}