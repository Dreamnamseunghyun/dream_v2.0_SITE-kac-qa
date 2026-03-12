package dream.asset.list.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.list.dao.AssetListSerialDetailDAO;
import dream.asset.list.dto.AssetListSerialDetailDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 교정주기 상세 dao
 * @author  kim21017
 * @version $Id: AssetListSerialDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetListSerialDetailDAOTarget"
 * @spring.txbn id="assetListSerialDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetListSerialDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetListSerialDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetListSerialDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqPmCycleId
     * @param compNo
     * @return
     */
    public AssetListSerialDetailDTO findDetail(String equipId, String eqPmCycleId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = user.getCompNo();
        
    	query.append("SELECT         						");
    	query.append("        x.description partDesc    	");
    	query.append("        ,x.serial_no inSerialNo    	");
        query.append("        ,(SELECT a.eqasmb_id FROM TAWOPARTS_SERIAL a INNER JOIN TAWOPARTS c ON a.wopart_id = c.wopart_id  WHERE a.in_equip_id = x.equip_id  ) eqAsmb    	");
    	query.append("        ,(SELECT (SELECT description FROM TAEQASMB WHERE comp_no = a.comp_no AND eqasmb_id = a.eqasmb_id) FROM TAWOPARTS_SERIAL a INNER JOIN TAWOPARTS c ON a.wopart_id = c.wopart_id  WHERE a.in_equip_id = x.equip_id  ) eqAsmbDesc    	");
    	query.append("        ,(SELECT a.woparts_serial_id FROM TAWOPARTS_SERIAL a INNER JOIN TAWOPARTS c ON a.wopart_id = c.wopart_id  WHERE a.in_equip_id = x.equip_id  ) woSerialId   		");
    	query.append("        ,b.start_date workDate    	");
    	query.append("        ,x.equip_id inEquipId    		");
    	query.append("FROM TAEQUIPMENT x LEFT OUTER JOIN TAWOEQUIP y ON x.equip_id = y.equip_id AND x.comp_no = y.comp_no    	");
    	query.append("LEFT OUTER JOIN TAWORKORDER b ON y.wkor_id = b.wkor_id AND y.comp_no = b.comp_no    	");
    	query.append("WHERE 1 = 1    	");
    	query.append("     AND x.eq_status = 'R'    	");
    	query.getAndQuery("x.equip_id", equipId);
    	query.getAndQuery("x.comp_no", user.getCompNo());
    
        AssetListSerialDetailDTO assetListSerialDetailDTO = 
        		(AssetListSerialDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new AssetListSerialDetailDTO()));
        
        return assetListSerialDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetListSerialDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetListSerialDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(AssetListSerialDetailDTO assetListSerialDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

//    	query.append("INSERT INTO TAEQPMCYCLE			");
//    	query.append("	(comp_no,		eqpmcycle_id,	");
//    	query.append("	 equip_id,		pm_id			");
//    	query.append("	)	VALUES						");
//    	query.append("	(?,				?,				");
//    	query.append("	 ?,				?				");
//    	query.append("	)								");
//    	
    	Object[] objects = new Object[] {
//    			maEqMstrCommonDTO.getCompNo(),
//    			assetListSerialDetailDTO.getEqPmCycleId(),
//    			maEqMstrCommonDTO.getEquipId(),
//    			assetListSerialDetailDTO.getPmId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }

	@Override
	public int updateDetail(AssetListSerialDetailDTO assetListSerialDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO,User user) 
	{
		QueryBuffer query = new QueryBuffer();

		query.append("UPDATE TAEQUIPMENT SET						");
    	query.append("	serial_no		= ?							");
    	query.append("WHERE equip_id 	= ?							");
    	query.append("  AND comp_no		= ?							");
    	
    	Object[] objects = new Object[] {
    			assetListSerialDetailDTO.getInSerialNo(),
    			assetListSerialDetailDTO.getInEquipId(),
    			user.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public int updateWopartSerial(AssetListSerialDetailDTO assetListSerialDetailDTO,
			MaEqMstrCommonDTO maEqMstrCommonDTO, User user) {
		QueryBuffer query = new QueryBuffer();

		query.append("UPDATE TAWOPARTS_SERIAL SET							");
    	query.append("		in_serial_no		= ?							");
    	query.append("		,eqasmb_id			= ?							");
    	query.append("		,equip_id			= ?							");
    	query.append("WHERE woparts_serial_id 	= ?							");
    	query.append("  AND comp_no				= ?							");
    	
    	Object[] objects = new Object[] {
    			assetListSerialDetailDTO.getInSerialNo(),
    			assetListSerialDetailDTO.getEqAsmb(),
    			maEqMstrCommonDTO.getEquipId(),
    			assetListSerialDetailDTO.getWoSerialId(),
    			user.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
		
	}
}