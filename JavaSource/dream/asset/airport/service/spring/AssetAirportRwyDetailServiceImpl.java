package dream.asset.airport.service.spring;

import common.bean.User;
import dream.asset.airport.dao.AssetAirportRwyDetailDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportRwyDetailDTO;
import dream.asset.airport.dto.AssetAirportRwyListDTO;
import dream.asset.airport.service.AssetAirportRwyDetailService;

/**
 * 항공등화시설
 * @author kim2107
 * @version $Id: AssetAirportRwyDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assetAirportRwyDetailServiceTarget"
 * @spring.txbn id="assetAirportRwyDetailService"
 * @spring.property name="assetAirportRwyDetailDAO" ref="assetAirportRwyDetailDAO"
 */
public class AssetAirportRwyDetailServiceImpl implements AssetAirportRwyDetailService
{
    private AssetAirportRwyDetailDAO assetAirportRwyDetailDAO = null;
    
    public AssetAirportRwyDetailDAO getAssetAirportRwyDetailDAO() {
		return assetAirportRwyDetailDAO;
	}

	public void setAssetAirportRwyDetailDAO(AssetAirportRwyDetailDAO assetAirportRwyDetailDAO) {
		this.assetAirportRwyDetailDAO = assetAirportRwyDetailDAO;
	}

	public AssetAirportRwyDetailDTO findDetail(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportRwyListDTO assetAirportRwyListDTO,User user)throws Exception
    {
        return assetAirportRwyDetailDAO.findDetail(assetAirportCommonDTO, assetAirportRwyListDTO,user);
    }
    
	public int updateDetail(AssetAirportRwyDetailDTO assetAirportRwyDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO) throws Exception
    {        
        return assetAirportRwyDetailDAO.updateDetail(assetAirportRwyDetailDTO, assetAirportCommonDTO);
    }
	public int insertDetail(AssetAirportRwyDetailDTO assetAirportRwyDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO) throws Exception
    {        
        return assetAirportRwyDetailDAO.insertDetail( assetAirportRwyDetailDTO, assetAirportCommonDTO);
    }
}
