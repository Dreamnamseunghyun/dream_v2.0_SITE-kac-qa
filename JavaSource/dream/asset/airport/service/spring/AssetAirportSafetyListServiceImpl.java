package dream.asset.airport.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.airport.dao.AssetAirportSafetyListDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSafetyListDTO;
import dream.asset.airport.service.AssetAirportSafetyListService;

/**
 * 항공안전무선시설 목록
 * @author kim21017
 * @version $Id: AssetAirportSafetyListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assetAirportSafetyListServiceTarget"
 * @spring.txbn id="assetAirportSafetyListService"
 * @spring.property name="assetAirportSafetyListDAO" ref="assetAirportSafetyListDAO"
 */
public class AssetAirportSafetyListServiceImpl implements AssetAirportSafetyListService
{
    private AssetAirportSafetyListDAO assetAirportSafetyListDAO = null;


	public List findList(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSafetyListDTO assetAirportSafetyListDTO, User loginUser)
    {      
        return assetAirportSafetyListDAO.findList(assetAirportCommonDTO, assetAirportSafetyListDTO, loginUser);
    }

	public AssetAirportSafetyListDAO getAssetAirportSafetyListDAO() {
		return assetAirportSafetyListDAO;
	}

	public void setAssetAirportSafetyListDAO(AssetAirportSafetyListDAO assetAirportSafetyListDAO) {
		this.assetAirportSafetyListDAO = assetAirportSafetyListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + assetAirportSafetyListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
}

