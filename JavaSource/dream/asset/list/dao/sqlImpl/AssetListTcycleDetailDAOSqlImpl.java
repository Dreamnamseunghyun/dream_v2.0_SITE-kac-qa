package dream.asset.list.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.asset.list.dao.AssetListTcycleDetailDAO;
import dream.asset.list.dto.AssetListTcycleDetailDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 교정주기 상세 dao
 * @author  kim21017
 * @version $Id: AssetListTcycleDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetListTcycleDetailDAOTarget"
 * @spring.txbn id="assetListTcycleDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetListTcycleDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements AssetListTcycleDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetListTcycleDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqPmCycleId
     * @param compNo
     * @return
     */
    public AssetListTcycleDetailDTO findDetail(String equipId, String eqPmCycleId, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	String compNo = user.getCompNo();
        
    	query.append("SELECT											");
		query.append("       x.eqpmcycle_id					eqPmCycleId,");
		query.append("       y.pm_id						pmId,		");
        query.append("       y.cycle						cycle,		");
        query.append("       y.period_type					periodType,	");
        query.append("       dbo.SFACODE_TO_DESC(y.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') periodTypeDesc,	");
        query.append("       y.init_wrk_date				initWrkDate,");
        query.append("       y.wo_res_bef					woResBef,	");
        query.append("       y.wkctr_id						wkCtrId,	");
        query.append("		 (SELECT description						");
        query.append("		  FROM TAWKCTR								");
        query.append("		  WHERE comp_no = x.comp_no					");
        query.append("		  AND wkctr_id = y.wkctr_id)	wkCtrDesc,	");
        query.append("       y.is_active					isActive,	");
        query.append("       z.pmequip_id					pmEquipId,	");
        query.append("       y.remark						remark		");
        query.append("FROM   TAEQPMCYCLE x 								");
        query.append("INNER JOIN TAPMLST y								");
        query.append("		ON	 x.comp_no 			= y.comp_no			");
        query.append("		AND	 x.pm_id 			= y.pm_id			");
        query.append("INNER JOIN TAPMEQUIP z							");
        query.append("		ON	 x.comp_no 			= z.comp_no			");
        query.append("		AND	 x.pm_id 			= z.pm_id			");
        query.append("WHERE	 x.comp_no			= '"+compNo+"'			");
        query.append("	AND	 x.eqpmcycle_id 	= '"+eqPmCycleId+"'		");
    
        AssetListTcycleDetailDTO assetListTcycleDetailDTO = 
        		(AssetListTcycleDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new AssetListTcycleDetailDTO()));
        
        return assetListTcycleDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetListTcycleDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetListTcycleDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(AssetListTcycleDetailDTO assetListTcycleDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEQPMCYCLE			");
    	query.append("	(comp_no,		eqpmcycle_id,	");
    	query.append("	 equip_id,		pm_id			");
    	query.append("	)	VALUES						");
    	query.append("	(?,				?,				");
    	query.append("	 ?,				?				");
    	query.append("	)								");
    	
    	Object[] objects = new Object[] {
    			maEqMstrCommonDTO.getCompNo(),
    			assetListTcycleDetailDTO.getEqPmCycleId(),
    			maEqMstrCommonDTO.getEquipId(),
    			assetListTcycleDetailDTO.getPmId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}