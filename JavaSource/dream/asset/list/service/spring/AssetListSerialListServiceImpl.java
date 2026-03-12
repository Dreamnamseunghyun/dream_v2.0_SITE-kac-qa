package dream.asset.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dao.AssetListSerialListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialListDTO;
import dream.asset.list.service.AssetListSerialListService;

/**
 * 교정주기 목록
 * @author kim21017
 * @version $Id: AssetListSerialListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assetListSerialListServiceTarget"
 * @spring.txbn id="assetListSerialListService"
 * @spring.property name="assetListSerialListDAO" ref="assetListSerialListDAO"
 */
public class AssetListSerialListServiceImpl implements AssetListSerialListService
{
    private AssetListSerialListDAO assetListSerialListDAO = null;

	public AssetListSerialListDAO getAssetListSerialListDAO() {
		return assetListSerialListDAO;
	}

	public void setAssetListSerialListDAO(AssetListSerialListDAO assetListSerialListDAO) {
		this.assetListSerialListDAO = assetListSerialListDAO;
	}
	
	public List findSerialList(MaEqMstrCommonDTO maEqMstrCommonDTO, AssetListSerialListDTO assetListSerialListDTO, User loginUser)
    {      
        return assetListSerialListDAO.findSerialList(maEqMstrCommonDTO, assetListSerialListDTO, loginUser);
    }
	
	public int deleteSerialList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + assetListSerialListDAO.deleteSerialList(id, compNo);
            }
        
        return result;
    }
}

