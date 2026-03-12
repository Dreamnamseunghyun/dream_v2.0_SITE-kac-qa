package dream.asset.airport.service.spring;

import common.bean.User;
import dream.asset.airport.dao.AssetAirportSerDetailDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSerDetailDTO;
import dream.asset.airport.dto.AssetAirportSerListDTO;
import dream.asset.airport.service.AssetAirportSerDetailService;

/**
 * 항공정보통신시설
 * @author kim2107
 * @version $Id: AssetAirportSerDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assetAirportSerDetailServiceTarget"
 * @spring.txbn id="assetAirportSerDetailService"
 * @spring.property name="assetAirportSerDetailDAO" ref="assetAirportSerDetailDAO"
 */
public class AssetAirportSerDetailServiceImpl implements AssetAirportSerDetailService
{
    private AssetAirportSerDetailDAO assetAirportSerDetailDAO = null;
    
    public AssetAirportSerDetailDAO getAssetAirportSerDetailDAO() {
		return assetAirportSerDetailDAO;
	}

	public void setAssetAirportSerDetailDAO(AssetAirportSerDetailDAO assetAirportSerDetailDAO) {
		this.assetAirportSerDetailDAO = assetAirportSerDetailDAO;
	}

	public AssetAirportSerDetailDTO findDetail(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSerListDTO assetAirportSerListDTO,User user)throws Exception
    {
        return assetAirportSerDetailDAO.findDetail(assetAirportCommonDTO, assetAirportSerListDTO,user);
    }
    
	public int updateDetail(AssetAirportSerDetailDTO assetAirportSerDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO) throws Exception
    {        
        return assetAirportSerDetailDAO.updateDetail(assetAirportSerDetailDTO, assetAirportCommonDTO);
    }
	public int insertDetail(AssetAirportSerDetailDTO assetAirportSerDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO) throws Exception
    {        
        return assetAirportSerDetailDAO.insertDetail( assetAirportSerDetailDTO, assetAirportCommonDTO);
    }
}
