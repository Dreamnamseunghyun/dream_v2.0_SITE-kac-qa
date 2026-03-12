package dream.asset.airport.dao;


import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportRwyDetailDTO;
import dream.asset.airport.dto.AssetAirportRwyListDTO;

/**
 * 항공등화시설 상세 dao
 * @author  kim21017
 * @version $Id: AssetAirportRwyDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface AssetAirportRwyDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetAirportRwyDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     */
    public AssetAirportRwyDetailDTO findDetail(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportRwyListDTO assetAirportRwyListDTO, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetAirportRwyDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportRwyDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(AssetAirportRwyDetailDTO assetAirportRwyDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetAirportRwyDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportRwyDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(AssetAirportRwyDetailDTO assetAirportRwyDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO);
}