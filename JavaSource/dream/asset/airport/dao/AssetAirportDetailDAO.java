package dream.asset.airport.dao;

import common.bean.User;
import dream.asset.airport.dto.AssetAirportDetailDTO;

/**
 * 공항현황 - 상세
 * 
 * @author kim21017
 * @version $Id: AssetAirportDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface AssetAirportDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetAirportDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqLocId
     * @param compNo
     * @return
     */
    public AssetAirportDetailDTO findDetail(String airportId, User user);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetAirportDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportDetailDTO
     * @return
     */
    public int insertDetail(AssetAirportDetailDTO assetAirportDetailDTO);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetAirportDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportDetailDTO
     * @return
     */
    public int updateDetail(AssetAirportDetailDTO assetAirportDetailDTO, User user);
}