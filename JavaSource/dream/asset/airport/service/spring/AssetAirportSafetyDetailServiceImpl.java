package dream.asset.airport.service.spring;

import common.bean.User;
import dream.asset.airport.dao.AssetAirportSafetyDetailDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSafetyDetailDTO;
import dream.asset.airport.dto.AssetAirportSafetyListDTO;
import dream.asset.airport.service.AssetAirportSafetyDetailService;

/**
 * 항공안전무선시설
 * @author kim2107
 * @version $Id: AssetAirportSafetyDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assetAirportSafetyDetailServiceTarget"
 * @spring.txbn id="assetAirportSafetyDetailService"
 * @spring.property name="assetAirportSafetyDetailDAO" ref="assetAirportSafetyDetailDAO"
 */
public class AssetAirportSafetyDetailServiceImpl implements AssetAirportSafetyDetailService
{
    private AssetAirportSafetyDetailDAO assetAirportSafetyDetailDAO = null;
    
    public AssetAirportSafetyDetailDAO getAssetAirportSafetyDetailDAO() {
		return assetAirportSafetyDetailDAO;
	}

	public void setAssetAirportSafetyDetailDAO(AssetAirportSafetyDetailDAO assetAirportSafetyDetailDAO) {
		this.assetAirportSafetyDetailDAO = assetAirportSafetyDetailDAO;
	}

	public AssetAirportSafetyDetailDTO findDetail(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSafetyListDTO assetAirportSafetyListDTO,User user)throws Exception
    {
        return assetAirportSafetyDetailDAO.findDetail(assetAirportCommonDTO, assetAirportSafetyListDTO,user);
    }
    
	public int updateDetail(AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO) throws Exception
    {        
        return assetAirportSafetyDetailDAO.updateDetail(assetAirportSafetyDetailDTO, assetAirportCommonDTO);
    }
	public int insertDetail(AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO) throws Exception
    {        
        return assetAirportSafetyDetailDAO.insertDetail( assetAirportSafetyDetailDTO, assetAirportCommonDTO);
    }
}
