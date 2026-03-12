package dream.asset.airport.dao;


import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSerDetailDTO;
import dream.asset.airport.dto.AssetAirportSerListDTO;

/**
 * 항공정보통신시설 상세 dao
 * @author  kim21017
 * @version $Id: AssetAirportSerDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface AssetAirportSerDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetAirportSerDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     */
    public AssetAirportSerDetailDTO findDetail(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSerListDTO assetAirportSerListDTO, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetAirportSerDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSerDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(AssetAirportSerDetailDTO assetAirportSerDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetAirportSerDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSerDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(AssetAirportSerDetailDTO assetAirportSerDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO);
}