package dream.asset.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.list.dao.AssetListTcycleListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListTcycleListDTO;

/**
 * 교정주기 목록 dao
 * @author  kim21017
 * @version $Id: AssetListTcycleListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetListTcycleListDAOTarget"
 * @spring.txbn id="assetListTcycleListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetListTcycleListDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetListTcycleListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AssetListTcycleListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param assetListTcycleListDTO
     * @param loginUser
     * @return List
     */
    public List findTcycleList(MaEqMstrCommonDTO maEqMstrCommonDTO, AssetListTcycleListDTO assetListTcycleListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT											");
        query.append("       ''						seqNo,				");
        query.append("       '' 					isDelCheck,			");
        query.append("       y.cycle	 			cycleDesc,			");
        query.append("       y.period_type 			periodType,			");
        query.append("       y.init_wrk_date		initWrkDate,		");
        query.append("       y.wo_res_bef			woResBef,			");
        query.append("		 (SELECT description						");
        query.append("		  FROM TAWKCTR								");
        query.append("		  WHERE comp_no = x.comp_no					");
        query.append("		  AND wkctr_id = y.wkctr_id) wkCtrDesc,		");
        query.append("       y.is_active			isActive,			");
        query.append("       y.remark				remark,				");
        query.append("       y.pm_id 				pmId,				");
        query.append("       x.eqpmcycle_id			eqPmCycleId			");
        query.append("FROM   TAEQPMCYCLE x, TAPMLST y					");
        query.append("WHERE x.pm_id = y.pm_id							");
        query.append(this.getWhere(maEqMstrCommonDTO,assetListTcycleListDTO,loginUser));
        query.append("ORDER BY x.eqpmcycle_id							");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: AssetListTcycleListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteTcycleList(String id, String compNo)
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
    
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, AssetListTcycleListDTO assetListTcycleListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(assetListTcycleListDTO.getEqPmCycleId()))
        {
            query.getAndQuery("x.eqpmcycle_id", assetListTcycleListDTO.getEqPmCycleId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}