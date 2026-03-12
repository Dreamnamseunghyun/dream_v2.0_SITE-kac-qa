package dream.asset.airport.dao;


import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSafetyDetailDTO;
import dream.asset.airport.dto.AssetAirportSafetyListDTO;

/**
 * 항공안전무선시설 상세 dao
 * @author  kim21017
 * @version $Id: AssetAirportSafetyDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface AssetAirportSafetyDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetAirportSafetyDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     */
    public AssetAirportSafetyDetailDTO findDetail(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSafetyListDTO assetAirportSafetyListDTO, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetAirportSafetyDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSafetyDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetAirportSafetyDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSafetyDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO);
}