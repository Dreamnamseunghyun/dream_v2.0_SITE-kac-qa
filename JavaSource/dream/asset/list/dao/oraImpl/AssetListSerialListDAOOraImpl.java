package dream.asset.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.list.dao.AssetListSerialListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialListDTO;

/**
 * 장착품 목록 dao
 * @author  kim21017
 * @version $Id: AssetListSerialListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetListSerialListDAOTarget"
 * @spring.txbn id="assetListSerialListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetListSerialListDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetListSerialListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AssetListSerialListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param assetListSerialListDTO
     * @param loginUser
     * @return List
     */
    public List findSerialList(MaEqMstrCommonDTO maEqMstrCommonDTO, AssetListSerialListDTO assetListSerialListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 									");
        query.append("        '' seqNo							");
        query.append("        ,x.description partDesc			");
        query.append("        ,(SELECT c.serial_no FROM TAEQUIPMENT c WHERE c.equip_id= x.equip_id) inSerialNo	");
        query.append("        ,(SELECT a.eqasmb_id FROM TAWOPARTS_SERIAL a INNER JOIN TAWOPARTS c ON a.wopart_id = c.wopart_id  WHERE a.in_equip_id = x.equip_id  ) eqAsmbDesc	");
        query.append("        ,(SELECT a.woparts_serial_id FROM TAWOPARTS_SERIAL a INNER JOIN TAWOPARTS c ON a.wopart_id = c.wopart_id  WHERE a.in_equip_id = x.equip_id  ) woSerialId   		");
        query.append("        ,b.start_date workDate	");
        query.append("        ,x.equip_id inEquipId	");
        query.append("FROM TAEQUIPMENT x LEFT OUTER JOIN TAWOEQUIP y ON x.equip_id = y.equip_id AND x.comp_no = y.comp_no	");
        query.append("LEFT OUTER JOIN TAWORKORDER b ON y.wkor_id = b.wkor_id AND y.comp_no = b.comp_no	");
        query.append("WHERE 1 = 1	");
        query.append("     AND x.eq_status = 'R'	");
        query.append(this.getWhere(maEqMstrCommonDTO,assetListSerialListDTO,loginUser));
        query.append("ORDER BY b.start_date DESC, x.description DESC	");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: AssetListSerialListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSerialList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue = 0;
    	
    	query.append("DELETE FROM TAPMLST						");
    	query.append("WHERE  pm_id 			= (SELECT pm_id FROM TAEQPMCYCLE WHERE eqpmcycle_id = '"+id+"')	");
    	query.append("  AND  comp_no		= '"+compNo+"'		");
    	
    	rtnValue = getJdbcTemplate().update(query.toString());
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAEQPMCYCLE					");
    	query.append("WHERE  eqpmcycle_id 	= '"+id+"'			");
    	query.append("  AND  comp_no		= '"+compNo+"'		");
    	
    	rtnValue = getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, AssetListSerialListDTO assetListSerialListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	if (!"".equals(assetListSerialListDTO.getInEquipId()))
    	{
    		query.getAndQuery("x.equip_id", assetListSerialListDTO.getInEquipId());
    		return query.toString();
    	}

    	query.getAndQuery("x.p_equip_id", maEqMstrCommonDTO.getEquipId());
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	
    	return query.toString();
    }
}