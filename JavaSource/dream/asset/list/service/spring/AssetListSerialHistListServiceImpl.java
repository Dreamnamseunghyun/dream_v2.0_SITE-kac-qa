package dream.asset.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dao.AssetListSerialHistListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialHistListDTO;
import dream.asset.list.service.AssetListSerialHistListService;

/**
 * 장착품이력 목록
 * @author kim21017
 * @version $Id: AssetListSerialHistListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assetListSerialHistListServiceTarget"
 * @spring.txbn id="assetListSerialHistListService"
 * @spring.property name="assetListSerialHistListDAO" ref="assetListSerialHistListDAO"
 */
public class AssetListSerialHistListServiceImpl implements AssetListSerialHistListService
{
    private AssetListSerialHistListDAO assetListSerialHistListDAO = null;

	public AssetListSerialHistListDAO getAssetListSerialHistListDAO() {
		return assetListSerialHistListDAO;
	}

	public void setAssetListSerialHistListDAO(AssetListSerialHistListDAO assetListSerialHistListDAO) {
		this.assetListSerialHistListDAO = assetListSerialHistListDAO;
	}
	
	public List findSerialHistList(MaEqMstrCommonDTO maEqMstrCommonDTO, AssetListSerialHistListDTO assetListSerialHistListDTO, User loginUser)
    {      
        return assetListSerialHistListDAO.findSerialHistList(maEqMstrCommonDTO, assetListSerialHistListDTO, loginUser);
    }
}

