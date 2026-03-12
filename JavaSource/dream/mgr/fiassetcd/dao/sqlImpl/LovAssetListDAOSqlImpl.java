package dream.mgr.fiassetcd.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.mgr.fiassetcd.LovAssetListDAO;
import dream.mgr.fiassetcd.dto.LovAssetListDTO;

/**
 * 자산검색 팝업
 * @author  kim21017
 * @version $Id: LovAssetListDAO.java,v 1.0 2016/01/18 00:16:44 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="lovAssetListDAOTarget"
 * @spring.txbn id="lovAssetListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovAssetListDAOSqlImpl extends BaseJdbcDaoSupportSql implements LovAssetListDAO
{
    /**
     * 자산 검색
     * @author  kim21017
     * @version $Id: LovAssetListDAO.java,v 1.0 2016/01/18 00:16:44 kim21017 Exp $
     * @since   1.0
     * 
     * @param lovAssetListDTO
     * @param loginUser
     * @return
     */
    public List findAssetList(LovAssetListDTO lovAssetListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT																");
        query.append("       asset_id assetId,												");
        query.append("       asset_no assetNo,												");
        query.append("       description assetDesc,											");
        query.append("       acq_date AS acqDate,											");
        query.append("       REPLACE(CONVERT(VARCHAR, CONVERT(MONEY, buyer_amt),1),'.00', '') 	buyerAmt,	");
        query.append("       REPLACE(CONVERT(VARCHAR, CONVERT(MONEY, dep_amt),1),'.00', '') 	depAmt,		");
        query.append("       REPLACE(CONVERT(VARCHAR, CONVERT(MONEY, res_amt),1),'.00', '') 	res_amt		");
        query.append("FROM TAASSET															");
        query.append("WHERE 1=1																");
        query.getAndQuery("comp_no", loginUser.getCompNo());
        query.getAndQuery("asset_no", lovAssetListDTO.getAssetNo());
        query.getLikeQuery("description", lovAssetListDTO.getAssetDesc());
        
        return getJdbcTemplate().queryForList(query.toString());
    }

	@Override
	public List findAssetAcList(LovAssetListDTO lovAssetListDTO, User user, Map<String, String> conditionMap) {
		// TODO Auto-generated method stub
		return null;
	}
}