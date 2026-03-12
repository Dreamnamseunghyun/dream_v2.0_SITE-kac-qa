package enhance.ottogi.maeq.mamstr.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dao.MaEqNotesAppDetailDAO;
import enhance.ottogi.maeq.mamstr.dto.MaEqNotesAppDetailDTO;

/**
 * 설비기안 상세 dao
 * @author  kim21017
 * @version $Id: MaEqNotesAppDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqNotesAppDetailDAOTarget"
 * @spring.txbn id="maEqNotesAppDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqNotesAppDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqNotesAppDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqNotesAppDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqAppListId
     * @param compNo
     * @return
     */
    public MaEqNotesAppDetailDTO findDetail(String equipId, String eqAppListId, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();



        query.append("SELECT												");
        query.append("       x.equip_id 			equipId,				");
        query.append("       x.eqapplist_id 		eqAppListId,			");
        query.append("       x.eqapp_id 			eqAppId,				");
        query.append("       y.eqapp_no 			eqAppNo,				");
        query.append("       y.req_date 			reqDate,				");
        query.append("       y.app_date 			appDate,				");
        query.append("       y.receiver 			receiver,				");
        query.append("       y.title 				title,					");
        query.append("       y.contents 			contents				");
        query.append("FROM   TAEQAPPLIST x, TEEQAPPLIST y					");
        query.append("WHERE  x.comp_no       = y.comp_no 					");
        query.append("  AND  x.eqapp_id      = y.eqapp_id 					");
        query.append("  AND  x.equip_id      = "+equipId+" 					");
        query.append("  AND  x.comp_no       = '"+compNo+"' 				");
        query.append("  AND  x.eqapplist_id  = '"+eqAppListId+"' 			");
        
        MaEqNotesAppDetailDTO maEqNotesAppDetailDTO = 
        		(MaEqNotesAppDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaEqNotesAppDetailDTO()));
        
        return maEqNotesAppDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqNotesAppDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqNotesAppDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqNotesAppDetailDTO maEqNotesAppDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAEQAPPLIST SET			");
    	query.append("	eqapp_id				= ?		");
    	query.append("WHERE eqapplist_id		= ?		");
    	query.append("  AND comp_no				= ?		");
    	
    	Object[] objects = new Object[] {
    			maEqNotesAppDetailDTO.getEqAppId(),
    			maEqNotesAppDetailDTO.getEqAppListId(),
    			maEqMstrCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqNotesAppDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqNotesAppDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqNotesAppDetailDTO maEqNotesAppDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEQAPPLIST							");
    	query.append("	(comp_no,				eqapplist_id,			");
    	query.append("	 equip_id,				eqapp_id			");
    	query.append("	)	VALUES									");
    	query.append("	(?,						?,					");
    	query.append("	 ?,						?					");
    	query.append("	)											");
    	
    	Object[] objects = new Object[] {
    			maEqMstrCommonDTO.getCompNo(),
    			maEqNotesAppDetailDTO.getEqAppListId(),
    			maEqMstrCommonDTO.getEquipId(),
    			maEqNotesAppDetailDTO.getEqAppId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}