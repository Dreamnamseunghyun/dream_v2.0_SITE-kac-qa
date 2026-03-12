package enhance.dymos.maeq.mamstr.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.dymos.maeq.mamstr.dao.MaEqMstrItemsListDAO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsListDTO;

/**
 * 설비(악세사리) 목록 dao
 * @author  kim21017
 * @version $Id: MaEqMstrItemsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqMstrItemsListDAOTarget"
 * @spring.txbn id="maEqMstrItemsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrItemsListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqMstrItemsListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqMstrItemsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMstrItemsListDTO
     * @param loginUser
     * @return List
     */
    public List findItemsList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrItemsListDTO maEqMstrItemsListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT											");
        query.append("       ''						seqNo,				");
        query.append("       '' isDelCheck,								");
        query.append("       x.equip_id 			equipId,			");
        query.append("       x.eqitem_id 			eqItemsId,			");
        query.append("       x.item_name 			itemName,			");
        query.append("       x.item_qty 			itemQty,			");
        query.append("       x.remark 				remark				");
        query.append("FROM   TAEQITEMS x									");
        query.append("WHERE 1=1											");
        query.append(this.getWhere(maEqMstrCommonDTO,maEqMstrItemsListDTO,loginUser));
        query.append("ORDER BY x.ord_no									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqMstrItemsListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteItemsList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAEQITEMS					");
    	query.append("WHERE  eqitem_id 	= '"+id+"'			");
    	query.append("  AND  comp_no	= '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrItemsListDTO maEqMstrItemsListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	query.getAndQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(maEqMstrItemsListDTO.getEqItemsId()))
        {
            query.getAndQuery("x.eqitem_id", maEqMstrItemsListDTO.getEqItemsId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}