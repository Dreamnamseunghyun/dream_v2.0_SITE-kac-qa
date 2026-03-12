package dream.asset.airport.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.airport.dao.AssetAirportRwyListDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportRwyListDTO;
import dream.asset.airport.service.AssetAirportRwyListService;

/**
 * 항공등화시설 목록
 * @author kim21017
 * @version $Id: AssetAirportRwyListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assetAirportRwyListServiceTarget"
 * @spring.txbn id="assetAirportRwyListService"
 * @spring.property name="assetAirportRwyListDAO" ref="assetAirportRwyListDAO"
 */
public class AssetAirportRwyListServiceImpl implements AssetAirportRwyListService
{
    private AssetAirportRwyListDAO assetAirportRwyListDAO = null;


	public List findList(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportRwyListDTO assetAirportRwyListDTO, User loginUser)
    {      
        return assetAirportRwyListDAO.findList(assetAirportCommonDTO, assetAirportRwyListDTO, loginUser);
    }

	public AssetAirportRwyListDAO getAssetAirportRwyListDAO() {
		return assetAirportRwyListDAO;
	}

	public void setAssetAirportRwyListDAO(AssetAirportRwyListDAO assetAirportRwyListDAO) {
		this.assetAirportRwyListDAO = assetAirportRwyListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + assetAirportRwyListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
}

