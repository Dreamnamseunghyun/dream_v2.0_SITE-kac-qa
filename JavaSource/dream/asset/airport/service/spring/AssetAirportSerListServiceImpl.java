package dream.asset.airport.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.airport.dao.AssetAirportSerListDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSerListDTO;
import dream.asset.airport.service.AssetAirportSerListService;

/**
 * 항공정보통신시설 목록
 * @author kim21017
 * @version $Id: AssetAirportSerListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assetAirportSerListServiceTarget"
 * @spring.txbn id="assetAirportSerListService"
 * @spring.property name="assetAirportSerListDAO" ref="assetAirportSerListDAO"
 */
public class AssetAirportSerListServiceImpl implements AssetAirportSerListService
{
    private AssetAirportSerListDAO assetAirportSerListDAO = null;


	public List findList(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSerListDTO assetAirportSerListDTO, User loginUser)
    {      
        return assetAirportSerListDAO.findList(assetAirportCommonDTO, assetAirportSerListDTO, loginUser);
    }

	public AssetAirportSerListDAO getAssetAirportSerListDAO() {
		return assetAirportSerListDAO;
	}

	public void setAssetAirportSerListDAO(AssetAirportSerListDAO assetAirportSerListDAO) {
		this.assetAirportSerListDAO = assetAirportSerListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + assetAirportSerListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
}

