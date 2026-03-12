package dream.asset.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.list.dao.AssetListSerialHistListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialHistListDTO;

/**
 * 장착품이력 목록 dao
 * @author  kim21017
 * @version $Id: AssetListSerialHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetListSerialHistListDAOTarget"
 * @spring.txbn id="assetListSerialHistListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetListSerialHistListDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetListSerialHistListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AssetListSerialHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param assetListSerialHistListDTO
     * @param loginUser
     * @return List
     */
    public List findSerialHistList(MaEqMstrCommonDTO maEqMstrCommonDTO, AssetListSerialHistListDTO assetListSerialHistListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT  												");
        query.append("   	  y.wkor_date AS wkorDate 						");
        query.append("   	 ,e.description AS equipDesc 					");
        query.append("   	 ,DECODE(x.in_equip_id, ?, '투입', DECODE(x.out_equip_id, ?, '교체', '')) gubun		");
        query.append("   	 ,x.woparts_serial_id  AS wopartsSerialId 		");
        query.append("  FROM TAWOPARTS_SERIAL x  INNER JOIN TAWOPARTS z 	");
        query.append("       ON x.comp_no = z.comp_no 						");
        query.append("      AND x.wopart_id = z.wopart_id 					");
        query.append("  INNER JOIN TAWORKORDER y 							");
        query.append("       ON y.comp_no = z.comp_no 						");
        query.append("      AND y.wkor_id = z.wkor_id 						");
        query.append("  INNER JOIN TAWOEQUIP w 								");
        query.append("       ON y.comp_no = w.comp_no 						");
        query.append("      AND y.wkor_id = w.wkor_id 						");
        query.append("  INNER JOIN TAEQUIPMENT e 							");
        query.append("       ON w.comp_no = e.comp_no 						");
        query.append("      AND w.equip_id = e.equip_id    					");
        query.append(" WHERE 1=1 											");
        query.append("	 AND x.in_equip_id = ? OR x.out_equip_id = ? 		");

        Object[] objects = new Object[] {
        		maEqMstrCommonDTO.getEquipId()
        		,maEqMstrCommonDTO.getEquipId()
        		,maEqMstrCommonDTO.getEquipId()
        		,maEqMstrCommonDTO.getEquipId()
    	};
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
    }
}