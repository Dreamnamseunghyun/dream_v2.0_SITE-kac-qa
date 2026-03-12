package enhance.kac.bd.mng.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.bd.mng.dao.KacBdEquipDetailDAO;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdEquipDetailDTO;

/**
 * 사용자재 상세 dao
 * @author  kim21017
 * @version $Id: KacBdEquipDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="kacBdEquipDetailDAOTarget"
 * @spring.txbn id="kacBdEquipDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacBdEquipDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements KacBdEquipDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: KacBdEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public KacBdEquipDetailDTO findDetail(KacBdCommonDTO kacBdCommonDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("SELECT                                           ");
    	query.append("       x.equip_id                AS equipId      ");
    	query.append("       ,y.description            AS equipDesc    ");
    	query.append("       ,x.EQLOC_ID               AS eqLocId      ");
    	query.append("       ,z.full_desc              AS eqLocDesc    ");
    	query.append("       ,x.EQCTG_ID               AS eqCtgId      ");
    	query.append("       ,w.full_desc              AS eqCtgDesc    ");
    	query.append("       ,x.bdequip_id             AS bdEquipId    ");
    	query.append("       ,x.remark                 AS remark       ");
    	query.append("       ,y.model_no               AS model        ");
    	query.append("       ,y.setup_date             AS setupDate    ");
    	query.append("  FROM TABDEQUIP x                               ");
    	query.append("     INNER JOIN TAEQUIPMENT y                    ");
    	query.append("         ON x.comp_no = y.comp_no                ");
    	query.append("         AND x.equip_id = y.equip_id             ");
    	query.append("     LEFT OUTER JOIN TAEQLOC z                   ");
    	query.append("         ON x.comp_no = z.comp_no                ");
    	query.append("         AND x.eqloc_id = z.eqloc_id             ");
    	query.append("     LEFT OUTER JOIN TAEQCTG w                   ");
    	query.append("         ON x.comp_no = w.comp_no                ");
    	query.append("         AND x.eqctg_id = w.eqctg_id             ");
    	query.append("WHERE  1=1                                       ");
    	query.append("  AND  x.bdequip_id = '"+kacBdCommonDTO.getBdEquipId()+"'    ");
    	query.append("  AND  x.comp_no = '"+loginUser.getCompNo()+"'   ");

        KacBdEquipDetailDTO kacBdEquipDetailDTO = 
        		(KacBdEquipDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new KacBdEquipDetailDTO()));
        
        return kacBdEquipDetailDTO;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: KacBdEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param kacBdEquipDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     */
    public int updateDetail(KacBdEquipDetailDTO kacBdEquipDetailDTO, KacBdCommonDTO kacBdCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TABDEQUIP SET				");
    	query.append("	equip_id				= ?,	");
    	query.append("	eqctg_id				= ?,	");
    	query.append("  eqloc_id                = ?,    ");
    	query.append("  remark                  = ?     ");
    	query.append("WHERE bdequip_id		    = ?	    ");
    	query.append("  AND comp_no			    = ?		");
    	
    	Object[] objects = new Object[] {
    			kacBdEquipDetailDTO.getEquipId(),
    			kacBdEquipDetailDTO.getEqCtgId(),
    			kacBdEquipDetailDTO.getEqLocId(),
    			kacBdEquipDetailDTO.getRemark(),
    			kacBdEquipDetailDTO.getBdEquipId(),
    			kacBdCommonDTO.getCompNo()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: KacBdEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param kacBdEquipDetailDTO
     * @param kacBdCommonDTO
     * @return
     */
    public int insertDetail(KacBdEquipDetailDTO kacBdEquipDetailDTO, KacBdCommonDTO kacBdCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TABDEQUIP								");
    	query.append("	(comp_no,		bdequip_id,		bdlst_id,		");
    	query.append("	 equip_id,		eqctg_id,	    eqloc_id,       ");
    	query.append("	 remark			                                ");
    	query.append("	)VALUES											");
    	query.append("	(?,				?,			?,					");
    	query.append("	 ?,				?,			?,					");
    	query.append("   ?	                                         	");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    	        kacBdCommonDTO.getCompNo(),
    	        kacBdEquipDetailDTO.getBdEquipId(),
    	        kacBdCommonDTO.getBdlstId(),
    	        kacBdEquipDetailDTO.getEquipId(),
    	        kacBdEquipDetailDTO.getEqCtgId(),
    	        kacBdEquipDetailDTO.getEqLocId(),
    	        kacBdEquipDetailDTO.getRemark(),
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}